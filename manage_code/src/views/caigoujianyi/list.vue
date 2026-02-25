<template>
	<div>
		<div class="center_view">
			<div class="list_search_view">
				<el-form :model="searchQuery" class="search_form" >
					<div class="search_view">
						<div class="search_label">
							药品名称：
						</div>
						<div class="search_box">
							<el-input class="search_inp" v-model="searchQuery.yaopinmingcheng" placeholder="药品名称"
								clearable>
							</el-input>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							建议状态：
						</div>
						<div class="search_box">
							<el-select class="search_sel" v-model="searchQuery.jianyizhuangtai" placeholder="建议状态" clearable>
								<el-option label="待采购" value="待采购"></el-option>
								<el-option label="已采购" value="已采购"></el-option>
								<el-option label="已忽略" value="已忽略"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="warning" @click="generateClick" v-if="btnAuth('caigoujianyi','新增')">
						<i class="iconfont icon-xinzeng1"></i>
						生成采购建议
					</el-button>
					<el-button class="del_btn" type="danger" :disabled="selRows.length?false:true" @click="delClick(null)" v-if="btnAuth('caigoujianyi','删除')">
						<i class="iconfont icon-shanchu4"></i>
						删除
					</el-button>
				</div>
			</div>
			<el-table
				v-loading="listLoading"
				border
				:stripe='false'
				@selection-change="handleSelectionChange"
				ref="table"
				v-if="btnAuth('caigoujianyi','查看')"
				:data="list"
				@row-click="listChange">
				<el-table-column :resizable='true' align="left" header-align="left" type="selection" width="55" />
				<el-table-column label="序号" width="70" :resizable='true' align="left" header-align="left">
					<template #default="scope">{{ (listQuery.page-1)*listQuery.limit+scope.$index + 1}}</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yaopinmingcheng"
					label="药品名称">
					<template #default="scope">
						{{scope.row.yaopinmingcheng}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="guige"
					label="规格">
					<template #default="scope">
						{{scope.row.guige || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="dangqiankucun"
					label="当前库存">
					<template #default="scope">
						<span style="color: red;">{{scope.row.dangqiankucun}}</span>
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="zuidikucun"
					label="最低库存阈值">
					<template #default="scope">
						{{scope.row.zuidikucun}}
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="jianyicaigouliang"
					label="建议采购量">
					<template #default="scope">
						<span style="color: green; font-weight: bold;">{{scope.row.jianyicaigouliang}}</span>
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="danjia"
					label="单价(元)">
					<template #default="scope">
						{{scope.row.danjia ? scope.row.danjia.toFixed(2) : '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yujijine"
					label="预计金额(元)">
					<template #default="scope">
						<span style="color: #E6A23C; font-weight: bold;">{{scope.row.yujijine ? scope.row.yujijine.toFixed(2) : '-'}}</span>
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="jianyizhuangtai"
					label="建议状态">
					<template #default="scope">
						<el-tag :type="getStatusType(scope.row.jianyizhuangtai)">{{scope.row.jianyizhuangtai}}</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="160"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="jianyitime"
					label="建议时间">
					<template #default="scope">
						{{scope.row.jianyitime}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="280" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" v-if="btnAuth('caigoujianyi','查看')" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="success" @click="caigouClick(scope.row)" v-if="scope.row.jianyizhuangtai === '待采购' && btnAuth('caigoujianyi','修改')">
							确认采购
						</el-button>
						<el-button class="del_btn" type="warning" @click="ignoreClick(scope.row)" v-if="scope.row.jianyizhuangtai === '待采购' && btnAuth('caigoujianyi','修改')">
							忽略
						</el-button>
						<el-button class="del_btn" type="danger" @click="delClick(scope.row.id)" v-if="btnAuth('caigoujianyi','删除')">
							<i class="iconfont icon-shanchu4"></i>
							删除
						</el-button>
					</template>
				</el-table-column>
			</el-table>
			<el-pagination
				background
				:layout="layouts.join(',')"
				:total="total"
				:page-size="listQuery.limit"
                v-model:current-page="listQuery.page"
				prev-text="上一页"
				next-text="下一页"
				:hide-on-single-page="false"
				:style='{}'
				:page-sizes="[10, 20, 30, 40, 50, 100]"
				@size-change="sizeChange"
				@current-change="currentChange" />
		</div>
		<formModel ref="formRef" @formModelChange="formModelChange"></formModel>
	</div>
</template>
<script setup>
	import axios from 'axios'
    import moment from "moment"
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
		watch,
		computed,
	} from 'vue'
	import {
		useRoute,
		useRouter
	} from 'vue-router'
	import {
		ElMessageBox
	} from 'element-plus'
	import {
		useStore
	} from 'vuex';
	const store = useStore()
	const user = computed(()=>store.getters['user/session'])
	const avatar = ref(store.state.user.avatar)
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	import formModel from './formModel.vue'
	
	const tableName = 'caigoujianyi'
	const formName = '采购建议'
	const route = useRoute()
	
	onMounted(()=>{
	})
	
	const list = ref(null)
	const table = ref(null)
	const listQuery = ref({
		page: 1,
		limit: 10,
		sort: 'id',
		order: 'desc'
	})
	const searchQuery = ref({})
	const selRows = ref([])
	const listLoading = ref(false)
	const listChange = (row) =>{
		nextTick(()=>{
			table.value.toggleRowSelection(row)
		})
	}
	
	const getList = () => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		params['sort'] = 'id'
		params['order'] = 'desc'
		if(searchQuery.value.yaopinmingcheng&&searchQuery.value.yaopinmingcheng!=''){
			params['yaopinmingcheng'] = '%' + searchQuery.value.yaopinmingcheng + '%'
		}
		if(searchQuery.value.jianyizhuangtai&&searchQuery.value.jianyizhuangtai!=''){
			params['jianyizhuangtai'] = searchQuery.value.jianyizhuangtai
		}
		context.$http({
			url: `${tableName}/page`,
			method: 'get',
			params: params
		}).then(res => {
			listLoading.value = false
			list.value = res.data.data.list
			total.value = Number(res.data.data.total)
		})
	}
	
	const delClick = (id) => {
		let ids = ref([])
		if (id) {
			ids.value = [id]
		} else {
			if (selRows.value.length) {
				for (let x in selRows.value) {
					ids.value.push(selRows.value[x].id)
				}
			} else {
				return false
			}
		}
		ElMessageBox.confirm(`是否删除选中${formName}`, '提示', {
			confirmButtonText: '是',
			cancelButtonText: '否',
			type: 'warning',
		}).then(() => {
			context.$http({
				url: `${tableName}/delete`,
				method: 'post',
				data: ids.value
			}).then(res => {
				context?.$toolUtil.message('删除成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	
	const handleSelectionChange = (e) => {
		selRows.value = e
	}
	
	const total = ref(0)
	const layouts = ref(["total","prev","pager","next","sizes","jumper"])
	const sizeChange = (size) => {
		listQuery.value.limit = size
		getList()
	}
	const currentChange = (page) => {
		listQuery.value.page = page
		getList()
	}
	
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	
	const searchClick = () => {
		listQuery.value.page = 1
		getList()
	}
	
	const formRef = ref(null)
	const formModelChange=()=>{
		searchClick()
	}
	
	const infoClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'info')
		}
		else if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'info')
		}
	}
	
	const generateClick = () => {
		ElMessageBox.confirm('是否根据当前库存情况生成采购建议清单？', '提示', {
			confirmButtonText: '是',
			cancelButtonText: '否',
			type: 'info',
		}).then(() => {
			context.$http({
				url: `${tableName}/generate`,
				method: 'get'
			}).then(res => {
				context?.$toolUtil.message(res.data.msg || '生成成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	
	const caigouClick = (row) => {
		ElMessageBox.confirm(`确认采购【${row.yaopinmingcheng}】${row.jianyicaigouliang}件？采购后将自动更新库存。`, '确认采购', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			type: 'success',
		}).then(() => {
			context.$http({
				url: `${tableName}/caigou/${row.id}`,
				method: 'post'
			}).then(res => {
				context?.$toolUtil.message('采购成功，库存已更新', 'success',()=>{
					getList()
				})
			})
		}).catch(() => {})
	}
	
	const ignoreClick = (row) => {
		ElMessageBox.confirm(`确认忽略【${row.yaopinmingcheng}】的采购建议？`, '提示', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			type: 'warning',
		}).then(() => {
			context.$http({
				url: `${tableName}/ignore/${row.id}`,
				method: 'post'
			}).then(res => {
				context?.$toolUtil.message('已忽略', 'success',()=>{
					getList()
				})
			})
		}).catch(() => {})
	}
	
	const getStatusType = (status) => {
		if(status === '待采购') return 'warning'
		if(status === '已采购') return 'success'
		if(status === '已忽略') return 'info'
		return ''
	}
	
	const init = () => {
		getList()
	}
	init()
</script>
<style lang="scss" scoped>

	.list_search_view {
		.search_form {
			.search_view {
				.search_label {
				}
				.search_box {
					:deep(.search_inp) {
					}
					:deep(.search_sel) {
						width: 150px;
					}
				}
			}
			.search_btn_view {
				.search_btn {
				}
				.search_btn:hover {
				}
			}
		}
		.btn_view {
			:deep(.el-button--default){
			}
			:deep(.el-button--default:hover){
			}
			:deep(.el-button--success){
			}
			:deep(.el-button--success:hover){
			}
			:deep(.el-button--danger){
			}
			:deep(.el-button--danger:hover){
			}
			:deep(.el-button--warning){
			}
			:deep(.el-button--warning:hover){
			}
		}
	}
	.el-table {
		:deep(.el-table__header-wrapper) {
			thead {
				tr {
					th {
						.cell {
						}
					}
				}
			}
		}
		:deep(.el-table__body-wrapper) {
			tbody {
				tr {
					td {
						.cell {
							.el-button--primary {
							}
							.el-button--primary:hover {
							}
							.el-button--info {
							}
							.el-button--info:hover {
							}
							.el-button--danger {
							}
							.el-button--danger:hover {
							}
							.el-button--warning {
							}
							.el-button--warning:hover {
							}
							.el-button--success {
							}
							.el-button--success:hover {
							}
						}
					}
				}
				tr:hover {
					td {
					}
				}
			}
		}
	}
	.el-pagination {
		:deep(.el-pagination__total) {
		}
		:deep(.btn-prev) {
		}
		:deep(.btn-next) {
		}
		:deep(.btn-prev:disabled) {
		}
		:deep(.btn-next:disabled) {
		}
		:deep(.el-pager) {
			.number {
			}
			.number:hover {
			}
			.number.is-active {
			}
		}
		:deep(.el-pagination__sizes) {
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
			.el-select {
			}
		}
		:deep(.el-pagination__jump) {
			.el-input {
			}
		}
	}
</style>

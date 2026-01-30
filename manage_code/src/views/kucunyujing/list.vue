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
							处理状态：
						</div>
						<div class="search_box">
							<el-select v-model="searchQuery.chulizhuangtai" placeholder="请选择处理状态" clearable>
								<el-option label="待处理" :value="0" />
								<el-option label="已处理" :value="1" />
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="success" @click="addClick" v-if="btnAuth('kucunyujing','新增')">
						<i class="iconfont icon-xinzeng1"></i>
						新增
					</el-button>
					<el-button class="del_btn" type="danger" :disabled="selRows.length?false:true" @click="delClick(null)"  v-if="btnAuth('kucunyujing','删除')">
						<i class="iconfont icon-shanchu4"></i>
						删除
					</el-button>
					<el-button class="warn_btn" type="warning" @click="checkInventory" v-if="btnAuth('kucunyujing','检查库存')">
						<i class="iconfont icon-bianji2"></i>
						检查库存
					</el-button>
				</div>
			</div>
			<div class="alert_summary">
				<el-alert title="待处理预警" :type="unhandledCount > 0 ? 'warning' : 'success'" :closable="false" show-icon>
					<template #default>
						当前有 <span style="font-weight:bold;color:#E6A23C;font-size:16px;">{{ unhandledCount }}</span> 条待处理的库存预警
					</template>
				</el-alert>
			</div>
			<el-table
				v-loading="listLoading"
				border
				:stripe='false'
				@selection-change="handleSelectionChange"
				ref="table"
				v-if="btnAuth('kucunyujing','查看')"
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
					prop="dangkucun"
					label="当前库存">
					<template #default="scope">
						<span :class="{'red-text': scope.row.dangkucun <= scope.row.zuidikucun}">{{scope.row.dangkucun}}</span>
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
					prop="yujingneirong"
					label="预警内容">
					<template #default="scope">
						{{scope.row.yujingneirong}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="chulizhuangtai"
					label="处理状态">
					<template #default="scope">
						<el-tag :type="scope.row.chulizhuangtai == 0 ? 'warning' : 'success'" size="small">
							{{ scope.row.chulizhuangtai == 0 ? '待处理' : '已处理' }}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="chulishijian"
					label="处理时间">
					<template #default="scope">
						{{scope.row.chulishijian || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="chuliren"
					label="处理人">
					<template #default="scope">
						{{scope.row.chuliren || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="chuliyijian"
					label="处理意见">
					<template #default="scope">
						{{scope.row.chuliyijian || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="addtime"
					label="预警时间">
					<template #default="scope">
						{{scope.row.addtime}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="200" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" v-if=" btnAuth('kucunyujing','查看')" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="primary" @click="handleClick(scope.row)" v-if=" btnAuth('kucunyujing','处理') && scope.row.chulizhuangtai == 0">
							<i class="iconfont icon-xiugai5"></i>
							处理
						</el-button>
						<el-button class="del_btn" type="danger" @click="delClick(scope.row.id)"  v-if="btnAuth('kucunyujing','删除')">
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
				@current-change="currentChange"  />
		</div>
		<formModel ref="formRef" @formModelChange="formModelChange"></formModel>
		<el-dialog v-model="handleVisible" title="处理预警" width="50%">
			<el-form :model="handleForm" label-width="100px">
				<el-form-item label="药品名称">
					<el-input v-model="handleForm.yaopinmingcheng" disabled />
				</el-form-item>
				<el-form-item label="当前库存">
					<el-input v-model="handleForm.dangkucun" disabled />
				</el-form-item>
				<el-form-item label="最低库存阈值">
					<el-input v-model="handleForm.zuidikucun" disabled />
				</el-form-item>
				<el-form-item label="处理意见">
					<el-input v-model="handleForm.chuliyijian" type="textarea" :rows="4" placeholder="请输入处理意见" />
				</el-form-item>
			</el-form>
			<template #footer>
				<span class="dialog-footer">
					<el-button @click="handleVisible = false">取消</el-button>
					<el-button type="primary" @click="submitHandle">确认处理</el-button>
				</span>
			</template>
		</el-dialog>
	</div>
</template>
<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
		computed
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
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	import formModel from './formModel.vue'
	const tableName = 'kucunyujing'
	const formName = '库存预警'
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
	const unhandledCount = ref(0)
	const handleVisible = ref(false)
	const handleForm = ref({})

	const listChange = (row) =>{
		nextTick(()=>{
			table.value.toggleRowSelection(row)
		})
	}

	const getUnhandledCount = () => {
		context.$http({
			url: `${tableName}/unhandled/count`,
			method: 'get'
		}).then(res => {
			unhandledCount.value = res.data.data || 0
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
		if(searchQuery.value.chulizhuangtai!==null&&searchQuery.value.chulizhuangtai!==undefined&&searchQuery.value.chulizhuangtai!=''){
			params['chulizhuangtai'] = searchQuery.value.chulizhuangtai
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
		getUnhandledCount()
	}

	const checkInventory = () => {
		context.$http({
			url: `${tableName}/check`,
			method: 'post'
		}).then(res => {
			context?.$toolUtil.message('库存检查完成，请查看最新预警信息', 'success',()=>{
				getList()
			})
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
	const addClick = ()=>{
		formRef.value.init()
	}

	const infoClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'info')
		}
		else if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'info')
		}
	}

	const handleClick = (row) => {
		handleForm.value = {
			id: row.id,
			yaopinmingcheng: row.yaopinmingcheng,
			dangkucun: row.dangkucun,
			zuidikucun: row.zuidikucun,
			chuliyijian: ''
		}
		handleVisible.value = true
	}

	const submitHandle = () => {
		if(!handleForm.value.chuliyijian || handleForm.value.chuliyijian.trim() == ''){
			context?.$toolUtil.message('请输入处理意见','warning')
			return
		}
		context.$http({
			url: `${tableName}/handle/${handleForm.value.id}`,
			method: 'post',
			data: {
				chuliyijian: handleForm.value.chuliyijian
			}
		}).then(res => {
			context?.$toolUtil.message('处理成功', 'success',()=>{
				handleVisible.value = false
				getList()
			})
		})
	}

	const init = () => {
		getList()
	}
	init()
</script>
<style lang="scss" scoped>
	.center_view {
		padding: 20px;
	}
	.list_search_view {
		display: flex;
		justify-content: space-between;
		align-items: center;
		margin-bottom: 20px;
		.search_form {
			display: flex;
			align-items: center;
			.search_view {
				display: flex;
				align-items: center;
				margin-right: 20px;
				.search_label {
					margin-right: 10px;
					white-space: nowrap;
				}
			}
		}
		.btn_view {
			display: flex;
			gap: 10px;
		}
	}
	.alert_summary {
		margin-bottom: 20px;
	}
	.red-text {
		color: #F56C6C;
		font-weight: bold;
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
							.el-button--success {
							}
							.el-button--success:hover {
							}
							.el-button--warning {
							}
							.el-button--warning:hover {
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
		margin-top: 20px;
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

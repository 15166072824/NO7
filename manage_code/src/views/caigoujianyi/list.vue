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
							状态：
						</div>
						<div class="search_box">
							<el-select class="search_inp" v-model="searchQuery.zhuangtai" placeholder="全部" clearable>
								<el-option label="待确认" :value="0" />
								<el-option label="已确认" :value="1" />
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="success" @click="generateClick">
						<i class="iconfont icon-shengcheng"></i>
						生成采购建议
					</el-button>
					<el-button class="add_btn" type="warning" @click="querenAllClick" :disabled="selRows.length?false:true">
						<i class="iconfont icon-queren"></i>
						批量确认
					</el-button>
					<el-button class="del_btn" type="danger" :disabled="selRows.length?false:true" @click="delClick(null)">
						<i class="iconfont icon-shanchu4"></i>
						删除
					</el-button>
				</div>
			</div>
			<el-table
				v-loading="listLoading"
				border
				:stripe='true'
				@selection-change="handleSelectionChange"
				ref="table"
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
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="guige"
					label="规格">
					<template #default="scope">
						{{scope.row.guige}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="danjia"
					label="单价">
					<template #default="scope">
						{{scope.row.danjia}}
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
						<span :style="{color:scope.row.dangqiankucun<=scope.row.zuidikucunyuzhi?'#f56c6c':'#67c23a'}">{{scope.row.dangqiankucun}}</span>
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="zuidikucunyuzhi"
					label="最低阈值">
					<template #default="scope">
						{{scope.row.zuidikucunyuzhi}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yuechukuliang"
					label="月出库量">
					<template #default="scope">
						{{scope.row.yuechukuliang}}
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="jianyicaigoushuliang"
					label="建议采购量">
					<template #default="scope">
						<el-tag type="primary" size="small">{{scope.row.jianyicaigoushuliang}}</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="shengchengshijian"
					label="生成时间">
					<template #default="scope">
						{{scope.row.shengchengshijian}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="zhuangtai"
					label="状态">
					<template #default="scope">
						<el-tag :type="scope.row.zhuangtai==0?'warning':'success'" size="small">
							{{scope.row.zhuangtai==0?'待确认':'已确认'}}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column label="操作" width="200" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="success" v-if="scope.row.zhuangtai==0" @click="querenClick(scope.row.id)">
							<i class="iconfont icon-queren"></i>
							确认
						</el-button>
						<el-button class="del_btn" type="danger" @click="delClick(scope.row.id)">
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
	import formModel from './formModel.vue'
	const context = getCurrentInstance()?.appContext.config.globalProperties;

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
		if(searchQuery.value.zhuangtai!=''&&searchQuery.value.zhuangtai!=null){
			params['zhuangtai'] = searchQuery.value.zhuangtai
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
		ElMessageBox.confirm('是否根据当前库存和历史出库数据生成新的采购建议？', '生成采购建议', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			type: 'info',
		}).then(() => {
			listLoading.value = true
			context.$http({
				url: `${tableName}/generate`,
				method: 'post'
			}).then(res => {
				listLoading.value = false
				context?.$toolUtil.message('采购建议生成成功', 'success',()=>{
					getList()
				})
			}).catch(() => {
				listLoading.value = false
			})
		}).catch(_ => {})
	}
	const querenClick = (id) => {
		ElMessageBox.confirm('是否确认该采购建议？确认后将标记为已处理。', '确认采购建议', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			type: 'success',
		}).then(() => {
			context.$http({
				url: `${tableName}/queren/${id}`,
				method: 'post'
			}).then(res => {
				context?.$toolUtil.message('确认成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	const querenAllClick = () => {
		let ids = []
		for (let x in selRows.value) {
			if(selRows.value[x].zhuangtai == 0){
				ids.push(selRows.value[x].id)
			}
		}
		if(ids.length == 0){
			context?.$toolUtil.message('请选择需要确认的采购建议', 'warning')
			return
		}
		ElMessageBox.confirm(`是否确认选中的 ${ids.length} 条采购建议？`, '批量确认', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			type: 'success',
		}).then(() => {
			context.$http({
				url: `${tableName}/queren/batch`,
				method: 'post',
				data: ids
			}).then(res => {
				context?.$toolUtil.message('批量确认成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	const init = () => {
		getList()
	}
	init()
</script>
<style lang="scss" scoped>
	.list_search_view {
		.search_form {
			display: flex;
			flex-wrap: wrap;
			.search_view {
				.search_label {
					display: inline-block;
					margin-right: 10px;
				}
				.search_box {
					display: inline-block;
					width: 180px;
					margin-right: 20px;
					:deep(.search_inp) {
						width: 100%;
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
			margin-top: 10px;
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
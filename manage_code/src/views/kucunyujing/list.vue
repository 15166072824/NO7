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
							<el-select class="search_inp" v-model="searchQuery.chulizhuangtai" placeholder="全部" clearable>
								<el-option label="未处理" :value="0" />
								<el-option label="已处理" :value="1" />
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="warning" @click="chuliAllClick" :disabled="selRows.length?false:true">
						<i class="iconfont icon-queren"></i>
						批量处理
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
					prop="dangqiankucun"
					label="当前库存">
					<template #default="scope">
						<span style="color:#f56c6c;font-weight:bold;">{{scope.row.dangqiankucun}}</span>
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
				<el-table-column min-width="200"
					:resizable='true'
					align="left"
					header-align="left"
					prop="yujingneirong"
					label="预警内容">
					<template #default="scope">
						<el-tag type="danger" size="small">{{scope.row.yujingneirong}}</el-tag>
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
						<el-tag :type="scope.row.chulizhuangtai==0?'warning':'success'" size="small">
							{{scope.row.chulizhuangtai==0?'待处理':'已处理'}}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yujingshijian"
					label="预警时间">
					<template #default="scope">
						{{scope.row.yujingshijian}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="200" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="success" v-if="scope.row.chulizhuangtai==0" @click="chuliClick(scope.row.id)">
							<i class="iconfont icon-queren"></i>
							处理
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
		if(searchQuery.value.chulizhuangtai!=''&&searchQuery.value.chulizhuangtai!=null){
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
	const chuliClick = (id) => {
		ElMessageBox.prompt('请输入处理备注', '处理预警', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			inputPlaceholder: '请输入备注（可选）'
		}).then(({ value }) => {
			context.$http({
				url: `${tableName}/chuli/${id}`,
				method: 'post',
				data: { beizhu: value || '' }
			}).then(res => {
				context?.$toolUtil.message('处理成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}
	const chuliAllClick = () => {
		let ids = []
		for (let x in selRows.value) {
			if(selRows.value[x].chulizhuangtai == 0){
				ids.push(selRows.value[x].id)
			}
		}
		if(ids.length == 0){
			context?.$toolUtil.message('请选择需要处理的预警', 'warning')
			return
		}
		ElMessageBox.prompt('请输入处理备注', '批量处理预警', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			inputPlaceholder: '请输入备注（可选）'
		}).then(({ value }) => {
			context.$http({
				url: `${tableName}/chuli/batch`,
				method: 'post',
				data: { ids: ids, beizhu: value || '' }
			}).then(res => {
				context?.$toolUtil.message('批量处理成功', 'success',()=>{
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
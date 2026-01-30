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
							<el-select v-model="searchQuery.zhuangtai" placeholder="请选择状态" clearable>
								<el-option label="待采购" :value="0" />
								<el-option label="采购中" :value="1" />
								<el-option label="已采购" :value="2" />
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<div class="btn_view">
					<el-button class="add_btn" type="success" @click="addClick" v-if="btnAuth('caigoujianyi','新增')">
						<i class="iconfont icon-xinzeng1"></i>
						新增
					</el-button>
					<el-button class="del_btn" type="danger" :disabled="selRows.length?false:true" @click="delClick(null)"  v-if="btnAuth('caigoujianyi','删除')">
						<i class="iconfont icon-shanchu4"></i>
						删除
					</el-button>
					<el-button class="generate_btn" type="warning" @click="generateSuggestions" v-if="btnAuth('caigoujianyi','生成建议')">
						<i class="iconfont icon-bianji2"></i>
						生成采购建议
					</el-button>
					<el-button class="export_btn" type="info" @click="exportSuggestions" v-if="btnAuth('caigoujianyi','导出')">
						<i class="iconfont icon-daoru"></i>
						导出采购清单
					</el-button>
				</div>
			</div>
			<div class="summary_cards">
				<el-row :gutter="20">
					<el-col :span="8">
						<el-card shadow="hover" class="summary-card">
							<div class="card-content">
								<div class="card-title">待采购</div>
								<div class="card-value" style="color:#E6A23C;">{{ pendingCount }}</div>
							</div>
						</el-card>
					</el-col>
					<el-col :span="8">
						<el-card shadow="hover" class="summary-card">
							<div class="card-content">
								<div class="card-title">采购中</div>
								<div class="card-value" style="color:#409EFF;">{{ purchasingCount }}</div>
							</div>
						</el-card>
					</el-col>
					<el-col :span="8">
						<el-card shadow="hover" class="summary-card">
							<div class="card-content">
								<div class="card-title">已采购</div>
								<div class="card-value" style="color:#67C23A;">{{ purchasedCount }}</div>
							</div>
						</el-card>
					</el-col>
				</el-row>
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
					prop="dangkucun"
					label="当前库存">
					<template #default="scope">
						{{scope.row.dangkucun}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="zuidikucun"
					label="最低库存">
					<template #default="scope">
						{{scope.row.zuidikucun}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yuejunxiaohao"
					label="月均消耗">
					<template #default="scope">
						{{scope.row.yuejunxiaohao}}
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="jianyicaigoushuliang"
					label="建议采购量">
					<template #default="scope">
						<span style="color:#409EFF;font-weight:bold;">{{scope.row.jianyicaigoushuliang}}</span>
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
					prop="zongjine"
					label="总金额">
					<template #default="scope">
						{{scope.row.zongjine}}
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
						<el-tag :type="getStatusType(scope.row.zhuangtai)" size="small">
							{{ getStatusText(scope.row.zhuangtai) }}
						</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="caigouriqi"
					label="采购日期">
					<template #default="scope">
						{{scope.row.caigouriqi || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="beizhu"
					label="备注">
					<template #default="scope">
						{{scope.row.beizhu || '-'}}
					</template>
				</el-table-column>
				<el-table-column min-width="140"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="addtime"
					label="创建时间">
					<template #default="scope">
						{{scope.row.addtime}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="250" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="view_btn" type="info" v-if=" btnAuth('caigoujianyi','查看')" @click="infoClick(scope.row.id)">
							<i class="iconfont icon-sousuo2"></i>
							查看
						</el-button>
						<el-button class="edit_btn" type="primary" @click="editClick(scope.row.id)" v-if=" btnAuth('caigoujianyi','修改')">
							<i class="iconfont icon-xiugai5"></i>
							修改
						</el-button>
						<el-dropdown @command="(command) => updateStatus(scope.row.id, command)" v-if="btnAuth('caigoujianyi','更新状态')">
							<el-button type="warning">
								更新状态
								<i class="el-icon-arrow-down el-icon--right"></i>
							</el-button>
							<template #dropdown>
								<el-dropdown-menu>
									<el-dropdown-item command="1" :disabled="scope.row.zhuangtai == 1">采购中</el-dropdown-item>
									<el-dropdown-item command="2" :disabled="scope.row.zhuangtai == 2">已采购</el-dropdown-item>
								</el-dropdown-menu>
							</template>
						</el-dropdown>
						<el-button class="del_btn" type="danger" @click="delClick(scope.row.id)"  v-if="btnAuth('caigoujianyi','删除')">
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
	import {
		useStore
	} from 'vuex';
	const store = useStore()
	const user = computed(()=>store.getters['user/session'])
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
	const pendingCount = ref(0)
	const purchasingCount = ref(0)
	const purchasedCount = ref(0)

	const listChange = (row) =>{
		nextTick(()=>{
			table.value.toggleRowSelection(row)
		})
	}

	const getStatusText = (status) => {
		const statusMap = { 0: '待采购', 1: '采购中', 2: '已采购' }
		return statusMap[status] || '未知'
	}

	const getStatusType = (status) => {
		const typeMap = { 0: 'warning', 1: '', 2: 'success' }
		return typeMap[status] || 'info'
	}

	const getSummaryCount = () => {
		context.$http({
			url: `${tableName}/pending/count`,
			method: 'get'
		}).then(res => {
			pendingCount.value = res.data.data || 0
		})
		context.$http({
			url: `${tableName}/count?zhuangtai=1`,
			method: 'get'
		}).then(res => {
			purchasingCount.value = res.data.data || 0
		})
		context.$http({
			url: `${tableName}/count?zhuangtai=2`,
			method: 'get'
		}).then(res => {
			purchasedCount.value = res.data.data || 0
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
		if(searchQuery.value.zhuangtai!==null&&searchQuery.value.zhuangtai!==undefined&&searchQuery.value.zhuangtai!=''){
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
		getSummaryCount()
	}

	const generateSuggestions = () => {
		ElMessageBox.confirm('确定要生成新的采购建议吗？这将根据历史出库数据计算月均消耗量。', '提示', {
			confirmButtonText: '确定',
			cancelButtonText: '取消',
			type: 'warning',
		}).then(() => {
			context.$http({
				url: `${tableName}/generate`,
				method: 'post'
			}).then(res => {
				context?.$toolUtil.message('采购建议生成成功', 'success',()=>{
					getList()
				})
			})
		}).catch(_ => {})
	}

	const exportSuggestions = () => {
		let params = {}
		if(searchQuery.value.yaopinmingcheng&&searchQuery.value.yaopinmingcheng!=''){
			params['yaopinmingcheng'] = '%' + searchQuery.value.yaopinmingcheng + '%'
		}
		if(searchQuery.value.zhuangtai!==null&&searchQuery.value.zhuangtai!==undefined&&searchQuery.value.zhuangtai!=''){
			params['zhuangtai'] = searchQuery.value.zhuangtai
		}
		context.$http({
			url: `${tableName}/list`,
			method: 'get',
			params: params
		}).then(res => {
			let data = res.data.data || []
			if(data.length == 0){
				context?.$toolUtil.message('没有可导出的数据','warning')
				return
			}
			let exportData = []
			for(let i=0;i<data.length;i++){
				exportData.push({
					'药品名称': data[i].yaopinmingcheng,
					'当前库存': data[i].dangkucun,
					'最低库存': data[i].zuidikucun,
					'月均消耗': data[i].yuejunxiaohao,
					'建议采购量': data[i].jianyicaigoushuliang,
					'单价': data[i].danjia,
					'总金额': data[i].zongjine,
					'状态': getStatusText(data[i].zhuangtai),
					'采购日期': data[i].caigouriqi || '',
					'备注': data[i].beizhu || '',
					'创建时间': data[i].addtime
				})
			}
			import('@/utils/Export2Excel').then(excel => {
				const tHeader = ['药品名称', '当前库存', '最低库存', '月均消耗', '建议采购量', '单价', '总金额', '状态', '采购日期', '备注', '创建时间']
				const filterVal = ['药品名称', '当前库存', '最低库存', '月均消耗', '建议采购量', '单价', '总金额', '状态', '采购日期', '备注', '创建时间']
				excel.export_json_to_excel({
					header: tHeader,
					data: exportData,
					filename: '采购建议清单_' + context?.$toolUtil.getCurDate(),
					autoWidth: true,
					bookType: 'xlsx'
				})
			})
		})
	}

	const updateStatus = (id, status) => {
		context.$http({
			url: `${tableName}/update/status/${id}`,
			method: 'post',
			data: { zhuangtai: parseInt(status) }
		}).then(res => {
			context?.$toolUtil.message('状态更新成功', 'success',()=>{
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
	const editClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'edit')
			return
		}
		if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'edit')
		}
	}

	const infoClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'info')
		}
		else if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'info')
		}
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
	.summary_cards {
		margin-bottom: 20px;
		.summary-card {
			.card-content {
				display: flex;
				justify-content: space-between;
				align-items: center;
				.card-title {
					font-size: 14px;
					color: #909399;
				}
				.card-value {
					font-size: 28px;
					font-weight: bold;
				}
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

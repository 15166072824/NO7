<template>
	<div class="list-page" :style='{}'>
        <div class="breadcrumb-wrapper" style="width: 100%;">
            <div class="bread_view">
                <el-breadcrumb separator="Ξ" class="breadcrumb">
                    <el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
                    <el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
                </el-breadcrumb>
            </div>
            <div class="back_view" v-if="centerType">
                <el-button class="back_btn" @click="backClick" type="primary">返回</el-button>
            </div>
        </div>
		<el-form :inline="true" :model="searchQuery" class="list_search">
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
					清单状态：
				</div>
				<div class="search_box">
					<el-select class="search_sel" v-model="searchQuery.qingdan_zhuangtai" placeholder="清单状态" clearable>
						<el-option label="全部" value=""></el-option>
						<el-option label="待处理" value="待处理"></el-option>
						<el-option label="已采购" value="已采购"></el-option>
						<el-option label="已取消" value="已取消"></el-option>
					</el-select>
				</div>
			</div>
			<div class="search_btn_view">
				<el-button class="search_btn" type="primary" @click="searchClick">搜索</el-button>
				<el-button class="refresh_btn" type="info" @click="refreshSuggest">刷新建议</el-button>
				<el-button class="batch_purchase_btn" type="success" @click="batchPurchaseClick" :disabled="multipleSelection.length === 0">批量采购</el-button>
			</div>
		</el-form>
		<div class="page_list">
			<div class="data_box">
                <div class="table_view">
					<el-table v-loading="listLoading" class="data_table" :data="list" border 
						@selection-change="handleSelectionChange" :stripe='true'>
						<el-table-column :resizable='true' align="left" header-align="left" type="selection" width="55" />
						<el-table-column label="序号" width="120" :resizable='true' align="left" header-align="left">
							<template #default="scope">{{ (listQuery.page-1)*listQuery.limit+scope.$index + 1}}</template>
						</el-table-column>
						<el-table-column label="清单编号" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.qingdan_bianhao}}
							</template>
						</el-table-column>
						<el-table-column label="药品名称" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.yaopinmingcheng}}
							</template>
						</el-table-column>
						<el-table-column label="规格" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.guige}}
							</template>
						</el-table-column>
						<el-table-column label="单价" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								¥{{scope.row.danjia}}
							</template>
						</el-table-column>
						<el-table-column label="当前库存" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<span :class="{'low-stock': scope.row.dangqian_kucun <= 10}">{{scope.row.dangqian_kucun}}</span>
							</template>
						</el-table-column>
						<el-table-column label="最低库存阈值" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.zuidi_kucun}}
							</template>
						</el-table-column>
						<el-table-column label="建议采购数量" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<span class="suggest-quantity">{{scope.row.jianyi_caigou_shuliang}}</span>
							</template>
						</el-table-column>
						<el-table-column label="预计金额" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<span class="suggest-amount">¥{{scope.row.yujisu_jine}}</span>
							</template>
						</el-table-column>
						<el-table-column label="清单状态" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<el-tag v-if="scope.row.qingdan_zhuangtai === '待处理'" type="warning">{{scope.row.qingdan_zhuangtai}}</el-tag>
								<el-tag v-else-if="scope.row.qingdan_zhuangtai === '已采购'" type="success">{{scope.row.qingdan_zhuangtai}}</el-tag>
								<el-tag v-else-if="scope.row.qingdan_zhuangtai === '已取消'" type="info">{{scope.row.qingdan_zhuangtai}}</el-tag>
								<span v-else>{{scope.row.qingdan_zhuangtai}}</span>
							</template>
						</el-table-column>
						<el-table-column label="操作" width="180" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<el-button class="table_purchase_btn" v-if="scope.row.qingdan_zhuangtai === '待处理'" @click="purchaseClick(scope.row)" type="primary" size="small">采购</el-button>
								<el-button class="table_cancel_btn" v-if="scope.row.qingdan_zhuangtai === '待处理'" @click="cancelClick(scope.row)" type="warning" size="small">取消</el-button>
								<el-button class="table_detail_btn" @click="detailClick(scope.row)" type="info" size="small">详情</el-button>
							</template>
						</el-table-column>
					</el-table>
                </div>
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
					@size-change="sizeChange"
					@current-change="currentChange"/>
			</div>
			<div class="summary_box">
				<div class="summary_item">
					<span class="summary_label">总计：</span>
					<span class="summary_value">{{summary.totalCount}} 项</span>
				</div>
				<div class="summary_item">
					<span class="summary_label">预计总金额：</span>
					<span class="summary_value">¥{{summary.totalAmount}}</span>
				</div>
			</div>
		</div>
		
		<!-- 采购对话框 -->
		<el-dialog v-model="purchaseDialogVisible" title="确认采购" width="500px" destroy-on-close>
			<el-form ref="purchaseFormRef" :model="purchaseForm" :rules="purchaseRules" label-width="100px">
				<el-form-item label="药品名称">
					<el-input v-model="purchaseForm.yaopinmingcheng" readonly></el-input>
				</el-form-item>
				<el-form-item label="采购数量">
					<el-input-number v-model="purchaseForm.caigou_shuliang" :min="1" :max="9999"></el-input-number>
				</el-form-item>
				<el-form-item label="采购人" prop="caigou_ren">
					<el-input v-model="purchaseForm.caigou_ren" placeholder="采购人" readonly></el-input>
				</el-form-item>
				<el-form-item label="备注" prop="beizhu">
					<el-input type="textarea" v-model="purchaseForm.beizhu" placeholder="请输入备注"></el-input>
				</el-form-item>
			</el-form>
			<template #footer>
				<el-button @click="purchaseDialogVisible = false">取消</el-button>
				<el-button type="primary" @click="submitPurchase">确认采购</el-button>
			</template>
		</el-dialog>
	</div>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		nextTick,
        computed,
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const router = useRouter()
	const route = useRoute()
	//基础信息
	const tableName = 'caigou_jianyi_qingdan'
	const formName = '采购建议清单'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	const list = ref([])
	const listQuery = ref({
		page: 1,
		limit: 20,
	})
	const total = ref(0)
	const listLoading = ref(false)
	const multipleSelection = ref([])
	const summary = ref({
		totalCount: 0,
		totalAmount: 0
	})
	
	// 采购相关
	const purchaseDialogVisible = ref(false)
	const purchaseFormRef = ref(null)
	const purchaseForm = ref({
		id: null,
		yaopinmingcheng: '',
		caigou_shuliang: 0,
		caigou_ren: '',
		beizhu: ''
	})
	const purchaseRules = ref({
		beizhu: [
			{ required: true, message: '请输入备注', trigger: 'blur' }
		]
	})
	
	//权限验证
	const btnAuth = (e,a)=>{
		if(centerType.value){
			return context?.$toolUtil.isBackAuth(e,a)
		}else{
			return context?.$toolUtil.isAuth(e,a)
		}
	}
	
	//判断是否从个人中心跳转
	const centerType = ref(false)
	//返回
	const backClick = () => {
		router.push(`/index/${context?.$toolUtil.storageGet('frontSessionTable')}Center`)
	}
	
	//搜索
	const searchQuery = ref({
		yaopinmingcheng: '',
		qingdan_zhuangtai: ''
	})
	
	//下拉列表
	const searchClick = () => {
		listQuery.value.page = 1
		getList()
	}
	
	//分页
	const layouts = ref(["total","prev","pager","next","sizes","jumper"])
	const sizeChange = (size) => {
		listQuery.value.limit = size
		getList()
	}
	const currentChange = (page) => {
		listQuery.value.page = page
		getList()
	}
	
	//列表
	const getList = () => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		if(searchQuery.value.yaopinmingcheng&&searchQuery.value.yaopinmingcheng!=''){
			params.yaopinmingcheng = '%' + searchQuery.value.yaopinmingcheng + '%'
		}
		if(searchQuery.value.qingdan_zhuangtai&&searchQuery.value.qingdan_zhuangtai!=''){
			params.qingdan_zhuangtai = searchQuery.value.qingdan_zhuangtai
		}
		context?.$http({
			url: `${tableName}/${centerType.value?'page':'list'}`,
			method: 'get',
			params: params
		}).then(res => {
			listLoading.value = false
			list.value = res.data.data.list
			total.value = Number(res.data.data.total)
			calculateSummary()
		})
	}
	
	// 计算汇总信息
	const calculateSummary = () => {
		let totalCount = 0
		let totalAmount = 0
		
		// 只计算待处理状态的记录
		const pendingItems = list.value.filter(item => item.qingdan_zhuangtai === '待处理')
		pendingItems.forEach(item => {
			totalCount += item.jianyi_caigou_shuliang
			totalAmount += item.yujisu_jine || 0
		})
		
		summary.value = {
			totalCount,
			totalAmount: totalAmount.toFixed(2)
		}
	}
	
	// 多选
	const handleSelectionChange = (val) => {
		multipleSelection.value = val
	}
	
	// 采购
	const purchaseClick = (row) => {
		purchaseForm.value = {
			id: row.id,
			yaopinmingcheng: row.yaopinmingcheng,
			caigou_shuliang: row.jianyi_caigou_shuliang,
			caigou_ren: user.value.username || '管理员',
			beizhu: ''
		}
		purchaseDialogVisible.value = true
	}
	
	// 提交采购
	const submitPurchase = () => {
		purchaseFormRef.value.validate((valid) => {
			if (valid) {
				context?.$http({
					url: `${tableName}/purchase`,
					method: 'post',
					data: purchaseForm.value
				}).then(res => {
					context?.$toolUtil.message('采购成功', 'success')
					purchaseDialogVisible.value = false
					getList()
				})
			}
		})
	}
	
	// 取消
	const cancelClick = (row) => {
		context?.$confirm('确认取消该采购建议吗？', '提示', {
			confirmButtonText: '确定',
			cancelButtonText: '取消',
			type: 'warning'
		}).then(() => {
			context?.$http({
				url: `${tableName}/cancel`,
				method: 'post',
				data: { id: row.id }
			}).then(res => {
				context?.$toolUtil.message('取消成功', 'success')
				getList()
			})
		}).catch(() => {
			// 用户取消操作
		})
	}
	
	// 批量采购
	const batchPurchaseClick = () => {
		if (multipleSelection.value.length === 0) {
			context?.$toolUtil.message('请选择要采购的药品', 'warning')
			return
		}
		
		const pendingItems = multipleSelection.value.filter(item => item.qingdan_zhuangtai === '待处理')
		if (pendingItems.length === 0) {
			context?.$toolUtil.message('所选药品中没有待处理的采购建议', 'warning')
			return
		}
		
		context?.$confirm(`确认批量采购选中的 ${pendingItems.length} 项药品吗？`, '批量采购', {
			confirmButtonText: '确定',
			cancelButtonText: '取消',
			type: 'warning'
		}).then(() => {
			context?.$http({
				url: `${tableName}/batchPurchase`,
				method: 'post',
				data: {
					ids: pendingItems.map(item => item.id),
					caigou_ren: user.value.username || '管理员',
					beizhu: '批量采购'
				}
			}).then(res => {
				context?.$toolUtil.message('批量采购成功', 'success')
				getList()
			})
		}).catch(() => {
			// 用户取消操作
		})
	}
	
	// 刷新建议
	const refreshSuggest = () => {
		context?.$http({
			url: 'yaopinxinxi/refreshSuggest',
			method: 'post'
		}).then(res => {
			context?.$toolUtil.message('采购建议刷新成功', 'success')
			getList()
		})
	}
	
	// 查看详情
	const detailClick = (row) => {
		router.push(`${tableName}Detail?id=` + row.id + (centerType.value?'&&centerType=1':''))
	}
	
	const init = async() => {
		if(route.query.centerType){
			centerType.value = true
		}
        if(context.$toolUtil.storageGet('frontToken') && !user.value.id){
            await store.dispatch("user/getSession")
        }
		getList()
	}
	init()
</script>

<style lang="scss" scoped>
	// 返回盒子
	.back_view {
		border-radius: 4px;
		padding: 10px 0px;
		margin: 10px auto;
		background: none;
		width: 100%;
		text-align: right;
		// 返回按钮
		.back_btn {
			border: 1px solid var(--theme);
			cursor: pointer;
			border-radius: 0px;
			padding: 0 24px;
			color: #fff;
			background: var(--theme);
			width: auto;
			font-size: 14px;
			height: 34px;
		}
		// 返回按钮-悬浮
		.back_btn:hover {
		}
	}
	
	.bread_view {
		:deep(.breadcrumb) {
			.el-breadcrumb__separator {
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
				}
			}
		}
	}
	
	// 低库存样式
	.low-stock {
		color: #E6A23C;
		font-weight: bold;
	}
	
	// 建议数量样式
	.suggest-quantity {
		color: #409EFF;
		font-weight: bold;
	}
	
	// 建议金额样式
	.suggest-amount {
		color: #67C23A;
		font-weight: bold;
	}
	
	// 汇总盒子
	.summary_box {
		display: flex;
		justify-content: flex-end;
		margin-top: 20px;
		padding: 15px;
		background-color: #f5f7fa;
		border-radius: 4px;
		
		.summary_item {
			margin-left: 20px;
			
			.summary_label {
				font-size: 14px;
				color: #606266;
				margin-right: 10px;
			}
			
			.summary_value {
				font-size: 16px;
				font-weight: bold;
				color: #303133;
			}
		}
	}
	
	//搜索
	.list_search {
		.search_view {
			.search_label {
			}
			.search_box {
				// 输入框
				:deep(.search_inp) {
					.is-focus {
						box-shadow: none !important;
					}
				}
			}
		}
		.search_btn_view {
			// 搜索按钮
			.search_btn {
			}
			// 刷新按钮
			.refresh_btn {
			}
			// 批量采购按钮
			.batch_purchase_btn {
			}
		}
	}

	// 数据盒子
	.page_list {
		//列表
		.data_box {
			.data_view {
				// 表格样式
				.el-table {
					padding: 0;
					background: #fff;
					width: 100%;
					border-color: #eee;
					border-width: 1px;
					border-style: solid;
					:deep(.el-table__header-wrapper) {
						.el-table__header {
							.el-table__cell {
								background-color: #f8f8f8;
								text-align: left;
								border-color: #eee;
								border-width: 1px;
								border-style: solid;
								.cell {
									.el-table__column-filter-trigger {
										.el-icon-arrow-down {
										}
									}
								}
							}
						}
					}
					:deep(.el-table__body-wrapper) {
						.el-table__body {
							.el-table__row {
								.el-table__cell {
									border-color: #eee;
									border-width: 1px;
									border-style: solid;
									.cell {
									}
								}
							}
						}
					}
				}
			}
			// 分页器
			.el-pagination {
				// 总页码
				:deep(.el-pagination__total) {
				}
				// 上一页
				:deep(.btn-prev) {
				}
				// 下一页
				:deep(.btn-next) {
				}
				// 页码
				:deep(.el-pager) {
					.number {
					}
					// 活动页
					.active {
					}
				}
				// 每页显示条数
				:deep(.el-pagination__sizes) {
					.el-select {
					}
				}
				// 跳转
				:deep(.el-pagination__jump) {
					.el-input {
					}
				}
			}
		}
	}
</style>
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
					预警类型：
				</div>
				<div class="search_box">
					<el-select class="search_sel" v-model="searchQuery.yujing_leixing" placeholder="预警类型" clearable>
						<el-option label="全部" value=""></el-option>
						<el-option label="低库存" value="低库存"></el-option>
						<el-option label="过期预警" value="过期预警"></el-option>
					</el-select>
				</div>
			</div>
			<div class="search_view">
				<div class="search_label">
					预警状态：
				</div>
				<div class="search_box">
					<el-select class="search_sel" v-model="searchQuery.yujing_zhuangtai" placeholder="预警状态" clearable>
						<el-option label="全部" value=""></el-option>
						<el-option label="未处理" value="未处理"></el-option>
						<el-option label="已处理" value="已处理"></el-option>
					</el-select>
				</div>
			</div>
			<div class="search_btn_view">
				<el-button class="search_btn" type="primary" @click="searchClick">搜索</el-button>
				<el-button class="handle_btn" type="success" @click="batchHandleClick" :disabled="multipleSelection.length === 0">批量处理</el-button>
				<el-button class="refresh_btn" type="info" @click="refreshAlert">刷新预警</el-button>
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
						<el-table-column label="药品名称" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.yaopinmingcheng}}
							</template>
						</el-table-column>
						<el-table-column label="当前库存" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<span :class="{'low-stock': scope.row.dangqian_kucun <= 10}">{{scope.row.dangqian_kucun}}</span>
							</template>
						</el-table-column>
						<el-table-column label="预警时间" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.yujing_shijian}}
							</template>
						</el-table-column>
						<el-table-column label="预警类型" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<el-tag v-if="scope.row.yujing_leixing === '低库存'" type="warning">{{scope.row.yujing_leixing}}</el-tag>
								<el-tag v-else-if="scope.row.yujing_leixing === '过期预警'" type="danger">{{scope.row.yujing_leixing}}</el-tag>
								<span v-else>{{scope.row.yujing_leixing}}</span>
							</template>
						</el-table-column>
						<el-table-column label="预警状态" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<el-tag v-if="scope.row.yujing_zhuangtai === '未处理'" type="warning">{{scope.row.yujing_zhuangtai}}</el-tag>
								<el-tag v-else-if="scope.row.yujing_zhuangtai === '已处理'" type="success">{{scope.row.yujing_zhuangtai}}</el-tag>
								<span v-else>{{scope.row.yujing_zhuangtai}}</span>
							</template>
						</el-table-column>
						<el-table-column label="处理时间" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								{{scope.row.chuli_shijian || '未处理'}}
							</template>
						</el-table-column>
						<el-table-column label="操作" width="180" :resizable='true' align="left" header-align="left">
							<template #default="scope">
								<el-button class="table_edit_btn" v-if="scope.row.yujing_zhuangtai === '未处理'" @click="handleClick(scope.row)" type="primary" size="small">处理</el-button>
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
		</div>
		
		<!-- 处理预警对话框 -->
		<el-dialog v-model="handleDialogVisible" title="处理预警" width="500px" destroy-on-close>
			<el-form ref="handleFormRef" :model="handleForm" :rules="handleRules" label-width="100px">
				<el-form-item label="处理人" prop="chuli_ren">
					<el-input v-model="handleForm.chuli_ren" placeholder="处理人" readonly></el-input>
				</el-form-item>
				<el-form-item label="处理备注" prop="chuli_beizhu">
					<el-input type="textarea" v-model="handleForm.chuli_beizhu" placeholder="请输入处理备注"></el-input>
				</el-form-item>
			</el-form>
			<template #footer>
				<el-button @click="handleDialogVisible = false">取消</el-button>
				<el-button type="primary" @click="submitHandle">确认</el-button>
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
	const tableName = 'kucun_yujing_jilu'
	const formName = '库存预警记录'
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
	
	// 处理预警相关
	const handleDialogVisible = ref(false)
	const handleFormRef = ref(null)
	const handleForm = ref({
		id: null,
		chuli_ren: '',
		chuli_beizhu: ''
	})
	const handleRules = ref({
		chuli_beizhu: [
			{ required: true, message: '请输入处理备注', trigger: 'blur' }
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
		yujing_leixing: '',
		yujing_zhuangtai: ''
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
		if(searchQuery.value.yujing_leixing&&searchQuery.value.yujing_leixing!=''){
			params.yujing_leixing = searchQuery.value.yujing_leixing
		}
		if(searchQuery.value.yujing_zhuangtai&&searchQuery.value.yujing_zhuangtai!=''){
			params.yujing_zhuangtai = searchQuery.value.yujing_zhuangtai
		}
		context?.$http({
			url: `${tableName}/${centerType.value?'page':'list'}`,
			method: 'get',
			params: params
		}).then(res => {
			listLoading.value = false
			list.value = res.data.data.list
			total.value = Number(res.data.data.total)
		})
	}
	
	// 多选
	const handleSelectionChange = (val) => {
		multipleSelection.value = val
	}
	
	// 处理预警
	const handleClick = (row) => {
		handleForm.value = {
			id: row.id,
			chuli_ren: user.value.username || '管理员',
			chuli_beizhu: ''
		}
		handleDialogVisible.value = true
	}
	
	// 提交处理
	const submitHandle = () => {
		handleFormRef.value.validate((valid) => {
			if (valid) {
				context?.$http({
					url: `${tableName}/handle`,
					method: 'post',
					data: handleForm.value
				}).then(res => {
					context?.$toolUtil.message('处理成功', 'success')
					handleDialogVisible.value = false
					getList()
				})
			}
		})
	}
	
	// 批量处理
	const batchHandleClick = () => {
		if (multipleSelection.value.length === 0) {
			context?.$toolUtil.message('请选择要处理的预警记录', 'warning')
			return
		}
		
		handleForm.value = {
			ids: multipleSelection.value.map(item => item.id),
			chuli_ren: user.value.username || '管理员',
			chuli_beizhu: '批量处理'
		}
		
		context?.$http({
			url: `${tableName}/batchHandle`,
			method: 'post',
			data: handleForm.value
		}).then(res => {
			context?.$toolUtil.message('批量处理成功', 'success')
			getList()
		})
	}
	
	// 刷新预警
	const refreshAlert = () => {
		context?.$http({
			url: 'yaopinxinxi/refreshAlert',
			method: 'post'
		}).then(res => {
			context?.$toolUtil.message('预警刷新成功', 'success')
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
			// 搜索按钮-悬浮
			.search_btn:hover {
			}
			// 处理按钮
			.handle_btn {
			}
			// 刷新按钮
			.refresh_btn {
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
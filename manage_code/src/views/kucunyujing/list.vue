<template>
	<div class="app-container">
		<div class="list_search_view">
			<el-form :model="searchQuery" class="search_form">
				<div class="search_view">
					<div class="search_label">药品名称：</div>
					<div class="search_box">
						<el-input class="search_inp" v-model="searchQuery.yaopinmingcheng" placeholder="药品名称" size="default" clearable></el-input>
					</div>
				</div>
				<div class="search_view">
					<div class="search_label">预警状态：</div>
					<div class="search_box">
						<el-select class="search_sel" v-model="searchQuery.yujingzhuangtai" placeholder="预警状态" size="default" clearable>
							<el-option label="未处理" value="0"></el-option>
							<el-option label="已处理" value="1"></el-option>
						</el-select>
					</div>
				</div>
				<div class="search_btn_view">
					<el-button class="search_btn" type="primary" icon="Search" @click="searchClick">
						查询
					</el-button>
					<el-button class="search_btn" type="danger" icon="Refresh" @click="searchReset">
						重置
					</el-button>
				</div>
			</el-form>
		</div>
		<div class="list_view">
			<div class="list_header_view">
				<div class="list_title">库存预警记录</div>
				<div class="list_btns">
					<el-button class="del_batch_btn" type="danger" icon="Delete" @click="delClick(null)" v-if="btnAuth('kucunyujing','删除')">
						批量删除
					</el-button>
					<el-button class="refresh_btn" type="success" icon="Refresh" @click="getList">
						刷新
					</el-button>
				</div>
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
					prop="dangqiankucun"
					label="当前库存">
					<template #default="scope">
						<el-tag type="danger">{{scope.row.dangqiankucun}}</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="zuikucunshuliang"
					label="最低库存阈值">
					<template #default="scope">
						{{scope.row.zuikucunshuliang}}
					</template>
				</el-table-column>
				<el-table-column min-width="120"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yujingleixing"
					label="预警类型">
					<template #default="scope">
						<el-tag v-if="scope.row.yujingleixing === 1" type="danger">库存不足</el-tag>
						<el-tag v-else-if="scope.row.yujingleixing === 2" type="warning">库存积压</el-tag>
						<span v-else>-</span>
					</template>
				</el-table-column>
				<el-table-column min-width="100"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="yujingzhuangtai"
					label="预警状态">
					<template #default="scope">
						<el-tag v-if="scope.row.yujingzhuangtai === 0" type="danger">未处理</el-tag>
						<el-tag v-else type="success">已处理</el-tag>
					</template>
				</el-table-column>
				<el-table-column min-width="160"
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
				<el-table-column min-width="160"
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
				<el-table-column min-width="200"
					:resizable='true'
					:sortable='true'
					align="left"
					header-align="left"
					prop="chulibeizhu"
					label="处理备注">
					<template #default="scope">
						{{scope.row.chulibeizhu || '-'}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="200" :resizable='true' :sortable='true' align="left" header-align="left">
					<template #default="scope">
						<el-button class="action_btn" v-if="scope.row.yujingzhuangtai === 0 && btnAuth('kucunyujing','处理')" type="success" size="small" @click.stop="handleClick(scope.row)">
							处理
						</el-button>
						<el-button class="action_btn" v-if="btnAuth('kucunyujing','删除')" type="danger" size="small" @click.stop="delClick(scope.row.id)">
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
				prev-text="上一页"
				next-text="下一页"
				:hide-on-single-page="false"
				:page-sizes="[10, 20, 30, 40, 50, 100]"
				v-model:current-page="listQuery.page"
				v-model:page-size="listQuery.limit"
				@size-change="sizeChange"
				@current-change="currentChange"
			/>
		</div>

		<!-- 处理弹窗 -->
		<el-dialog v-model="handleVisible" title="处理预警" width="500px">
			<el-form :model="handleForm" label-width="80px">
				<el-form-item label="药品名称">
					<el-input v-model="handleForm.yaopinmingcheng" disabled></el-input>
				</el-form-item>
				<el-form-item label="当前库存">
					<el-input v-model="handleForm.dangqiankucun" disabled></el-input>
				</el-form-item>
				<el-form-item label="最低阈值">
					<el-input v-model="handleForm.zuikucunshuliang" disabled></el-input>
				</el-form-item>
				<el-form-item label="处理备注" prop="chulibeizhu">
					<el-input type="textarea" v-model="handleForm.chulibeizhu" placeholder="请输入处理备注" rows="4"></el-input>
				</el-form-item>
			</el-form>
			<template #footer>
				<span class="dialog-footer">
					<el-button @click="handleVisible = false">取消</el-button>
					<el-button type="primary" @click="submitHandle">确定</el-button>
				</span>
			</template>
		</el-dialog>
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
	const avatar = ref(store.state.user.avatar)
	const context = getCurrentInstance()?.appContext.config.globalProperties;

	const tableName = 'kucunyujing'
	const formName = '库存预警记录'
	const route = useRoute()

	onMounted(()=>{
	})

	//列表数据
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

	//列表
	const getList = () => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		params['sort'] = 'id'
		params['order'] = 'desc'
		if(searchQuery.value.yaopinmingcheng && searchQuery.value.yaopinmingcheng != ''){
			params['yaopinmingcheng'] = '%' + searchQuery.value.yaopinmingcheng + '%'
		}
		if(searchQuery.value.yujingzhuangtai !== undefined && searchQuery.value.yujingzhuangtai !== ''){
			params['yujingzhuangtai'] = searchQuery.value.yujingzhuangtai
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

	//删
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

	//多选
	const handleSelectionChange = (e) => {
		selRows.value = e
	}

	//分页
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

	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}

	//搜索
	const searchClick = () => {
		listQuery.value.page = 1
		getList()
	}

	//重置搜索
	const searchReset = () => {
		searchQuery.value = {}
		listQuery.value.page = 1
		getList()
	}

	//处理预警
	const handleVisible = ref(false)
	const handleForm = ref({
		id: null,
		yaopinmingcheng: '',
		dangqiankucun: 0,
		zuikucunshuliang: 0,
		chulibeizhu: ''
	})

	const handleClick = (row) => {
		handleForm.value = {
			id: row.id,
			yaopinmingcheng: row.yaopinmingcheng,
			dangqiankucun: row.dangqiankucun,
			zuikucunshuliang: row.zuikucunshuliang,
			chulibeizhu: ''
		}
		handleVisible.value = true
	}

	const submitHandle = () => {
		if(!handleForm.value.chulibeizhu){
			context?.$toolUtil.message('请输入处理备注', 'error')
			return
		}
		context.$http({
			url: `${tableName}/update`,
			method: 'post',
			data: {
				id: handleForm.value.id,
				yujingzhuangtai: 1,
				chulishijian: moment().format('YYYY-MM-DD HH:mm:ss'),
				chulibeizhu: handleForm.value.chulibeizhu
			}
		}).then(res => {
			context?.$toolUtil.message('处理成功', 'success')
			handleVisible.value = false
			getList()
		})
	}

	//初始化
	const init = () => {
		getList()
	}
	init()
</script>

<style lang="scss" scoped>
	// 操作盒子
	.list_search_view {
		// 搜索盒子
		.search_form {
			display: flex;
			flex-wrap: wrap;
			// 子盒子
			.search_view {
				display: flex;
				align-items: center;
				margin-right: 20px;
				margin-bottom: 10px;
				// 搜索label
				.search_label {
					margin-right: 10px;
					white-space: nowrap;
				}
				// 搜索item
				.search_box {
					// 输入框
					:deep(.search_inp) {
						width: 200px;
					}
					// 选择框
					:deep(.search_sel) {
						width: 200px;
					}
				}
			}
			// 搜索按钮盒子
			.search_btn_view {
				// 搜索按钮
				.search_btn {
					margin-right: 10px;
				}
			}
		}
	}

	// 列表盒子
	.list_view {
		// 列表头部
		.list_header_view {
			display: flex;
			justify-content: space-between;
			align-items: center;
			margin-bottom: 20px;
			// 列表标题
			.list_title {
				font-size: 18px;
				font-weight: bold;
			}
			// 列表按钮
			.list_btns {
				.del_batch_btn {
					margin-right: 10px;
				}
			}
		}
		// 表格
		:deep(.el-table) {
			margin-bottom: 20px;
		}
	}
</style>

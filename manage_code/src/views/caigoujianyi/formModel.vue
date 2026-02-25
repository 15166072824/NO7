<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form">
				<el-row >
					<el-col :span="24">
						<el-form-item label="药品名称">
							<el-input class="list_inp" v-model="form.yaopinmingcheng" placeholder="药品名称"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="规格">
							<el-input class="list_inp" v-model="form.guige" placeholder="规格"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="单价">
							<el-input class="list_inp" v-model="form.danjia" placeholder="单价"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="当前库存">
							<el-input class="list_inp" v-model.number="form.dangqiankucun" placeholder="当前库存"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="最低库存阈值">
							<el-input class="list_inp" v-model.number="form.zuidikucunyuzhi" placeholder="最低库存阈值"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="月出库量">
							<el-input class="list_inp" v-model.number="form.yuechukuliang" placeholder="月出库量"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="建议采购数量">
							<el-tag type="primary" size="large">{{form.jianyicaigoushuliang}}</el-tag>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="生成时间">
							<el-input class="list_inp" v-model="form.shengchengshijian" placeholder="生成时间"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="状态">
							<el-tag :type="form.zhuangtai==0?'warning':'success'">
								{{form.zhuangtai==0?'待确认':'已确认'}}
							</el-tag>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="备注">
							<el-input class="list_inp" v-model="form.beizhu" placeholder="备注"
                                type="text" readonly />
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">关闭</el-button>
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
		computed,
		defineEmits
	} from 'vue'
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	const tableName = 'caigoujianyi'
	const formName = '采购建议'
	const form = ref({})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const resetForm = () => {
		form.value = {
			yaopinxinxiId: '',
			yaopinmingcheng: '',
			guige: '',
			danjia: '',
			dangqiankucun: '',
			zuidikucunyuzhi: '',
			yuechukuliang: '',
			jianyicaigoushuliang: '',
			shengchengshijian: '',
			zhuangtai: 0,
			beizhu: ''
		}
	}
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
			formTitle.value = '新增' + formName
			formVisible.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			formTitle.value = '修改' + formName
			getInfo()
		}
	}
	defineExpose({
		init
	})
	const closeClick = () => {
		formVisible.value = false
	}
</script>
<style lang="scss" scoped>
	.formModel_form{
		:deep(.el-form-item) {
			.el-form-item__label {
			}
			.el-form-item__content {
				.list_inp {
				}
				.list_date {
				}
			}
		}
	}
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
		.confirm_btn {
		}
		.confirm_btn:hover {
		}
	}
</style>
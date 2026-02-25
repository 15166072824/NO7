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
						<el-form-item label="当前库存">
							<el-input class="list_inp" v-model="form.dangqiankucun" placeholder="当前库存"
                                type="text" readonly>
								<template #prepend>
									<span style="color:#f56c6c;font-weight:bold;">{{form.dangqiankucun}}</span>
								</template>
							</el-input>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="最低库存阈值">
							<el-input class="list_inp" v-model="form.zuidikucunyuzhi" placeholder="最低库存阈值"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="预警内容">
							<el-tag type="danger">{{form.yujingneirong}}</el-tag>
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="预警时间">
							<el-input class="list_inp" v-model="form.yujingshijian" placeholder="预警时间"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24">
						<el-form-item label="处理状态">
							<el-tag :type="form.chulizhuangtai==0?'warning':'success'">
								{{form.chulizhuangtai==0?'待处理':'已处理'}}
							</el-tag>
						</el-form-item>
					</el-col>
					<el-col :span="24" v-if="form.chulizhuangtai==1">
						<el-form-item label="处理时间">
							<el-input class="list_inp" v-model="form.chulishijian" placeholder="处理时间"
                                type="text" readonly />
						</el-form-item>
					</el-col>
					<el-col :span="24" v-if="form.chulizhuangtai==1">
						<el-form-item label="处理人">
							<el-input class="list_inp" v-model="form.chuliren" placeholder="处理人"
                                type="text" readonly />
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
			<template #footer v-if="isAdd">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="chuli">处理</el-button>
				</span>
			</template>
			<template #footer v-else>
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
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	const tableName = 'kucunyujing'
	const formName = '库存预警'
	const form = ref({})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	const getUUID =()=> {
      return new Date().getTime();
    }
	const resetForm = () => {
		form.value = {
			yaopinxinxiId: '',
			yaopinmingcheng: '',
			guige: '',
			dangqiankucun: '',
			zuidikucunyuzhi: '',
			yujingneirong: '',
			chulizhuangtai: 0,
			yujingshijian: '',
			chulishijian: '',
			chuliren: '',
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
			formTitle.value = '处理' + formName
			getInfo()
		}
	}
	defineExpose({
		init
	})
	const closeClick = () => {
		formVisible.value = false
	}
	const chuli= async ()=>{
		if(form.value.chulizhuangtai == 1){
			context?.$toolUtil.message('该预警已处理', 'warning')
			return
		}
		context?.$prompt('请输入处理备注（可选）', '处理预警', {
			confirmButtonText: '确认',
			cancelButtonText: '取消',
			inputPlaceholder: '请输入备注'
		}).then(({ value }) => {
			context.$http({
				url: `${tableName}/chuli/${id.value}`,
				method: 'post',
				data: { beizhu: value || '' }
			}).then(res=>{
				emit('formModelChange')
				context?.$toolUtil.message('处理成功', 'success')
				formVisible.value = false
			})
		}).catch(() => {})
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
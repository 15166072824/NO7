<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="药品名称" prop="yaopinmingcheng">
							<el-input class="list_inp" v-model="form.yaopinmingcheng" placeholder="药品名称"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="规格" prop="guige">
							<el-input class="list_inp" v-model="form.guige" placeholder="规格"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="当前库存" prop="dangqiankucun">
							<el-input class="list_inp" v-model="form.dangqiankucun" placeholder="当前库存"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="最低库存阈值" prop="zuidikucun">
							<el-input class="list_inp" v-model="form.zuidikucun" placeholder="最低库存阈值"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="建议采购量" prop="jianyicaigouliang">
							<el-input class="list_inp" v-model="form.jianyicaigouliang" placeholder="建议采购量"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="单价(元)" prop="danjia">
							<el-input class="list_inp" v-model="form.danjia" placeholder="单价"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预计金额(元)" prop="yujijine">
							<el-input class="list_inp" v-model="form.yujijine" placeholder="预计金额"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="建议状态" prop="jianyizhuangtai">
							<el-input class="list_inp" v-model="form.jianyizhuangtai" placeholder="建议状态"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="建议时间" prop="jianyitime">
							<el-input class="list_inp" v-model="form.jianyitime" placeholder="建议时间"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="采购时间" prop="caigoutime">
							<el-input class="list_inp" v-model="form.caigoutime" placeholder="采购时间"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="备注" prop="beizhu">
							<el-input class="list_inp" v-model="form.beizhu" placeholder="备注"
                                type="text"
								:readonly="true" />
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
    import {
        useStore
    } from 'vuex';
    const store = useStore()
    const user = computed(()=>store.getters['user/session'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	
	const tableName = 'caigoujianyi'
	const formName = '采购建议'
	
	const form = ref({})
	const disabledForm = ref({
        yaopinmingcheng : false,
        guige : false,
        dangqiankucun : false,
        zuidikucun : false,
        jianyicaigouliang : false,
        danjia : false,
        yujijine : false,
        jianyizhuangtai : false,
        jianyitime : false,
        caigoutime : false,
        beizhu : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		yaopinmingcheng: [
		],
		guige: [
		],
		dangqiankucun: [
		],
		zuidikucun: [
		],
		jianyicaigouliang: [
		],
		danjia: [
		],
		yujijine: [
		],
		jianyizhuangtai: [
		],
		jianyitime: [
		],
		caigoutime: [
		],
		beizhu: [
		],
	})
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')

	const getUUID =()=> {
      return new Date().getTime();
    }
	
	const resetForm = () => {
		form.value = {
			yaopinmingcheng: '',
			guige: '',
			dangqiankucun: '',
			zuidikucun: '',
			jianyicaigouliang: '',
			danjia: '',
			yujijine: '',
			jianyizhuangtai: '',
			jianyitime: '',
			caigoutime: '',
			beizhu: '',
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
	
	const init=(formId=null,formType='info',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'info'){
			isAdd.value = false
			formTitle.value = '查看' + formName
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
			}
		}
	}
	.formModel_btn_box {
		.cancel_btn {
		}
		.cancel_btn:hover {
		}
	}
</style>

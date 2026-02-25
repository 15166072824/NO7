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
						<el-form-item label="预警类型" prop="yujingleixing">
							<el-input class="list_inp" v-model="form.yujingleixing" placeholder="预警类型"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预警状态" prop="yujingzhuangtai">
							<el-input class="list_inp" v-model="form.yujingzhuangtai" placeholder="预警状态"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预警时间" prop="yujingtime">
							<el-input class="list_inp" v-model="form.yujingtime" placeholder="预警时间"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理时间" prop="chulitime">
							<el-input class="list_inp" v-model="form.chulitime" placeholder="处理时间"
                                type="text"
								:readonly="true" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理备注" prop="chulibeizhu">
							<el-input class="list_inp" v-model="form.chulibeizhu" placeholder="处理备注"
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
	
	const tableName = 'yaopinyujing'
	const formName = '药品预警'
	
	const form = ref({})
	const disabledForm = ref({
        yaopinmingcheng : false,
        dangqiankucun : false,
        zuidikucun : false,
        yujingleixing : false,
        yujingzhuangtai : false,
        yujingtime : false,
        chulitime : false,
        chulibeizhu : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		yaopinmingcheng: [
		],
		dangqiankucun: [
		],
		zuidikucun: [
		],
		yujingleixing: [
		],
		yujingzhuangtai: [
		],
		yujingtime: [
		],
		chulitime: [
		],
		chulibeizhu: [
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
			dangqiankucun: '',
			zuidikucun: '',
			yujingleixing: '',
			yujingzhuangtai: '',
			yujingtime: '',
			chulitime: '',
			chulibeizhu: '',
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

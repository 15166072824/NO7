<template>
	<div>
		<el-dialog modal-class="edit_form_modal" class="edit_form" v-model="formVisible" :title="formTitle" width="50%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" :rules="rules">
				<el-row >
					<el-col :span="24">
						<el-form-item label="药品名称" prop="yaopinmingcheng">
							<el-input class="list_inp" v-model="form.yaopinmingcheng" placeholder="药品名称"
                                type="text"
								:readonly="!isAdd||disabledForm.yaopinmingcheng?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="当前库存" prop="dangkucun">
							<el-input class="list_inp" v-model.number="form.dangkucun" placeholder="当前库存"
                                type="number"
								:readonly="!isAdd||disabledForm.dangkucun?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="最低库存阈值" prop="zuidikucun">
							<el-input class="list_inp" v-model.number="form.zuidikucun" placeholder="最低库存阈值"
                                type="number"
								:readonly="!isAdd||disabledForm.zuidikucun?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预警内容" prop="yujingneirong">
							<el-input class="list_inp" v-model="form.yujingneirong" placeholder="预警内容"
                                type="textarea"
								:rows="3"
								:readonly="!isAdd||disabledForm.yujingneirong?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理状态" prop="chulizhuangtai">
							<el-select v-model="form.chulizhuangtai" placeholder="请选择处理状态" :disabled="!isAdd||disabledForm.chulizhuangtai?true:false">
								<el-option label="待处理" :value="0" />
								<el-option label="已处理" :value="1" />
							</el-select>
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理时间" prop="chulishijian">
							<el-date-picker
								class="list_date"
								v-model="form.chulishijian"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.chulishijian?true:false"
								placeholder="请选择处理时间" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理人" prop="chuliren">
							<el-input class="list_inp" v-model="form.chuliren" placeholder="处理人"
                                type="text"
								:readonly="!isAdd||disabledForm.chuliren?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="处理意见" prop="chuliyijian">
							<el-input class="list_inp" v-model="form.chuliyijian" placeholder="处理意见"
                                type="textarea"
								:rows="3"
								:readonly="!isAdd||disabledForm.chuliyijian?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="24">
						<el-form-item label="预警时间" prop="addtime">
							<el-date-picker
								class="list_date"
								v-model="form.addtime"
								format="YYYY-MM-DD HH:mm:ss"
								value-format="YYYY-MM-DD HH:mm:ss"
								type="datetime"
								:readonly="!isAdd||disabledForm.addtime?true:false"
								placeholder="请选择预警时间" />
						</el-form-item>
					</el-col>

				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="cancel_btn" @click="closeClick">取消</el-button>
					<el-button class="confirm_btn" type="primary" @click="save"
						>
						提交
					</el-button>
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
	const disabledForm = ref({
        yaopinmingcheng : false,
        dangkucun : false,
        zuidikucun : false,
        yujingneirong : false,
        chulizhuangtai : false,
        chulishijian : false,
        chuliren : false,
        chuliyijian : false,
        addtime : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
    
	const rules = ref({
		yaopinmingcheng: [
			{required: true,message: '请输入药品名称',trigger: 'blur'}, 
		],
		dangkucun: [
			{required: true,message: '请输入当前库存',trigger: 'blur'}, 
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		zuidikucun: [
			{required: true,message: '请输入最低库存阈值',trigger: 'blur'}, 
			{ validator: context.$toolUtil.validator.intNumber, trigger: 'blur' },
		],
		yujingneirong: [
		],
		chulizhuangtai: [
		],
		chulishijian: [
		],
		chuliren: [
		],
		chuliyijian: [
		],
		addtime: [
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
			dangkucun: '',
			zuidikucun: '',
			yujingneirong: '',
			chulizhuangtai: 0,
			chulishijian: '',
			chuliren: '',
			chuliyijian: '',
			addtime: '',
		}
	}
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
			formVisible.value = true
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	const init=(formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null)=>{
		resetForm()
		form.value.addtime = context?.$toolUtil.getCurDateTime()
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
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			for(let x in row){
				if(x=='yaopinmingcheng'){
					form.value.yaopinmingcheng = row[x];
					disabledForm.value.yaopinmingcheng = true;
					continue;
				}
				if(x=='dangkucun'){
					form.value.dangkucun = row[x];
					disabledForm.value.dangkucun = true;
					continue;
				}
				if(x=='zuidikucun'){
					form.value.zuidikucun = row[x];
					disabledForm.value.zuidikucun = true;
					continue;
				}
				if(x=='yujingneirong'){
					form.value.yujingneirong = row[x];
					disabledForm.value.yujingneirong = true;
					continue;
				}
				if(x=='chulizhuangtai'){
					form.value.chulizhuangtai = row[x];
					disabledForm.value.chulizhuangtai = true;
					continue;
				}
				if(x=='chulishijian'){
					form.value.chulishijian = row[x];
					disabledForm.value.chulishijian = true;
					continue;
				}
				if(x=='chuliren'){
					form.value.chuliren = row[x];
					disabledForm.value.chuliren = true;
					continue;
				}
				if(x=='chuliyijian'){
					form.value.chuliyijian = row[x];
					disabledForm.value.chuliyijian = true;
					continue;
				}
				if(x=='addtime'){
					form.value.addtime = row[x];
					disabledForm.value.addtime = true;
					continue;
				}
			}
			if(row){
				crossRow.value = row
			}
			if(table){
				crossTable.value = table
			}
			if(tips){
				crossTips.value = tips
			}
			if(statusColumnName){
				crossColumnName.value = statusColumnName
			}
			if(statusColumnValue){
				crossColumnValue.value = statusColumnValue
			}
			formVisible.value = true
		}

		context?.$http({
			url: `${context?.$toolUtil.storageGet('sessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
		})
	}
	defineExpose({
		init
	})
	const closeClick = () => {
		formVisible.value = false
	}
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	const save= async ()=>{
		var table = crossTable.value
		var objcross = JSON.parse(JSON.stringify(crossRow.value))
		let crossUserId = ''
		let crossRefId = ''
		let crossOptNum = ''
		if(type.value == 'cross'){
			if(crossColumnName.value!=''){
				if(!crossColumnName.value.startsWith('[')){
					for(let o in objcross){
						if(o == crossColumnName.value){
							objcross[o] = crossColumnValue.value
						}
					}
					changeCrossData(objcross)
				}else{
					crossUserId = user.value.id
					crossRefId = objcross['id']
					crossOptNum = crossColumnName.value.replace(/\[/,"").replace(/\]/,"")
				}
			}
		}
		formRef.value.validate((valid)=>{
			if(valid){
				if(crossUserId&&crossRefId){
					form.value.crossuserid = crossUserId
					form.value.crossrefid = crossRefId
					let params = {
						page: 1,
						limit: 1000, 
						crossuserid:form.value.crossuserid,
						crossrefid:form.value.crossrefid,
					}
					context?.$http({
						url: `${tableName}/page`,
						method: 'get', 
						params: params 
					}).then(res=>{
						if(res.data.data.total>=crossOptNum){
							context?.$toolUtil.message(`${crossTips.value}`,'error')
							return false
						}else{
							context?.$http({
								url: `${tableName}/${!form.value.id ? "save" : "update"}`,
								method: 'post', 
								data: form.value 
							}).then(async res=>{
								emit('formModelChange')
								context?.$toolUtil.message(`操作成功`,'success')
                                formVisible.value = false
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(async (res)=>{
						emit('formModelChange')
						context?.$toolUtil.message(`操作成功`,'success')
                        formVisible.value = false
					})
				}
			}else{
                context.$message.error('请完善信息')
            }
		})
	}
	const changeCrossData = async (row)=>{
        if(type.value == 'cross'){
            await context?.$http({
                url: `${crossTable.value}/update`,
                method: 'post',
                data: row
            }).then(res=>{})
        }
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

<template>
	<el-dialog v-model="formModelVisible" @close="cancelClick" :title="formModelConfig.dialogTitle" width="800px">
		<el-form ref="formRef" :model="formModelData" :rules="formModelRules" label-width="120px">
			<el-form-item label="药品名称" prop="yaopinmingcheng">
				<el-input v-model="formModelData.yaopinmingcheng" placeholder="请输入药品名称" :disabled="formModelConfig.formType === 'info'" />
			</el-form-item>
			<el-row :gutter="20">
				<el-col :span="12">
					<el-form-item label="当前库存" prop="dangkucun">
						<el-input-number v-model="formModelData.dangkucun" :min="0" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="最低库存阈值" prop="zuidikucun">
						<el-input-number v-model="formModelData.zuidikucun" :min="0" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
			</el-row>
			<el-row :gutter="20">
				<el-col :span="12">
					<el-form-item label="月均消耗量" prop="yuejunxiaohao">
						<el-input-number v-model="formModelData.yuejunxiaohao" :min="0" :precision="2" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="建议采购量" prop="jianyicaigoushuliang">
						<el-input-number v-model="formModelData.jianyicaigoushuliang" :min="0" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
			</el-row>
			<el-row :gutter="20">
				<el-col :span="12">
					<el-form-item label="单价(元)" prop="danjia">
						<el-input-number v-model="formModelData.danjia" :min="0" :precision="2" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="总金额(元)" prop="zongjine">
						<el-input v-model="zongjineShow" disabled style="width:100%;" />
					</el-form-item>
				</el-col>
			</el-row>
			<el-row :gutter="20">
				<el-col :span="12">
					<el-form-item label="状态" prop="zhuangtai">
						<el-select v-model="formModelData.zhuangtai" placeholder="请选择状态" :disabled="formModelConfig.formType === 'info'" style="width:100%;">
							<el-option label="待采购" :value="0" />
							<el-option label="采购中" :value="1" />
							<el-option label="已采购" :value="2" />
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="12">
					<el-form-item label="采购日期" prop="caigouriqi">
						<el-date-picker v-model="formModelData.caigouriqi" type="date" placeholder="请选择采购日期" value-format="YYYY-MM-DD" :disabled="formModelConfig.formType === 'info'" style="width:100%;" />
					</el-form-item>
				</el-col>
			</el-row>
			<el-form-item label="备注" prop="beizhu">
				<el-input v-model="formModelData.beizhu" type="textarea" :rows="3" placeholder="请输入备注信息" :disabled="formModelConfig.formType === 'info'" />
			</el-form-item>
		</el-form>
		<template #footer>
			<el-button @click="cancelClick">取消</el-button>
			<el-button type="primary" @click="confirmClick" v-if="formModelConfig.formType !== 'info'">确定</el-button>
		</template>
	</el-dialog>
</template>
<script setup>
	import {
		reactive,
		ref,
		computed,
		getCurrentInstance,
		defineEmits
	} from 'vue'
	const emit = defineEmits(['formModelChange'])
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const tableName = 'caigoujianyi'
	const formName = '采购建议'

	const formModelVisible = ref(false)
	const formRef = ref(null)
	const formModelData = ref({})
	const formModelConfig = ref({
		formType: 'add',
		dialogTitle: `新增${formName}`
	})

	const formModelRules = reactive({
		yaopinmingcheng: [{ required: true, message: '请输入药品名称', trigger: 'blur' }],
		dangkucun: [{ required: true, message: '请输入当前库存', trigger: 'blur' }],
		zuidikucun: [{ required: true, message: '请输入最低库存阈值', trigger: 'blur' }],
		jianyicaigoushuliang: [{ required: true, message: '请输入建议采购量', trigger: 'blur' }],
		zhuangtai: [{ required: true, message: '请选择状态', trigger: 'change' }]
	})

	const zongjineShow = computed(() => {
		if (formModelData.value.jianyicaigoushuliang && formModelData.value.danjia) {
			return (formModelData.value.jianyicaigoushuliang * formModelData.value.danjia).toFixed(2)
		}
		return '0.00'
	})

	const init = (id = null, type = 'add') => {
		formModelConfig.value.formType = type
		if (type === 'add') {
			formModelConfig.value.dialogTitle = `新增${formName}`
			formModelData.value = {
				yaopinmingcheng: '',
				dangkucun: 0,
				zuidikucun: 0,
				yuejunxiaohao: 0,
				jianyicaigoushuliang: 0,
				danjia: 0,
				zongjine: 0,
				zhuangtai: 0,
				caigouriqi: '',
				beizhu: ''
			}
		} else if (type === 'edit') {
			formModelConfig.value.dialogTitle = `编辑${formName}`
			getInfo(id)
		} else if (type === 'info') {
			formModelConfig.value.dialogTitle = `查看${formName}`
			getInfo(id)
		}
		formModelVisible.value = true
	}

	const getInfo = (id) => {
		context.$http({
			url: `${tableName}/info/${id}`,
			method: 'get'
		}).then(res => {
			formModelData.value = res.data.data
		})
	}

	const confirmClick = () => {
		formRef.value.validate((valid) => {
			if (valid) {
				formModelData.value.zongjine = formModelData.value.jianyicaigoushuliang * (formModelData.value.danjia || 0)
				let url = `${tableName}/add`
				if (formModelConfig.value.formType === 'edit') {
					url = `${tableName}/update`
				}
				context.$http({
					url: url,
					method: 'post',
					data: formModelData.value
				}).then(res => {
					context?.$toolUtil.message(`${formModelConfig.value.dialogTitle}成功`, 'success', () => {
						emit('formModelChange')
						cancelClick()
					})
				})
			}
		})
	}

	const cancelClick = () => {
		formModelVisible.value = false
		formModelData.value = {}
	}

	defineExpose({
		init
	})
</script>
<style lang="scss" scoped>
</style>

<template>
	<div>
		<el-dialog v-model="formVisible" :title="formTitle" width="80%" destroy-on-close :fullscreen='false'>
			<el-form class="formModel_form" ref="formRef" :model="form" label-width="$template2.back.add.form.base.labelWidth" :rules="rules">
				<el-row>
					<el-col :span="12">
						<el-form-item label="设备名称" prop="shebeimingcheng">
							<el-input class="list_inp" v-model="form.shebeimingcheng" placeholder="设备名称"
								 type="text" 								:readonly="!isAdd||disabledForm.shebeimingcheng?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="设备位置" prop="shebeiweizhi">
							<el-input class="list_inp" v-model="form.shebeiweizhi" placeholder="设备位置"
								 type="text" 								:readonly="!isAdd||disabledForm.shebeiweizhi?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="电压" prop="dianya">
							<el-input class="list_inp" v-model.number="form.dianya" placeholder="电压"
								 type="number" 								:readonly="!isAdd||disabledForm.dianya?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="电流" prop="dianliu">
							<el-input class="list_inp" v-model.number="form.dianliu" placeholder="电流"
								 type="number" 								:readonly="!isAdd||disabledForm.dianliu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="功率" prop="gonglv">
							<el-input class="list_inp" v-model.number="form.gonglv" placeholder="功率"
								 type="number" 								:readonly="!isAdd||disabledForm.gonglv?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="频率" prop="pinlv">
							<el-input class="list_inp" v-model="form.pinlv" placeholder="频率"
								 type="text" 								:readonly="!isAdd||disabledForm.pinlv?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="节能减排" prop="jienengjianpai">
							<el-input class="list_inp" v-model="form.jienengjianpai" placeholder="节能减排"
								 type="text" 								:readonly="!isAdd||disabledForm.jienengjianpai?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="电力消耗" prop="dianlixiaohao">
							<el-input class="list_inp" v-model="form.dianlixiaohao" placeholder="电力消耗"
								 type="text" 								:readonly="!isAdd||disabledForm.dianlixiaohao?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="采集类型" prop="caijileixing">
							<el-input class="list_inp" v-model="form.caijileixing" placeholder="采集类型"
								 type="text" 								:readonly="!isAdd||disabledForm.caijileixing?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="运行状态" prop="yunxingzhuangtai">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.yunxingzhuangtai?true:false"
								v-model="form.yunxingzhuangtai" 
								placeholder="请选择运行状态"
								>
								<el-option v-for="(item,index) in yunxingzhuangtaiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="温度" prop="wendu">
							<el-input class="list_inp" v-model="form.wendu" placeholder="温度"
								 type="text" 								:readonly="!isAdd||disabledForm.wendu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="湿度" prop="shidu">
							<el-input class="list_inp" v-model="form.shidu" placeholder="湿度"
								 type="text" 								:readonly="!isAdd||disabledForm.shidu?true:false" />
						</el-form-item>
					</el-col>

					<el-col :span="12">
						<el-form-item label="路线状态" prop="luxianzhuangtai">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.luxianzhuangtai?true:false"
								v-model="form.luxianzhuangtai" 
								placeholder="请选择路线状态"
								>
								<el-option v-for="(item,index) in luxianzhuangtaiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="电力负荷" prop="dianlifuhe">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.dianlifuhe?true:false"
								v-model="form.dianlifuhe" 
								placeholder="请选择电力负荷"
								>
								<el-option v-for="(item,index) in dianlifuheLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="变电站状态" prop="biandianzhanzhuangtai">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.biandianzhanzhuangtai?true:false"
								v-model="form.biandianzhanzhuangtai" 
								placeholder="请选择变电站状态"
								>
								<el-option v-for="(item,index) in biandianzhanzhuangtaiLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="发电机运行" prop="fadianjiyunxing">
							<el-select
								class="list_sel"
								:disabled="!isAdd||disabledForm.fadianjiyunxing?true:false"
								v-model="form.fadianjiyunxing" 
								placeholder="请选择发电机运行"
								>
								<el-option v-for="(item,index) in fadianjiyunxingLists" :label="item"
									:value="item"
									>
								</el-option>
							</el-select>
						</el-form-item>
					</el-col>
					<el-col :span="12">
						<el-form-item label="诊断结果" prop="zhenduanjieguo">
							<el-input v-model="form.zhenduanjieguo" placeholder="诊断结果" type="textarea"
							:readonly="!isAdd||disabledForm.zhenduanjieguo?true:false"
							/>
						</el-form-item>
					</el-col>
				</el-row>
			</el-form>
			<template #footer v-if="isAdd||type=='logistics'||type=='reply'">
				<span class="formModel_btn_box">
					<el-button class="formModel_cancel" @click="closeClick">取消</el-button>
					<el-button class="formModel_confirm" type="primary" @click="save"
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
	const context = getCurrentInstance()?.appContext.config.globalProperties;	
	const emit = defineEmits(['formModelChange'])
	//基础信息
	const tableName = 'guzhangzhenduan'
	const formName = '故障诊断'
	//基础信息
	//form表单
	const form = ref({})
	const disabledForm = ref({
		shebeimingcheng : false,
		shebeiweizhi : false,
		dianya : false,
		dianliu : false,
		gonglv : false,
		pinlv : false,
		jienengjianpai : false,
		dianlixiaohao : false,
		caijileixing : false,
		yunxingzhuangtai : false,
		wendu : false,
		shidu : false,
		zhenduanjieguo : false,
		luxianzhuangtai : false,
		dianlifuhe : false,
		biandianzhanzhuangtai : false,
		fadianjiyunxing : false,
	})
	const formVisible = ref(false)
	const isAdd = ref(false)
	const formTitle = ref('')
	//表单验证
	//匹配整数
	const validateIntNumber = (rule, value, callback) => {
		if (!value) {
			callback();
		} else if (!context?.$toolUtil.isIntNumer(value)) {
			callback(new Error("请输入整数"));
		} else {
			callback();
		}
	}
	//匹配数字
	const validateNumber = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isNumber(value)) {
			callback(new Error("请输入数字"));
		} else {
			callback();
		}
	}
	//匹配手机号码
	const validateMobile = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isMobile(value)) {
			callback(new Error("请输入正确的手机号码"));
		} else {
			callback();
		}
	}
	//匹配电话号码
	const validatePhone = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isPhone(value)) {
			callback(new Error("请输入正确的电话号码"));
		} else {
			callback();
		}
	}
	//匹配邮箱
	const validateEmail = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isEmail(value)) {
			callback(new Error("请输入正确的邮箱地址"));
		} else {
			callback();
		}
	}
	//匹配身份证
	const validateIdCard = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.checkIdCard(value)) {
			callback(new Error("请输入正确的身份证号码"));
		} else {
			callback();
		}
	}
	//匹配网站地址
	const validateUrl = (rule, value, callback) => {
		if(!value){
			callback();
		} else if (!context?.$toolUtil.isURL(value)) {
			callback(new Error("请输入正确的URL地址"));
		} else {
			callback();
		}
	}
	const rules = ref({
		shebeimingcheng: [
		],
		shebeiweizhi: [
		],
		dianya: [
			{ validator: validateNumber, trigger: 'blur' },
		],
		dianliu: [
			{ validator: validateNumber, trigger: 'blur' },
		],
		gonglv: [
			{ validator: validateNumber, trigger: 'blur' },
		],
		pinlv: [
		],
		jienengjianpai: [
		],
		dianlixiaohao: [
		],
		caijileixing: [
		],
		yunxingzhuangtai: [
		],
		wendu: [
		],
		shidu: [
		],
		zhenduanjieguo: [
		],
		luxianzhuangtai: [
		],
		dianlifuhe: [
		],
		biandianzhanzhuangtai: [
		],
		fadianjiyunxing: [
		],
	})
	//表单验证
	
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
	//运行状态列表
	const yunxingzhuangtaiLists = ref([])
	//路线状态列表
	const luxianzhuangtaiLists = ref([])
	//电力负荷列表
	const dianlifuheLists = ref([])
	//变电站状态列表
	const biandianzhanzhuangtaiLists = ref([])
	//发电机运行列表
	const fadianjiyunxingLists = ref([])
	//methods

	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//重置
	const resetForm = () => {
		form.value = {
			shebeimingcheng: '',
			shebeiweizhi: '',
			dianya: '',
			dianliu: '',
			gonglv: '',
			pinlv: '',
			jienengjianpai: '',
			dianlixiaohao: '',
			caijileixing: '',
			yunxingzhuangtai: '',
			wendu: '',
			shidu: '',
			zhenduanjieguo: '',
			luxianzhuangtai: '',
			dianlifuhe: '',
			biandianzhanzhuangtai: '',
			fadianjiyunxing: '',
		}
	}
	//获取info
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
	//初始化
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
		else if(formType == 'cross'){
			isAdd.value = true
			formTitle.value = formNames
			// getInfo()
			for(let x in row){
				if(x=='shebeimingcheng'){
					form.value.shebeimingcheng = row[x];
					disabledForm.value.shebeimingcheng = true;
					continue;
				}
				if(x=='shebeiweizhi'){
					form.value.shebeiweizhi = row[x];
					disabledForm.value.shebeiweizhi = true;
					continue;
				}
				if(x=='dianya'){
					form.value.dianya = row[x];
					disabledForm.value.dianya = true;
					continue;
				}
				if(x=='dianliu'){
					form.value.dianliu = row[x];
					disabledForm.value.dianliu = true;
					continue;
				}
				if(x=='gonglv'){
					form.value.gonglv = row[x];
					disabledForm.value.gonglv = true;
					continue;
				}
				if(x=='pinlv'){
					form.value.pinlv = row[x];
					disabledForm.value.pinlv = true;
					continue;
				}
				if(x=='jienengjianpai'){
					form.value.jienengjianpai = row[x];
					disabledForm.value.jienengjianpai = true;
					continue;
				}
				if(x=='dianlixiaohao'){
					form.value.dianlixiaohao = row[x];
					disabledForm.value.dianlixiaohao = true;
					continue;
				}
				if(x=='caijileixing'){
					form.value.caijileixing = row[x];
					disabledForm.value.caijileixing = true;
					continue;
				}
				if(x=='yunxingzhuangtai'){
					form.value.yunxingzhuangtai = row[x];
					disabledForm.value.yunxingzhuangtai = true;
					continue;
				}
				if(x=='wendu'){
					form.value.wendu = row[x];
					disabledForm.value.wendu = true;
					continue;
				}
				if(x=='shidu'){
					form.value.shidu = row[x];
					disabledForm.value.shidu = true;
					continue;
				}
				if(x=='zhenduanjieguo'){
					form.value.zhenduanjieguo = row[x];
					disabledForm.value.zhenduanjieguo = true;
					continue;
				}
				if(x=='luxianzhuangtai'){
					form.value.luxianzhuangtai = row[x];
					disabledForm.value.luxianzhuangtai = true;
					continue;
				}
				if(x=='dianlifuhe'){
					form.value.dianlifuhe = row[x];
					disabledForm.value.dianlifuhe = true;
					continue;
				}
				if(x=='biandianzhanzhuangtai'){
					form.value.biandianzhanzhuangtai = row[x];
					disabledForm.value.biandianzhanzhuangtai = true;
					continue;
				}
				if(x=='fadianjiyunxing'){
					form.value.fadianjiyunxing = row[x];
					disabledForm.value.fadianjiyunxing = true;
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
		yunxingzhuangtaiLists.value = "正常,异常".split(',')
		luxianzhuangtaiLists.value = "正常,异常".split(',')
		dianlifuheLists.value = "正常,异常".split(',')
		biandianzhanzhuangtaiLists.value = "正常,异常".split(',')
		fadianjiyunxingLists.value = "正常,异常".split(',')
	}
	//初始化
	//声明父级调用
	defineExpose({
		init
	})
	//关闭
	const closeClick = () => {
		formVisible.value = false
	}
	//富文本
	const editorChange = (e,name) =>{
		form.value[name] = e
	}
	//提交
	const save=()=>{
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
					//修改跨表数据
					changeCrossData(objcross)
				}else{
					crossUserId = context?.$toolUtil.storageGet('userid')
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
							}).then(res=>{
								context?.$toolUtil.message(`操作成功`,'success',()=>{
									formVisible.value = false
									emit('formModelChange')
								})
							})
						}
					})
				}else{
					context?.$http({
						url: `${tableName}/${!form.value.id ? "save" : "update"}`,
						method: 'post', 
						data: form.value 
					}).then(res=>{
						context?.$toolUtil.message(`操作成功`,'success',()=>{
							formVisible.value = false
							emit('formModelChange')
						})
					})
				}
			}
		})
	}
	//修改跨表数据
	const changeCrossData=(row)=>{
		context?.$http({
			url: `${crossTable.value}/update`,
			method: 'post',
			data: row
		}).then(res=>{})
	}
</script>
<style lang="scss" scoped>
	// 表单
	.formModel_form{
		border-radius: 6px;
		padding: 30px;
		box-shadow: 0 0px 0px rgba(85, 255, 255, 0.5);
		// form item
		:deep(.el-form-item) {
			border: 1px solid #ddd;
			margin: 0;
			display: flex;
			//label
			.el-form-item__label {
			 border: 1px solid #ddd;
			 padding: 0;
			 background: rgba(236,236,236,1);
			 display: block;
			 width: 120px;
			 border-width: 0 2px 0 0;
			 text-align: center;
			}
			// 内容盒子
			.el-form-item__content {
				padding: 0 20px;
				display: flex;
				width: calc(100% - 120px);
				justify-content: flex-start;
				align-items: center;
				flex-wrap: wrap;
				// 输入框
				.list_inp {
					border: 1px solid #ddd;
					box-shadow: 0 0 0px rgba(85, 255, 255, 0.5);
					padding: 0 10px;
					width: 100%;
					line-height: 36px;
					box-sizing: border-box;
					height: 36px;
					//去掉默认样式
					.el-input__wrapper{
						border: none;
						box-shadow: none;
						background: none;
						border-radius: 0;
						height: 100%;
						padding: 0;
					}
					.is-focus {
						box-shadow: none !important;
					}
				}
				// 下拉框
				.list_sel {
					border: 1px solid #ddd;
					border-radius: 0;
					box-shadow: 0 0 0px rgba(85, 255, 255, 0.5);
					padding: 0 10px;
					width: 100%;
					line-height: 36px;
					box-sizing: border-box;
					//去掉默认样式
					.select-trigger{
						height: 100%;
						.el-input{
							height: 100%;
							.el-input__wrapper{
								border: none;
								box-shadow: none;
								background: none;
								border-radius: 0;
								height: 100%;
								padding: 0;
							}
							.is-focus {
								box-shadow: none !important;
							}
						}
					}
				}
				// 长文本
				.el-textarea__inner {
					border: 1px solid #ddd;
					border-radius: 0;
					padding: 12px;
					outline: none;
					color: #333;
					width: 100%;
					font-size: 14px;
					min-height: 120px;
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		padding: 40px 0 0;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: center;
		.formModel_cancel {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 0 10px 0 0;
			outline: none;
			color: #fff;
			background: rgba(27, 78, 133, 1);
			width: auto;
			font-size: 14px;
			height: 32px;
		}
		.formModel_cancel:hover {
			background: rgba(27, 78, 133, 0.5);
		}
		
		.formModel_confirm {
			border: 0;
			cursor: pointer;
			border-radius: 4px;
			padding: 0 24px;
			margin: 0 10px 0 0;
			outline: none;
			color: #fff;
			background: rgba(241, 49, 100, 1);
			width: auto;
			font-size: 14px;
			height: 32px;
		}
		.formModel_confirm:hover {
			background: rgba(241, 49, 100, .5);
		}
	}
</style>
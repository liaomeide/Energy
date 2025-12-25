
<template>
	<div class="app-contain" :style='{"minHeight":"100vh","padding":"0 10%","margin":"40px auto 60px","color":"#666","background":"#fff","width":"100%","fontSize":"14px","position":"relative","height":"100%"}'>
		<div class="bread_view">
			<el-breadcrumb separator="/" class="breadcrumb">
				<el-breadcrumb-item class="first_breadcrumb" :to="{ path: '/' }">首页</el-breadcrumb-item>
				<el-breadcrumb-item class="second_breadcrumb" v-for="(item,index) in breadList" :key="index">{{item.name}}</el-breadcrumb-item>
			</el-breadcrumb>
		</div>
		<el-form ref="formRef" :model="form" class="add_form" label-width="120px" :rules="rules">
			<el-row>
				<el-col :span="24">
					<el-form-item label="设备名称" prop="shebeimingcheng">
						<el-input class="list_inp" v-model="form.shebeimingcheng" placeholder="设备名称"
							 type="text" 							:readonly="!isAdd||disabledForm.shebeimingcheng?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="设备位置" prop="shebeiweizhi">
						<el-input class="list_inp" v-model="form.shebeiweizhi" placeholder="设备位置"
							 type="text" 							:readonly="!isAdd||disabledForm.shebeiweizhi?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="电压" prop="dianya">
						<el-input class="list_inp" v-model="form.dianya" placeholder="电压"
							 type="text" 							:readonly="!isAdd||disabledForm.dianya?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="电流" prop="dianliu">
						<el-input class="list_inp" v-model="form.dianliu" placeholder="电流"
							 type="text" 							:readonly="!isAdd||disabledForm.dianliu?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="功率" prop="gonglv">
						<el-input class="list_inp" v-model="form.gonglv" placeholder="功率"
							 type="text" 							:readonly="!isAdd||disabledForm.gonglv?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="频率" prop="pinlv">
						<el-input class="list_inp" v-model="form.pinlv" placeholder="频率"
							 type="text" 							:readonly="!isAdd||disabledForm.pinlv?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="节能减排" prop="jienengjianpai">
						<el-input class="list_inp" v-model="form.jienengjianpai" placeholder="节能减排"
							 type="text" 							:readonly="!isAdd||disabledForm.jienengjianpai?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="电力消耗" prop="dianlixiaohao">
						<el-input class="list_inp" v-model="form.dianlixiaohao" placeholder="电力消耗"
							 type="text" 							:readonly="!isAdd||disabledForm.dianlixiaohao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="采集类型" prop="caijileixing">
						<el-input class="list_inp" v-model="form.caijileixing" placeholder="采集类型"
							 type="text" 							:readonly="!isAdd||disabledForm.caijileixing?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="运行状态" prop="yunxingzhuangtai">
						<el-input class="list_inp" v-model="form.yunxingzhuangtai" placeholder="运行状态"
							 type="text" 							:readonly="!isAdd||disabledForm.yunxingzhuangtai?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="温度" prop="wendu">
						<el-input class="list_inp" v-model="form.wendu" placeholder="温度"
							 type="text" 							:readonly="!isAdd||disabledForm.wendu?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="湿度" prop="shidu">
						<el-input class="list_inp" v-model="form.shidu" placeholder="湿度"
							 type="text" 							:readonly="!isAdd||disabledForm.shidu?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="人员账号" prop="renyuanzhanghao">
						<el-input class="list_inp" v-model="form.renyuanzhanghao" placeholder="人员账号"
							 type="text" 							:readonly="!isAdd||disabledForm.renyuanzhanghao?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="人员姓名" prop="renyuanxingming">
						<el-input class="list_inp" v-model="form.renyuanxingming" placeholder="人员姓名"
							 type="text" 							:readonly="!isAdd||disabledForm.renyuanxingming?true:false" />
					</el-form-item>
				</el-col>

				<el-col :span="24">
					<el-form-item label="维修时间" prop="weixiushijian">
						<el-date-picker
							class="list_date"
							v-model="form.weixiushijian"
							format="YYYY-MM-DD HH:mm:ss"
							value-format="YYYY-MM-DD HH:mm:ss"
							type="datetime"
							style="width:100%;"
							:readonly="!isAdd||disabledForm.weixiushijian?true:false"
							placeholder="请选择维修时间" />
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="维修结果" prop="weixiujieguo">
						<el-select
							class="list_sel"
							:disabled="!isAdd||disabledForm.weixiujieguo?true:false"
							v-model="form.weixiujieguo" 
							placeholder="请选择维修结果"
							style="width:100%;"
							>
							<el-option v-for="(item,index) in weixiujieguoLists" :label="item"
								:value="item"
								>
							</el-option>
						</el-select>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="诊断结果" prop="zhenduanjieguo">
						<el-input v-model="form.zhenduanjieguo" placeholder="诊断结果" type="textarea"
						:readonly="!isAdd||disabledForm.zhenduanjieguo?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="预警问题" prop="yujingwenti">
						<el-input v-model="form.yujingwenti" placeholder="预警问题" type="textarea"
						:readonly="!isAdd||disabledForm.yujingwenti?true:false"
						/>
					</el-form-item>
				</el-col>
				<el-col :span="24">
					<el-form-item label="维修内容" prop="weixiuneirong">
						<el-input v-model="form.weixiuneirong" placeholder="维修内容" type="textarea"
						:readonly="!isAdd||disabledForm.weixiuneirong?true:false"
						/>
					</el-form-item>
				</el-col>
			</el-row>
			<div class="formModel_btn_box">
				<el-button class="formModel_cancel" @click="backClick">取消</el-button>
				<el-button class="formModel_confirm" @click="save"
					type="success"
					>
					保存
				</el-button>
			</div>
		</el-form>
	</div>
</template>
<script setup>
	import {
		ref,
		getCurrentInstance,
		watch,
		onUnmounted,
		onMounted,
		nextTick,
		computed
	} from 'vue';
	import {
		useRoute,
		useRouter
	} from 'vue-router';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const route = useRoute()
	const router = useRouter()
	//基础信息
	const tableName = 'guzhangweixiu'
	const formName = '故障维修'
	//基础信息
	const breadList = ref([{
		name: formName
	}])
	//获取唯一标识
	const getUUID =()=> {
      return new Date().getTime();
    }
	//form表单
	const form = ref({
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
		yujingwenti: '',
		renyuanzhanghao: '',
		renyuanxingming: '',
		weixiushijian: '',
		weixiuneirong: '',
		weixiujieguo: '',
	})
	const formRef = ref(null)
	const id = ref(0)
	const type = ref('')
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
		yujingwenti : false,
		renyuanzhanghao : false,
		renyuanxingming : false,
		weixiushijian : false,
		weixiuneirong : false,
		weixiujieguo : false,
	})
	const isAdd = ref(false)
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
		],
		dianliu: [
		],
		gonglv: [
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
		yujingwenti: [
		],
		renyuanzhanghao: [
		],
		renyuanxingming: [
		],
		weixiushijian: [
		],
		weixiuneirong: [
		],
		weixiujieguo: [
		],
	})
	//维修结果列表
	const weixiujieguoLists = ref([])
	//methods

	//methods
	//获取info
	const getInfo = ()=>{
		context?.$http({
			url: `${tableName}/info/${id.value}`,
			method: 'get'
		}).then(res => {
			let reg=new RegExp('../../../file','g')
			form.value = res.data.data
		})
	}
	const crossRow = ref('')
	const crossTable = ref('')
	const crossTips = ref('')
	const crossColumnName = ref('')
	const crossColumnValue = ref('')
	//初始化
	const init = (formId=null,formType='add',formNames='',row=null,table=null,statusColumnName=null,tips=null,statusColumnValue=null) => {
			form.value.weixiushijian = context?.$toolUtil.getCurDateTime()
		if(formId){
			id.value = formId
			type.value = formType
		}
		if(formType == 'add'){
			isAdd.value = true
		}else if(formType == 'info'){
			isAdd.value = false
			getInfo()
		}else if(formType == 'edit'){
			isAdd.value = true
			getInfo()
		}
		else if(formType == 'cross'){
			isAdd.value = true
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
				if(x=='yujingwenti'){
					form.value.yujingwenti = row[x];
					disabledForm.value.yujingwenti = true;
					continue;
				}
				if(x=='renyuanzhanghao'){
					form.value.renyuanzhanghao = row[x];
					disabledForm.value.renyuanzhanghao = true;
					continue;
				}
				if(x=='renyuanxingming'){
					form.value.renyuanxingming = row[x];
					disabledForm.value.renyuanxingming = true;
					continue;
				}
				if(x=='weixiushijian'){
					form.value.weixiushijian = row[x];
					disabledForm.value.weixiushijian = true;
					continue;
				}
				if(x=='weixiuneirong'){
					form.value.weixiuneirong = row[x];
					disabledForm.value.weixiuneirong = true;
					continue;
				}
				if(x=='weixiujieguo'){
					form.value.weixiujieguo = row[x];
					disabledForm.value.weixiujieguo = true;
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
		}
		context?.$http({
			url: `${context?.$toolUtil.storageGet('frontSessionTable')}/session`,
			method: 'get'
		}).then(res => {
			var json = res.data.data
		})
		weixiujieguoLists.value = "已解决,未解决".split(',')
	}
	//初始化
	//取消
	const backClick = () => {
		history.back()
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
									history.back()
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
							history.back()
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
	onMounted(()=>{
		type.value = route.query.type?route.query.type:'add'
		let row = null
		let table = null
		let statusColumnName = null
		let tips = null
		let statusColumnValue = null
		if(type.value == 'cross'){
			row = context?.$toolUtil.storageGet('crossObj')?JSON.parse(context?.$toolUtil.storageGet('crossObj')):{}
			table = context?.$toolUtil.storageGet('crossTable')
			statusColumnName = context?.$toolUtil.storageGet('crossStatusColumnName')
			tips = context?.$toolUtil.storageGet('crossTips')
			statusColumnValue = context?.$toolUtil.storageGet('crossStatusColumnValue')
		}
		init(route.query.id?route.query.id:null, type.value,'', row, table, statusColumnName, tips, statusColumnValue)
	})
	
</script>
<style lang="scss" scoped>
	// 面包屑盒子
	.bread_view {
		border: 1px solid #0d639220;
		border-radius: 4px;
		padding: 12px 20px;
		margin: 10px auto 10px;
		background: #0d639210;
		width: 100%;
		position: relative;
		:deep(.breadcrumb) {
			font-size: 14px;
			line-height: 1;
			.el-breadcrumb__separator {
				margin: 0 9px;
				color: #ccc;
				font-weight: 500;
			}
			.first_breadcrumb {
				.el-breadcrumb__inner {
					color: #333;
					display: inline-block;
				}
			}
			.second_breadcrumb {
				.el-breadcrumb__inner {
					color: #999;
					display: inline-block;
				}
			}
		}
	}
	// 表单
	.add_form{
		border: 1px solid #0058ab20;
		border-radius: 4px;
		padding: 30px 7%;
		background: #0058ab02;
		// form item
		:deep(.el-form-item) {
			border: 0px solid #eee;
			padding: 0 0 20px;
			margin: 0 0 20px 0;
			background: none;
			display: flex;
			border-color: #0058ab20;
			border-width: 0 0 1px;
			border-style: dashed;
			//label
			.el-form-item__label {
			 color: inherit;
			 background: none;
			 font-weight: 500;
			 display: block;
			 width: auto;
			 font-size: inherit;
			 text-align: right;
			 min-width: 150px;
			}
			// 内容盒子
			.el-form-item__content {
				display: flex;
				width: calc(100% - 150px);
				justify-content: flex-start;
				align-items: center;
				flex-wrap: wrap;
				// 输入框
				.list_inp {
					border: 1px solid #0058ab30;
					padding: 0 10px;
					width: auto;
					line-height: 36px;
					box-sizing: border-box;
					min-width: 350px;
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
				//日期选择器
				.list_date {
					border: 1px solid #0058ab30;
					border-radius: 0;
					background: #fff;
					width: auto;
					line-height: 36px;
					box-sizing: border-box;
					min-width: 300px;
					//去掉默认样式
					.el-input__wrapper{
						border: none;
						box-shadow: none;
						background: none;
						border-radius: 0;
						height: 100%;
					}
				}
				// 下拉框
				.list_sel {
					border: 1px solid #0058ab30;
					border-radius: 0;
					padding: 0 10px;
					background: #fff;
					width: auto;
					line-height: 36px;
					box-sizing: border-box;
					min-width: 300px;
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
					border: 1px solid #0058ab30;
					border-radius: 0px;
					padding: 12px;
					color: #666;
					width: 100%;
					font-size: 14px;
					min-height: 120px;
				}
			}
		}
	}
	// 按钮盒子
	.formModel_btn_box {
		padding: 0 150px;
		margin: 0 0 20px;
		display: flex;
		width: 100%;
		align-items: center;
		.formModel_cancel {
			border: 0;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 24px;
			margin: 0 20px 0 0;
			outline: none;
			color: #333;
			background: #0058ab10;
			width: auto;
			font-size: 14px;
			height: 36px;
		}
		.formModel_cancel:hover {
		}
		
		.formModel_confirm {
			border: 0;
			cursor: pointer;
			border-radius: 0px;
			padding: 0 24px;
			margin: 0 20px 0 0;
			outline: none;
			color: #333;
			background: #0058ab30;
			width: auto;
			font-size: 14px;
			height: 36px;
		}
		.formModel_confirm:hover {
		}
	}
</style>
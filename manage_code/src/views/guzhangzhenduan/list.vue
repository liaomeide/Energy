
<template>
	<div>
		<div class="app-contain">
			<div class="list_search_view">
				<el-form :model="searchQuery" class="search_form" >
					<div class="search_view">
						<div class="search_label">
							设备名称：
						</div>
						<div class="search_box">
							<el-input class="search_inp" v-model="searchQuery.shebeimingcheng" placeholder="设备名称"
								clearable>
							</el-input>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							运行状态：
						</div>
						<div class="search_box">
							<el-select
								class="search_sel"
								clearable
								v-model="searchQuery.yunxingzhuangtai" 
								placeholder="运行状态"
								>
								<el-option v-for="item in yunxingzhuangtaiLists" :label="item" :value="item"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							路线状态：
						</div>
						<div class="search_box">
							<el-select
								class="search_sel"
								clearable
								v-model="searchQuery.luxianzhuangtai" 
								placeholder="路线状态"
								>
								<el-option v-for="item in luxianzhuangtaiLists" :label="item" :value="item"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							电力负荷：
						</div>
						<div class="search_box">
							<el-select
								class="search_sel"
								clearable
								v-model="searchQuery.dianlifuhe" 
								placeholder="电力负荷"
								>
								<el-option v-for="item in dianlifuheLists" :label="item" :value="item"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							变电站状态：
						</div>
						<div class="search_box">
							<el-select
								class="search_sel"
								clearable
								v-model="searchQuery.biandianzhanzhuangtai" 
								placeholder="变电站状态"
								>
								<el-option v-for="item in biandianzhanzhuangtaiLists" :label="item" :value="item"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_view">
						<div class="search_label">
							发电机运行：
						</div>
						<div class="search_box">
							<el-select
								class="search_sel"
								clearable
								v-model="searchQuery.fadianjiyunxing" 
								placeholder="发电机运行"
								>
								<el-option v-for="item in fadianjiyunxingLists" :label="item" :value="item"></el-option>
							</el-select>
						</div>
					</div>
					<div class="search_btn_view">
						<el-button class="search_btn" type="primary" @click="searchClick()" size="small">搜索</el-button>
					</div>
				</el-form>
				<br>
				<div class="btn_view">
					<el-button type="success" @click="addClick" v-if="btnAuth('guzhangzhenduan','新增')">新增</el-button>
					<el-button  v-if=" btnAuth('guzhangzhenduan','查看')" type="info"  :disabled="selRows.length==1?false:true" @click="infoClick(null)">详情</el-button>
					<el-button type="primary" :disabled="selRows.length==1?false:true" @click="editClick" v-if=" btnAuth('guzhangzhenduan','修改')">修改</el-button>
					<el-button type="danger" :disabled="selRows.length?false:true" @click="delClick(null)"  v-if="btnAuth('guzhangzhenduan','删除')">删除</el-button>
					<el-button type="warning" @click="echartClick1" v-if="btnAuth('guzhangzhenduan','电压统计')">电压统计</el-button>
					<el-button type="warning" @click="echartClick2" v-if="btnAuth('guzhangzhenduan','电流统计')">电流统计</el-button>
					<el-button type="warning" @click="echartClick3" v-if="btnAuth('guzhangzhenduan','功率统计')">功率统计</el-button>
				</div>
			</div>
			<br>
			<el-table
				v-loading="listLoading"
				border 
				:stripe='true'
				@selection-change="handleSelectionChange" 
				ref="table"
				v-if="btnAuth('guzhangzhenduan','查看')"
				:data="list"
				@row-click="listChange">
				<el-table-column :resizable='true' align="left" header-align="left" type="selection" width="55" />
				<el-table-column label="序号" width="70" :resizable='true' :sortable='false' align="left" header-align="left">
					<template #default="scope">{{ scope.$index + 1}}</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="设备名称">
					<template #default="scope">
						{{scope.row.shebeimingcheng}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="设备位置">
					<template #default="scope">
						{{scope.row.shebeiweizhi}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="电压">
					<template #default="scope">
						{{scope.row.dianya}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="电流">
					<template #default="scope">
						{{scope.row.dianliu}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="功率">
					<template #default="scope">
						{{scope.row.gonglv}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="频率">
					<template #default="scope">
						{{scope.row.pinlv}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="节能减排">
					<template #default="scope">
						{{scope.row.jienengjianpai}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="电力消耗">
					<template #default="scope">
						{{scope.row.dianlixiaohao}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="采集类型">
					<template #default="scope">
						{{scope.row.caijileixing}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="运行状态">
					<template #default="scope">
						{{scope.row.yunxingzhuangtai}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="温度">
					<template #default="scope">
						{{scope.row.wendu}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="湿度">
					<template #default="scope">
						{{scope.row.shidu}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="路线状态">
					<template #default="scope">
						{{scope.row.luxianzhuangtai}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="电力负荷">
					<template #default="scope">
						{{scope.row.dianlifuhe}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="变电站状态">
					<template #default="scope">
						{{scope.row.biandianzhanzhuangtai}}
					</template>
				</el-table-column>
				<el-table-column
					 :resizable='true' 
					 :sortable='false' 
					 align="left" 
					 header-align="left"
					label="发电机运行">
					<template #default="scope">
						{{scope.row.fadianjiyunxing}}
					</template>
				</el-table-column>
				<el-table-column label="操作" width="300" :resizable='true' :sortable='false' align="left" header-align="left">
					<template #default="scope">
						<el-button type="info" v-if=" btnAuth('guzhangzhenduan','查看')" @click="infoClick(scope.row.id)">详情</el-button>
						<el-button v-if="btnAuth('guzhangzhenduan','预警')" type="success" @click="guzhangyujingCrossAddOrUpdateHandler(scope.row,'cross','','','')">预警</el-button>
					</template>
				</el-table-column>
			</el-table>
			<el-pagination 
				background
				:layout="layouts.join(',')"
				:total="total" 
				:page-size="listQuery.limit"
				prev-text="<"
				next-text=">"
				:hide-on-single-page="true"
				:style='{"width":"100%","padding":"0","margin":"20px 0 0","whiteSpace":"nowrap","color":"#333","fontWeight":"500"}'
				@size-change="sizeChange"
				@current-change="currentChange" 
				@prev-click="prevClick"
				@next-click="nextClick"  />
		</div>
		<formModel ref="formRef" @formModelChange="formModelChange"></formModel>
		<!-- 统计图弹窗 -->
		<el-dialog v-model="echartVisible" :title="'电压统计'" width="70%">
			<el-tabs v-model="echartActive" class="demo-tabs" @tab-change="echartTabClick" type="card">
			    <el-tab-pane label="电压统计" name="1"></el-tab-pane>
			    <el-tab-pane label="电流统计" name="2"></el-tab-pane>
				<el-tab-pane label="功率统计" name="3"></el-tab-pane>
			</el-tabs>
			<div v-if="echartActive==1" id="dianyaEchart1" style="width:100%;height:600px;"></div>

			<div v-if="echartActive==2" id="dianliuEchart2" style="width:100%;height:600px;"></div>

			<div v-if="echartActive==3" id="gonglvEchart3" style="width:100%;height:600px;"></div>

			<template #footer>
				<span class="formModel_btn_box">
					<el-button class="formModel_cancel" @click="echartVisible=false">取消</el-button>
				</span>
			</template>
		</el-dialog>
		<guzhangyujingFormModel ref="guzhangyujingFormModelRef" @formModelChange="formModelChange"></guzhangyujingFormModel>
	</div>
</template>
<script setup>
	import axios from 'axios'
	import {
		reactive,
		ref,
		getCurrentInstance,
		nextTick,
		onMounted,
		watch,
		inject
	} from 'vue'
	import {
		useRoute,
		useRouter
	} from 'vue-router'
	import {
		ElMessageBox
	} from 'element-plus'
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	import formModel from './formModel.vue'
	
	//基础信息
	const tableName = 'guzhangzhenduan'
	const formName = '故障诊断'
	const route = useRoute()
	//基础信息
	onMounted(()=>{
	})
	//列表数据
	const list = ref(null)
	const table = ref(null)
	const listQuery = ref({
		page: 1,
		limit: 20,
		sort: 'id',
		order: 'desc'
	})
	const searchQuery = ref({})
	const selRows = ref([])
	const listLoading = ref(false)
	const listChange = (row) =>{
		nextTick(()=>{
			table.value.clearSelection()
			table.value.toggleRowSelection(row)
		})
	}
	//列表
	const getList = () => {
		listLoading.value = true
		let params = JSON.parse(JSON.stringify(listQuery.value))
		params['sort'] = 'id'
		params['order'] = 'desc'
		if(searchQuery.value.shebeimingcheng&&searchQuery.value.shebeimingcheng!=''){
			params['shebeimingcheng'] = '%' + searchQuery.value.shebeimingcheng + '%'
		}
		if(searchQuery.value.yunxingzhuangtai&&searchQuery.value.yunxingzhuangtai!=''){
			params['yunxingzhuangtai'] = searchQuery.value.yunxingzhuangtai
		}
		if(searchQuery.value.luxianzhuangtai&&searchQuery.value.luxianzhuangtai!=''){
			params['luxianzhuangtai'] = searchQuery.value.luxianzhuangtai
		}
		if(searchQuery.value.dianlifuhe&&searchQuery.value.dianlifuhe!=''){
			params['dianlifuhe'] = searchQuery.value.dianlifuhe
		}
		if(searchQuery.value.biandianzhanzhuangtai&&searchQuery.value.biandianzhanzhuangtai!=''){
			params['biandianzhanzhuangtai'] = searchQuery.value.biandianzhanzhuangtai
		}
		if(searchQuery.value.fadianjiyunxing&&searchQuery.value.fadianjiyunxing!=''){
			params['fadianjiyunxing'] = searchQuery.value.fadianjiyunxing
		}
		context?.$http({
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
			context?.$http({
				url: `${tableName}/delete`,
				method: 'post',
				data: ids.value
			}).then(res => {
				context?.$toolUtil.message('删除成功', 'success',()=>{
					getList()
				})
			})
		})
	}
	//多选
	const handleSelectionChange = (e) => {
		selRows.value = e
	}
	//列表数据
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
	const prevClick = () => {
		listQuery.value.page = listQuery.value.page - 1
		getList()
	}
	const nextClick = () => {
		listQuery.value.page = listQuery.value.page + 1
		getList()
	}
	//分页
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	//搜索
	const yunxingzhuangtaiLists = ref([])
	const getyunxingzhuangtaiLists = () => {
		yunxingzhuangtaiLists.value = '正常,异常'.split(',')
	}
	getyunxingzhuangtaiLists()
	const luxianzhuangtaiLists = ref([])
	const getluxianzhuangtaiLists = () => {
		luxianzhuangtaiLists.value = '正常,异常'.split(',')
	}
	getluxianzhuangtaiLists()
	const dianlifuheLists = ref([])
	const getdianlifuheLists = () => {
		dianlifuheLists.value = '正常,异常'.split(',')
	}
	getdianlifuheLists()
	const biandianzhanzhuangtaiLists = ref([])
	const getbiandianzhanzhuangtaiLists = () => {
		biandianzhanzhuangtaiLists.value = '正常,异常'.split(',')
	}
	getbiandianzhanzhuangtaiLists()
	const fadianjiyunxingLists = ref([])
	const getfadianjiyunxingLists = () => {
		fadianjiyunxingLists.value = '正常,异常'.split(',')
	}
	getfadianjiyunxingLists()
	const searchClick = () => {
		listQuery.value.page = 1
		getList()
	}
	//表单
	const formRef = ref(null)
	const formModelChange=()=>{
		searchClick()
	}
	const addClick = ()=>{
		formRef.value.init()
	}
	const editClick = ()=>{
		if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'edit')
		}
	}
	
	const infoClick = (id=null)=>{
		if(id){
			formRef.value.init(id,'info')
		}
		else if(selRows.value.length){
			formRef.value.init(selRows.value[0].id,'info')
		}
	}
	// 表单
	// 预览文件
	const preClick = (file) =>{
		if(!file){
			context?.$toolUtil.message('文件不存在','error')
		}
		window.open(context?.$config.url + file)
		// const a = document.createElement('a');
		// a.style.display = 'none';
		// a.setAttribute('target', '_blank');
		// file && a.setAttribute('download', file);
		// a.href = context?.$config.url + file;
		// document.body.appendChild(a);
		// a.click();
		// document.body.removeChild(a);
	}
	// 下载文件
	const download = (file) => {
		if(!file){
			context?.$toolUtil.message('文件不存在','error')
		}
		let arr = file.replace(new RegExp('file/', "g"), "")
		axios.get((location.href.split(context?.$config.name).length>1 ? location.href.split(context?.$config.name)[0] :'') + context?.$config.name + '/file/download?fileName=' + arr, {
			headers: {
				token: context?.$toolUtil.storageGet('Token')
			},
			responseType: "blob"
		}).then(({
			data
		}) => {
			const binaryData = [];
			binaryData.push(data);
			const objectUrl = window.URL.createObjectURL(new Blob(binaryData, {
				type: 'application/pdf;chartset=UTF-8'
			}))
			const a = document.createElement('a')
			a.href = objectUrl
			a.download = arr
			// a.click()
			// 下面这个写法兼容火狐
			a.dispatchEvent(new MouseEvent('click', {
				bubbles: true,
				cancelable: true,
				view: window
			}))
			window.URL.revokeObjectURL(data)
		})
	}
	// 统计图1
	const echarts = inject("echarts")
	const echartVisible = ref(false)
	const echartClick1 = ()=>{
		echartActive.value = '1'
		echartVisible.value = true
		nextTick(()=>{
			var dianyaEchart1 = echarts.init(document.getElementById("dianyaEchart1"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/dianya`,
				method: 'get'
			}).then(res=>{
				let obj = res.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<obj.length;i++){
				    xAxis.push(obj[i].shebeimingcheng);
				    yAxis.push(parseFloat((obj[i].total)));
				    pArray.push({
				        value: parseFloat((obj[i].total)),
				        name: obj[i].shebeimingcheng
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '电压统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        data: xAxis,
                        axisLabel : {
                            rotate:40
                        }
                    },
                    yAxis: {
                        type: 'value'
                    },
                    series: [{
                        data: yAxis,
                        type: 'bar'
                    }]
                };
				// 使用刚指定的配置项和数据显示图表。
				dianyaEchart1.setOption(option);
				  //根据窗口的大小变动图表
				window.onresize = function() {
				    dianyaEchart1.resize();
				};
			})
		})
	}

	//统计图2
	const echartActive = ref('1')
	const echartTabClick = () =>{
		if(echartActive.value==1){
			echartClick1()
		}
		else if(echartActive.value==2){
			echartClick2()
		}
		else if(echartActive.value==3){
			echartClick3()
		}
	}
	const echartClick2 = ()=>{
		echartActive.value = '2'
		echartVisible.value = true
		nextTick(()=>{
			var dianliuEchart2 = echarts.init(document.getElementById("dianliuEchart2"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/dianliu`,
				method: 'get'
			}).then(res=>{
				let obj = res.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<obj.length;i++){
				    xAxis.push(obj[i].shebeimingcheng);
				    yAxis.push(parseFloat((obj[i].total)));
				    pArray.push({
				        value: parseFloat((obj[i].total)),
				        name: obj[i].shebeimingcheng
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '电流统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        boundaryGap: false,
                        data: xAxis
                    },
                    yAxis: {
                        type: 'value'
                    },
                    series: [{
                        data: yAxis,
                        type: 'line',
                    }]
                };
				// 使用刚指定的配置项和数据显示图表。
				dianliuEchart2.setOption(option);
				  //根据窗口的大小变动图表
				window.onresize = function() {
				    dianliuEchart2.resize();
				};
			})
		})
	}
	//统计图3
	const echartClick3 = ()=>{
		echartActive.value = '3'
		echartVisible.value = true
		nextTick(()=>{
			var gonglvEchart3 = echarts.init(document.getElementById("gonglvEchart3"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/gonglv`,
				method: 'get'
			}).then(res=>{
				let obj = res.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<obj.length;i++){
				    xAxis.push(obj[i].shebeimingcheng);
				    yAxis.push(parseFloat((obj[i].total)));
				    pArray.push({
				        value: parseFloat((obj[i].total)),
				        name: obj[i].shebeimingcheng
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '功率统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        boundaryGap: false,
                        data: xAxis
                    },
                    yAxis: {
                        type: 'value'
                    },
                    series: [{
                        data: yAxis,
                        type: 'line',
                        areaStyle: {},
                        smooth: true
                    }]
                };
				// 使用刚指定的配置项和数据显示图表。
				gonglvEchart3.setOption(option);
				  //根据窗口的大小变动图表
				window.onresize = function() {
				    gonglvEchart3.resize();
				};
			})
		})
	}

	import guzhangyujingFormModel from '@/views/guzhangyujing/formModel'
	const guzhangyujingFormModelRef = ref(null)
    const guzhangyujingCrossAddOrUpdateHandler = (row,type,crossOptAudit,statusColumnName,tips,statusColumnValue) => {
		if(statusColumnName!=''&&!statusColumnName.startsWith("[")) {
			var obj = row
			for (var o in obj){
				if(o==statusColumnName && obj[o]==statusColumnValue){
					context?.$toolUtil.message(tips,'error')
					return;
				}
			}
		}
		nextTick(()=>{
			guzhangyujingFormModelRef.value.init(row.id,'cross','预警',row,'guzhangzhenduan',statusColumnName,tips,statusColumnValue)
		})
    }
	//初始化
	const init = () => {
		yunxingzhuangtaiLists.value = '正常,异常'.split(',')
		luxianzhuangtaiLists.value = '正常,异常'.split(',')
		dianlifuheLists.value = '正常,异常'.split(',')
		biandianzhanzhuangtaiLists.value = '正常,异常'.split(',')
		fadianjiyunxingLists.value = '正常,异常'.split(',')
		getList()
	}
	init()
</script>
<style lang="scss" scoped>
	
	// 操作盒子
	.list_search_view {
		margin: 0 0 20px;
		// 搜索盒子
		.search_form {
			display: flex;
			align-items: center;
			// 子盒子
			.search_view {
				margin: 0 10px 0 0;
				display: flex;
				align-items: center;
				// 搜索label
				.search_label {
					margin: 0 10px 0 0;
					color: #666;
					font-weight: 500;
					display: none;
					font-size: 14px;
					line-height: 40px;
					height: 40px;
				}
				// 搜索item
				.search_box {
					display: flex;
					width: calc(100% - 100px);
					// 输入框
					:deep(.search_inp) {
						border: 1px solid #ddd;
						padding: 0 10px;
						background: #fff;
						width: 100%;
						line-height: 36px;
						box-sizing: border-box;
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
					:deep(.search_sel) {
						border: 1px solid #ddd;
						border-radius: 0;
						padding: 0 10px;
						background: #fff;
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
				}
			}
			// 搜索按钮盒子
			.search_btn_view {
				width: 20%;
				display: flex;
				padding: 0 20px;
				// 搜索按钮
				.search_btn {
					border: 1px solid #aaa;
					cursor: pointer;
					border-radius: 0;
					padding: 0 16px;
					outline: none;
					color: #666;
					background: #f5f5f5;
					width: auto;
					font-size: 14px;
					height: 36px;
				}
				// 搜索按钮-悬浮
				.search_btn:hover {
					box-shadow: inset 0 4px 24px 6px rgba(255,255,255,.3);
					background: #ddd;
				}
			}
		}
		//头部按钮盒子
		.btn_view {
			margin: 20px 0;
			display: flex;
			// 其他
			:deep(.el-button--default){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 其他-悬浮
			:deep(.el-button--default:hover){
				background: rgba(85, 170, 127, 0.5);
			}
			// 新增
			:deep(.el-button--success){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 新增-悬浮
			:deep(.el-button--success:hover){
				background: rgba(85, 255, 127, 0.5);
			}
			// 修改
			:deep(.el-button--primary){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 修改-悬浮
			:deep(.el-button--primary:hover){
				background: rgba(64, 158, 255, 0.5);
			}
			// 详情
			:deep(.el-button--info){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 详情-悬浮
			:deep(.el-button--info:hover){
				background: rgba(85, 85, 127, 0.5);
			}
			// 删除
			:deep(.el-button--danger){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 删除-悬浮
			:deep(.el-button--danger:hover){
				background: rgba(255, 0, 0, 0.5);
			}
			// 统计
			:deep(.el-button--warning){
				border: 1px solid #ddd;
				cursor: pointer;
				border-radius: 0;
				padding: 0 16px;
				margin: 0;
				outline: none;
				color: #333;
				background: #f5f5f5;
				width: auto;
				font-size: 14px;
				height: 32px;
			}
			// 统计-悬浮
			:deep(.el-button--warning:hover){
				background: rgba(255, 128, 0, 0.5);
			}
		}
	}
	// 表格样式
	.el-table {
		padding: 0;
		background: #fff;
		width: 100%;
		border-color: #eee;
		border-width: 1px 0 0 1px;
		border-style: solid;
		:deep(.el-table__header-wrapper) {
			thead {
				color: #999;
				font-weight: 500;
				width: 100%;
				tr {
					background: #fff;
					th {
						padding: 12px 0;
						border-color: #eee;
						border-width: 0 1px 1px 0;
						border-style: solid;
						text-align: center;
						.cell {
							padding: 0 10px;
							word-wrap: normal;
							color: #000;
							word-break: break-all;
							white-space: normal;
							font-weight: bold;
							display: inline-block;
							vertical-align: middle;
							width: 100%;
							line-height: 24px;
							position: relative;
							text-overflow: ellipsis;
						}
					}
				}
			}
		}
		:deep(.el-table__body-wrapper) {
			tbody {
				width: 100%;
				tr {
					background: #fff;
					td {
						padding: 12px 0;
						color: #666;
						background: #fff;
						border-color: #eee;
						border-width: 0 1px 1px 0;
						border-style: solid;
						text-align: center;
						.cell {
							padding: 0 10px;
							overflow: hidden;
							word-break: break-all;
							white-space: normal;
							line-height: 24px;
							text-overflow: ellipsis;
							// 编辑
							.el-button--primary {
								border: 0;
								cursor: pointer;
								border-radius: 4px;
								padding: 0 24px;
								margin: 0 10px 0 0;
								outline: none;
								color: #fff;
								background: rgba(1, 145, 92, 1);
								width: auto;
								font-size: 14px;
								height: 32px;
							}
							// 编辑-悬浮
							.el-button--primary:hover {
								background: rgba(1, 145, 92, .5);
							}
							// 详情
							.el-button--info {
								border: 0;
								cursor: pointer;
								border-radius: 4px;
								padding: 0 24px;
								margin: 0 10px 0 0;
								outline: none;
								color: #fff;
								background: rgba(7,174,247,1);
								width: auto;
								font-size: 14px;
								height: 32px;
							}
							// 详情-悬浮
							.el-button--info:hover {
								background: rgba(7,174,247,.5);
							}
							// 删除
							.el-button--danger {
								border: 0;
								cursor: pointer;
								border-radius: 4px;
								padding: 0 24px;
								margin: 0 10px 0 0;
								outline: none;
								color: #fff;
								background: rgba(239, 85, 45, 1);
								width: auto;
								font-size: 14px;
								height: 32px;
							}
							// 删除-悬浮
							.el-button--danger:hover {
								background: rgba(239, 85, 45, .5);
							}
							// 跨表
							.el-button--success {
								border: 0;
								cursor: pointer;
								border-radius: 4px;
								padding: 0 24px;
								margin: 0 10px 0 0;
								outline: none;
								color: #fff;
								background: rgba(255, 85, 255, 1.0);
								width: auto;
								font-size: 14px;
								height: 32px;
							}
							// 跨表-悬浮
							.el-button--success:hover {
								background: rgba(255, 85, 255, 0.5);
							}
							// 操作
							.el-button--warning {
								border: 0;
								cursor: pointer;
								border-radius: 4px;
								padding: 0 24px;
								margin: 0 10px 0 0;
								outline: none;
								color: #fff;
								background: rgba(85, 0, 255, 1.0);
								width: auto;
								font-size: 14px;
								height: 32px;
							}
							// 操作-悬浮
							.el-button--warning:hover {
								background: rgba(85, 0, 255, 0.5);
							}
						}
					}
				}
				tr.el-table__row--striped {
					td {
						background: #FAFAFA;
					}
				}
				tr:hover {
					td {
						padding: 12px 0;
						color: #000;
						background: rgba(123,123,123,.2);
						border-color: #eee;
						border-width: 0 1px 1px 0;
						border-style: solid;
						text-align: center;
					}
				}
			}
		}
	}
	// 分页器
	.el-pagination {
		// 总页码
		:deep(.el-pagination__total) {
			margin: 0 10px 0 0;
			color: #666;
			font-weight: 400;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
		}
		// 上一页
		:deep(.btn-prev) {
			border: none;
			border-radius: 2px;
			padding: 0;
			margin: 0 5px;
			color: #666;
			background: #f4f4f5;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			min-width: 35px;
			height: 28px;
		}
		// 下一页
		:deep(.btn-next) {
			border: none;
			border-radius: 2px;
			padding: 0;
			margin: 0 5px;
			color: #666;
			background: #f4f4f5;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			min-width: 35px;
			height: 28px;
		}
		// 上一页禁用
		:deep(.btn-prev:disabled) {
			border: none;
			cursor: not-allowed;
			border-radius: 2px;
			padding: 0;
			margin: 0 5px;
			color: #C0C4CC;
			background: #f4f4f5;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
		}
		// 下一页禁用
		:deep(.btn-next:disabled) {
			border: none;
			cursor: not-allowed;
			border-radius: 2px;
			padding: 0;
			margin: 0 5px;
			color: #C0C4CC;
			background: #f4f4f5;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
		}
		// 页码
		:deep(.el-pager) {
			padding: 0;
			margin: 0;
			display: inline-block;
			vertical-align: top;
			// 数字
			.number {
				cursor: pointer;
				padding: 0 4px;
				margin: 0 5px;
				color: #666;
				display: inline-block;
				vertical-align: top;
				font-size: 13px;
				line-height: 28px;
				border-radius: 2px;
				background: #f4f4f5;
				text-align: center;
				min-width: 30px;
				height: 28px;
			}
			// 数字悬浮
			.number:hover {
				cursor: pointer;
				padding: 0 4px;
				margin: 0 5px;
				color: #409EFF;
				display: inline-block;
				vertical-align: top;
				font-size: 13px;
				line-height: 28px;
				border-radius: 2px;
				background: rgba(52,136,192,1);
				text-align: center;
				min-width: 30px;
				height: 28px;
			}
			// 选中
			.number.is-active {
				cursor: default;
				padding: 0 4px;
				margin: 0 5px;
				color: #FFF;
				display: inline-block;
				vertical-align: top;
				font-size: 13px;
				line-height: 28px;
				border-radius: 2px;
				background: rgba(52,136,192,1);
				text-align: center;
				min-width: 30px;
				height: 28px;
			}
		}
		// sizes
		:deep(.el-pagination__sizes) {
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
			.el-select {
				border: 1px solid #DCDFE6;
				cursor: pointer;
				padding: 0;
				color: #606266;
				display: inline-block;
				font-size: 13px;
				line-height: 28px;
				border-radius: 3px;
				outline: 0;
				background: #FFF;
				width: 100%;
				text-align: center;
				height: 28px;
			}
		}
		// 跳页
		:deep(.el-pagination__jump) {
			margin: 0 0 0 24px;
			color: #606266;
			display: inline-block;
			vertical-align: top;
			font-size: 13px;
			line-height: 28px;
			height: 28px;
			// 输入框
			.el-input {
				border: 1px solid #DCDFE6;
				cursor: pointer;
				padding: 0 3px;
				color: #606266;
				display: inline-block;
				font-size: 14px;
				line-height: 28px;
				border-radius: 3px;
				outline: 0;
				background: #FFF;
				width: 100%;
				text-align: center;
				height: 28px;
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
		}
	}
</style>

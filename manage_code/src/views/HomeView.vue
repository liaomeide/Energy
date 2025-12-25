<template>
	<div class="home_view">
		<div class="projectTitle">欢迎使用 {{projectName}}</div>
		<div class="count_list">
			<el-collapse-transition v-if="btnAuth('guzhangzhenduan','首页总数')">
				<el-card v-show="countTypeList.closeguzhangzhenduanCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								故障诊断
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenguzhangzhenduanCountType')" class="showIcons"
									:class="countTypeList.hiddenguzhangzhenduanCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closeguzhangzhenduanCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenguzhangzhenduanCountType">
							<div class="count_title">故障诊断总数</div>
							<div class="count_num">{{guzhangzhenduanCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiangoumai','首页总数')">
				<el-card v-show="countTypeList.closeyongdiangoumaiCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电购买
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenyongdiangoumaiCountType')" class="showIcons"
									:class="countTypeList.hiddenyongdiangoumaiCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closeyongdiangoumaiCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenyongdiangoumaiCountType">
							<div class="count_title">用电购买总数</div>
							<div class="count_num">{{yongdiangoumaiCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页总数')">
				<el-card v-show="countTypeList.closeyongdiantongjiCountType" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="countTypeClick('hiddenyongdiantongjiCountType')" class="showIcons"
									:class="countTypeList.hiddenyongdiantongjiCountType?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="countTypeClick('closeyongdiantongjiCountType')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
							
						</div>
					</template>
					<el-collapse-transition>
						<div class="count_item" v-show="countTypeList.hiddenyongdiantongjiCountType">
							<div class="count_title">用电统计总数</div>
							<div class="count_num">{{yongdiantongjiCount}}</div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
		<div class="card_list">
			<el-collapse-transition v-if="btnAuth('guzhangzhenduan','首页统计')">
				<el-card v-show="cardTypeList.closeguzhangzhenduanChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								故障诊断
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenguzhangzhenduanChartType1')" class="showIcons"
									:class="cardTypeList.hiddenguzhangzhenduanChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeguzhangzhenduanChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenguzhangzhenduanChartType1">
							<div id="guzhangzhenduandianyaEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('guzhangzhenduan','首页统计')">
				<el-card v-show="cardTypeList.closeguzhangzhenduanChartType2" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								故障诊断
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenguzhangzhenduanChartType2')" class="showIcons"
									:class="cardTypeList.hiddenguzhangzhenduanChartType2?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeguzhangzhenduanChartType2')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenguzhangzhenduanChartType2">
							<div id="guzhangzhenduandianliuEchart2" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('guzhangzhenduan','首页统计')">
				<el-card v-show="cardTypeList.closeguzhangzhenduanChartType3" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								故障诊断
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenguzhangzhenduanChartType3')" class="showIcons"
									:class="cardTypeList.hiddenguzhangzhenduanChartType3?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeguzhangzhenduanChartType3')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenguzhangzhenduanChartType3">
							<div id="guzhangzhenduangonglvEchart3" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiangoumai','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiangoumaiChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电购买
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiangoumaiChartType1')" class="showIcons"
									:class="cardTypeList.hiddenyongdiangoumaiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiangoumaiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiangoumaiChartType1">
							<div id="yongdiangoumaidianliangshuliangEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiantongjiChartType1" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiantongjiChartType1')" class="showIcons"
									:class="cardTypeList.hiddenyongdiantongjiChartType1?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiantongjiChartType1')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiantongjiChartType1">
							<div id="yongdiantongjifenquyongdianliangEchart1" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiantongjiChartType2" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiantongjiChartType2')" class="showIcons"
									:class="cardTypeList.hiddenyongdiantongjiChartType2?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiantongjiChartType2')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiantongjiChartType2">
							<div id="yongdiantongjigongdiyongdianliangEchart2" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiantongjiChartType3" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiantongjiChartType3')" class="showIcons"
									:class="cardTypeList.hiddenyongdiantongjiChartType3?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiantongjiChartType3')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiantongjiChartType3">
							<div id="yongdiantongjishebeiyongdianliangEchart3" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiantongjiChartType4" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiantongjiChartType4')" class="showIcons"
									:class="cardTypeList.hiddenyongdiantongjiChartType4?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiantongjiChartType4')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiantongjiChartType4">
							<div id="yongdiantongjigaofengyongdianliangEchart4" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
			<el-collapse-transition v-if="btnAuth('yongdiantongji','首页统计')">
				<el-card v-show="cardTypeList.closeyongdiantongjiChartType5" class="card_view">
					<template #header>
						<div class="index_card_head">
							<div class="card_head_title">
								用电统计
							</div>
							<div class="card_head_right">
								<el-icon @click="cardTypeClick('hiddenyongdiantongjiChartType5')" class="showIcons"
									:class="cardTypeList.hiddenyongdiantongjiChartType5?'showIcons1':''">
									<ArrowUpBold />
								</el-icon>
								<el-icon @click="cardTypeClick('closeyongdiantongjiChartType5')" class="closeIcons">
									<CloseBold />
								</el-icon>
							</div>
						</div>
					</template>
					<el-collapse-transition>
						<div class="card_item" v-show="cardTypeList.hiddenyongdiantongjiChartType5">
							<div id="yongdiantongjiyongdianzongliangEchart5" style="width: 100%;height: 400px;"></div>
						</div>
					</el-collapse-transition>
				</el-card>
			</el-collapse-transition>
		</div>
	</div>
</template>

<script setup>
	import {
		inject,
		nextTick,
		ref,
		getCurrentInstance
	} from 'vue';
	const context = getCurrentInstance()?.appContext.config.globalProperties;
	const projectName = context.$project.projectName
	const countTypeList = ref({
	})
	const getCountList=()=>{
		countTypeList.value.closeguzhangzhenduanCountType = true
		countTypeList.value.hiddenguzhangzhenduanCountType = true
		if(btnAuth('guzhangzhenduan','首页总数')){
			getguzhangzhenduanCount()
		}
		countTypeList.value.closeyongdiangoumaiCountType = true
		countTypeList.value.hiddenyongdiangoumaiCountType = true
		if(btnAuth('yongdiangoumai','首页总数')){
			getyongdiangoumaiCount()
		}
		countTypeList.value.closeyongdiantongjiCountType = true
		countTypeList.value.hiddenyongdiantongjiCountType = true
		if(btnAuth('yongdiantongji','首页总数')){
			getyongdiantongjiCount()
		}
	}
	const guzhangzhenduanCount = ref(0)
	const getguzhangzhenduanCount = () => {
		context?.$http({
			url:'guzhangzhenduan/count',
			method: 'get'
		}).then(res=>{
			guzhangzhenduanCount.value = res.data.data
		})
	}
	const yongdiangoumaiCount = ref(0)
	const getyongdiangoumaiCount = () => {
		context?.$http({
			url:'yongdiangoumai/count',
			method: 'get'
		}).then(res=>{
			yongdiangoumaiCount.value = res.data.data
		})
	}
	const yongdiantongjiCount = ref(0)
	const getyongdiantongjiCount = () => {
		context?.$http({
			url:'yongdiantongji/count',
			method: 'get'
		}).then(res=>{
			yongdiantongjiCount.value = res.data.data
		})
	}
	const countTypeClick = (e) => {
		countTypeList.value[e] = !countTypeList.value[e]
	}
	const init=()=>{
		getCountList()
		getCardList()
	}
	//权限验证
	const btnAuth = (e,a)=>{
		return context?.$toolUtil.isAuth(e,a)
	}
	let echarts = inject("echarts")
	const cardTypeClick = (e) =>{
		cardTypeList.value[e] = !cardTypeList.value[e]
		setTimeout(()=>{
			getCardList()
		},1000)
	}
	const cardTypeList = ref({
		closeguzhangzhenduanChartType1: true,
		hiddenguzhangzhenduanChartType1: true,
		closeguzhangzhenduanChartType2: true,
		hiddenguzhangzhenduanChartType2: true,
		closeguzhangzhenduanChartType3: true,
		hiddenguzhangzhenduanChartType3: true,
		closeyongdiangoumaiChartType1: true,
		hiddenyongdiangoumaiChartType1: true,
		closeyongdiantongjiChartType1: true,
		hiddenyongdiantongjiChartType1: true,
		closeyongdiantongjiChartType2: true,
		hiddenyongdiantongjiChartType2: true,
		closeyongdiantongjiChartType3: true,
		hiddenyongdiantongjiChartType3: true,
		closeyongdiantongjiChartType4: true,
		hiddenyongdiantongjiChartType4: true,
		closeyongdiantongjiChartType5: true,
		hiddenyongdiantongjiChartType5: true,
	})
	const getCardList = () => {
		if(btnAuth('guzhangzhenduan','首页统计')){
			getguzhangzhenduanChart1()
		}
		if(btnAuth('guzhangzhenduan','首页统计')){
			getguzhangzhenduanChart2()
		}
		if(btnAuth('guzhangzhenduan','首页统计')){
			getguzhangzhenduanChart3()
		}
		if(btnAuth('yongdiangoumai','首页统计')){
			getyongdiangoumaiChart1()
		}
		if(btnAuth('yongdiantongji','首页统计')){
			getyongdiantongjiChart1()
		}
		if(btnAuth('yongdiantongji','首页统计')){
			getyongdiantongjiChart2()
		}
		if(btnAuth('yongdiantongji','首页统计')){
			getyongdiantongjiChart3()
		}
		if(btnAuth('yongdiantongji','首页统计')){
			getyongdiantongjiChart4()
		}
		if(btnAuth('yongdiantongji','首页统计')){
			getyongdiantongjiChart5()
		}
	}
	const getguzhangzhenduanChart1 = () => {
		nextTick(()=>{
			var dianyaEchart1 = echarts.init(document.getElementById("guzhangzhenduandianyaEchart1"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/dianya`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].shebeimingcheng);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].shebeimingcheng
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
                        axisLabel: {
                            rotate: 40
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
				dianyaEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				dianyaEchart1.setOption(option);
				//根据窗口的大小变动图表
				dianyaEchart1.resize();
			})
		})
	}
	const getguzhangzhenduanChart2 = () => {
		nextTick(()=>{
			var dianliuEchart2 = echarts.init(document.getElementById("guzhangzhenduandianliuEchart2"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/dianliu`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].shebeimingcheng);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].shebeimingcheng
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
				dianliuEchart2.clear()
				dianliuEchart2.setOption(option);
				//根据窗口的大小变动图表
				dianliuEchart2.resize();
			})
		})
	}
	const getguzhangzhenduanChart3 = () => {
		nextTick(()=>{
        //  gonglv
			var gonglvEchart3 = echarts.init(document.getElementById("guzhangzhenduangonglvEchart3"),'macarons');
			context?.$http({
				url: `guzhangzhenduan/value/shebeimingcheng/gonglv`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].shebeimingcheng);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].shebeimingcheng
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
				gonglvEchart3.clear()
				gonglvEchart3.setOption(option);
				//根据窗口的大小变动图表
				gonglvEchart3.resize();
			})
		})
	}
	const getyongdiangoumaiChart1 = () => {
		nextTick(()=>{
			var dianliangshuliangEchart1 = echarts.init(document.getElementById("yongdiangoumaidianliangshuliangEchart1"),'macarons');
			context?.$http({
				url: `yongdiangoumai/value/yonghuzhanghao/dianliangshuliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].yonghuzhanghao);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].yonghuzhanghao
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '用户购电分析统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        data: xAxis,
                        axisLabel: {
                            rotate: 40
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
				dianliangshuliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				dianliangshuliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				dianliangshuliangEchart1.resize();
			})
		})
	}
	const getyongdiantongjiChart1 = () => {
		nextTick(()=>{
			var fenquyongdianliangEchart1 = echarts.init(document.getElementById("yongdiantongjifenquyongdianliangEchart1"),'macarons');
			context?.$http({
				url: `yongdiantongji/value/riqi/fenquyongdianliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].riqi);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].riqi
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '分区用电统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        data: xAxis,
                        axisLabel: {
                            rotate: 40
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
				fenquyongdianliangEchart1.clear()
				// 使用刚指定的配置项和数据显示图表。
				fenquyongdianliangEchart1.setOption(option);
				//根据窗口的大小变动图表
				fenquyongdianliangEchart1.resize();
			})
		})
	}
	const getyongdiantongjiChart2 = () => {
		nextTick(()=>{
			var gongdiyongdianliangEchart2 = echarts.init(document.getElementById("yongdiantongjigongdiyongdianliangEchart2"),'macarons');
			context?.$http({
				url: `yongdiantongji/value/riqi/gongdiyongdianliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].riqi);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].riqi
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '工地用电统计',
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
				gongdiyongdianliangEchart2.clear()
				gongdiyongdianliangEchart2.setOption(option);
				//根据窗口的大小变动图表
				gongdiyongdianliangEchart2.resize();
			})
		})
	}
	const getyongdiantongjiChart3 = () => {
		nextTick(()=>{
        //  shebeiyongdianliang
			var shebeiyongdianliangEchart3 = echarts.init(document.getElementById("yongdiantongjishebeiyongdianliangEchart3"),'macarons');
			context?.$http({
				url: `yongdiantongji/value/riqi/shebeiyongdianliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].riqi);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].riqi
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '设备用电统计',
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
				shebeiyongdianliangEchart3.clear()
				shebeiyongdianliangEchart3.setOption(option);
				//根据窗口的大小变动图表
				shebeiyongdianliangEchart3.resize();
			})
		})
	}
	const getyongdiantongjiChart4 = () => {
		nextTick(()=>{
        //  gaofengyongdianliang
			var gaofengyongdianliangEchart4 = echarts.init(document.getElementById("yongdiantongjigaofengyongdianliangEchart4"),'macarons');
			context?.$http({
				url: `yongdiantongji/value/riqi/gaofengyongdianliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].riqi);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].riqi
				    })
				}
				var option = {};
				option = {
				    title: {
				        text: '高峰用电统计',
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
				gaofengyongdianliangEchart4.clear()
				gaofengyongdianliangEchart4.setOption(option);
				//根据窗口的大小变动图表
				gaofengyongdianliangEchart4.resize();
			})
		})
	}
	const getyongdiantongjiChart5 = () => {
		nextTick(()=>{
        //  yongdianzongliang
			var yongdianzongliangEchart5 = echarts.init(document.getElementById("yongdiantongjiyongdianzongliangEchart5"),'macarons');
			context?.$http({
				url: `yongdiantongji/value/riqi/yongdianzongliang`,
				method: "get",
			}).then(obj=>{
				let res = obj.data.data
				let xAxis = [];
				let yAxis = [];
				let pArray = []
				for(let i=0;i<res.length;i++){
				    xAxis.push(res[i].riqi);
				    yAxis.push(parseFloat((res[i].total)));
				    pArray.push({
				        value: parseFloat((res[i].total)),
				        name: res[i].riqi
				    })
				}
				var option = {};
                option = {
                    title: {
                        text: '用电总量统计',
                        left: 'center'
                    },
                    tooltip: {
                      trigger: 'item',
                      formatter: '{b} : {c}'
                    },
                    xAxis: {
                        type: 'category',
                        data: xAxis,
                        axisLabel: {
                            rotate: 40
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
				yongdianzongliangEchart5.clear()
				yongdianzongliangEchart5.setOption(option);
				//根据窗口的大小变动图表
				yongdianzongliangEchart5.resize();
			})
		})
	}
	init()
</script>
<style lang="scss">
	.projectTitle{
		padding: 0 0 20px;
		font-weight: bold;
		display: flex;
		width: 100%;
		font-size: 30px;
		justify-content: center;
		align-items: center;
		height: 50%;
	}

	.showIcons {
		transition: transform 0.3s;
		margin-right: 10px;
	}

	.showIcons1 {
		transform: rotate(-180deg);
	}
	
	// 总数盒子
	.count_list{
		padding: 0 0 20px;
		display: flex;
		width: 100%;
		justify-content: center;
		align-items: flex-start;
		flex-wrap: wrap;
		// 总数card
		.card_view {
			border: 1px solid #e4e7ed;
			box-shadow: 0px 0px 12px rgba(0,0,0,.12);
			padding: 0 0 50px;
			margin: 0 10px 10px;
			flex: 1;
			background: rgba(0,123,213,1);
			width: 100%;
			position: relative;
			box-sizing: border-box;
			height: auto;
			// card头部
			.el-card__header {
				border: 1px solid #e4e7ed;
				padding: 10px;
				left: 0;
				bottom: 0;
				width: 100%;
				border-width: 1px 0 0;
				position: absolute;
				// 头部盒子
				.index_card_head {
					display: flex;
					width: 100%;
					justify-content: space-between;
					align-items: center;
					// 标题
					.card_head_title {
						color: #fff;
						font-size: 14px;
					}
					// 按钮盒子
					.card_head_right {
						display: flex;
						align-items: center;
						// 按钮
						.el-icon {
							cursor: pointer;
							color: #fff;
							font-size: 20px;
						}
					}
				}
			}
			// body
			.el-card__body {
				padding: 0;
				// body盒子
				.count_item{
					padding: 30px;
					display: flex;
					align-items: center;
					text-align: center;
					// 总数标题
					.count_title{
						padding: 0 10px 0 0;
						color: #fff;
						font-weight: bold;
						font-size: 20px;
						line-height: 3;
					}
					// 总数数字
					.count_num{
						color: #fff;
						font-weight: bold;
						font-size: 24px;
						line-height: 3;
					}
				}
			}
		}
	}
	// 首页盒子
	.home_view {
		padding: 30px 0;
	}
	// 统计图盒子
	.card_list {
		padding: 0 0 20px;
		display: flex;
		width: 100%;
		flex-wrap: wrap;
		// 统计图card
		.card_view {
			border: 0px solid #e4e7ed;
			box-shadow: none;
			margin: 0 10px 20px;
			background: #fff;
			width: 32%;
			box-sizing: border-box;
			height: auto;
			// 头部
			.el-card__header {
				border: 1px solid #e4e7ed;
				display: none;
				width: 100%;
				border-width: 0 0 1px;
				// 头部盒子
				.index_card_head {
					display: flex;
					width: 100%;
					justify-content: space-between;
					align-items: center;
					// 标题
					.card_head_title {
						color: #f00;
						font-size: 14px;
					}
					// 按钮盒子
					.card_head_right {
						display: flex;
						align-items: center;
						// 按钮
						.el-icon{
							cursor: pointer;
							color: #aaa;
							font-size: 20px;
						}
					}
				}
			}
			// body
			.el-card__body {
				padding: 0;
				width: 100%;
				// body盒子
				.card_item{
					padding: 30px;
					text-align: center;
				}
			}
		}
	}
</style>

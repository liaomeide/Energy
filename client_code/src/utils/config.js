const config = {
    get() {
        return {
            url : process.env.VUE_APP_BASE_API_URL + process.env.VUE_APP_BASE_API + '/',
            name: process.env.VUE_APP_BASE_API,
			menuList:[
				{
					name: '数据采集管理',
					icon: 'icon-common14',
					child:[
						{
							name:'数据监测',
							url:'/index/shujujianceList'
						},
						{
							name:'故障诊断',
							url:'/index/guzhangzhenduanList'
						},
						{
							name:'故障预警',
							url:'/index/guzhangyujingList'
						},
						{
							name:'数据采集',
							url:'/index/shujucaijiList'
						},
						{
							name:'故障维修',
							url:'/index/guzhangweixiuList'
						},
					]
				},
				// {
				// 	name: '用户管理',
				// 	icon: 'icon-user4',
				// 	child:[
				// 		{
				// 			name:'用户',
				// 			url:'/index/yonghuList'
				// 		},
				// 	]
				// },
				{
					name: '电量信息管理',
					icon: 'icon-common24',
					child:[
						{
							name:'电量信息管理',
							url:'/index/dianliangxinxiList'
						}
					]
				},
				{
					name: '运维人员管理',
					icon: 'icon-user2',
					child:[
						{
							name:'运维人员',
							url:'/index/yunweirenyuanList'
						},
					]
				},
				// {
				// 	name: '管理员管理',
				// 	icon: 'icon-common49',
				// 	child:[
				// 		{
				// 			name:'轮播图',
				// 			url:'/index/configList'
				// 		},
				// 		{
				// 			name:'公告信息',
				// 			url:'/index/newsList'
				// 		},
				// 	]
				// },
				// {
				// 	name: '用电统计管理',
				// 	icon: 'icon-common25',
				// 	child:[
				// 		{
				// 			name:'用电统计',
				// 			url:'/index/yongdiantongjiList'
				// 		},
				// 	]
				// },
			]
        }
    },
    getProjectName(){
        return {
            projectName: "智能电网监控系统"
        } 
    }
}
export default config

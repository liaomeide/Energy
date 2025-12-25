	import {
		createRouter,
		createWebHashHistory
	} from 'vue-router'
	import news from '@/views/news/list'
	import dianliangxinxi from '@/views/dianliangxinxi/list'
	import yunweirenyuan from '@/views/yunweirenyuan/list'
	import yongdiantongji from '@/views/yongdiantongji/list'
	import yonghu from '@/views/yonghu/list'
	import guzhangweixiu from '@/views/guzhangweixiu/list'
	import guzhangyujing from '@/views/guzhangyujing/list'
	import shujujiance from '@/views/shujujiance/list'
	import guzhangzhenduan from '@/views/guzhangzhenduan/list'
	import yongdiangoumai from '@/views/yongdiangoumai/list'
	import config from '@/views/config/list'
	import shujucaiji from '@/views/shujucaiji/list'
	import yunweirenyuanRegister from '@/views/yunweirenyuan/register'
	import yunweirenyuanCenter from '@/views/yunweirenyuan/center'

export const routes = [{
		path: '/login',
		name: 'login',
		component: () => import('../views/login.vue')
	},{
		path: '/',
		name: '首页',
		component: () => import('../views/index'),
		children: [{
			path: '/',
			name: '首页',
			component: () => import('../views/HomeView.vue'),
			meta: {
				affix: true
			}
		}, {
			path: '/updatepassword',
			name: '修改密码',
			component: () => import('../views/updatepassword.vue')
		}
		
		,{
			path: '/yunweirenyuanCenter',
			name: '运维人员个人中心',
			component: yunweirenyuanCenter
		}
		,{
			path: '/news',
			name: '公告信息',
			component: news
		}
		,{
			path: '/dianliangxinxi',
			name: '电量信息',
			component: dianliangxinxi
		}
		,{
			path: '/yunweirenyuan',
			name: '运维人员',
			component: yunweirenyuan
		}
		,{
			path: '/yongdiantongji',
			name: '用电统计',
			component: yongdiantongji
		}
		,{
			path: '/yonghu',
			name: '用户',
			component: yonghu
		}
		,{
			path: '/guzhangweixiu',
			name: '故障维修',
			component: guzhangweixiu
		}
		,{
			path: '/guzhangyujing',
			name: '故障预警',
			component: guzhangyujing
		}
		,{
			path: '/shujujiance',
			name: '数据监测',
			component: shujujiance
		}
		,{
			path: '/guzhangzhenduan',
			name: '故障诊断',
			component: guzhangzhenduan
		}
		,{
			path: '/yongdiangoumai',
			name: '用电购买',
			component: yongdiangoumai
		}
		,{
			path: '/config',
			name: '轮播图',
			component: config
		}
		,{
			path: '/shujucaiji',
			name: '数据采集',
			component: shujucaiji
		}
		]
	},
	{
		path: '/yunweirenyuanRegister',
		name: '运维人员注册',
		component: yunweirenyuanRegister
	},
]

const router = createRouter({
	history: createWebHashHistory(process.env.BASE_URL),
	routes
})

export default router

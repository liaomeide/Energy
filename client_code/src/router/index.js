import { createRouter, createWebHashHistory } from 'vue-router'
import index from '../views'
import home from '../views/pages/home.vue'
import login from '../views/pages/login.vue'
import yonghuList from '@/views/pages/yonghu/list'
import yonghuDetail from '@/views/pages/yonghu/formModel'
import yonghuAdd from '@/views/pages/yonghu/formAdd'
import yonghuRegister from '@/views/pages/yonghu/register'
import yonghuCenter from '@/views/pages/yonghu/center'
import yunweirenyuanList from '@/views/pages/yunweirenyuan/list'
import yunweirenyuanDetail from '@/views/pages/yunweirenyuan/formModel'
import yunweirenyuanAdd from '@/views/pages/yunweirenyuan/formAdd'
import shujucaijiList from '@/views/pages/shujucaiji/list'
import shujucaijiDetail from '@/views/pages/shujucaiji/formModel'
import shujucaijiAdd from '@/views/pages/shujucaiji/formAdd'
import shujujianceList from '@/views/pages/shujujiance/list'
import shujujianceDetail from '@/views/pages/shujujiance/formModel'
import shujujianceAdd from '@/views/pages/shujujiance/formAdd'
import guzhangzhenduanList from '@/views/pages/guzhangzhenduan/list'
import guzhangzhenduanDetail from '@/views/pages/guzhangzhenduan/formModel'
import guzhangzhenduanAdd from '@/views/pages/guzhangzhenduan/formAdd'
import guzhangyujingList from '@/views/pages/guzhangyujing/list'
import guzhangyujingDetail from '@/views/pages/guzhangyujing/formModel'
import guzhangyujingAdd from '@/views/pages/guzhangyujing/formAdd'
import guzhangweixiuList from '@/views/pages/guzhangweixiu/list'
import guzhangweixiuDetail from '@/views/pages/guzhangweixiu/formModel'
import guzhangweixiuAdd from '@/views/pages/guzhangweixiu/formAdd'
import dianliangxinxiList from '@/views/pages/dianliangxinxi/list'
import dianliangxinxiDetail from '@/views/pages/dianliangxinxi/formModel'
import dianliangxinxiAdd from '@/views/pages/dianliangxinxi/formAdd'
import yongdiangoumaiList from '@/views/pages/yongdiangoumai/list'
import yongdiangoumaiDetail from '@/views/pages/yongdiangoumai/formModel'
import yongdiangoumaiAdd from '@/views/pages/yongdiangoumai/formAdd'
import newsList from '@/views/pages/news/list'
import yongdiantongjiList from '@/views/pages/yongdiantongji/list'
import yongdiantongjiDetail from '@/views/pages/yongdiantongji/formModel'
import yongdiantongjiAdd from '@/views/pages/yongdiantongji/formAdd'

const routes = [{
		path: '/',
		redirect: '/index/home'
	},
	{
		path: '/index',
		component: index,
		children: [{
			path: 'home',
			component: home
		}
		, {
			path: 'yonghuList',
			component: yonghuList
		}, {
			path: 'yonghuDetail',
			component: yonghuDetail
		}, {
			path: 'yonghuAdd',
			component: yonghuAdd
		}
		, {
			path: 'yonghuCenter',
			component: yonghuCenter
		}
		, {
			path: 'yunweirenyuanList',
			component: yunweirenyuanList
		}, {
			path: 'yunweirenyuanDetail',
			component: yunweirenyuanDetail
		}, {
			path: 'yunweirenyuanAdd',
			component: yunweirenyuanAdd
		}
		, {
			path: 'shujucaijiList',
			component: shujucaijiList
		}, {
			path: 'shujucaijiDetail',
			component: shujucaijiDetail
		}, {
			path: 'shujucaijiAdd',
			component: shujucaijiAdd
		}
		, {
			path: 'shujujianceList',
			component: shujujianceList
		}, {
			path: 'shujujianceDetail',
			component: shujujianceDetail
		}, {
			path: 'shujujianceAdd',
			component: shujujianceAdd
		}
		, {
			path: 'guzhangzhenduanList',
			component: guzhangzhenduanList
		}, {
			path: 'guzhangzhenduanDetail',
			component: guzhangzhenduanDetail
		}, {
			path: 'guzhangzhenduanAdd',
			component: guzhangzhenduanAdd
		}
		, {
			path: 'guzhangyujingList',
			component: guzhangyujingList
		}, {
			path: 'guzhangyujingDetail',
			component: guzhangyujingDetail
		}, {
			path: 'guzhangyujingAdd',
			component: guzhangyujingAdd
		}
		, {
			path: 'guzhangweixiuList',
			component: guzhangweixiuList
		}, {
			path: 'guzhangweixiuDetail',
			component: guzhangweixiuDetail
		}, {
			path: 'guzhangweixiuAdd',
			component: guzhangweixiuAdd
		}
		, {
			path: 'dianliangxinxiList',
			component: dianliangxinxiList
		}, {
			path: 'dianliangxinxiDetail',
			component: dianliangxinxiDetail
		}, {
			path: 'dianliangxinxiAdd',
			component: dianliangxinxiAdd
		}
		, {
			path: 'yongdiangoumaiList',
			component: yongdiangoumaiList
		}, {
			path: 'yongdiangoumaiDetail',
			component: yongdiangoumaiDetail
		}, {
			path: 'yongdiangoumaiAdd',
			component: yongdiangoumaiAdd
		}
		, {
			path: 'newsList',
			component: newsList
		}
		, {
			path: 'yongdiantongjiList',
			component: yongdiantongjiList
		}, {
			path: 'yongdiantongjiDetail',
			component: yongdiantongjiDetail
		}, {
			path: 'yongdiantongjiAdd',
			component: yongdiantongjiAdd
		}
		]
	},
	{
		path: '/login',
		component: login
	}
	,{
		path: '/yonghuRegister',
		component: yonghuRegister
	}
]

const router = createRouter({
  history: createWebHashHistory(process.env.BASE_URL),
  routes
})

export default router

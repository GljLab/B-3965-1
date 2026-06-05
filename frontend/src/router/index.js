import { createRouter, createWebHistory } from 'vue-router'

const routes = [
    {
        path: '/login',
        name: 'Login',
        component: () => import('@/views/login/index.vue'),
        meta: { title: '登录 - MT5 管理系统' }
    },
    {
        path: '/',
        component: () => import('../views/Layout.vue'),
        redirect: '/user/list',
        children: [
            // 用户管理
            { path: '/user/list', component: () => import('../views/user/UserList.vue'), meta: { title: '用户列表', requiresAuth: true } },
            { path: '/user/auth', component: () => import('../views/user/auth.vue'), meta: { title: '开户认证', requiresAuth: true } },
            { path: '/user/freeze', component: () => import('../views/user/freeze.vue'), meta: { title: '用户冻结', requiresAuth: true } },
            { path: '/user/bindcard', component: () => import('../views/user/bindcard.vue'), meta: { title: '绑卡申请', requiresAuth: true } },
            { path: '/user/invite', component: () => import('../views/user/invite.vue'), meta: { title: '邀请记录', requiresAuth: true } },

            // 其他模块
            { path: '/finance', component: () => import('../views/finance/index.vue'), meta: { title: '财务总览', requiresAuth: true } },
            { path: '/finance/fund-flow', component: () => import('../views/fundFlow/index.vue'), meta: { title: '资金流水', requiresAuth: true } },
            { path: '/trade', component: () => import('../views/trade/index.vue'), meta: { title: '交易管理', requiresAuth: true } },
            { path: '/agent', component: () => import('../views/agent/index.vue'), meta: { title: '代理管理', requiresAuth: true } },
            { path: '/settlement', component: () => import('../views/settlement/index.vue'), meta: { title: '结算管理', requiresAuth: true } },
            { path: '/marketing', component: () => import('../views/marketing/index.vue'), meta: { title: '营销管理', requiresAuth: true } },
            { path: '/banner', component: () => import('../views/banner/index.vue'), meta: { title: 'Banner管理', requiresAuth: true } },
            { path: '/menu', component: () => import('../views/menu/index.vue'), meta: { title: '菜单管理', requiresAuth: true } },
            { path: '/permission', component: () => import('../views/permission/index.vue'), meta: { title: '权限管控', requiresAuth: true } },
            { path: '/role', component: () => import('../views/role/index.vue'), meta: { title: '角色管理', requiresAuth: true } },
            { path: '/system', component: () => import('../views/system/index.vue'), meta: { title: '系统配置', requiresAuth: true } },
        ]
    }
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

// 路由拦截：未登录则跳转到 /login
router.beforeEach((to, from, next) => {
    // 动态更名页面标题
    if (to.meta.title) {
        document.title = to.meta.title
    }

    const token = localStorage.getItem('token')

    // 如果要去登录页，且已登录，直接跳后台首页
    if (to.path === '/login' && token) {
        return next('/')
    }

    // 配置了需要鉴权的路由，且没有 token，则打回到 login
    if (to.matched.some(record => record.meta.requiresAuth)) {
        if (!token) {
            return next('/login')
        }
    }

    next()
})

export default router

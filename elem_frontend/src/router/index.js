import { createRouter, createWebHistory } from 'vue-router';
import Login from '@/view/login.vue';
import Register from '@/view/register.vue';
import Index from '@/view/index.vue';
import BusinessList from "@/view/BusinessList.vue";
import OrderList from "@/view/OrderList.vue";
import BusinessInfo from "@/view/BusinessInfo.vue";
import Oder from "@/view/oder.vue";
import Payment from "@/view/payment.vue";
const routes = [
    {
        path: '/login',
        name: 'Login',
        component: Login
    },
    {
        path: '/register',
        name: 'Register',
        component: Register
    },
    {
        path: '/index',
        name: 'Index',
        component: Index
    },
    {
        path: '/BusinessList',
        name: 'BusinessList',
        component: BusinessList
    },
    {
        path: '/OrderList',
        name: 'OrderList',
        component: OrderList
    },
    {
        path: '/business/detail/:businessId', 
        name: 'BusinessInfo',
        component: BusinessInfo,
        props: true // 开启props传参，方便组件接收businessId
    },
    {
        path: '/Order',
        name: 'Order',
        component: Oder
    },
    {
        path: '/Payment',
        name: 'Payment',
        component: Payment
    },
    {
        path: '/',
        redirect: '/login' // 默认重定向到登录页
    },
    {
        path: '/Address',
        name: 'Address',
        component: () => import('@/view/Address.vue'),
        meta: { requireAuth: true }
    },
    {
        path: '/AddressAdd',
        name: 'AddressAdd',
        component: () => import('@/view/AddressAdd.vue'),
        meta: { requireAuth: true }
    },
    {
        path: '/AddressEdit',
        name: 'AddressEdit',
        component: () => import('@/view/AddressEdit.vue'),
        meta: { requireAuth: true }
    }
];

const router = createRouter({
    history: createWebHistory(),
    routes
});

export default router;
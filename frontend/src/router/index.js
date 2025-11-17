import { createRouter, createWebHistory } from 'vue-router'
import { useAuthStore } from '../stores/auth'

const routes = [
  {
    path: '/login',
    name: 'Login',
    component: () => import('../views/Login.vue'),
    meta: { requiresAuth: false }
  },
  {
    path: '/',
    component: () => import('../layouts/MainLayout.vue'),
    redirect: '/dashboard',
    meta: { requiresAuth: true },
    children: [
      {
        path: 'dashboard',
        name: 'Dashboard',
        component: () => import('../views/Dashboard.vue')
      },
      {
        path: 'stock-in',
        name: 'StockIn',
        component: () => import('../views/StockIn.vue')
      },
      {
        path: 'stock-out',
        name: 'StockOut',
        component: () => import('../views/StockOut.vue')
      },
      {
        path: 'statistics',
        name: 'Statistics',
        component: () => import('../views/Statistics.vue')
      },
      {
        path: 'admin',
        component: () => import('../layouts/AdminLayout.vue'),
        meta: { requiresAdmin: true },
        children: [
          {
            path: 'users',
            name: 'UserManagement',
            component: () => import('../views/admin/UserManagement.vue')
          },
          {
            path: 'suppliers',
            name: 'SupplierManagement',
            component: () => import('../views/admin/SupplierManagement.vue')
          },
          {
            path: 'component-types',
            name: 'ComponentTypeManagement',
            component: () => import('../views/admin/ComponentTypeManagement.vue')
          }
        ]
      }
    ]
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const authStore = useAuthStore()
  
  if (to.meta.requiresAuth && !authStore.isAuthenticated) {
    next('/login')
  } else if (to.meta.requiresAdmin && authStore.user?.role !== 'ADMIN') {
    next('/dashboard')
  } else {
    next()
  }
})

export default router


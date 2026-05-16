<template>
  <div class="flex h-screen bg-gray-50 font-sans antialiased text-gray-900">
    <!-- Sidebar -->
    <div class="w-72 bg-white shadow-2xl flex flex-col z-20">
      <div class="p-8 flex items-center space-x-3 border-b border-gray-100">
        <div class="w-10 h-10 bg-gradient-to-tr from-blue-600 to-indigo-600 rounded-lg flex items-center justify-center shadow-md">
          <span class="text-white font-bold text-xl">H</span>
        </div>
        <h1 class="text-2xl font-extrabold text-gray-800 tracking-tight">HR 智能系统</h1>
      </div>

      <nav class="flex-1 mt-8 px-4 space-y-2">
        <router-link v-for="item in menuItems" :key="item.path" :to="item.path" 
          class="flex items-center px-4 py-3.5 rounded-xl transition-all duration-200 group"
          :class="$route.path.startsWith(item.path) ? 'bg-indigo-50 text-indigo-700 shadow-sm font-semibold' : 'text-gray-500 hover:bg-gray-50 hover:text-gray-900'"
        >
          <span class="flex-shrink-0 w-6 h-6 transition-colors duration-200" 
            :class="$route.path.startsWith(item.path) ? 'text-indigo-600' : 'text-gray-400 group-hover:text-gray-600'">
            <component :is="item.icon" />
          </span>
          <span class="ml-3">{{ item.name }}</span>
          <span v-if="$route.path.startsWith(item.path)" class="ml-auto w-1.5 h-1.5 bg-indigo-600 rounded-full"></span>
        </router-link>
      </nav>

      <div class="p-4 border-t border-gray-100">
        <button @click="handleLogout" class="flex items-center w-full px-4 py-3 text-red-500 hover:bg-red-50 rounded-xl transition-colors duration-200">
          <LogOutIcon class="w-5 h-5 mr-3" />
          <span class="font-medium">退出登录</span>
        </button>
      </div>
    </div>

    <!-- Main Content -->
    <div class="flex-1 flex flex-col overflow-hidden bg-gray-50/50">
      <header class="bg-white/80 backdrop-filter backdrop-blur-md shadow-sm px-8 py-5 flex justify-between items-center z-10 sticky top-0">
        <div>
          <h2 class="text-2xl font-bold text-gray-800">{{ currentRouteName }}</h2>
          <p class="text-xs text-gray-500 mt-1">{{ currentDate }}</p>
        </div>
        <div class="flex items-center space-x-6">
          <div class="flex items-center space-x-3 bg-gray-100 px-4 py-2 rounded-full cursor-pointer hover:bg-gray-200 transition-colors">
            <div class="w-8 h-8 rounded-full bg-gradient-to-r from-blue-500 to-indigo-600 flex items-center justify-center text-white font-bold shadow-md">
              {{ username.substring(0, 1).toUpperCase() }}
            </div>
            <span class="text-sm font-medium text-gray-700">{{ username }}</span>
          </div>
        </div>
      </header>
      <main class="flex-1 overflow-x-hidden overflow-y-auto p-8 relative">
         <!-- Main Content Wrapper with entrance animation -->
         <router-view v-slot="{ Component }">
          <transition name="fade" mode="out-in">
            <component :is="Component" />
          </transition>
        </router-view>
      </main>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'
import { useRouter, useRoute } from 'vue-router'

// Icons (Simple SVGs as components for cleaner code)
const DashboardIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M4 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2V6zM14 6a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2V6zM4 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2H6a2 2 0 01-2-2v-2zM14 16a2 2 0 012-2h2a2 2 0 012 2v2a2 2 0 01-2 2h-2a2 2 0 01-2-2v-2z" /></svg>' }
const UsersIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4.354a4 4 0 110 5.292M15 21H3v-1a6 6 0 0112 0v1zm0 0h6v-1a6 6 0 00-9-5.197M13 7a4 4 0 11-8 0 4 4 0 018 0z" /></svg>' }
const CashIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 8c-1.657 0-3 .895-3 2s1.343 2 3 2 3 .895 3 2-1.343 2-3 2m0-8c1.11 0 2.08.402 2.599 1M12 8V7m0 1v8m0 0v1m0-1c-1.11 0-2.08-.402-2.599-1M21 12a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>' }
const SearchIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" /></svg>' }
const LogOutIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 16l4-4m0 0l-4-4m4 4H7m6 4v1a3 3 0 01-3 3H6a3 3 0 01-3-3V7a3 3 0 013-3h4a3 3 0 013 3v1" /></svg>' }

const router = useRouter()
const route = useRoute()
const username = localStorage.getItem('username') || 'Admin'
const currentDate = new Date().toLocaleDateString('zh-CN', { year: 'numeric', month: 'long', day: 'numeric', weekday: 'long' })

const menuItems = [
  { name: '管理面板', path: '/dashboard', icon: DashboardIcon },
  { name: '员工管理', path: '/employees', icon: UsersIcon },
  { name: '薪酬查询', path: '/salary', icon: CashIcon },
  { name: '背调管理', path: '/background-check', icon: SearchIcon },
]

const currentRouteName = computed(() => {
  const current = menuItems.find(item => route.path.startsWith(item.path))
  return current ? current.name : 'HR 智能系统'
})

const handleLogout = () => {
  localStorage.removeItem('token')
  router.push('/login')
}
</script>

<style>
.fade-enter-active,
.fade-leave-active {
  transition: opacity 0.2s ease;
}

.fade-enter-from,
.fade-leave-to {
  opacity: 0;
}
</style>

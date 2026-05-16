<template>
  <div class="space-y-8">
    <div class="grid grid-cols-1 md:grid-cols-3 gap-8">
      <div v-for="stat in stats" :key="stat.label" class="bg-white p-6 rounded-2xl shadow-lg border border-gray-100 hover:shadow-xl transition-shadow duration-300 relative overflow-hidden group">
        <div class="absolute right-0 top-0 h-32 w-32 bg-gradient-to-br from-indigo-50 to-blue-50 rounded-full blur-2xl transform translate-x-8 -translate-y-8 group-hover:scale-110 transition-transform duration-500"></div>
        <div class="relative z-10">
          <div class="flex items-center justify-between mb-4">
             <div class="p-3 rounded-lg" :class="stat.iconBg">
                <component :is="stat.icon" class="w-6 h-6" :class="stat.iconColor" />
             </div>
             <span class="text-xs font-bold px-2 py-1 rounded-full bg-green-100 text-green-600 flex items-center">
                ↑ {{ stat.change }}
             </span>
          </div>
          <div class="text-sm text-gray-500 font-medium mb-1">{{ stat.label }}</div>
          <div class="text-3xl font-extrabold text-gray-800 tracking-tight">{{ stat.value }}</div>
        </div>
      </div>
    </div>

    <div class="grid grid-cols-1 lg:grid-cols-2 gap-8">
       <!-- Welcome Card -->
       <div class="bg-gradient-to-r from-blue-600 to-indigo-700 rounded-2xl shadow-xl overflow-hidden text-white relative">
          <div class="absolute top-0 right-0 -mt-10 -mr-10 w-64 h-64 bg-white opacity-10 rounded-full blur-3xl"></div>
          <div class="p-8 relative z-10">
             <h3 class="text-2xl font-bold mb-2">欢迎回来, 管理员</h3>
             <p class="text-blue-100 mb-6 max-w-md">HR 智能背调与薪酬查询系统已准备就绪。您可以随时开始管理员工档案或进行背景调查。</p>
             <button @click="router.push('/employees')" class="bg-white text-blue-600 px-6 py-2 rounded-lg font-bold hover:bg-blue-50 transition-colors shadow-md">
                开始工作
             </button>
          </div>
       </div>

       <!-- Quick Actions -->
       <div class="bg-white rounded-2xl shadow-lg border border-gray-100 p-8">
          <h3 class="text-lg font-bold text-gray-800 mb-6">快捷操作</h3>
          <div class="grid grid-cols-2 gap-4">
             <button @click="router.push('/employees')" class="flex items-center p-4 bg-gray-50 rounded-xl hover:bg-blue-50 hover:border-blue-200 border border-transparent transition-all duration-200 group">
                <div class="w-10 h-10 rounded-full bg-blue-100 flex items-center justify-center mr-3 group-hover:bg-blue-200 transition-colors">
                   <svg class="w-5 h-5 text-blue-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M18 9v3m0 0v3m0-3h3m-3 0h-3m-2-5a4 4 0 11-8 0 4 4 0 018 0zM3 20a6 6 0 0112 0v1H3v-1z"></path></svg>
                </div>
                <span class="text-gray-700 font-medium group-hover:text-blue-700">添加员工</span>
             </button>
             <button @click="router.push('/background-check')" class="flex items-center p-4 bg-gray-50 rounded-xl hover:bg-purple-50 hover:border-purple-200 border border-transparent transition-all duration-200 group">
                <div class="w-10 h-10 rounded-full bg-purple-100 flex items-center justify-center mr-3 group-hover:bg-purple-200 transition-colors">
                   <svg class="w-5 h-5 text-purple-600" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
                </div>
                <span class="text-gray-700 font-medium group-hover:text-purple-700">背调查询</span>
             </button>
          </div>
       </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()

const UserGroupIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M17 20h5v-2a3 3 0 00-5.356-1.857M17 20H7m10 0v-2c0-.656-.126-1.283-.356-1.857M7 20H2v-2a3 3 0 015.356-1.857M7 20v-2c0-.656.126-1.283.356-1.857m0 0a5.002 5.002 0 019.288 0M15 7a3 3 0 11-6 0 3 3 0 016 0zm6 3a2 2 0 11-4 0 2 2 0 014 0zM7 10a2 2 0 11-4 0 2 2 0 014 0z" /></svg>' }
const DocumentReportIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 17v-2m3 2v-4m3 4v-6m2 10H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z" /></svg>' }
const CurrencyYenIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 8l3 5m0 0l3-5m-3 5v4m-3-5h6m-6 3h6m6-3a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>' }

const stats = ref([
  { label: '在职员工', value: '158', change: '4%', icon: UserGroupIcon, iconBg: 'bg-blue-100', iconColor: 'text-blue-600' },
  { label: '本月背调', value: '24', change: '12%', icon: DocumentReportIcon, iconBg: 'bg-purple-100', iconColor: 'text-purple-600' },
  { label: '薪酬发放', value: '¥1,204,000', change: '2.5%', icon: CurrencyYenIcon, iconBg: 'bg-green-100', iconColor: 'text-green-600' },
])
</script>

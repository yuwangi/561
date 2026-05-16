<template>
  <div class="space-y-8">
    <!-- Search Header -->
    <div class="bg-white p-8 rounded-2xl shadow-lg border border-gray-100 relative overflow-hidden">
      <div class="absolute top-0 right-0 w-64 h-64 bg-purple-50 rounded-full blur-3xl -mr-32 -mt-32 pointer-events-none"></div>
      
      <div class="flex flex-col md:flex-row items-end gap-6 relative z-10">
        <div class="flex-1 w-full">
          <label class="block text-sm font-semibold text-gray-700 mb-2">选择背调对象</label>
          <select v-model="selectedEmployeeId" class="block w-full pl-4 pr-10 py-3 border-gray-200 focus:outline-none focus:ring-2 focus:ring-purple-500 focus:border-purple-500 rounded-xl shadow-sm transition-shadow">
            <option value="">请从员工列表中选择...</option>
            <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }}</option>
          </select>
        </div>
        <button @click="fetchChecks" :disabled="!selectedEmployeeId" class="w-full md:w-auto px-8 py-3 bg-gradient-to-r from-purple-600 to-indigo-600 text-white font-bold rounded-xl shadow-md hover:shadow-xl hover:from-purple-700 hover:to-indigo-700 transition-all duration-200 disabled:opacity-50">
          生成报告
        </button>
      </div>
    </div>

    <!-- Timeline/Cards -->
    <div v-if="checks.length > 0" class="space-y-8">
      <div v-for="check in checks" :key="check.id" class="bg-white rounded-2xl shadow-lg border border-gray-100 overflow-hidden relative group hover:shadow-2xl transition-all duration-300">
        <!-- Status Bar -->
        <div class="h-2 w-full" :class="check.status === 'PASSED' ? 'bg-gradient-to-r from-green-400 to-emerald-500' : 'bg-gradient-to-r from-red-400 to-rose-500'"></div>
        
        <div class="p-8">
          <div class="flex flex-col md:flex-row justify-between items-start md:items-center mb-8">
            <div class="flex items-center space-x-4">
              <div class="p-3 rounded-full" :class="check.status === 'PASSED' ? 'bg-green-100 text-green-600' : 'bg-red-100 text-red-600'">
                <svg v-if="check.status === 'PASSED'" class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
                <svg v-else class="w-8 h-8" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z"></path></svg>
              </div>
              <div>
                <h3 class="text-2xl font-bold text-gray-900">背调综合报告</h3>
                <p class="text-sm text-gray-500 mt-1">生成时间: {{ check.checkDate }}</p>
              </div>
            </div>
            
            <div class="mt-4 md:mt-0 flex items-center space-x-2">
               <span class="text-sm text-gray-500 uppercase tracking-wide font-semibold">综合风险等级</span>
               <span class="px-4 py-1.5 rounded-lg text-sm font-bold border" 
                 :class="check.riskLevel === 'LOW' ? 'bg-green-50 text-green-700 border-green-200' : 'bg-orange-50 text-orange-700 border-orange-200'">
                 {{ check.riskLevel === 'LOW' ? '低风险 / LOW' : '中高风险 / HIGH' }}
               </span>
            </div>
          </div>

          <div class="bg-gray-50 rounded-xl p-6 border border-gray-100">
             <h4 class="text-sm font-bold text-gray-900 uppercase tracking-wider mb-3 flex items-center">
               <svg class="w-4 h-4 mr-2 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12h6m-6 4h6m2 5H7a2 2 0 01-2-2V5a2 2 0 012-2h5.586a1 1 0 01.707.293l5.414 5.414a1 1 0 01.293.707V19a2 2 0 01-2 2z"></path></svg>
               详细说明
             </h4>
             <p class="text-gray-700 leading-relaxed text-lg">{{ check.reportContent }}</p>
          </div>
        </div>
      </div>
    </div>

    <div v-else-if="searched" class="bg-white rounded-2xl p-16 text-center shadow-lg border-2 border-dashed border-gray-100">
       <div class="w-20 h-20 bg-gray-50 rounded-full flex items-center justify-center mx-auto mb-6">
         <svg class="w-10 h-10 text-gray-300" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z"></path></svg>
       </div>
       <h3 class="text-xl font-bold text-gray-900 mb-2">未找到报告</h3>
       <p class="text-gray-500">该员工暂未进行过背景调查，或报告尚未生成。</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api/axios'

const employees = ref([])
const selectedEmployeeId = ref('')
const checks = ref([])
const searched = ref(false)

const fetchEmployees = async () => {
  employees.value = await api.get('/employees')
}

const fetchChecks = async () => {
  if (!selectedEmployeeId.value) return
  checks.value = await api.get(`/background-checks/employee/${selectedEmployeeId.value}`)
  searched.value = true
}

onMounted(fetchEmployees)
</script>

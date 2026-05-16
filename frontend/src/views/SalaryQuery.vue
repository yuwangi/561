<template>
  <div class="space-y-8">
    <!-- Search Section -->
    <div class="bg-white p-8 rounded-2xl shadow-lg border border-gray-100 flex flex-col md:flex-row items-end Space-x-0 md:space-x-6 space-y-4 md:space-y-0 relative overflow-hidden">
      <!-- Decor -->
      <div class="absolute top-0 right-0 w-32 h-32 bg-green-50 rounded-full blur-2xl -mr-16 -mt-16 pointer-events-none"></div>
      
      <div class="flex-1 w-full relative z-10">
        <label class="block text-sm font-semibold text-gray-700 mb-2">选择员工</label>
        <div class="relative">
          <select v-model="selectedEmployeeId" class="block w-full pl-4 pr-10 py-3 text-base border-gray-200 focus:outline-none focus:ring-2 focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm rounded-xl shadow-sm transition-shadow">
            <option value="">请选择查询对象...</option>
            <option v-for="emp in employees" :key="emp.id" :value="emp.id">{{ emp.name }} - {{ emp.department }}</option>
          </select>
        </div>
      </div>
      <button @click="fetchSalaries" :disabled="!selectedEmployeeId" class="w-full md:w-auto px-8 py-3 bg-gradient-to-r from-green-500 to-emerald-600 text-white font-bold rounded-xl shadow-md hover:shadow-xl hover:from-green-600 hover:to-emerald-700 disabled:opacity-50 disabled:cursor-not-allowed transition-all duration-200 transform active:scale-95">
        查询薪酬
      </button>
    </div>

    <!-- Results Section -->
    <div v-if="salaries.length > 0" class="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">
      <div v-for="salary in salaries" :key="salary.id" class="bg-white rounded-2xl shadow-md hover:shadow-xl border border-gray-100 p-6 transition-all duration-300 transform hover:-translate-y-1 group">
        <div class="flex justify-between items-center mb-6">
          <div class="bg-green-50 text-green-700 px-3 py-1 rounded-lg text-sm font-bold">
            {{ salary.salaryMonth }}
          </div>
          <div class="text-gray-400">
             <svg xmlns="http://www.w3.org/2000/svg" class="h-6 w-6 group-hover:text-green-500 transition-colors" fill="none" viewBox="0 0 24 24" stroke="currentColor">
               <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9 12l2 2 4-4m6 2a9 9 0 11-18 0 9 9 0 0118 0z" />
             </svg>
          </div>
        </div>
        
        <div class="space-y-4">
          <div class="flex justify-between items-center pb-2 border-b border-gray-50">
            <span class="text-gray-500 text-sm">基本薪资</span>
            <span class="font-medium text-gray-800">¥{{ salary.basicSalary }}</span>
          </div>
          <div class="flex justify-between items-center pb-2 border-b border-gray-50">
            <span class="text-gray-500 text-sm">绩效奖金</span>
            <span class="font-medium text-gray-800">¥{{ salary.bonus }}</span>
          </div>
          <div class="pt-2 flex justify-between items-center">
            <span class="text-gray-900 font-bold">实发薪资</span>
            <span class="text-2xl font-extrabold text-transparent bg-clip-text bg-gradient-to-r from-green-600 to-emerald-600">
              ¥{{ salary.netSalary }}
            </span>
          </div>
        </div>
      </div>
    </div>
    
    <div v-else-if="searched" class="bg-white rounded-2xl p-12 text-center shadow-lg border-2 border-dashed border-gray-100">
      <div class="w-16 h-16 bg-gray-50 rounded-full flex items-center justify-center mx-auto mb-4">
         <svg class="w-8 h-8 text-gray-400" fill="none" stroke="currentColor" viewBox="0 0 24 24"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M9.172 16.172a4 4 0 015.656 0M9 10h.01M15 10h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z"></path></svg>
      </div>
      <h3 class="text-lg font-medium text-gray-900">暂无数据</h3>
      <p class="text-gray-500 mt-1">未查询到该员工的薪酬发放记录</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import api from '../api/axios'

const employees = ref([])
const selectedEmployeeId = ref('')
const salaries = ref([])
const searched = ref(false)

const fetchEmployees = async () => {
  employees.value = await api.get('/employees')
}

const fetchSalaries = async () => {
  if (!selectedEmployeeId.value) return
  salaries.value = await api.get(`/salaries/employee/${selectedEmployeeId.value}`)
  searched.value = true
}

onMounted(fetchEmployees)
</script>

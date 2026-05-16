<template>
  <div class="space-y-6">
    <div class="flex justify-between items-center bg-white p-4 rounded-xl shadow-sm border border-gray-100">
      <div class="relative max-w-xs w-full">
        <span class="absolute inset-y-0 left-0 pl-3 flex items-center text-gray-400">
          <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5" fill="none" viewBox="0 0 24 24" stroke="currentColor">
            <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M21 21l-6-6m2-5a7 7 0 11-14 0 7 7 0 0114 0z" />
          </svg>
        </span>
        <input v-model="searchQuery" type="text" placeholder="搜索员工..." class="pl-10 w-full border-gray-200 rounded-lg focus:ring-indigo-500 focus:border-indigo-500 transition-shadow duration-200" />
      </div>
      <button @click="openAddModal" class="px-5 py-2.5 bg-gradient-to-r from-blue-600 to-indigo-600 text-white rounded-lg shadow-md hover:shadow-lg hover:from-blue-700 hover:to-indigo-700 transition-all duration-200 flex items-center font-medium">
        <svg xmlns="http://www.w3.org/2000/svg" class="h-5 w-5 mr-2" fill="none" viewBox="0 0 24 24" stroke="currentColor">
          <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 4v16m8-8H4" />
        </svg>
        添加员工
      </button>
    </div>

    <div class="bg-white rounded-2xl shadow-lg border border-gray-100 overflow-hidden">
      <table class="w-full text-left border-collapse">
        <thead>
          <tr class="bg-gray-50/50 text-gray-500 text-xs uppercase tracking-wider font-semibold">
            <th class="px-8 py-5">姓名</th>
            <th class="px-6 py-5">部门</th>
            <th class="px-6 py-5">职位</th>
            <th class="px-6 py-5">入职日期</th>
            <th class="px-8 py-5 text-right">操作</th>
          </tr>
        </thead>
        <tbody class="divide-y divide-gray-100">
          <tr v-for="emp in filteredEmployees" :key="emp.id" class="hover:bg-gray-50/80 transition-colors duration-150 group">
            <td class="px-8 py-5">
              <div class="flex items-center">
                <div class="h-10 w-10 flex-shrink-0 bg-gradient-to-br from-blue-100 to-indigo-100 rounded-full flex items-center justify-center text-indigo-600 font-bold mr-4">
                  {{ emp.name.charAt(0) }}
                </div>
                <div class="font-medium text-gray-900">{{ emp.name }}</div>
              </div>
            </td>
            <td class="px-6 py-5">
              <span class="inline-flex items-center px-2.5 py-0.5 rounded-full text-xs font-medium bg-blue-50 text-blue-800">
                {{ emp.department }}
              </span>
            </td>
            <td class="px-6 py-5 text-sm text-gray-600">{{ emp.position }}</td>
            <td class="px-6 py-5 text-sm text-gray-600">{{ emp.entryDate }}</td>
            <td class="px-8 py-5 text-right space-x-3 opacity-0 group-hover:opacity-100 transition-opacity duration-200">
              <button @click="openEditModal(emp)" class="text-indigo-600 hover:text-indigo-900 font-medium text-sm">编辑</button>
              <button @click="confirmDelete(emp)" class="text-red-500 hover:text-red-700 font-medium text-sm bg-red-50 hover:bg-red-100 px-3 py-1 rounded-md transition-colors">删除</button>
            </td>
          </tr>
          <tr v-if="filteredEmployees.length === 0">
              <td colspan="5" class="px-8 py-10 text-center text-gray-500">
                  没有找到匹配的员工
              </td>
          </tr>
        </tbody>
      </table>
    </div>

    <!-- Edit/Add Modal Overlay -->
    <div v-if="showModal" class="fixed inset-0 z-50 overflow-y-auto" aria-labelledby="modal-title" role="dialog" aria-modal="true">
        <div class="flex items-end justify-center min-h-screen pt-4 px-4 pb-20 text-center sm:block sm:p-0">
            <div class="fixed inset-0 bg-gray-500 bg-opacity-75 transition-opacity" @click="showModal = false" aria-hidden="true"></div>
            <span class="hidden sm:inline-block sm:align-middle sm:h-screen" aria-hidden="true">&#8203;</span>
            <div class="inline-block align-bottom bg-white rounded-2xl text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:align-middle sm:max-w-lg w-full">
                <div class="bg-white px-4 pt-5 pb-4 sm:p-6 sm:pb-4">
                    <div class="sm:flex sm:items-start">
                        <div class="mx-auto flex-shrink-0 flex items-center justify-center h-12 w-12 rounded-full bg-indigo-100 sm:mx-0 sm:h-10 sm:w-10">
                            <svg class="h-6 w-6 text-indigo-600" xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor">
                                <path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M16 7a4 4 0 11-8 0 4 4 0 018 0zM12 14a7 7 0 00-7 7h14a7 7 0 00-7-7z" />
                            </svg>
                        </div>
                        <div class="mt-3 text-center sm:mt-0 sm:ml-4 sm:text-left w-full">
                            <h3 class="text-lg leading-6 font-medium text-gray-900" id="modal-title">
                                {{ isEditMode ? '编辑员工' : '添加新员工' }}
                            </h3>
                            <div class="mt-4 space-y-4">
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">姓名</label>
                                    <input v-model="form.name" type="text" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">身份证号 (必填)</label>
                                    <input v-model="form.idCard" type="text" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">手机号码</label>
                                    <input v-model="form.phone" type="text" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">部门</label>
                                    <input v-model="form.department" type="text" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">职位</label>
                                    <input v-model="form.position" type="text" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                                <div>
                                    <label class="block text-sm font-medium text-gray-700">入职日期</label>
                                    <input v-model="form.entryDate" type="date" class="mt-1 block w-full px-3 py-2 border border-gray-300 rounded-md shadow-sm focus:outline-none focus:ring-indigo-500 focus:border-indigo-500 sm:text-sm">
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                <div class="bg-gray-50 px-4 py-3 sm:px-6 sm:flex sm:flex-row-reverse">
                    <button @click="handleSave" type="button" class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 bg-indigo-600 text-base font-medium text-white hover:bg-indigo-700 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:ml-3 sm:w-auto sm:text-sm">
                        保存
                    </button>
                    <button @click="showModal = false" type="button" class="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:mt-0 sm:ml-3 sm:w-auto sm:text-sm">
                        取消
                    </button>
                </div>
            </div>
        </div>
    </div>

    <!-- Generic Dialog for Confirmation and Alerts -->
    <BaseDialog 
      v-model="dialogConfig.show" 
      :title="dialogConfig.title" 
      :message="dialogConfig.message" 
      :type="dialogConfig.type"
      :confirm-text="dialogConfig.confirmText"
      :cancel-text="dialogConfig.cancelText"
      @confirm="handleDialogConfirm" 
    />
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import api from '../api/axios'
import BaseDialog from '../components/BaseDialog.vue'

const employees = ref([])
const searchQuery = ref('')

// Modal state
const showModal = ref(false)
const isEditMode = ref(false)
const form = ref({
    id: null,
    name: '',
    idCard: '',
    phone: '',
    department: '',
    position: '',
    entryDate: ''
})

// Validation for delete action
const selectedEmployeeForDelete = ref(null)

// Generic Dialog State
const dialogConfig = ref({
  show: false,
  title: '',
  message: '',
  type: 'info', // info, success, warning, error, confirm
  confirmText: '确定',
  cancelText: '关闭',
  onConfirm: null 
})

const showDialog = (options) => {
  dialogConfig.value = {
    show: true,
    title: options.title || '提示',
    message: options.message || '',
    type: options.type || 'info',
    confirmText: options.confirmText || '确定',
    cancelText: options.cancelText || '关闭',
    onConfirm: options.onConfirm || null
  }
}

const handleDialogConfirm = () => {
    if (dialogConfig.value.onConfirm) {
        dialogConfig.value.onConfirm()
    } else {
        dialogConfig.value.show = false
    }
}

const filteredEmployees = computed(() => {
    if (!searchQuery.value) return employees.value
    const lowerQuery = searchQuery.value.toLowerCase()
    return employees.value.filter(emp => 
        emp.name.toLowerCase().includes(lowerQuery) ||
        emp.department.toLowerCase().includes(lowerQuery) ||
        emp.position.toLowerCase().includes(lowerQuery)
    )
})

const fetchEmployees = async () => {
  try {
    employees.value = await api.get('/employees')
  } catch (err) {
    console.error(err)
  }
}

const openAddModal = () => {
    isEditMode.value = false
    form.value = { id: null, name: '', idCard: '', phone: '', department: '', position: '', entryDate: '' }
    showModal.value = true
}

const openEditModal = (emp) => {
    isEditMode.value = true
    form.value = { ...emp } // Clone object
    showModal.value = true
}

const handleSave = async () => {
    try {
        if (!form.value.name || !form.value.idCard || !form.value.department || !form.value.position || !form.value.entryDate) {
            showDialog({
                title: '提示',
                message: '请填写所有必填字段（姓名、身份证号、部门、职位、入职日期）',
                type: 'warning'
            })
            return
        }

        if (isEditMode.value) {
            await api.put(`/employees/${form.value.id}`, form.value)
        } else {
            await api.post('/employees', form.value)
        }
        showModal.value = false
        fetchEmployees()
        showDialog({
            title: '成功',
            message: '保存成功',
            type: 'success'
        })
    } catch (err) {
        showDialog({
            title: '错误',
            message: '保存失败：' + (err.response?.data?.error || err.message),
            type: 'error'
        })
    }
}

const confirmDelete = (emp) => {
    selectedEmployeeForDelete.value = emp
    showDialog({
        title: '确认删除',
        message: `确定要删除员工 ${emp.name} 吗？此操作不可撤销。`,
        type: 'confirm',
        confirmText: '确认删除',
        cancelText: '取消',
        onConfirm: executeDelete
    })
}

const executeDelete = async () => {
  try {
    await api.delete(`/employees/${selectedEmployeeForDelete.value.id}`)
    dialogConfig.value.show = false // Close dialog manually after async action
    fetchEmployees()
    showDialog({
        title: '成功',
        message: '删除成功',
        type: 'success'
    })
  } catch (err) {
    dialogConfig.value.show = false
    setTimeout(() => {
         showDialog({
            title: '错误',
            message: '删除失败',
            type: 'error'
        })
    }, 300)
  }
}

onMounted(fetchEmployees)
</script>

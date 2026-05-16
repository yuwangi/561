<template>
  <div v-if="modelValue" class="fixed inset-0 z-50 overflow-y-auto" @click="handleOverlayClick">
    <div class="flex items-center justify-center min-h-screen p-4 text-center sm:p-0">
      <div class="fixed inset-0 bg-gray-500 bg-opacity-75 transition-opacity"></div>

      <!-- Modal Panel -->
      <div class="relative bg-white rounded-lg text-left overflow-hidden shadow-xl transform transition-all sm:my-8 sm:max-w-lg w-full flex flex-col items-center p-6" @click.stop>
        
        <!-- Icon -->
        <div class="mx-auto flex items-center justify-center h-12 w-12 rounded-full mb-4" :class="iconBgClass">
          <component :is="iconComponent" class="h-6 w-6" :class="iconColorClass" />
        </div>

        <!-- Content -->
        <h3 class="text-lg leading-6 font-medium text-gray-900 mb-2">{{ title }}</h3>
        <p class="text-sm text-gray-500 text-center mb-6">
          {{ message }}
        </p>

        <!-- Buttons -->
        <div class="w-full sm:flex sm:flex-row-reverse sm:gap-3">
          <button v-if="type === 'confirm'" @click="$emit('confirm')" type="button" class="w-full inline-flex justify-center rounded-md border border-transparent shadow-sm px-4 py-2 text-base font-medium text-white focus:outline-none focus:ring-2 focus:ring-offset-2 sm:w-auto sm:text-sm transition-colors" :class="confirmButtonClass">
            {{ confirmText }}
          </button>
          <button @click="$emit('update:modelValue', false)" type="button" class="mt-3 w-full inline-flex justify-center rounded-md border border-gray-300 shadow-sm px-4 py-2 bg-white text-base font-medium text-gray-700 hover:bg-gray-50 focus:outline-none focus:ring-2 focus:ring-offset-2 focus:ring-indigo-500 sm:mt-0 sm:w-auto sm:text-sm">
            {{ cancelText }}
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  modelValue: Boolean,
  title: { type: String, default: '提示' },
  message: String,
  type: {
    type: String,
    default: 'info', // info, success, warning, error, confirm
    validator: (value) => ['info', 'success', 'warning', 'error', 'confirm'].includes(value)
  },
  confirmText: { type: String, default: '确定' },
  cancelText: { type: String, default: '关闭' }
})

const emit = defineEmits(['update:modelValue', 'confirm'])

const handleOverlayClick = () => {
    // Optional: prevent closing on backdrop click if needed, currently allows it
    emit('update:modelValue', false)
}

// Icons
const CheckIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M5 13l4 4L19 7" /></svg>' }
const ExclamationIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M12 9v2m0 4h.01m-6.938 4h13.856c1.54 0 2.502-1.667 1.732-3L13.732 4c-.77-1.333-2.694-1.333-3.464 0L3.34 16c-.77 1.333.192 3 1.732 3z" /></svg>' }
const InfoIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M13 16h-1v-4h-1m1-4h.01M21 12a9 9 0 11-18 0 9 9 0 0118 0z" /></svg>' }
const XIcon = { template: '<svg xmlns="http://www.w3.org/2000/svg" fill="none" viewBox="0 0 24 24" stroke="currentColor"><path stroke-linecap="round" stroke-linejoin="round" stroke-width="2" d="M6 18L18 6M6 6l12 12" /></svg>' }

const iconComponent = computed(() => {
  switch (props.type) {
    case 'success': return CheckIcon
    case 'error': return XIcon
    case 'confirm': return ExclamationIcon
    case 'warning': return ExclamationIcon
    default: return InfoIcon
  }
})

const iconBgClass = computed(() => {
  switch (props.type) {
    case 'success': return 'bg-green-100'
    case 'error': return 'bg-red-100'
    case 'confirm': return 'bg-red-100'
    case 'warning': return 'bg-yellow-100'
    default: return 'bg-blue-100'
  }
})

const iconColorClass = computed(() => {
  switch (props.type) {
    case 'success': return 'text-green-600'
    case 'error': return 'text-red-600'
    case 'confirm': return 'text-red-600'
    case 'warning': return 'text-yellow-600'
    default: return 'text-blue-600'
  }
})

const confirmButtonClass = computed(() => {
    return props.type === 'confirm' ? 'bg-red-600 hover:bg-red-700' : 'bg-indigo-600 hover:bg-indigo-700'
})
</script>

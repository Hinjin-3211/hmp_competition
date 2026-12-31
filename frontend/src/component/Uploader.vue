<script setup lang="ts">
import { computed } from 'vue'
import { useUserStore } from '../stores/user';

const props = withDefaults(
    defineProps<{
        action: string
        accept?: string
        data?: Record<string, any>
        tips?: string
    }>(),
    {
        accept: '.md, .txt',
        data: () => ({}),
        tips: ''
    }
)

const emit = defineEmits<{
    (e: 'success', response: any): void
    (e: 'fail', info: any): void
}>()

const userStore = useUserStore()

const fullAction = computed(() => {
    const base = import.meta.env.VITE_APP_BASE_API || 'http://localhost:8080/api'
    return props.action.startsWith('http') ? props.action : `${base}${props.action}`
})

// 写死的公共配置
const headers = computed(() => ({
    Authorization: `Bearer ${userStore.getToken}`
}))
</script>

<template>
    <t-upload :action="fullAction" :accept="accept" :data="data" theme="file" :multiple="false" :headers="headers"
        :tips="tips" @success="(ctx: any) => emit('success', ctx.response)" @fail="(info: any) => emit('fail', info)" />
</template>
<script setup lang="ts">
import { onMounted } from 'vue';
import { useRouter } from 'vue-router';
const router = useRouter()
onMounted(() => {
    router.push({ name: "home" })
})
const onChangeMenuItem = (value: number): void => {
    console.log(value);
    switch (value) {
        case 0:
            router.push({ name: "home" })
            break
        case 1:
            router.push({ name: "dataset" })
            break
        default:
            router.push({ name: "menuTest" })
            break
    }
}
</script>
<template>
    <t-layout style="height: 100vh;">
        <t-header>header</t-header>
        <t-layout>
            <t-aside>
                <t-menu theme="dark" @change="onChangeMenuItem">
                    <t-menu-item :value="0">
                        <template #icon>
                            <t-icon name="home"></t-icon>
                        </template>
                        首页
                    </t-menu-item>
                    <t-menu-item :value="1">
                        <template #icon>
                            <t-icon name="file"></t-icon>
                        </template>
                        数据集
                    </t-menu-item>
                </t-menu>
            </t-aside>
            <t-content>
                <router-view></router-view>
            </t-content>
        </t-layout>
    </t-layout>
</template>
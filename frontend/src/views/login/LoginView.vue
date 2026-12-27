<script setup lang="ts">
import { ref } from 'vue';
import { login } from '../../service/loginService';
import { useRouter } from 'vue-router';

const name = ref("");
const password = ref("")
const router = useRouter()

const onLogin = async () => {
    if (name.value == "") return
    if (password.value == "") return
    const result = await login({ name: name.value, password: password.value })
    if (result.code != 200) {
        //TODO: 登录失败逻辑
    }
    router.push({ name: "main" })
}
const onRegister = () => {
    router.push({ name: "register" })
}
</script>
<template>
    <t-layout>
        <t-aside style="width: 66%;height: 100vh">
            <img src="../../assets/login_background.webp" alt="" style="width: 100%;
    height: 100%;
    object-fit: cover;">
        </t-aside>
        <t-layout style="width: 34%;height: 100vh;">
            <t-space direction="vertical">
                <t-form @submit="onLogin">
                    <t-form-item label="用户名" name="name">
                        <t-input v-model="name"></t-input>
                    </t-form-item>
                    <t-form-item label="密码" name="password">
                        <t-input type="password" v-model="password"></t-input>
                    </t-form-item>
                    <t-button type="submit">登录</t-button>
                </t-form>
                <t-button @click="onRegister" variant="text">没有账号？点击注册</t-button>
            </t-space>
        </t-layout>
    </t-layout>
</template>
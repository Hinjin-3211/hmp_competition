<script setup lang="ts">
import { ref } from 'vue';
import { login } from '../../service/loginService';
import { useRouter } from 'vue-router';
import { errorMessage } from '../../utils/message';
import RegisterView from './RegisterView.vue';

const data = ref({
    name: '',
    password: ''
})
const router = useRouter()

const onLogin = async ({ validateResult, firstError }: any) => {
    console.log(validateResult)
    if (validateResult !== true) {
        errorMessage(firstError || '请检查表单填写');
        return;
    }
    const result = await login(data.value)
    if (result.code != 200) {
        errorMessage(result.message)
        return
    }
    router.push({ name: "main" })
}
const formRule = {
    name: [{
        required: true,
        message: "请输入用户名",
    }],
    password: [{
        required: true,
        message: "请输入密码",
    }],
}
const isShowRegisterView = ref(false)
const onRegister = () => {
    isShowRegisterView.value = true
}
const form = ref()
const onClickLoginButton = () => {
    form.value?.submit();
}
</script>
<template>
    <t-layout>
        <t-aside style="width: 66%;height: 100vh">
            <img src="../../assets/login_background.png" alt="" style="width: 100%;
    height: 100%;
    object-fit: cover;">
        </t-aside>
        <t-layout style="width: 34%;height: 100vh;">
            <t-card style="margin:auto;border-radius: 16px;">
                <t-space align="center" direction="vertical">
                    <div style="height: 0px;"></div>
                    <t-typography-title level="h3" style="margin: 0;">用户登录</t-typography-title>
                    <div style="height: 16px;"></div>
                    <t-form :data="data" ref="form" :rules="formRule" style="align-items: center;" labelAlign="right"
                        @submit="onLogin">
                        <t-form-item label="用户名" name="name">
                            <t-input placeholder="请输入用户名/手机号/邮箱" v-model="data.name"></t-input>
                        </t-form-item>
                        <t-form-item label="密码" name="password">
                            <t-input placeholder="请输入密码" type="password" v-model="data.password"></t-input>
                        </t-form-item>
                    </t-form>
                    <div style="height: 16px;"></div>
                    <t-space style="width: 100%;" align="center" direction="vertical">
                        <t-button size="large" @click="onClickLoginButton"> 登录 </t-button>
                    </t-space>
                    <div style="height: 16px;"></div>
                    <t-button @click="onRegister" variant="text">没有账号？点击注册</t-button>
                    <div style="height: 16px;"></div>
                    <t-dialog header="账号注册" :confirmBtn="null" :cancelBtn="null" v-model:visible="isShowRegisterView">
                        <register-view></register-view>
                    </t-dialog>
                </t-space></t-card>

        </t-layout>
    </t-layout>
</template>
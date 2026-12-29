<script setup lang="ts">
import { ref } from 'vue';
import { register } from '../../service/loginService';
import { errorMessage } from '../../utils/message';
import { useRouter } from 'vue-router';
const router = useRouter()

const formData = ref({
    name: "",
    password: "",
    rePassword: "",
    phone: "",
    email: ""
})

const onRegister = async ({ validateResult, firstError }: any) => {
    console.log(validateResult)
    if (validateResult !== true) {
        errorMessage(firstError || '请检查表单填写');
        return;
    }

    const res = await register({
        name: formData.value.name,
        password: formData.value.password,
        email: formData.value.email,
        phone: formData.value.phone
    });

    if (res.code != 200) {
        errorMessage(res.message);
        return;
    }
    router.push({ name: "login" });
};
const formRule = {
    name: [
        { required: true, message: '姓名必填', },
        { number: false, message: "不可为纯数字", },
        { pattern: /^[^@]+$/, message: '不能包含 @ 字符', type: 'error', },
        { min: 6, message: "用户名过短", },
        { max: 20, message: "用户名过长", }
    ],
    password: [
        { required: true, message: "请输入密码" },
        { min: 6, message: "密码过短", },
        { max: 12, message: "密码过长", },
        { pattern: /^(?=.*[A-Za-z])(?=.*\d).+$/, message: '密码必须同时包含字母和数字', type: 'error', }
    ],
    rePassword: [
        { required: true, message: "请再次确认密码" },
        {
            validator: (val: string) => {
                if (!val) return true;
                return val === formData.value.password;
            },
            message: '两次输入的密码不一致',
            type: 'error',
        }
    ],
    phone: [{ telnumber: true, message: "请输入正确的手机号", },],
    email: [{ email: { ignore_max_length: true }, message: '格式必须为邮箱', type: 'error', },]
}
</script>
<template>
    <t-form :data="formData" :rules="formRule" @submit="onRegister">
        <t-form-item label="用户名" name="name" help="不可为纯数字或带有@字符">
            <t-input placeholder="请输入用户名" v-model="formData.name"></t-input>
        </t-form-item>
        <t-form-item label="密码" name="password" help="长度6-15位，包括数字+字母">
            <t-input placeholder="请输入密码" type="password" v-model="formData.password"></t-input>
        </t-form-item>
        <t-form-item label="确认密码" name="rePassword" help="再次输入密码">
            <t-input placeholder="请再次输入密码" type="password" v-model="formData.rePassword"></t-input>
        </t-form-item>
        <t-form-item label="手机号" name="phone" help="后续可使用手机号登录">
            <t-input placeholder="请输入手机号" v-model="formData.phone"></t-input>
        </t-form-item>
        <t-form-item label="邮箱" name="email" help="后续可使用邮箱登录">
            <t-input placeholder="请输入邮箱" v-model="formData.email"></t-input>
        </t-form-item>
        <t-form-item>
            <t-button type="submit">注册</t-button>
        </t-form-item>
    </t-form>
</template>
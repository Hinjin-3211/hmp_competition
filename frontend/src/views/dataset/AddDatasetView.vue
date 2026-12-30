<script setup lang="ts">
import { ref } from 'vue';
import { errorMessage } from '../../utils/message';
import { addDataset } from '../../service/datasetService';
import { useRouter } from 'vue-router';

const router = useRouter()
const data = ref({
    name: ''
})
const rules = { name: [{ required: true, message: "数据集名称不可为空" }] }
const onSubmit = ({ validateResult, firstError }: any) => {
    if (validateResult !== true) {
        errorMessage(firstError || '请检查表单填写');
        return;
    }
    addDataset(data.value.name).then((r) => {
        if (r.code != 200) {
            errorMessage(r.message)
            return
        }
        router.push({ name: "test" })
    })
}
</script>
<template>
    <t-form :data="data" :rules="rules" @submit="onSubmit">
        <t-form-item name="name" label="数据集名称">
            <t-input v-model="data.name" placeholder="请输入数据集名称"></t-input>
        </t-form-item>
        <t-form-item>
            <t-button type="submit">创建数据集</t-button>
        </t-form-item>
    </t-form>
</template>
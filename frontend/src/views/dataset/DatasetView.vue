<script setup lang="ts">
import { ref, type Ref } from 'vue';
import { getDatasets, type Dataset } from '../../service/datasetService';
import { errorMessage } from '../../utils/message';
import { useUserStore } from '../../stores/user';
import AddDatasetView from './AddDatasetView.vue';
import { useRouter } from 'vue-router';
const router = useRouter()
const userStore = useUserStore()
getDatasets().then((d) => {
    if (d.code != 200)
        errorMessage(d.message)
    datasets.value = d.result ? d.result : []
})
const isShowAddView = ref(false)
const datasets: Ref<Dataset[]> = ref([])
const onDetail = (id: number): void => {
    router.push({
        name: "datasetDetail",
        params: {
            datasetId: id
        }
    })
}

</script>
<template>
    <h1>数据集</h1>
    <t-space>
        <t-card v-for="d in datasets" :key="d.id">
            <div>id: {{ d.id }}</div>
            <div>name: {{ d.name }}</div>
            <div>create time: {{ d.createTime }}</div>
            <div>update time: {{ d.updateTime }}</div>
            <div>operactor: {{ d.operator }}</div>
            <div>status: {{ d.status }}</div>
            <t-button @click="onDetail(d.id)">详情</t-button>
        </t-card>
    </t-space>
    <t-button @click="isShowAddView = true"
        v-if="userStore.authority === 'SUPER_ADMIN' || userStore.authority === 'ADMIN'">添加数据集</t-button>
    <t-dialog header="添加数据集" :confirmBtn="null" :cancelBtn="null" v-model:visible="isShowAddView">
        <add-dataset-view></add-dataset-view>
    </t-dialog>
</template>
<script setup lang="ts">
import { ref, type Ref } from 'vue';
import { getDatasets, type Dataset } from '../../service/datasetService';
import { errorMessage } from '../../utils/message';
import { useUserStore } from '../../stores/user';

const userStore = useUserStore()
getDatasets().then((d) => {
    if (d.code != 200)
        errorMessage(d.message)
    datasets.value = d.result ? d.result : []
})

const datasets: Ref<Dataset[]> = ref([])

</script>
<template>
    <h1>数据集</h1>
    <t-space>
        <t-card v-for="d in datasets" :key="d.id">
            {{ d.id }}
            {{ d.name }}
            {{ d.createTime }}
            {{ d.updateTime }}
            {{ d.operator }}
            {{ d.status }}
        </t-card>
    </t-space>
    <t-button v-if="userStore.authority === 'SUPER_ADMIN' || userStore.authority === 'ADMIN'">添加数据集</t-button>
</template>
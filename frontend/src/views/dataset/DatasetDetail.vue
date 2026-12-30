<script setup lang=ts>
import { useRoute } from 'vue-router';
import { getDatasetDetail, type DatasetDetail } from '../../service/datasetService';
import { ref } from 'vue';
const route = useRoute()
const id: number = Number(route.params.datasetId)
const data = ref<DatasetDetail>()
getDatasetDetail(id).then((d) => {
    if (d.code == 200)
        data.value = d.result
})
</script>
<template>
    <h2>{{ data?.name }}</h2>
</template>
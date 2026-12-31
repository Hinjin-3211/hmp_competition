<script setup lang=ts>
import { useRoute } from 'vue-router';
import { getDatasetDetail, getReadme, type DatasetDetail } from '../../service/datasetService';
import { computed, ref } from 'vue';
import { useUserStore } from '../../stores/user';


import { MdPreview } from 'md-editor-v3'
import 'md-editor-v3/lib/preview.css'   // 只引预览样式，体积更小
import Uploader from '../../component/Uploader.vue';

const readmeContent = ref('')
const route = useRoute()
const id: number = Number(route.params.datasetId)
const data = ref<DatasetDetail>()
getDatasetDetail(id).then(async (d) => {
    if (d.code == 200) {
        data.value = d.result
        readmeContent.value = await getReadme(id)
    }
})
const afterUploadReadme = async () => {
    readmeContent.value = await getReadme(id)
}
</script>
<template>
    <h2>名称{{ data?.name }}</h2>
    <div>创建者{{ data?.operactor }}</div>
    <div>创建时间{{ data?.createTime }}</div>
    <div>更新时间{{ data?.updateTime }}</div>
    <t-space>
        上传帮助文档
        <Uploader :data="{ id: id }" action="/dataset/uploadReadme" accept=".md,.txt" @success="afterUploadReadme"
            @fail="(r) => console.log(r)">
        </Uploader>
        上传训练数据集
        <Uploader :data="{ id: id, isTrain: true }" action="/dataset/uploadTrainDataset" accept=".zip,.7z,.rar"
            @success="(r) => console.log(r)" @fail="(r) => console.log(r)">
        </Uploader>
        上传测试数据集
        <Uploader :data="{ id: id, isTrain: false }" action="/dataset/uploadTrainDataset" accept=".zip,.7z,.rar"
            @success="(r) => console.log(r)" @fail="(r) => console.log(r)">
        </Uploader>
        上传流水线代码
        <t-upload></t-upload>
    </t-space>

    <div v-if="data?.isReadmeExist === 0">
        当前暂无帮助文档
    </div>

    <div v-else>
        <t-card>
            <MdPreview :modelValue="readmeContent" previewTheme="github" codeTheme="atom" />
        </t-card>

    </div>
    <t-card>

    </t-card>


</template>
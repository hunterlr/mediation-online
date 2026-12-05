<template>
    <div>
        <el-tabs value="first">
            <el-tab-pane label="调解申请书" name="first">
                <doc-tjsqs :caseid="caseid"></doc-tjsqs>
            </el-tab-pane>
            <el-tab-pane label="民间纠纷受理调解登记表" lazy>
                <doc-djslb :caseid="caseid"></doc-djslb>
            </el-tab-pane>
            <el-tab-pane label="调查笔录" lazy>
                <doc-dcbl :caseid="caseid"></doc-dcbl>
            </el-tab-pane>
            <el-tab-pane label="调解笔录" lazy>
                <doc-tjbl :caseid="caseid"></doc-tjbl>
            </el-tab-pane>
            <el-tab-pane label="人民调解协议书" lazy>
                <doc-xytjs :caseid="caseid"></doc-xytjs>
            </el-tab-pane>
            <el-tab-pane label="回访记录" lazy>
                <doc-hfjl :caseid="caseid"></doc-hfjl>
            </el-tab-pane>
        </el-tabs>
    </div>
</template>

<script>

    import DOC_DCBL from './document-dcbl'
    import DOC_TJBL from './document-tjbl'
    import DOC_TJSQS from './document-tjsqs'
    import DOC_DJSLB from './document-djslb'
    import DOC_XYTJS from './document-xytjs'
    import DOC_HFJL from './document-hfjl'

    export default {
        props: ['caseid'],
        components: {
            'doc-tjbl': DOC_TJBL,
            'doc-dcbl': DOC_DCBL,
            'doc-tjsqs': DOC_TJSQS,
            'doc-djslb': DOC_DJSLB,
            'doc-xytjs': DOC_XYTJS,
            'doc-hfjl': DOC_HFJL
        },
        data() {
            return {
            };
        },
        methods: {
        },
        created() {
        }
    };
</script>
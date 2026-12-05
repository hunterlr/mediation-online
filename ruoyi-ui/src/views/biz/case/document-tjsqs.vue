<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>调解申请书</h1></div>

        <el-form ref="fitem" :model="fitem" >

            <el-form-item label="申请人与被申请人情况：">
                <br>
                <doc-userinfo :caseid="caseid"></doc-userinfo>
            </el-form-item>

            <el-form-item label="纠纷简要情况：根据（时间、地点、人物、事因）撰写纠纷简要情况">
                <el-input v-model="introduction" type="textarea" rows="6" placeholder="纠纷简要情况" disabled />
            </el-form-item>

            <el-form-item label="申请事项：" prop="appitem" :rules="[{ required:true, message:'申请事项' }]">
                <el-input v-model="fitem.appitem" type="textarea" rows="6" placeholder="申请事项" show-word-limit maxlength="4000"/>
            </el-form-item>

            <el-form-item>
                调解员已将申请人民调解的相关规定告知我，现自愿申请示例市人民调解委员会进行调解。
            </el-form-item>

            <el-row>
                <table style="width: 100%; font-size: 14px;">
                    <tr>
                        <td style="text-align: right;">申请人（签名）：</td>
                        <td style="width: 250px;height: 100px;">
                            <el-image v-if="fitem.applicant" style="width: 138px; height: 100px" :src="fitem.applicant" />
                            <div v-else style="color: grey;">（未签名）</div>
                        </td>
                    </tr>
                    <tr>
                        <td style="text-align: right;">申请日期：</td>
                        <td style="width: 250px;">{{fitem.appdate}}</td>
                    </tr>
                </table>
            </el-row>

            <el-form-item>
                <el-button type="primary" @click="exportForm">导 出</el-button>
                <el-button type="primary" @click="submitForm">保 存</el-button>
                <el-button @click="resetForm">重 置</el-button>
            </el-form-item>
        </el-form>
    </div>
</template>

<script>

    import DOC_USERINF from './document-userinfo'

    import { getMediatebook, updateMediatebook, downMediatebook } from "@/api/biz/mediatebook";
    import { getCase } from "@/api/biz/case";

    export default {
        props: ['caseid'],
        components: {
            'doc-userinfo': DOC_USERINF
        },
        data() {
            return {
                introduction: '',
                fitem: {}
            };
        },
        methods: {
            getCase(id) {
                getCase(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.introduction = result.introduction
                        }
                    }
                });
            },
            getMediatebook(id) {
                getMediatebook(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.fitem = result
                        }
                    }
                });
            },
            exportForm() {
                this.download(`/biz/mediatebook/download/${this.caseid}`, {id:this.caseid}, '调解申请书.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        this.fitem.introduction = this.introduction
                        updateMediatebook(this.fitem).then(response => {
                            this.$modal.msgSuccess("保存成功");
                        });
                    }
                });
            },
            resetForm() {
                this.$refs['fitem'].resetFields();
            }
        },
        created() {
            if(this.caseid) {
                this.getCase(this.caseid)
                this.getMediatebook(this.caseid)
            }
        }
    };

</script>

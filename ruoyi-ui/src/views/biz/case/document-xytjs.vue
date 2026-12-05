<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>人民调解协议书</h1></div>

        <el-form ref="fitem" :model="fitem" >
            <el-form-item style="text-align: right;" prop="sno" :rules="[{ required:true, message:'请输入协议编号' }]">
                <b><span style="color: red;">*</span>编号：</b><el-input v-model="fitem.sno" class="w200" placeholder="协议编号" show-word-limit maxlength="100" />
            </el-form-item>

            <el-form-item>
                <doc-userinfo :caseid="caseid"></doc-userinfo>
            </el-form-item>

            <el-form-item label="纠纷简要情况：根据（时间、地点、人物、事因）撰写纠纷简要情况">
                <el-input v-model="introduction" type="textarea" rows="6" placeholder="纠纷简要情况" disabled />
            </el-form-item>

            <el-form-item label="经调解，自愿达成如下协议：" prop="agreement" :rules="[{ required:true, message:'请输入协议内容' }]">
                <el-input v-model="fitem.agreement" type="textarea" rows="6" placeholder="协议内容" show-word-limit maxlength="4000" />
            </el-form-item>

            <el-row>
                <table style="width: 100%; font-size: 14px;">
                    <tr>
                        <td style="text-align: right;">当事人(签名)：</td>
                        <td style="width: 140px;height: 100px;">
                            <el-image v-for="(item,index) in signlist" style="width: 138px; height: 100px" :src="item.responsign" :key="item.id" />
                            <div v-if="signlist.length==0" style="color: grey;">（未签名）</div>
                        </td>
                        <td style="text-align: right;">调解员(签名)：</td>
                        <td>
                            <el-image v-if="fitem.mediatersign" style="width: 138px; height: 100px" :src="fitem.mediatersign" />
                            <div v-else style="color: grey;">（未签名）</div>
                        </td>
                        <td style="text-align: right;">记录员(签名)：</td>
                        <td>
                            <el-image v-if="fitem.inputorsign" style="width: 138px; height: 100px" :src="fitem.inputorsign" />
                            <div v-else style="color: grey;">（未签名）</div>
                        </td>
                    </tr>
                    <tr>
                        <td style="text-align: right;" colspan="5">签订日期：</td>
                        <td>{{fitem.agreedate}}</td>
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

    import { getAgreement, getSignList, updateAgreement } from "@/api/biz/agreement";
    import { getCase } from "@/api/biz/case";

    export default {
        props: ['caseid'],
        components: {
            'doc-userinfo': DOC_USERINF
        },
        data() {
            return {
                fitem: {},
                signlist: [],
                introduction: ''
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
            getAgreement(id) {
                getAgreement(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.fitem = result
                        }
                    }
                });
            },
            getSignList(id) {
                getSignList(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.signlist = result
                        }
                    }
                });
            },
            exportForm() {
                this.download(`/biz/agreement/download/${this.caseid}`, {id:this.caseid}, '人民调解协议书.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        this.fitem.introduction = this.introduction
                        updateAgreement(this.fitem).then(response => {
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
                this.getSignList(this.caseid)
                this.getAgreement(this.caseid)
            }
        }
    };

</script>

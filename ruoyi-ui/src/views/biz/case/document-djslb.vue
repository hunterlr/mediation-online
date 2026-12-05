<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>民间纠纷受理登记表</h1></div>

        <el-form ref="fitem" :model="fitem">
            <el-row>
                <el-col :span="12">
                    <el-form-item>
                        <span style="font-weight: bold;">纠纷类别：</span>纠纷类别
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item>
                        <span style="font-weight: bold;">编号：</span>编号
                    </el-form-item>
                </el-col>
            </el-row>

            <el-form-item>
                <doc-userinfo :caseid="caseid"></doc-userinfo>
            </el-form-item>

            <el-form-item label="纠纷简要情况：根据（时间、地点、人物、事因）撰写纠纷简要情况">
                <el-input v-model="introduction" type="textarea" rows="6" placeholder="纠纷简要情况" disabled />
            </el-form-item>

            <el-form-item prop="agreedate" :rules="[{ required:false, message:'请选择日期' }]">
                <div style="padding-bottom: 5px;">经调解，于<el-date-picker v-model="fitem.agreedate" type="date" placeholder="请选择日期" class="w150" />日达成如下协议：（调解成功填写达成协议内容）</div>
            </el-form-item>

            <el-form-item prop="agreement" :rules="[{ required:false, message:'请输入调解协议内容' }]">
                <el-input v-model="fitem.agreement" type="textarea" rows="6" placeholder="调解协议内容" show-word-limit maxlength="4000" />
            </el-form-item>

            <el-form-item prop="infordate" :rules="[{ required:false, message:'请选择日期' }]">
                <div style="padding-bottom: 5px;">因调解不成，于<el-date-picker v-model="fitem.infordate" type="date" placeholder="请选择日期" class="w150" />日告知当事人：（调解不成功，则告知当事人通过其他法律途径解决纠纷）</div>
            </el-form-item>

            <el-form-item prop="informed" :rules="[{ required:false, message:'请输入告知内容' }]">
                <el-input v-model="fitem.informed" type="textarea" rows="6" placeholder="告知内容" show-word-limit maxlength="4000" />
            </el-form-item>

            <el-row>
                <table style="width: 100%; font-size: 14px;">
                    <tr>
                        <td style="text-align: right;">登记人（签名）：</td>
                        <td style="width: 250px;height: 100px;">
                            <el-image v-if="fitem.inputor" style="width: 138px; height: 100px" :src="fitem.inputor" />
                            <div v-else style="color: grey;">（未签名）</div>
                        </td>
                    </tr>
                    <tr>
                        <td style="text-align: right;">登记日期：</td>
                        <td style="width: 250px;">{{fitem.inputdate}}</td>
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

    import { getRegistform, updateRegistform, downloadRegistform } from "@/api/biz/registform";
    import DOC_USERINF from './document-userinfo'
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
            getRegistform(id) {
                getRegistform(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.fitem = result
                        }
                    }
                });
            },
            exportForm() {
              this.download(`/biz/registform/download/${this.caseid}`, {id:this.caseid}, '民间纠纷受理登记表.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        this.fitem.introduction = this.introduction
                        updateRegistform(this.fitem).then(response => {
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
                this.getRegistform(this.caseid)
            }
        }
    };
</script>

<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>回访记录</h1></div>

        <el-form ref="fitem" :model="fitem" label-width="120px">
            <el-form-item label="当事人：" prop="parter" :rules="[{ required:true, message:'请输入当事人基本信息' }]">
                <el-input v-model="fitem.parter" placeholder="请输入当事人基本信息" show-word-limit maxlength="100" />
            </el-form-item>

            <el-form-item label="调解协议编号：" prop="sno" :rules="[{ required:true, message:'请输入调解协议编号' }]">
                <el-input v-model="fitem.sno" placeholder="请输入调解协议编号" show-word-limit maxlength="100" />
            </el-form-item>

            <el-form-item label="回访事由：" prop="reason" :rules="[{ required:true, message:'请输入回访事由' }]">
                <el-input v-model="fitem.reason" placeholder="请输入回访事由" show-word-limit maxlength="500" />
            </el-form-item>

            <el-form-item label="回访时间：" prop="dtime" :rules="[{ required:true, message:'请选择回访时间' }]">
                <el-date-picker v-model="fitem.dtime" type="date" placeholder="请选择回访时间"  style="width: 100%;"></el-date-picker>
            </el-form-item>

            <el-form-item label="回访情况：" prop="contents" :rules="[{ required:true, message:'请输入回访情况' }]">
                <el-input v-model="fitem.contents" type="textarea" rows="10" placeholder="请输入回访情况" show-word-limit maxlength="4000" />
            </el-form-item>

            <el-row>
                <table style="width: 100%; font-size: 14px;">
                    <tr>
                        <td style="text-align: right;"> 回访人（签名）：</td>
                        <td style="width: 250px;height: 100px;">
                            <el-image v-if="fitem.visitorsign" style="width: 138px; height: 100px" :src="fitem.visitorsign" />
                            <div v-else style="color: grey;">（未签名）</div>
                        </td>
                    </tr>
                    <tr>
                        <td style="text-align: right;">回访日期：</td>
                        <td style="width: 250px;">{{fitem.visitdate}}</td>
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

    import { getVisitrecord, updateVisitrecord } from "@/api/biz/visitrecord";

    export default {
        props: ['caseid'],
        data() {
            return {
                fitem: {}
            };
        },
        methods: {
            getVisitrecord(id) {
                getVisitrecord(id).then(response => {
                    if (response.code == 200) {
                        const result = response.data
                        if(result) {
                            this.fitem = result
                        }
                    }
                });
            },
            exportForm() {
              this.download(`/biz/visitrecord/download/${this.caseid}`, {id:this.caseid}, '调解申请书.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        updateVisitrecord(this.fitem).then(response => {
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
                this.getVisitrecord(this.caseid)
            }
        }
    };
</script>

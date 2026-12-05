<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>调查笔录</h1></div>

        <el-form ref="fitem" :model="fitem" label-width="100px">
            <el-row>
                <el-col :span="12">
                    <el-form-item label="时间：" prop="dtime" :rules="[{ required:true, message:'请选择时间' }]">
                        <el-date-picker v-model="fitem.dtime" type="date" style="width: 100%;" placeholder="请选择时间"></el-date-picker>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="地点：" prop="address" :rules="[{ required:true, message:'请输入地点' }]">
                        <el-input v-model="fitem.address" placeholder="请输入地点" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="调查人：" prop="investigator" :rules="[{ required:true, message:'请输入调查人' }]">
                        <el-input v-model="fitem.investigator" placeholder="请输入调查人" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="记录人：" prop="inputor" :rules="[{ required:true, message:'请输入记录人' }]">
                        <el-input v-model="fitem.inputor" placeholder="请输入记录人" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-form-item label="参加人：" prop="partors" :rules="[{ required:true, message:'请输入参加人' }]">
                    <el-input v-model="fitem.partors" placeholder="请输入参加人" show-word-limit maxlength="200" />
                </el-form-item>
            </el-row>

            <el-row>
                <el-form-item label="被调查人：" prop="respondentor" :rules="[{ required:true, message:'请输入被调查人' }]">
                    <el-input v-model="fitem.respondentor" placeholder="请输入被调查人" show-word-limit maxlength="100" />
                </el-form-item>
            </el-row>

            <el-row>
                <el-form-item label="调查记录：" prop="contents" :rules="[{ required:true, message:'请输入调查记录' }]">
                    <el-input v-model="fitem.contents" type="textarea" rows="10" placeholder="请输入调查记录" show-word-limit maxlength="4000" />
                </el-form-item>
            </el-row>

            <el-row>
                <table style="width: 100%; font-size: 14px;">
                    <tr>
                        <td style="text-align: right;">被调查人（签名）：</td>
                        <td style="width: 250px;height: 100px;">
                            <el-image v-for="(item,index) in signlist" style="width: 138px; height: 100px" :src="item.responsign" :key="item.id"/>
                            <div v-if="signlist.length==0" style="color: grey;">（未签名）</div>
                        </td>
                    </tr>
                    <tr>
                        <td style="text-align: right;">调查日期：</td>
                        <td style="width: 250px;">{{fitem.respondate}}</td>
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

    import { getInvestrecord, getSignList, updateInvestrecord } from "@/api/biz/investrecord";

    export default {
        props: ['caseid'],
        data() {
            return {
                fitem: {},
                signlist: []
            };
        },
        methods: {
            getInvestrecord(id) {
                getInvestrecord(id).then(response => {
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
              this.download(`/biz/investrecord/download/${this.caseid}`, {id:this.caseid}, '调查笔录.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        updateInvestrecord(this.fitem).then(response => {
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
                this.getSignList(this.caseid)
                this.getInvestrecord(this.caseid)
            }
        }
    };
</script>

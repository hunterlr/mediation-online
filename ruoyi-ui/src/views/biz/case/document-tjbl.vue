<template>
    <div style="padding: 0px 20px;">
        <div style="text-align: center; width: 100%;"><h1>调解笔录</h1></div>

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

            <el-form-item label="当事人：" prop="parter" :rules="[{ required:true, message:'请输入当事人基本信息' }]">
                <el-input v-model="fitem.parter" type="textarea" rows="2" placeholder="请输入当事人基本信息" show-word-limit maxlength="200" />
            </el-form-item>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="调解员：" prop="mediater" :rules="[{ required:true, message:'请输入调解员姓名' }]">
                        <el-input v-model="fitem.mediater" placeholder="请输入调解员姓名" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="记录人：" prop="inputor" :rules="[{ required:true, message:'请输入记录人姓名' }]">
                        <el-input v-model="fitem.inputor" placeholder="请输入记录人姓名" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>


            <el-form-item label="参加人：" prop="partors" :rules="[{ required:true, message:'请输入参加人姓名' }]">
                <el-input v-model="fitem.partors" placeholder="请输入参加人姓名" show-word-limit maxlength="100" />
            </el-form-item>

            <el-form-item label="调解记录：" prop="contents" :rules="[{ required:true, message:'请输入调查记录' }]">
                <el-input v-model="fitem.contents" type="textarea" rows="10" placeholder="请输入调查记录" show-word-limit maxlength="400" />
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
                        <td style="text-align: right;" colspan="5">调解日期：</td>
                        <td>{{fitem.mediatedate}}</td>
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

    import { getMediaterecord, getSignList, updateMediaterecord } from "@/api/biz/mediaterecord";

    export default {
        props: ['caseid'],
        data() {
            return {
                fitem: {},
                signlist: []
            };
        },
        methods: {
            getMediaterecord(id) {
                getMediaterecord(id).then(response => {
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
              this.download(`/biz/mediaterecord/download/${this.caseid}`, {id:this.caseid}, '调解笔录.doc')
            },
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        this.fitem.id = this.caseid
                        this.fitem.caseid = this.caseid
                        updateMediaterecord(this.fitem).then(response => {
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
                this.getMediaterecord(this.caseid)
            }
        }
    };
</script>

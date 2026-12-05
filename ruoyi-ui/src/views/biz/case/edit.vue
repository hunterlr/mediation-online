<template>
    <div class="app-container">
        <!-- 添加或修改案件信息对话框 -->
        <el-form ref="fitem" :model="fitem" label-width="150px">
            <el-divider>案件信息</el-divider>
            <el-row>
                <el-col :span="12">
                    <el-form-item label="案件号" prop="cno">
                        <el-input v-model="fitem.cno" placeholder="保存后自动生成" readonly disabled></el-input>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="受理日期" prop="acceptDate" :rules="[{ required:true, message:'请选择受理日期' }]">
                        <el-date-picker clearable style="width: 100%;" v-model="fitem.acceptDate" type="date"
                        format="yyyy年MM月dd日" value-format="yyyy年MM月dd日" placeholder="请选择受理日期">
                        </el-date-picker>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="所属调委会" prop="committee" :rules="[{ required:true, message:'请选择所属调委会' }]">
                        <el-select v-model="fitem.committee" placeholder="请选择所属调委会" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_committee_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="纠纷类型" prop="disputeType" :rules="[{ required:true, message:'请选择纠纷类型' }]">
                        <el-select v-model="fitem.disputeType" placeholder="请选择纠纷类型" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_dispute_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="案件来源" prop="caseSource" :rules="[{ required:true, message:'请选择案件来源' }]">
                        <el-select v-model="fitem.caseSource" placeholder="请选择案件来源" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_csource_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="案件难度级别" prop="caseLevel" :rules="[{ required:true, message:'请选择案件难度级别' }]">
                        <el-select v-model="fitem.caseLevel" placeholder="请选择案件难度级别" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_clevel_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="调解员" prop="mediatorName" :rules="[{ required:true, message:'请选择调解员' }]">
                        <el-input v-model="fitem.mediatorName" placeholder="请选择调解员" readonly disabled>
                            <el-button slot="append" icon="el-icon-thumb" @click="selectSysUser1('mediator')">选择调解员</el-button>
                        </el-input>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="记录员" prop="inputorName" :rules="[{ required:true, message:'请选择记录员' }]">
                        <el-input v-model="fitem.inputorName" placeholder="请选择记录员" readonly disabled>
                            <el-button slot="append" icon="el-icon-thumb" @click="selectSysUser2('mediator')">选择记录员</el-button>
                        </el-input>
                    </el-form-item>
                </el-col>
            </el-row>
            <el-row>
                <el-form-item label="纠纷简要情况" prop="introduction" :rules="[{ required:true, message:'请输入纠纷简要情况' }]">
                    <el-input v-model="fitem.introduction" type="textarea" rows="5" placeholder="请输入纠纷简要情况" show-word-limit maxlength="4000" />
                </el-form-item>
            </el-row>

            <el-divider>当事人信息（申请人）</el-divider>
            <el-row>
                <el-col :span="12">
                    <el-form-item label="当事人类型" prop="party1Type" :rules="[{ required:true, message:'请选择当事人类型' }]">
                        <el-select v-model="fitem.party1Type" placeholder="请选择当事人类型" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_party_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item :label="fitem.party1Type=='法人' ? '当事单位名称':'姓名'" prop="party1Name" :rules="[{ required:true, message:'请输入自然人姓名或当事人名称' }]">
                        <el-input v-model="fitem.party1Name" placeholder="请输入自然人姓名或当事人名称" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="社会信息代码" prop="party1Ccode" :rules="[{ required:true, message:'请输入社会信息代码' }]">
                        <el-input v-model="fitem.party1Ccode" placeholder="请输入社会信息代码" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="当事单位负责人" prop="party1Legal" :rules="[{ required:true, message:'请输入当事单位负责人' }]">
                        <el-input v-model="fitem.party1Legal" placeholder="请输入当事单位负责人" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="证件类型" prop="party1Cttype" :rules="[{ required:true, message:'请选择证件类型' }]">
                        <el-select v-model="fitem.party1Cttype" placeholder="请选择证件类型" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_certy_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="证件号码" prop="party1Ctno" :rules="[{ required:true, message:'请输入证件号码' }]">
                        <el-input v-model="fitem.party1Ctno" placeholder="请输入证件号码" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="性别" prop="party1Sex" :rules="[{ required:true, message:'请选择性别' }]">
                        <el-select v-model="fitem.party1Sex" placeholder="请选择性别" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="民族" prop="party1Nature" :rules="[{ required:true, message:'请选择民族' }]">
                        <el-select v-model="fitem.party1Nature" placeholder="请选择民族" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_nation_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="出生" prop="party1Birthday" :rules="[{ required:true, message:'请选择出生日期' }]">
                        <el-date-picker v-model="fitem.party1Birthday" type="date" format="yyyy年MM月dd日" value-format="yyyy年MM月dd日" style="width: 100%;" placeholder="请选择出生日期"></el-date-picker>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="籍贯" prop="party1Native" :rules="[{ required:true, message:'请输入籍贯' }]">
                        <el-input v-model="fitem.party1Native" placeholder="请输入籍贯" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="文化" prop="party1Edution" :rules="[{ required:true, message:'请选择文化程度' }]">
                        <el-select v-model="fitem.party1Edution" placeholder="请选择文化程度" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_edution_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="职业" prop="party1Job" :rules="[{ required:true, message:'请输入职业' }]">
                        <el-input v-model="fitem.party1Job" placeholder="请输入职业" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item :label="fitem.party1Type=='法人' ? '单位电话':'电话'" prop="party1Phone" :rules="[{ required:true, message:'请输电话' }]">
                        <el-input v-model="fitem.party1Phone" placeholder="请输入电话" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item :label="fitem.party1Type=='法人' ? '单位地址':'地址'"  prop="party1Address" :rules="[{ required:true, message:'请输入地址' }]">
                        <el-input v-model="fitem.party1Address" placeholder="请输入地址" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="代理人姓名" prop="party1ProxyName" :rules="[{ required:true, message:'请输入代理人姓名' }]">
                        <el-input v-model="fitem.party1ProxyName" placeholder="请输入代理人姓名" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="代理人性别" prop="party1ProxySex" :rules="[{ required:true, message:'请选择代理人性别' }]">
                        <el-select v-model="fitem.party1ProxySex" placeholder="请选择代理人性别" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party1Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="代理人电话" prop="party1ProxyPhone" :rules="[{ required:true, message:'请选择代理人电话' }]">
                        <el-input v-model="fitem.party1ProxyPhone" placeholder="请选择代理人电话" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="代理人所在单位" prop="party1ProxyUnit" :rules="[{ required:true, message:'请输入代理人单位名称' }]">
                        <el-input v-model="fitem.party1ProxyUnit" placeholder="请输入代理人单位名称" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-divider>当事人信息（被申请人）</el-divider>
            <el-row>
                <el-col :span="12">
                    <el-form-item label="当事人类型" prop="party2Type" :rules="[{ required:true, message:'请选择当事人类型' }]">
                        <el-select v-model="fitem.party2Type" placeholder="请选择当事人类型" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_party_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item :label="fitem.party2Type=='法人' ? '当事单位名称':'姓名'" prop="party2Name" :rules="[{ required:true, message:'请输入自然人姓名或当事人名称' }]">
                        <el-input v-model="fitem.party2Name" placeholder="请输入自然人姓名或当事人名称" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="社会信息代码" prop="party2Ccode" :rules="[{ required:true, message:'请输入社会信息代码' }]">
                        <el-input v-model="fitem.party2Ccode" placeholder="请输入社会信息代码" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="当事单位负责人" prop="party2Legal" :rules="[{ required:true, message:'请输入当事单位负责人' }]">
                        <el-input v-model="fitem.party2Legal" placeholder="请输入当事单位负责人" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item label="证件类型" prop="party2Cttype" :rules="[{ required:true, message:'请选择证件类型' }]">
                        <el-select v-model="fitem.party2Cttype" placeholder="请选择证件类型" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_certy_type" :key="dict.value" :label="dict.label"
                                :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="证件号码" prop="party2Ctno" :rules="[{ required:true, message:'请输入证件号码' }]">
                        <el-input v-model="fitem.party2Ctno" placeholder="请输入证件号码" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="性别" prop="party2Sex" :rules="[{ required:true, message:'请选择性别' }]">
                        <el-select v-model="fitem.party2Sex" placeholder="请选择性别" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="名族" prop="party2Nature" :rules="[{ required:true, message:'请选择民族' }]">
                        <el-select v-model="fitem.party2Nature" placeholder="请选择民族" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_nation_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="出生" prop="party2Birthday" :rules="[{ required:true, message:'请选择出生日期' }]">
                        <el-date-picker v-model="fitem.party2Birthday" type="date" format="yyyy年MM月dd日" value-format="yyyy年MM月dd日" style="width: 100%;" placeholder="请选择出生日期"></el-date-picker>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="籍贯" prop="party2Native" :rules="[{ required:true, message:'请输入籍贯' }]">
                        <el-input v-model="fitem.party2Native" placeholder="请输入籍贯" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type!='法人'">
                <el-col :span="12">
                    <el-form-item label="文化" prop="party2Edution" :rules="[{ required:true, message:'请选择文化程度' }]">
                        <el-select v-model="fitem.party2Edution" placeholder="请选择文化程度" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_edution_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="职业" prop="party2Job" :rules="[{ required:true, message:'请输入职业' }]">
                        <el-input v-model="fitem.party2Job" placeholder="请输入职业" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row>
                <el-col :span="12">
                    <el-form-item :label="fitem.party2Type=='法人' ? '单位电话':'电话'" prop="party2Phone" :rules="[{ required:true, message:'请输电话' }]">
                        <el-input v-model="fitem.party2Phone" placeholder="请输入电话" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item :label="fitem.party2Type=='法人' ? '单位地址':'地址'"  prop="party2Address" :rules="[{ required:true, message:'请输入地址' }]">
                        <el-input v-model="fitem.party2Address" placeholder="请输入地址" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="代理人姓名" prop="party2ProxyName" :rules="[{ required:true, message:'请输入代理人姓名' }]">
                        <el-input v-model="fitem.party2ProxyName" placeholder="请输入代理人姓名" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="代理人性别" prop="party2ProxySex" :rules="[{ required:true, message:'请选择代理人性别' }]">
                        <el-select v-model="fitem.party2ProxySex" placeholder="请选择代理人性别" clearable style="width: 100%;">
                            <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
                        </el-select>
                    </el-form-item>
                </el-col>
            </el-row>

            <el-row v-if="fitem.party2Type=='法人'">
                <el-col :span="12">
                    <el-form-item label="代理人电话" prop="party2ProxyPhone" :rules="[{ required:true, message:'请选择代理人电话' }]">
                        <el-input v-model="fitem.party2ProxyPhone" placeholder="请选择代理人电话" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
                <el-col :span="12">
                    <el-form-item label="代理人所在单位" prop="party2ProxyUnit" :rules="[{ required:true, message:'请输入代理人单位名称' }]">
                        <el-input v-model="fitem.party2ProxyUnit" placeholder="请输入代理人单位名称" show-word-limit maxlength="100" />
                    </el-form-item>
                </el-col>
            </el-row>

            <el-form-item>
                <el-button type="primary" @click="submitForm">确 定</el-button>
                <el-button @click="cancel">取 消</el-button>
            </el-form-item>
        </el-form>
    </div>
</template>

<script>
    import { getCase, addCase, updateCase } from "@/api/biz/case";
    import ROLE_EDIT from '@/components/biz/roleuser-select'

    export default {
        dicts: ['biz_sex_type', 'biz_committee_type', 'biz_edution_type', 'biz_certy_type', 'biz_party_type', 'biz_dispute_type', 'biz_csource_type', 'biz_clevel_type', 'biz_nation_type'],
        props: {
            value: Object
        },
        data() {
            return {
                fitem: {
                    party1Type: '自然人',
                    party2Type: '自然人'
                }
            };
        },
        methods: {
            get(id) {
                getCase(id).then(response => {
                    if (response.code == 200) {
                        this.fitem = response.data
                    }
                });
            },
            selectSysUser1(roleKey) {
                const _this = this
                _this.$dialog.open({
                    // size: 'normal',
                    title: '选择用户',
                    component: ROLE_EDIT,
                    data: { roleKey: roleKey },
                    callback: function (item) {
                        _this.$set(_this.fitem, 'mediator', item.userId)
                        _this.$set(_this.fitem, 'mediatorName', item.nickName)
                    }
                });
            },
            selectSysUser2(roleKey) {
                const _this = this
                _this.$dialog.open({
                    // size: 'normal',
                    title: '选择用户',
                    component: ROLE_EDIT,
                    data: { roleKey: roleKey },
                    callback: function (item) {
                        _this.$set(_this.fitem, 'inputor', item.userId)
                        _this.$set(_this.fitem, 'inputorName', item.nickName)
                    }
                });
            },
            /** 提交按钮 */
            submitForm() {
                this.$refs["fitem"].validate(valid => {
                    if (valid) {
                        if (this.fitem.id) {
                            updateCase(this.fitem).then(response => {
                                this.$modal.msgSuccess("修改成功");
                                this.$emit('callback')
                            });
                        } else {
                            addCase(this.fitem).then(response => {
                                this.$modal.msgSuccess("新增成功");
                                this.$emit('callback')
                            });
                        }
                    }
                });
            },
            // 取消按钮
            cancel() {
                this.$refs['fitem'].resetFields();
            }
        },
        created() {
            const id = this.value.id
            if (id) {
                this.get(id)
            }
        }
    };
</script>

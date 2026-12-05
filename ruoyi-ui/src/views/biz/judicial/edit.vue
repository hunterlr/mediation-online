<template>
  <div class="app-container">
    <!-- 添加或修改司法调解对话框 -->
    <el-form ref="form" :model="form" label-width="120px">
      <el-row>
        <el-col :span="12">
          <el-form-item label="标题" prop="judicialTitle" :rules="[{ required:true, message:'请输入标题' }]">
            <el-input v-model="form.judicialTitle" placeholder="请输入标题" />
          </el-form-item>
        </el-col>
        <el-col span="12">
          <el-button @click="selectCase" v-if="caseVisible">选择案件</el-button>
        </el-col>
      </el-row>

      <el-divider>申请人信息</el-divider>
      <el-row>
        <el-col :span="12">
          <el-form-item label="当事人类型" prop="applicantType" :rules="[{ required:true, message:'请选择当事人类型' }]">
            <el-select v-model="form.applicantType" placeholder="请选择当事人类型" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_party_type" :key="dict.value" :label="dict.label"
                         :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item :label="form.applicantType=='法人' ? '当事单位名称':'姓名'" prop="applicantName" :rules="[{ required:true, message:'请输入自然人姓名或当事人名称' }]">
            <el-input v-model="form.applicantName" placeholder="请输入自然人姓名或当事人名称" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.applicantType=='法人'">
        <el-col :span="12">
          <el-form-item label="社会信息代码" prop="applicantCode" :rules="[{ required:true, message:'请输入社会信息代码' }]">
            <el-input v-model="form.applicantCode" placeholder="请输入社会信息代码" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="当事单位负责人" prop="applicantLegal" :rules="[{ required:true, message:'请输入当事单位负责人' }]">
            <el-input v-model="form.applicantLegal" placeholder="请输入当事单位负责人" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="证件类型" prop="applicantCardtype" :rules="[{ required:true, message:'请选择证件类型' }]">
            <el-select v-model="form.applicantCardtype" placeholder="请选择证件类型" clearable
                       style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_certy_type" :key="dict.value" :label="dict.label"
                         :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="证件号码" prop="applicantId" :rules="[{ required:true, message:'请输入证件号' }]">
            <el-input v-model="form.applicantId" placeholder="请输入申请人证件号" maxlength="18"/>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.applicantType!='法人'">
        <el-col :span="12">
          <el-form-item label="性别" prop="applicantSex" :rules="[{ required:true, message:'请选择性别' }]">
            <el-select v-model="form.applicantSex" placeholder="请选择性别" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="民族" prop="applicantNation" :rules="[{ required:true, message:'请选择民族' }]">
            <el-select v-model="form.applicantNation" placeholder="请选择民族" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_nation_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.applicantType!='法人'">
        <el-col :span="12">
          <el-form-item label="出生" prop="applicantBirthday" :rules="[{ required:true, message:'请选择出生日期' }]">
            <el-date-picker v-model="form.applicantBirthday" type="date" format="yyyy年MM月dd日" value-format="yyyy年MM月dd日" style="width: 100%;" placeholder="请选择出生日期"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="籍贯" prop="applicantNative" :rules="[{ required:true, message:'请输入籍贯' }]">
            <el-input v-model="form.applicantNative" placeholder="请输入籍贯" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.applicantType!='法人'">
        <el-col :span="12">
          <el-form-item label="文化" prop="applicantEdution" :rules="[{ required:true, message:'请选择文化程度' }]">
            <el-select v-model="form.applicantEdution" placeholder="请选择文化程度" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_edution_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职业" prop="applicantJob" :rules="[{ required:true, message:'请输入职业' }]">
            <el-input v-model="form.applicantJob" placeholder="请输入职业" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row>
        <el-col :span="12">
          <el-form-item :label="form.applicantType=='法人' ? '单位电话':'电话'" prop="applicantPhone" :rules="[{ required:true, message:'请输电话' }]">
            <el-input v-model="form.applicantPhone" placeholder="请输入电话" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item :label="form.applicantType=='法人' ? '单位地址':'地址'"  prop="applicantAddress" :rules="[{ required:true, message:'请输入地址' }]">
            <el-input v-model="form.applicantAddress" placeholder="请输入地址" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row>
        <el-col :span="12">
          <el-form-item label="身份证正面" prop="applicantIdcard1" :rules="[{ required:true, message:'请上传申请人身份证正面' }]">
            <UploadImg
              :limit="1"
              :file-list="fileList1"
              @on-success="handleUploadSuccess"
              @on-remove="handleRemove"
              name="applicantIdcard1"></UploadImg>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="身份证反面" prop="applicantIdcard2" :rules="[{ required:true, message:'请上传申请人身份证反面' }]">
            <UploadImg
              :limit="1"
              :file-list="fileList2"
              @on-success="handleUploadSuccess"
              @on-remove="handleRemove"
              name="applicantIdcard2"></UploadImg>
          </el-form-item>
        </el-col>
      </el-row>

      <el-divider>被申请人信息</el-divider>
      <el-row>
        <el-col :span="12">
          <el-form-item label="当事人类型" prop="respondentType" :rules="[{ required:true, message:'请选择当事人类型' }]">
            <el-select v-model="form.respondentType" placeholder="请选择当事人类型" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_party_type" :key="dict.value" :label="dict.label"
                         :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item :label="form.respondentType=='法人' ? '当事单位名称':'姓名'" prop="respondentName" :rules="[{ required:true, message:'请输入自然人姓名或当事人名称' }]">
            <el-input v-model="form.respondentName" placeholder="请输入自然人姓名或当事人名称" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.respondentType=='法人'">
        <el-col :span="12">
          <el-form-item label="社会信息代码" prop="respondentCode" :rules="[{ required:true, message:'请输入社会信息代码' }]">
            <el-input v-model="form.respondentCode" placeholder="请输入社会信息代码" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="当事单位负责人" prop="respondentLegal" :rules="[{ required:true, message:'请输入当事单位负责人' }]">
            <el-input v-model="form.respondentLegal" placeholder="请输入当事单位负责人" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="证件类型" prop="respondentCardtype" :rules="[{ required:true, message:'请选择证件类型' }]">
            <el-select v-model="form.respondentCardtype" placeholder="请选择证件类型" clearable
                       style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_certy_type" :key="dict.value" :label="dict.label"
                         :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="证件号码" prop="respondentId" :rules="[{ required:true, message:'请输入证件号' }]">
            <el-input v-model="form.respondentId" placeholder="请输入申请人证件号" maxlength="18"/>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.respondentType!='法人'">
        <el-col :span="12">
          <el-form-item label="性别" prop="respondentSex" :rules="[{ required:true, message:'请选择性别' }]">
            <el-select v-model="form.respondentSex" placeholder="请选择性别" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_sex_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="民族" prop="respondentNation" :rules="[{ required:true, message:'请选择民族' }]">
            <el-select v-model="form.respondentNation" placeholder="请选择民族" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_nation_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.respondentType!='法人'">
        <el-col :span="12">
          <el-form-item label="出生" prop="respondentBirthday" :rules="[{ required:true, message:'请选择出生日期' }]">
            <el-date-picker v-model="form.respondentBirthday" type="date" format="yyyy年MM月dd日" value-format="yyyy年MM月dd日" style="width: 100%;" placeholder="请选择出生日期"></el-date-picker>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="籍贯" prop="respondentNative" :rules="[{ required:true, message:'请输入籍贯' }]">
            <el-input v-model="form.respondentNative" placeholder="请输入籍贯" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row v-if="form.applicantType!='法人'">
        <el-col :span="12">
          <el-form-item label="文化" prop="respondentEdution" :rules="[{ required:true, message:'请选择文化程度' }]">
            <el-select v-model="form.respondentEdution" placeholder="请选择文化程度" clearable style="width: 100%;">
              <el-option v-for="dict in dict.type.biz_edution_type" :key="dict.value" :label="dict.label" :value="dict.value" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职业" prop="respondentJob" :rules="[{ required:true, message:'请输入职业' }]">
            <el-input v-model="form.respondentJob" placeholder="请输入职业" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>

      <el-row>
        <el-col :span="12">
          <el-form-item :label="form.respondentType=='法人' ? '单位电话':'电话'" prop="applicantPhone" :rules="[{ required:true, message:'请输电话' }]">
            <el-input v-model="form.respondentPhone" placeholder="请输入电话" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item :label="form.respondentType=='法人' ? '单位地址':'地址'"  prop="applicantAddress" :rules="[{ required:true, message:'请输入地址' }]">
            <el-input v-model="form.respondentAddress" placeholder="请输入地址" show-word-limit maxlength="100" />
          </el-form-item>
        </el-col>
      </el-row>
      <el-row>
        <el-col :span="12">
          <el-form-item label="身份证正面" prop="respondentIdcard1" :rules="[{ required:true, message:'请上传被申请人身份证正面' }]">
            <UploadImg
              :limit="1"
              :file-list="fileList3"
              @on-success="handleUploadSuccess"
              @on-remove="handleRemove"
              name="respondentIdcard1"></UploadImg>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="身份证反面" prop="respondentIdcard2" :rules="[{ required:true, message:'请上传被申请人身份证反面' }]">
            <UploadImg
              :limit="1"
              :file-list="fileList4"
              @on-success="handleUploadSuccess"
              @on-remove="handleRemove"
              name="respondentIdcard2"></UploadImg>
          </el-form-item>
        </el-col>
      </el-row>

        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" :rows="4" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="调解协议书" prop="mediationFile">
          <file-upload v-model="form.mediationFile" :fileType="['doc', 'docx']"/>
        </el-form-item>
        <el-form-item label="司法确认申请书" prop="judicialFile">
          <file-upload v-model="form.judicialFile" :fileType="['doc', 'docx']"/>
        </el-form-item>
        <el-form-item label="法院回执" prop="courtReceipt">
          <el-input v-model="form.courtReceipt" type="textarea" :rows="4" readonly />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
  </div>
</template>

<script>
  import { getJudicial, addJudicial, updateJudicial } from "@/api/biz/judicial";
  import { getToken } from "@/utils/auth";
  import UPLOADIMAGE from "./UploadImg"
  import CASESELECT from "@/components/biz/case-select"

  export default {
    dicts: ['biz_sex_type', 'biz_party_type', 'biz_certy_type', 'biz_nation_type', 'biz_edution_type'],
    name: "Judicial",
    components: {
      UploadImg: UPLOADIMAGE,
    },
    props: {
      value: Object
    },
    data() {
      return {
        headers: {
            Authorization: "Bearer " + getToken(),
        },
        baseUrl: process.env.VUE_APP_BASE_API,
        uploadFileUrl: process.env.VUE_APP_BASE_API + "/common/upload", // 上传文件服务器地址
        fileList1: [],
        fileList2: [],
        fileList3: [],
        fileList4: [],
        form: {},
        caseVisible: true,
      };
    },
    methods: {
      get(id) {
        getJudicial(id).then(response => {
          this.form = response.data;
          if(this.form.applicantIdcard1) {
            this.fileList1.push({name: "id1", url: this.baseUrl + this.form.applicantIdcard1});
          }
          if(this.form.applicantIdcard2) {
            this.fileList2.push({name: "id2", url: this.baseUrl + this.form.applicantIdcard2});
          }
          if(this.form.respondentIdcard1) {
            this.fileList3.push({name: "id3", url: this.baseUrl + this.form.respondentIdcard1});
          }
          if(this.form.respondentIdcard2) {
            this.fileList4.push({name: "id4", url: this.baseUrl + this.form.respondentIdcard2});
          }
        });
      },
      selectCase() {
        const _this = this
        _this.$dialog.open({
          // size: 'normal',
          title: '选择案件',
          component: CASESELECT,
          data: {party1Type: '自然人', party2Type: '自然人'},
          callback: function (item) {
            _this.$set(_this.form, 'applicantType', item.party1Type);
            _this.$set(_this.form, 'applicantName', item.party1Name);
            _this.$set(_this.form, 'applicantSex', item.party1Sex);
            _this.$set(_this.form, 'applicantNation', item.party1Nature);
            _this.$set(_this.form, 'applicantBirthday', item.party1Birthday);
            _this.$set(_this.form, 'applicantNative', item.party1Native);
            _this.$set(_this.form, 'applicantEdution', item.party1Edution);
            _this.$set(_this.form, 'applicantJob', item.party1Job);
            _this.$set(_this.form, 'applicantCardtype', item.party1Cttype);
            _this.$set(_this.form, 'applicantId', item.party1Ctno);
            _this.$set(_this.form, 'applicantCode', item.party1Ccode);
            _this.$set(_this.form, 'applicantLegal', item.party1Legal);
            _this.$set(_this.form, 'applicantPhone', item.party1Phone);
            _this.$set(_this.form, 'applicantAddress', item.party1Address);
            _this.$set(_this.form, 'respondentType', item.party2Type);
            _this.$set(_this.form, 'respondentName', item.party2Name);
            _this.$set(_this.form, 'respondentSex', item.party2Sex);
            _this.$set(_this.form, 'respondentNation', item.party2Nature);
            _this.$set(_this.form, 'respondentBirthday', item.party2Birthday);
            _this.$set(_this.form, 'respondentNative', item.party2Native);
            _this.$set(_this.form, 'respondentEdution', item.party2Edution);
            _this.$set(_this.form, 'respondentJob', item.party2Job);
            _this.$set(_this.form, 'respondentCardtype', item.party2Cttype);
            _this.$set(_this.form, 'respondentId', item.party2Ctno);
            _this.$set(_this.form, 'respondentCode', item.party2Ccode);
            _this.$set(_this.form, 'respondentLegal', item.party2Legal);
            _this.$set(_this.form, 'respondentPhone', item.party2Phone);
            _this.$set(_this.form, 'respondentAddress', item.party2Address);
          }
        });
      },
      handleRemove(file, fileList, key){
        this.form["key"] = '';
      },
      handleUploadSuccess(res, file, fileList, key) {
        this.form[key] = res.fileName;
      },
      /** 提交按钮 */
      submitForm() {
        const _this = this;
        _this.$refs["form"].validate(valid => {
          if (valid) {
            if (_this.form.judicialId) {
              debugger
              updateJudicial(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.$emit('callback')
              });
            } else {
              addJudicial(this.form).then(response => {
                this.$modal.msgSuccess("新增成功");
                this.$emit('callback')
              });
            }
          }
        });
      },
      // 取消按钮
      cancel() {
        this.$refs['form'].resetFields();
      }
    },
    created() {
      const id = this.value.id;
      if(id) {
        this.get(id);
        this.caseVisible = false;
      }
    }
  };
</script>

<style>
  .disabled .el-upload--picture-card {
    display: none;
  }
</style>

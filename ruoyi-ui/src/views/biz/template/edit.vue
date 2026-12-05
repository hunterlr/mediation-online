<template>
  <div class="app-container">
  <!-- 添加或修改模板管理对话框 -->
    <el-form ref="form" :model="form" label-width="80px">
      <el-form-item label="模板类型" prop="templateType">
        <el-select v-model="form.templateType" placeholder="模板类型" clearable>
          <el-option
            v-for="dict in dict.type.biz_template_type"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="模板文件" prop="templateFile">
        <file-upload v-model="form.templateFile" :fileType="['ftl']" :limit="1" @on-success="fileHandleOnSuccess"></file-upload>
      </el-form-item>
      <el-form-item label="备注" prop="remark">
        <el-input v-model="form.remark" type="textarea" :rows="4" placeholder="请输入备注" />
      </el-form-item>
    </el-form>
    <div slot="footer" class="dialog-footer">
      <el-button type="primary" @click="submitForm">确 定</el-button>
      <el-button @click="cancel">取 消</el-button>
    </div>
  </div>
</template>

<script>
  import { getTemplate, addTemplate, updateTemplate } from "@/api/biz/template";

  export default {
    name: "Template",
    props: {
      value: Object
    },
    dicts: ['biz_template_type'],
    data() {
      return {
        form: {}
      };
    },
    methods: {
      get(id) {
        getTemplate(id).then(response => {
          this.form = response.data;
        });
      },
      fileHandleOnSuccess(response, file, flist) {
        this.form.originalFilename = response.originalFilename;
      },
      /** 提交按钮 */
      submitForm() {
        this.$refs["form"].validate(valid => {
          if (valid) {
            if (this.form.templateId) {
              updateTemplate(this.form).then(response => {
                this.$modal.msgSuccess("修改成功");
                this.$emit('callback')
              });
            } else {
              addTemplate(this.form).then(response => {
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
        this.get(id)
      }
    }
  };
</script>

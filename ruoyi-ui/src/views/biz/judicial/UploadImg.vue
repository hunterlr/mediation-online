<template>
  <div>
    <el-upload
      :action="uploadFileUrl"
      :headers="headers"
      :limit="1"
      list-type="picture-card"
      :file-list="uploadList"
      class="avatar-uploader"
      :class="{disabled:uploadDisabled}"
      :on-remove="handleRemove"
      :on-preview="handlePictureCardPreview"
      :on-success="handleUploadSuccess">
      <i class="el-icon-plus"></i>
    </el-upload>

    <el-dialog width="30%" :modal="false" :visible.sync="dialogVisible">
      <img width="100%" :src="dialogImageUrl" alt="" />
    </el-dialog>
  </div>
</template>

<script>
  import { getToken } from "@/utils/auth";

  export default {
    name: "UploadImg",
    props: {
      name: String,
      // 值
      value: [String, Object, Array],
      // 数量限制
      limit: {
        type: Number,
        default: 5,
      },
      // 大小限制(MB)
      fileSize: {
        type: Number,
        default: 5,
      },
      // 文件类型, 例如['png', 'jpg', 'jpeg']
      fileType: {
        type: Array,
        default: () => ["png", "jpg", "jpeg"],
      },
      fileList: Array
    },
    data() {
      return {
        dialogImageUrl: "",
        dialogVisible: false, //查看图片弹出框
        uploadList: [],
        baseUrl: process.env.VUE_APP_BASE_API,
        uploadFileUrl: process.env.VUE_APP_BASE_API + "/common/upload", // 上传文件服务器地址
        headers: {
          Authorization: "Bearer " + getToken(),
        }
      };
    },
    created() {
      this.uploadList = this.fileList;
    },
    computed:{
      uploadDisabled(){
        return this.uploadList.length < this.limit ? false : true
      }
    },
    methods: {
      // 文件个数超出
      handleExceed() {
        console.log(this.fileList);
        this.$modal.msgError(`上传文件数量不能超过 ${this.limit} 个!`);
      },
      // 上传失败
      handleUploadError(err) {
        this.$modal.msgError("上传文件失败，请重试");
      },
      // 上传成功
      handleUploadSuccess(res, file, flist) {
        if (res.code === 200) {
          this.uploadList.push({ name: res.fileName, url: this.baseUrl + res.fileName });
          this.$emit('on-success', res, file, flist, this.name);
        }
      },
      // 删除文件
      handleRemove(file, fileList) {
        this.uploadList.shift();
        this.$emit('on-remove', file, fileList, this.name );
      },
      handlePictureCardPreview(file) {
        this.dialogImageUrl = file.url;
        this.dialogVisible = true;
      }
    }
  };
</script>

<style>
  .disabled .el-upload--picture-card {
    display: none;
  }
</style>

<template>
    <div>
        <el-row :gutter="24">
            <el-col :span="21">
                <el-upload multiple :action="uploadFileUrl" :file-list="fileList" :before-upload="handleBeforeUpload"
                    :on-error="handleUploadError" :on-success="handleUploadSuccess" :show-file-list="false"
                    :headers="headers">
                    <slot name="trigger">
                        <div style="padding-bottom: 20px;">
                            <el-button type="primary" size="mini">上传材料</el-button>
                            请上传
                            <template v-if="fileSize"> 大小不超过 <span style="color: #f56c6c">{{ fileSize
                                    }}MB</span></template>
                            <template v-if="fileType"> 格式为 <span style="color: #f56c6c">{{ fileType.join("/") }}</span>
                            </template>
                            的文件
                        </div>
                    </slot>
                </el-upload>
            </el-col>
            <el-col :span="3" style="text-align: right;">
                <el-button class="el-icon-refresh" @click="getList"> 刷新</el-button>
            </el-col>
        </el-row>
        <el-row :gutter="24" v-if="!filesList || filesList.length <= 0">
            <el-col :span="24" style="text-align: center;">
                无上传文件
            </el-col>
        </el-row>
        <el-row :gutter="24" v-if="filesList && filesList.length > 0">
            <el-col :span="24">
                <div class="file-list">
                    <div class="file-item"
                        v-for="(item, index) in filesList"
                        :key="index"
                        :span="6"
                        @contextmenu.prevent="(event) => {onContextmenu(event, item)}"
                        >
                        <el-link :href="`${baseUrl}${item.fileurl}`"
                                :underline="false"
                                target="_blank">
                        <img class="file-img"
                            :src="setFileImg(item.type)" />
                        <div class="file-name">{{item.name}}</div>
                        </el-link>
                    </div>
                </div>
            </el-col>
        </el-row>
    </div>

</template>

<script>
    import { getToken } from '@/utils/auth'
    import {
        listFiles,
        getFiles,
        delFiles,
        addFiles,
        updateFiles,
    } from '@/api/biz/files'
    import { getMaxListeners } from 'process'

    export default {
        props: ['caseid'],
        data() {
            return {
                number: 0,
                fileSize: 5,
                fileType: [
                    'doc',
                    'xls',
                    'ppt',
                    'txt',
                    'pdf',
                    'png',
                    'jpg',
                    'docx',
                    'xlsx',
                ],
                uploadList: [],
                baseUrl: process.env.VUE_APP_BASE_API,
                uploadFileUrl: process.env.VUE_APP_BASE_API + '/common/upload', // 上传文件服务器地址
                headers: {
                    Authorization: 'Bearer ' + getToken(),
                },
                fileList: [],
                queryParams: {
                    caseid: this.caseid,
                },
                filesList: [],
            }
        },
        methods: {
            onContextmenu(event,item){
                this.$contextmenu({
                items: [
                {
                    label: "下载",
                    onClick: () => {
                        var name = item.name;
                        var url = this.baseUrl + item.fileurl;
                        var suffix = url.substring(url.lastIndexOf("."), url.length);
                        const a = document.createElement('a');
                        a.setAttribute('download', name + suffix);
                        a.setAttribute('target', '_blank');
                        a.setAttribute('href', url);
                        a.click();
                    }
                },
                {
                    label: "删除",
                    onClick: () => {
                        this.handleDelete(item);
                    }
                },],
                event,
                //x: event.clientX,
                //y: event.clientY,
                zIndex: 3
                });
                return false;
            },
            handleBeforeUpload(file) {
                // 校检文件类型
                if (this.fileType) {
                    const fileName = file.name.split('.')
                    const fileExt = fileName[fileName.length - 1]
                    const isTypeOk = this.fileType.indexOf(fileExt) >= 0
                    if (!isTypeOk) {
                        this.$modal.msgError(
                            `文件格式不正确, 请上传${this.fileType.join('/')}格式文件!`
                        )
                        return false
                    }
                }
                // 校检文件大小
                if (this.fileSize) {
                    const isLt = file.size / 1024 / 1024 < this.fileSize
                    if (!isLt) {
                        this.$modal.msgError(`上传文件大小不能超过 ${this.fileSize} MB!`)
                        return false
                    }
                }
                this.$modal.loading('正在上传文件，请稍候...')
                this.number++
                return true
            },

            // 上传失败
            handleUploadError(err) {
                this.$modal.msgError('上传文件失败，请重试')
                this.$modal.closeLoading()
            },
            // 上传成功回调
            handleUploadSuccess(res, file, flist) {
                if (res.code === 200) {
                    console.log(res)
                    console.log(file)
                    this.uploadList.push({ name: res.fileName, url: res.fileName })
                    let fileform = {
                        id: null,
                        type: this.getFileType(file.name),
                        name: this.getFileName(file.name),
                        fileurl: res.fileName,
                        caseid: this.caseid,
                        remark: null,
                        createBy: null,
                        createTime: null,
                        updateBy: null,
                        updateTime: null,
                    }
                    addFiles(fileform).then((response) => {
                        console.log(file.name)
                    })
                    this.uploadedSuccessfully()
                } else {
                    this.number--
                    this.$modal.closeLoading()
                    this.$modal.msgError(res.msg)
                    this.$refs.fileUpload.handleRemove(file)
                    this.uploadedSuccessfully()
                }
            },
            // 上传结束处理
            uploadedSuccessfully() {
                if (this.number > 0 && this.uploadList.length === this.number) {
                    this.fileList = this.fileList.concat(this.uploadList)
                    this.uploadList = []
                    this.number = 0
                    this.$emit('input', this.listToString(this.fileList))
                    this.$modal.closeLoading()
                    this.getList()
                }
            },

            /** 查询案件材料列表 */
            getList() {
                this.loading = true
                listFiles(this.queryParams).then((response) => {
                    console.log(response)
                    this.filesList = response.rows
                    this.total = response.total
                    this.loading = false
                })
            },
             /** 删除按钮操作 */
            handleDelete(row) {
                const ids = row.id;
                this.$modal.confirm('确认删除"' + row.name + '"？').then(function() {
                    return delFiles(ids);
                }).then(() => {
                    this.getList();
                    this.$modal.msgSuccess("删除成功");
                }).catch(() => {});
            },
            // 获取文件名称
            getFileName(name) {
                if (name.lastIndexOf('.') > -1) {
                    return name.slice(0, name.lastIndexOf('.'))
                } else {
                    return ''
                }
            },
            // 获取文件类型
            getFileType(name) {
                if (name.lastIndexOf('.') > -1) {
                    return name.slice(name.lastIndexOf('.') + 1)
                } else {
                    return ''
                }
            },
            // 对象转成指定字符串分隔
            listToString(list, separator) {
                let strs = ''
                separator = separator || ','
                for (let i in list) {
                    strs += list[i].url + separator
                }
                return strs != '' ? strs.substr(0, strs.length - 1) : ''
            },
            //设置图标
            setFileImg(type) {
                switch (type) {
                    case 'txt':
                        return require('@/assets/images/file/file_txt.png')
                    case 'doc':
                    case 'docx':
                        return require('@/assets/images/file/file_word.png')
                    case 'xls':
                    case 'xlsx':
                        return require('@/assets/images/file/file_excel.png')
                    case 'ppt':
                    case 'pptx':
                        return require('@/assets/images/file/file_ppt.png')
                    case 'pdf':
                        return require('@/assets/images/file/file_pdf.png')
                    case 'png':
                    case 'jpg':
                        return require('@/assets/images/file/file_img.png')
                    default:
                        return require('@/assets/images/file/file_unknown.png')
                }
            },
        },
        created() {
            this.getList()
        },
    }
</script>

<style scoped>
    .file-list {
        overflow-y: auto;
        display: inline;
        list-style: none;
    }

    .file-item {
        margin: 0 16px 16px 0;
        position: relative;
        width: 90px;
        padding: 5px;
        text-align: center;
        cursor: pointer;
        float: left;
    }

    .file-name {
        font-weight: 550;
        margin-top: 8px;
        height: 44px;
        line-height: 22px;
        font-size: 12px;
    }

    .file-img {
        width: 60px;
        height: 60px;
    }

    .file-item:hover {
        background-color: #f5f7fa;
    }
</style>
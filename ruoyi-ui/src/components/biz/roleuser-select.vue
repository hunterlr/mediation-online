<template>
    <div class="app-container">
        <el-row :gutter="10" class="mb8">
            <el-input v-model="queryParams.userName" placeholder="请输入用户名称" clearable style="width: 200px;" />
            &nbsp;&nbsp;
            <el-button type="primary" icon="el-icon-search" @click="getList">搜索</el-button>
        </el-row>

        <el-table v-loading="loading" :data="userList">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="用户名称" prop="userName" :show-overflow-tooltip="true" />
            <el-table-column label="用户昵称" prop="nickName" :show-overflow-tooltip="true" />
            <el-table-column label="邮箱" prop="email" :show-overflow-tooltip="true" />
            <el-table-column label="手机" prop="phonenumber" :show-overflow-tooltip="true" />
            <el-table-column label="状态" align="center" prop="status">
                <template slot-scope="scope">
                    <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
                </template>
            </el-table-column>
            <el-table-column align="center">
                <template slot-scope="scope">
                    <el-link @click="rowSelect(scope.row)" class="el-icon-thumb" :underline="false">选择</el-link>
                </template>
            </el-table-column>
        </el-table>

        <pagination :total="total" @pagination="getList" />
    </div>
</template>

<script>

    import { selectRoleUser } from "@/api/system/role";

    export default {
        dicts: ['sys_normal_disable'],
        props: {
            value: Object
        },
        data() {
            return {
                // 遮罩层
                loading: false,
                // 总条数
                total: 0,
                // 用户表格数据
                userList: [],
                // 查询参数
                queryParams: {
                    pageNum: 1,
                    pageSize: 10,
                    userName: undefined,
                    roleKey: this.value.roleKey
                }
            };
        },
        created() {
            this.getList()
        },
        methods: {
            getList() {
                this.loading = true
                    selectRoleUser(this.queryParams).then(res => {
                    this.userList = res.rows;
                    this.total = res.total;
                    this.loading = false
                });
            },
            rowSelect(row) {
                this.$emit('callback', row)
            }
        }
    };
</script>
<template>
    <div class="app-container">

        <el-row :gutter="10" class="mb8">
            <el-input v-model="queryParams.cno" placeholder="请输入案件号" clearable style="width: 200px;" />
            &nbsp;&nbsp;
            <el-button type="primary" icon="el-icon-search" @click="getList">搜索</el-button>
        </el-row>

        <el-table v-loading="loading" :data="caseList">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="案件号" align="center" prop="cno" width="150" />
            <el-table-column label="申请人" prop="party1Name">
                <template slot-scope="scope">
                    <el-tag>{{ scope.row.party1Type }}</el-tag>
                    &nbsp;&nbsp;
                    <span>{{ scope.row.party1Name }}</span>
                </template>
            </el-table-column>
            <el-table-column label="被申请人" prop="party2Name">
                <template slot-scope="scope">
                    <el-tag>{{ scope.row.party2Type }}</el-tag>
                    &nbsp;&nbsp;
                    <span>{{ scope.row.party2Name }}</span>
                </template>
            </el-table-column>
            <el-table-column label="所属调委会" align="center" prop="committee" width="120" />
            <el-table-column label="纠纷类别" align="center" prop="disputeType" width="120" />
            <el-table-column label="案件来源" align="center" prop="caseSource" width="120" />
            <el-table-column label="案件难度级别" align="center" prop="caseLevel" width="120" />
            <el-table-column label="调解员" align="center" prop="mediatorName" width="120" />
            <el-table-column label="记录员" align="center" prop="inputorName" width="120" />
            <el-table-column label="受理日期" align="center" prop="acceptDate" width="120">
                <template slot-scope="scope">
                    <span>{{ parseTime(scope.row.acceptDate, '{y}-{m}-{d}') }}</span>
                </template>
            </el-table-column>
            <el-table-column label="调解状态" align="center" prop="completed" width="120">
                <template slot-scope="scope">
                    <el-tag v-if="scope.row.completed == 1">待调解</el-tag>
                    <el-tag v-if="scope.row.completed == 9" type="info">已调解</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="操作" align="center" width="60">
                <template slot-scope="scope">
                    <el-link @click="rowSelect(scope.row)" class="el-icon-thumb" :underline="false">选择</el-link>
                </template>
            </el-table-column>
        </el-table>

        <pagination :total="total" @pagination="getList" />
    </div>
</template>

<script>

    import { listCase, delCase } from "@/api/biz/case";

    export default {
        data() {
            return {
                // 遮罩层
                loading: true,
                // 总条数
                total: 0,
                // 案件信息表格数据
                caseList: [],
                queryParams: {}
            };
        },
        created() {
            this.getList();
        },
        methods: {
            /** 查询案件信息列表 */
            getList() {
                this.loading = true;
                listCase(this.queryParams).then(response => {
                    this.caseList = response.rows;
                    this.total = response.total;
                    this.loading = false;
                });
            },
            rowSelect(row) {
                this.$emit('callback', row)
            }
        }
    };
</script>
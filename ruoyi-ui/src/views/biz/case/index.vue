<template>
    <div class="app-container">

        <el-row :gutter="10" class="mb8">
            <el-input v-model="queryParams.cno" placeholder="请输入案件号" clearable style="width: 200px;" />
            &nbsp;&nbsp;
            <el-button type="primary" icon="el-icon-search" @click="getList">搜索</el-button>
            <el-button type="primary" plain icon="el-icon-plus" @click="handleAdd" v-hasPermi="['system:case:add']">新增</el-button>
        </el-row>

        <el-table v-loading="loading" :data="caseList">
            <el-table-column type="selection" width="55" align="center" />
            <el-table-column label="案件号" align="center" prop="cno" width="120" />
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
            <!-- <el-table-column label="所属调委会" align="center" prop="committee" width="120" /> -->
            <el-table-column label="纠纷类别" align="center" prop="disputeType" width="120" />
            <el-table-column label="案件来源" align="center" prop="caseSource" width="120" />
            <el-table-column label="案件难度级别" align="center" prop="caseLevel" width="120" />
            <el-table-column label="调解员" align="center" prop="mediatorName" width="120" />
            <el-table-column label="记录员" align="center" prop="inputorName" width="120" />
            <el-table-column label="受理日期" align="center" prop="acceptDate" width="120">
                <template slot-scope="scope">
                    <span>{{scope.row.acceptDate}}</span>
                </template>
            </el-table-column>
            <el-table-column label="调解状态" align="center" prop="completed" width="100">
                <template slot-scope="scope">
                    <el-tag v-if="scope.row.completed == 1">待调解</el-tag>
                    <el-tag v-if="scope.row.completed == 9" type="info">已调解</el-tag>
                </template>
            </el-table-column>
            <el-table-column label="操作" align="center" width="140">
                <template slot-scope="scope">
                    <el-button type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)"
                        v-hasPermi="['system:case:edit']">修改
                    </el-button>
                    <el-button type="text" icon="el-icon-delete" @click="handleDelete(scope.row)"
                        v-hasPermi="['system:case:remove']">删除
                    </el-button>
                    <el-button type="text" icon="el-icon-phone">
                        <router-link :to="'/biz/case/workspace/' + scope.row.id" class="link-type">
                            进入调解室
                        </router-link>
                    </el-button>
                </template>
            </el-table-column>
        </el-table>

        <pagination :total="total" @pagination="getList" />
    </div>
</template>

<script>

    import { listCase, delCase } from "@/api/biz/case";
    import DOCUMENT from './document'
    import EDIT from './edit'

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
            /** 新增按钮操作 */
            handleAdd() {
                const _this = this
                _this.$dialog.open({
                    size: 'normal',
                    title: '添加案件信息',
                    component: EDIT,
                    callback: function () {
                        _this.getList()
                    }
                });
            },
            /** 修改按钮操作 */
            handleUpdate(row) {
                const _this = this
                _this.$dialog.open({
                    size: 'normal',
                    title: '修改案件信息',
                    component: EDIT,
                    data: { id: row.id },
                    callback: function () {
                        _this.getList()
                    }
                });
            },
            handleDocument(row) {
                const _this = this
                _this.$dialog.open({
                    size: 'normal',
                    title: '编辑案件文书',
                    component: DOCUMENT,
                    data: { id: row.id },
                    callback: function () {
                    }
                });
            },
            /** 删除按钮操作 */
            handleDelete(row) {
                this.$modal.confirm('是否确认删除案件信息编号为"' + row.cno + '"的数据项？').then(function () {
                    return delCase([row.id]);
                }).then(() => {
                    this.getList();
                    this.$modal.msgSuccess("删除成功");
                }).
                    catch(() => { }
                    );
            }
        }
    };
</script>
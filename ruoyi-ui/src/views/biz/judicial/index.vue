<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="judicialTitle">
        <el-input
          v-model="queryParams.judicialTitle"
          placeholder="请输入标题"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="姓名" prop="userName">
        <el-input
          v-model="userName"
          placeholder="请输入姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="queryParams.status" placeholder="状态" clearable>
          <el-option
            v-for="dict in dict.type.biz_judicial_status"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="时间">
        <el-date-picker
          v-model="dateRange"
          style="width: 240px"
          value-format="yyyy-MM-dd"
          type="daterange"
          range-separator="-"
          start-placeholder="开始日期"
          end-placeholder="结束日期"
        ></el-date-picker>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['biz:judicial:add']">新增</el-button>
      </el-form-item>
    </el-form>

    <el-table v-loading="loading" :data="judicialList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="50" align="center" />
      <el-table-column label="编号" width="50" align="center" prop="judicialId" />
      <el-table-column label="标题" width="300" align="center" prop="judicialTitle" />
      <el-table-column label="申请人姓名" align="center" prop="applicantName" />
      <el-table-column label="被申请人姓名" align="center" prop="respondentName" />
      <el-table-column label="状态" width="60" align="center">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.biz_judicial_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column label="创建时间" align="center" prop="createTime" width="160">
        <template slot-scope="scope">
          <span>{{ parseTime(scope.row.createTime) }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['biz:judicial:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['biz:judicial:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />
  </div>
</template>

<script>
import { listJudicial, getJudicial, delJudicial, addJudicial, updateJudicial } from "@/api/biz/judicial";
import EDIT from "./edit";

export default {
  name: "Judicial",
  dicts: ['biz_judicial_status'],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 司法调解表格数据
      judicialList: [],
      // 搜索姓名
      userName: null,
      // 日期范围
      dateRange: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        judicialTitle: null,
        applicantName: null,
        applicantSex: null,
        applicantCardtype: null,
        applicantId: null,
        applicantPhone: null,
        applicantAddress: null,
        applicantIdcard1: null,
        applicantIdcard2: null,
        respondentName: null,
        respondentSex: null,
        respondentCardtype: null,
        respondentId: null,
        respondentPhone: null,
        respondentAddress: null,
        respondentIdcard1: null,
        respondentIdcard2: null,
        status: null,
        mediationFile: null,
        judicialFile: null,
        courtReceipt: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        mediationFile: [
          { required: true, message: "调解申请书不能为空", trigger: "blur" }
        ],
        judicialFile: [
          { required: true, message: "司法确认申请书不能为空", trigger: "blur" }
        ],
      }
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 查询司法调解列表 */
    getList() {
      this.loading = true;
      this.queryParams["userName"] = this.userName;
      listJudicial(this.addDateRange(this.queryParams, this.dateRange)).then(response => {
        this.judicialList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        judicialId: null,
        judicialTitle: null,
        applicantName: null,
        applicantSex: null,
        applicantCardtype: null,
        applicantId: null,
        applicantPhone: null,
        applicantAddress: null,
        applicantIdcard1: null,
        applicantIdcard2: null,
        respondentName: null,
        respondentSex: null,
        respondentCardtype: null,
        respondentId: null,
        respondentPhone: null,
        respondentAddress: null,
        respondentIdcard1: null,
        respondentIdcard2: null,
        status: null,
        remark: null,
        mediationFile: null,
        judicialFile: null,
        courtReceipt: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.judicialId)
      this.single = selection.length!==1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      const _this = this
      _this.$dialog.open({
        title: '添加司法调解',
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
        title: '修改案件信息',
        component: EDIT,
        data: { id: row.judicialId },
        callback: function () {
          _this.getList()
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const judicialIds = row.judicialId || this.ids;
      this.$modal.confirm('是否确认删除司法调解编号为"' + judicialIds + '"的数据项？').then(function() {
        return delJudicial(judicialIds);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => {});
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('biz/judicial/export', {
        ...this.queryParams
      }, `judicial_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>

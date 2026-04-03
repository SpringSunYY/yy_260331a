<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
                  <el-form-item label="合同编号" prop="contractId">
                    <el-input
                        v-model="queryParams.contractId"
                        placeholder="请输入合同编号"
                        clearable
                        @keyup.enter="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同名称" prop="name">
                    <el-input
                        v-model="queryParams.name"
                        placeholder="请输入合同名称"
                        clearable
                        @keyup.enter="handleQuery"
                    />
                  </el-form-item>
                  <el-form-item label="合同类型" prop="type">
                    <el-select v-model="queryParams.type" style="width: 200px" placeholder="请选择合同类型" clearable>
                      <el-option
                          v-for="dict in contract_template_type"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="合同状态" prop="contractStatus">
                    <el-select v-model="queryParams.contractStatus" style="width: 200px" placeholder="请选择合同状态" clearable>
                      <el-option
                          v-for="dict in contract_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="校验状态" prop="status">
                    <el-select v-model="queryParams.status" style="width: 200px" placeholder="请选择校验状态" clearable>
                      <el-option
                          v-for="dict in third_party_status"
                          :key="dict.value"
                          :label="dict.label"
                          :value="dict.value"
                      />
                    </el-select>
                  </el-form-item>
                  <el-form-item label="创建时间" style="width: 308px">
                    <el-date-picker
                        v-model="daterangeCreateTime"
                        value-format="YYYY-MM-DD"
                        type="daterange"
                        range-separator="-"
                        start-placeholder="开始日期"
                        end-placeholder="结束日期"
                    ></el-date-picker>
                  </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
            type="primary"
            plain
            icon="Plus"
            @click="handleAdd"
            v-hasPermi="['contract:thirdPartyInfo:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="Edit"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['contract:thirdPartyInfo:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['contract:thirdPartyInfo:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="Download"
            @click="handleExport"
            v-hasPermi="['contract:thirdPartyInfo:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="thirdPartyInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
              <el-table-column label="编号" align="center" prop="id" v-if="columns[0].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="合同编号" align="center" prop="contractId" v-if="columns[1].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="合同名称" align="center" prop="name" v-if="columns[2].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="合同类型" align="center" prop="type" v-if="columns[3].visible">
                <template #default="scope">
                      <dict-tag :options="contract_template_type" :value="scope.row.type"/>
                </template>
              </el-table-column>
                <el-table-column label="合同文件" align="center" prop="fileUrl" width="100" v-if="columns[4].visible">
                <template #default="scope">
                  <file-view :file-url="scope.row.fileUrl"/>
                </template>
              </el-table-column>
                <el-table-column label="合同状态" align="center" prop="contractStatus" v-if="columns[5].visible">
                <template #default="scope">
                      <dict-tag :options="contract_status" :value="scope.row.contractStatus"/>
                </template>
              </el-table-column>
                <el-table-column label="密钥信息" align="center" prop="keyId" v-if="columns[6].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="校验状态" align="center" prop="status" v-if="columns[7].visible">
                <template #default="scope">
                      <dict-tag :options="third_party_status" :value="scope.row.status"/>
                </template>
              </el-table-column>
                <el-table-column label="备注" align="center" prop="remark" v-if="columns[8].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="创建人" align="center" prop="createBy" v-if="columns[9].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="用户" align="center" prop="userId" v-if="columns[10].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="创建时间" align="center" prop="createTime" width="180" v-if="columns[11].visible" :show-overflow-tooltip="true">
                <template #default="scope">
                  <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
                </template>
              </el-table-column>
                <el-table-column label="更新人" align="center" prop="updateBy" v-if="columns[12].visible" :show-overflow-tooltip="true"/>
                <el-table-column label="更新时间" align="center" prop="updateTime" width="180" v-if="columns[13].visible" :show-overflow-tooltip="true">
                <template #default="scope">
                  <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
                </template>
              </el-table-column>
        <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['contract:thirdPartyInfo:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['contract:thirdPartyInfo:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
        v-show="total>0"
        :total="total"
        v-model:page="queryParams.pageNum"
        v-model:limit="queryParams.pageSize"
        @pagination="getList"
    />

    <!-- 添加或修改第三方信息对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="thirdPartyInfoRef" :model="form" :rules="rules" label-width="80px">
                        <el-form-item label="合同编号" prop="contractId">
                          <el-input v-model="form.contractId" placeholder="请输入合同编号" />
                        </el-form-item>
                        <el-form-item label="合同名称" prop="name">
                          <el-input v-model="form.name" placeholder="请输入合同名称" />
                        </el-form-item>
                        <el-form-item label="合同类型" prop="type">
                          <el-select v-model="form.type" placeholder="请选择合同类型">
                            <el-option
                                v-for="dict in contract_template_type"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                            ></el-option>
                          </el-select>
                        </el-form-item>
                        <el-form-item label="合同文件" prop="fileUrl">
                          <file-upload v-model="form.fileUrl"/>
                        </el-form-item>
                        <el-form-item label="合同状态" prop="contractStatus">
                          <el-select v-model="form.contractStatus" placeholder="请选择合同状态">
                            <el-option
                                v-for="dict in contract_status"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                            ></el-option>
                          </el-select>
                        </el-form-item>
                        <el-form-item label="密钥信息" prop="keyId">
                          <el-input v-model="form.keyId" placeholder="请输入密钥信息" />
                        </el-form-item>
                        <el-form-item label="校验状态" prop="status">
                          <el-select v-model="form.status" placeholder="请选择校验状态">
                            <el-option
                                v-for="dict in third_party_status"
                                :key="dict.value"
                                :label="dict.label"
                                :value="dict.value"
                            ></el-option>
                          </el-select>
                        </el-form-item>
                        <el-form-item label="备注" prop="remark">
                          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
                        </el-form-item>
                        <el-form-item label="用户" prop="userId">
                          <el-input v-model="form.userId" placeholder="请输入用户" />
                        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="ThirdPartyInfo">
  import { listThirdPartyInfo, getThirdPartyInfo, delThirdPartyInfo, addThirdPartyInfo, updateThirdPartyInfo } from "@/api/contract/thirdPartyInfo";

  const { proxy } = getCurrentInstance();
      const { third_party_status, contract_template_type, contract_status } = proxy.useDict('third_party_status', 'contract_template_type', 'contract_status');

  const thirdPartyInfoList = ref([]);
  const open = ref(false);
  const loading = ref(true);
  const showSearch = ref(true);
  const ids = ref([]);
  const single = ref(true);
  const multiple = ref(true);
  const total = ref(0);
  const title = ref("");
          const daterangeCreateTime = ref([]);

  const data = reactive({
    form: {},
    // 导出地址
    exportUrl: 'contract/thirdPartyInfo/export',
    queryParams: {
      pageNum: 1,
      pageSize: 10,
                    contractId: null,
                    name: null,
                    type: null,
                    contractStatus: null,
                    status: null,
                    createTime: null,
    },
    rules: {
                    contractId: [
                { required: true, message: "合同编号不能为空", trigger: "blur" }
              ],
                    name: [
                { required: true, message: "合同名称不能为空", trigger: "blur" }
              ],
                    type: [
                { required: true, message: "合同类型不能为空", trigger: "change" }
              ],
                    fileUrl: [
                { required: true, message: "合同文件不能为空", trigger: "blur" }
              ],
                    contractStatus: [
                { required: true, message: "合同状态不能为空", trigger: "change" }
              ],
                    status: [
                { required: true, message: "校验状态不能为空", trigger: "change" }
              ],
                    createBy: [
                { required: true, message: "创建人不能为空", trigger: "blur" }
              ],
                    userId: [
                { required: true, message: "用户不能为空", trigger: "blur" }
              ],
                    createTime: [
                { required: true, message: "创建时间不能为空", trigger: "blur" }
              ],
    },
    //表格展示列
    columns: [
              { key: 0, label: '编号', visible: true },
                { key: 1, label: '合同编号', visible: true },
                { key: 2, label: '合同名称', visible: true },
                { key: 3, label: '合同类型', visible: true },
                { key: 4, label: '合同文件', visible: true },
                { key: 5, label: '合同状态', visible: true },
                { key: 6, label: '密钥信息', visible: true },
                { key: 7, label: '校验状态', visible: true },
                { key: 8, label: '备注', visible: true },
                { key: 9, label: '创建人', visible: true },
                { key: 10, label: '用户', visible: true },
                { key: 11, label: '创建时间', visible: true },
                { key: 12, label: '更新人', visible: true },
                { key: 13, label: '更新时间', visible: true },
      ],
  });

  const { queryParams, form, rules, columns, exportUrl } = toRefs(data);

  /** 查询第三方信息列表 */
  function getList() {
    loading.value = true;
            queryParams.value.params = {};
            if (null != daterangeCreateTime && '' != daterangeCreateTime) {
              queryParams.value.params["beginCreateTime"] = daterangeCreateTime.value[0];
              queryParams.value.params["endCreateTime"] = daterangeCreateTime.value[1];
            }
    listThirdPartyInfo(queryParams.value).then(response => {
            thirdPartyInfoList.value = response.rows;
      total.value = response.total;
      loading.value = false;
    });
  }

  // 取消按钮
  function cancel() {
    open.value = false;
    reset();
  }

  // 表单重置
  function reset() {
    form.value = {
                    id: null,
                    contractId: null,
                    name: null,
                    type: null,
                    fileUrl: null,
                    contractStatus: null,
                    keyId: null,
                    status: null,
                    remark: null,
                    createBy: null,
                    userId: null,
                    createTime: null,
                    updateBy: null,
                    updateTime: null
    };
    proxy.resetForm("thirdPartyInfoRef");
  }

  /** 搜索按钮操作 */
  function handleQuery() {
    queryParams.value.pageNum = 1;
    getList();
  }

  /** 重置按钮操作 */
  function resetQuery() {
            daterangeCreateTime.value = [];
    proxy.resetForm("queryRef");
    handleQuery();
  }

  // 多选框选中数据
  function handleSelectionChange(selection) {
    ids.value = selection.map(item => item.id);
    single.value = selection.length != 1;
    multiple.value = !selection.length;
  }

  /** 新增按钮操作 */
  function handleAdd() {
    reset();
    open.value = true;
    title.value = "添加第三方信息";
  }

  /** 修改按钮操作 */
  function handleUpdate(row) {
    reset();
    const _id = row.id || ids.value
    getThirdPartyInfo(_id).then(response => {
      form.value = response.data;
      open.value = true;
      title.value = "修改第三方信息";
    });
  }

  /** 提交按钮 */
  function submitForm() {
    proxy.$refs["thirdPartyInfoRef"].validate(valid => {
      if (valid) {
        if (form.value.id != null) {
          updateThirdPartyInfo(form.value).then(response => {
            proxy.$modal.msgSuccess("修改成功");
            open.value = false;
            getList();
          });
        } else {
          addThirdPartyInfo(form.value).then(response => {
            proxy.$modal.msgSuccess("新增成功");
            open.value = false;
            getList();
          });
        }
      }
    });
  }

  /** 删除按钮操作 */
  function handleDelete(row) {
    const _ids = row.id || ids.value;
    proxy.$modal.confirm('是否确认删除第三方信息编号为"' + _ids + '"的数据项？').then(function() {
      return delThirdPartyInfo(_ids);
    }).then(() => {
      getList();
      proxy.$modal.msgSuccess("删除成功");
    }).catch(() => {});
  }

  /** 导出按钮操作 */
  function handleExport() {
    proxy.download(exportUrl.value, {
      ...queryParams.value
    }, `thirdPartyInfo_${new Date().getTime()}.xlsx`)
  }

  getList();
</script>

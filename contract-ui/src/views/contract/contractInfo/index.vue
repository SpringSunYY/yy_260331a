<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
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
      <el-form-item label="甲方" prop="partyA">
        <el-input
            v-model="queryParams.partyA"
            placeholder="请输入甲方"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="乙方" prop="partyB">
        <el-input
            v-model="queryParams.partyB"
            placeholder="请输入乙方"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="合同状态" prop="status">
        <el-select v-model="queryParams.status" style="width: 200px" placeholder="请选择合同状态" clearable>
          <el-option
              v-for="dict in contract_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="审核状态" prop="auditStatus">
        <el-select v-model="queryParams.auditStatus" style="width: 200px" placeholder="请选择审核状态" clearable>
          <el-option
              v-for="dict in contract_audit_status"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="审核人" prop="auditUser">
        <el-input
            v-model="queryParams.auditUser"
            placeholder="请输入审核人"
            clearable
            @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="审核时间" style="width: 308px">
        <el-date-picker
            v-model="daterangeAuditTime"
            value-format="YYYY-MM-DD"
            type="daterange"
            range-separator="-"
            start-placeholder="开始日期"
            end-placeholder="结束日期"
        ></el-date-picker>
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
            v-hasPermi="['contract:contractInfo:add']"
        >新增
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="success"
            plain
            icon="Edit"
            :disabled="single"
            @click="handleUpdate"
            v-hasPermi="['contract:contractInfo:edit']"
        >修改
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="danger"
            plain
            icon="Delete"
            :disabled="multiple"
            @click="handleDelete"
            v-hasPermi="['contract:contractInfo:remove']"
        >删除
        </el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
            type="warning"
            plain
            icon="Download"
            @click="handleExport"
            v-hasPermi="['contract:contractInfo:export']"
        >导出
        </el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList" :columns="columns"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="contractInfoList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center"/>
      <el-table-column label="编号" align="center" prop="id" v-if="columns[0].visible" :show-overflow-tooltip="true"/>
      <el-table-column label="合同名称" align="center" prop="name" v-if="columns[1].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="合同类型" align="center" prop="type" v-if="columns[2].visible">
        <template #default="scope">
          <dict-tag :options="contract_template_type" :value="scope.row.type"/>
        </template>
      </el-table-column>
      <el-table-column label="合同文件" align="center" prop="fileUrl" width="100" v-if="columns[3].visible">
        <template #default="scope">
          <file-view :file-url="scope.row.fileUrl"/>
        </template>
      </el-table-column>
      <el-table-column label="甲方" align="center" prop="partyA" v-if="columns[4].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="乙方" align="center" prop="partyB" v-if="columns[5].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="金额" align="center" prop="amount" v-if="columns[6].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="条款补充" align="center" prop="terms" v-if="columns[7].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="合同状态" align="center" prop="status" v-if="columns[8].visible">
        <template #default="scope">
          <dict-tag :options="contract_status" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="密钥信息" align="center" prop="keyName" v-if="columns[9].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="签署时间" align="center" prop="signTime" width="180" v-if="columns[10].visible">
        <template #default="scope">
          <span>{{ parseTime(scope.row.signTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审核状态" align="center" prop="auditStatus" v-if="columns[11].visible">
        <template #default="scope">
          <dict-tag :options="contract_audit_status" :value="scope.row.auditStatus"/>
        </template>
      </el-table-column>
      <el-table-column label="审核人" align="center" prop="auditUser" v-if="columns[12].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="审核时间" align="center" prop="auditTime" width="180" v-if="columns[13].visible"
                       :show-overflow-tooltip="true">
        <template #default="scope">
          <span>{{ parseTime(scope.row.auditTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="审核描述" align="center" prop="auditDesc" v-if="columns[14].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="备注" align="center" prop="remark" v-if="columns[15].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="创建人" align="center" prop="userName" v-if="columns[16].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="创建时间" align="center" prop="createTime" width="180" v-if="columns[17].visible"
                       :show-overflow-tooltip="true">
        <template #default="scope">
          <span>{{ parseTime(scope.row.createTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="更新人" align="center" prop="updateBy" v-if="columns[18].visible"
                       :show-overflow-tooltip="true"/>
      <el-table-column label="更新时间" align="center" prop="updateTime" width="180" v-if="columns[19].visible"
                       :show-overflow-tooltip="true">
        <template #default="scope">
          <span>{{ parseTime(scope.row.updateTime, '{y}-{m}-{d} {h}:{i}:{s}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="操作" width="200" fixed="right" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)"
                     v-hasPermi="['contract:contractInfo:edit']"
                     v-if="scope.row.auditStatus !== '2'"
          >修改
          </el-button>
          <el-button
              link
              type="primary"
              @click="handleAudit(scope.row)"
              v-if="scope.row.auditStatus !== '2'"
              v-hasPermi="['contract:contractInfo:audit']"
          >审核
          </el-button>
          <el-button
              link
              type="primary"
              @click="handleSign(scope.row)"
              v-if="scope.row.status !== '3'"
              v-hasPermi="['contract:contractInfo:edit']"
          >签署
          </el-button>
          <el-button
              link
              type="primary"
              @click="handleThirdParty(scope.row)"
              v-hasPermi="['contract:thirdPartyInfo:add']"
          >第三方
          </el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)"
                     v-hasPermi="['contract:contractInfo:remove']">删除
          </el-button>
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

    <!-- 添加或修改合同信息对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="contractInfoRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="合同名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入合同名称"/>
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
          <file-upload :file-size="100" :limit="1" v-model="form.fileUrl"/>
        </el-form-item>
        <el-form-item label="甲方" prop="partyA">
          <el-input v-model="form.partyA" placeholder="请输入甲方"/>
        </el-form-item>
        <el-form-item label="乙方" prop="partyB">
          <el-input v-model="form.partyB" placeholder="请输入乙方"/>
        </el-form-item>
        <el-form-item label="金额" prop="amount">
          <el-input-number style="width: 100%" :min="0" :precision="2" v-model="form.amount" placeholder="请输入金额"/>
        </el-form-item>
        <el-form-item label="条款补充" prop="terms">
          <el-input v-model="form.terms" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
        <el-form-item label="密钥信息" prop="keyId">
          <el-select
              v-model="form.keyId"
              filterable
              remote
              reserve-keyword
              placeholder="请输入密钥名称"
              :remote-method="remoteGetKeyList"
              :loading="keyLoading"
              style="width: 100%"
          >
            <el-option
                v-for="item in keyList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <!--        <el-form-item label="审核状态" prop="auditStatus">-->
        <!--          <el-select v-model="form.auditStatus" placeholder="请选择审核状态">-->
        <!--            <el-option-->
        <!--                v-for="dict in contract_audit_status"-->
        <!--                :key="dict.value"-->
        <!--                :label="dict.label"-->
        <!--                :value="dict.value"-->
        <!--            ></el-option>-->
        <!--          </el-select>-->
        <!--        </el-form-item>-->
        <!--        <el-form-item label="审核人" prop="auditUser">-->
        <!--          <el-input v-model="form.auditUser" placeholder="请输入审核人"/>-->
        <!--        </el-form-item>-->
        <!--        <el-form-item label="审核时间" prop="auditTime">-->
        <!--          <el-date-picker clearable-->
        <!--                          v-model="form.auditTime"-->
        <!--                          type="date"-->
        <!--                          value-format="YYYY-MM-DD"-->
        <!--                          placeholder="请选择审核时间">-->
        <!--          </el-date-picker>-->
        <!--        </el-form-item>-->
        <!--        <el-form-item label="审核描述" prop="auditDesc">-->
        <!--          <el-input v-model="form.auditDesc" type="textarea" placeholder="请输入内容"/>-->
        <!--        </el-form-item>-->
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog :title="title" v-model="openThirdParty" width="500px" append-to-body>
      <el-form ref="contractInfoThirdPartyRef" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="合同名称" prop="name">
          <el-input v-model="form.name" :readonly="true" placeholder="请输入合同名称"/>
        </el-form-item>
        <el-form-item label="第三方用户" prop="userId">
          <el-select
              v-model="form.userId"
              filterable
              remote
              reserve-keyword
              placeholder="请输入用户名称"
              :remote-method="remoteGetThirdPartyList"
              :loading="thirdPartyLoading"
              style="width: 100%"
          >
            <el-option
                v-for="item in thirdPartyList"
                :key="item.userId"
                :label="item.userName"
                :value="item.userId"
            />
          </el-select>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitThirdParty">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog :title="title" v-model="openSign" width="500px" append-to-body>
      <el-form ref="contractInfoSignRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="密钥信息" prop="keyId">
          <el-select
              :disabled="true"
              v-model="form.keyId"
              filterable
              remote
              reserve-keyword
              placeholder="请输入密钥名称"
              :remote-method="remoteGetKeyList"
              :loading="keyLoading"
              style="width: 100%"
          >
            <el-option
                v-for="item in keyList"
                :key="item.id"
                :label="item.name"
                :value="item.id"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="私钥" prop="privateKey">
          <template #label>
                 <span>
                   <el-tooltip content='系统不会存储密钥信息，请自己保存' placement="top">
                     <el-icon><question-filled/></el-icon>
                   </el-tooltip>
                   密钥
                 </span>
          </template>
          <el-input v-model="form.privateKey" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitSign">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
    <el-dialog :title="title" v-model="openAudit" width="500px" append-to-body>
      <el-form ref="contractInfoAuditRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="审核状态" prop="auditStatus">
          <el-select v-model="form.auditStatus" placeholder="请选择审核状态">
            <el-option
                v-for="dict in contract_audit_status"
                :key="dict.value"
                :label="dict.label"
                :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="审核描述" prop="auditDesc">
          <el-input v-model="form.auditDesc" type="textarea" placeholder="请输入内容"/>
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitAudit">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="ContractInfo">
import {
  addContractInfo,
  auditContractInfo,
  delContractInfo,
  getContractInfo,
  listContractInfo,
  signContractInfo,
  updateContractInfo
} from "@/api/contract/contractInfo";
import {listKeyInfo} from "@/api/contract/keyInfo.js";
import {addThirdPartyInfo} from "@/api/contract/thirdPartyInfo.js";
import {allocatedUserListAll} from "@/api/system/role.js";

const {proxy} = getCurrentInstance();
const {
  contract_template_type,
  contract_audit_status,
  contract_status
} = proxy.useDict('contract_template_type', 'contract_audit_status', 'contract_status');

const contractInfoList = ref([]);
const open = ref(false);
const loading = ref(true);
const showSearch = ref(true);
const ids = ref([]);
const single = ref(true);
const multiple = ref(true);
const total = ref(0);
const title = ref("");
const daterangeAuditTime = ref([]);
const daterangeCreateTime = ref([]);

const keyList = ref([]);
const keyLoading = ref(false);
const keyQueryParams = reactive({
  pageNum: 1,
  pageSize: 100,
  name: null,
});
const getKeyList = () => {
  keyLoading.value = true;
  listKeyInfo(keyQueryParams).then(response => {
    keyList.value = response.rows;
    keyLoading.value = false;
  });
};
const remoteGetKeyList = (query) => {
  keyQueryParams.name = query;
  getKeyList();
}
const openAudit = ref(false)
const handleAudit = (row) => {
  reset()
  getContractInfo(row.id).then(response => {
    form.value = response.data;
    openAudit.value = true;
    title.value = "审核合同信息";
  });
}

const submitAudit = () => {
  proxy.$refs['contractInfoAuditRef'].validate(valid => {
    if (valid) {
      auditContractInfo(form.value).then(response => {
        if (response.code === 200) {
          proxy.$modal.msgSuccess("审核成功");
          openAudit.value = false;
          getList();
        }
      });
    }
  });
}

const openSign = ref(false)
const handleSign = (row) => {
  reset()
  getContractInfo(row.id).then(response => {
    form.value = response.data;
    openSign.value = true;
    title.value = "签署合同信息";
  });
}
const submitSign = () => {
  proxy.$refs['contractInfoSignRef'].validate(valid => {
    if (valid) {
      signContractInfo(form.value).then(response => {
        if (response.code === 200) {
          proxy.$modal.msgSuccess("签署成功");
          openSign.value = false;
          getList();
        }
      });
    }
  });
}

const openThirdParty = ref(false)
const thirdPartyList = ref([]);
const thirdPartyLoading = ref(false);
const thirdPartyQueryParams = reactive({
  pageNum: 1,
  pageSize: 100,
  userName: null,
  roleId: 100
});
const getThirdPartyList = () => {
  thirdPartyLoading.value = true;
  allocatedUserListAll(thirdPartyQueryParams).then(response => {
    thirdPartyList.value = response.rows;
    thirdPartyLoading.value = false;
  });
};
const remoteGetThirdPartyList = (query) => {
  thirdPartyQueryParams.name = query;
  getThirdPartyList();
}
const handleThirdParty = (row) => {
  reset()
  getThirdPartyList()
  form.value.contractId = row.id;
  form.value.name = row.name;
  openThirdParty.value = true;
  title.value = "分配第三方校验";
}
const submitThirdParty = () => {
  proxy.$refs['contractInfoThirdPartyRef'].validate(valid => {
    if (valid) {
      addThirdPartyInfo(form.value).then(response => {
        if (response.code === 200) {
          proxy.$modal.msgSuccess("分配成功");
          openThirdParty.value = false;
          getList();
        }
      });
    }
  });
}

const data = reactive({
  form: {},
  // 导出地址
  exportUrl: 'contract/contractInfo/export',
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: null,
    type: null,
    partyA: null,
    partyB: null,
    status: null,
    auditStatus: null,
    auditUser: null,
    auditTime: null,
    createTime: null,
  },
  rules: {
    name: [
      {required: true, message: "合同名称不能为空", trigger: "blur"}
    ],
    type: [
      {required: true, message: "合同类型不能为空", trigger: "change"}
    ],
    fileUrl: [
      {required: true, message: "合同文件不能为空", trigger: "blur"}
    ],
    partyA: [
      {required: true, message: "甲方不能为空", trigger: "blur"}
    ],
    partyB: [
      {required: true, message: "乙方不能为空", trigger: "blur"}
    ],
    amount: [
      {required: true, message: "金额不能为空", trigger: "blur"}
    ],
    keyId: [
      {required: true, message: "密钥信息不能为空", trigger: "change"}
    ],
    status: [
      {required: true, message: "合同状态不能为空", trigger: "change"}
    ],
    auditStatus: [
      {required: true, message: "审核状态不能为空", trigger: "change"}
    ],
    userId: [
      {required: true, message: "创建人不能为空", trigger: "blur"}
    ],
    createTime: [
      {required: true, message: "创建时间不能为空", trigger: "blur"}
    ],
    privateKey: [
      {required: true, message: "私钥不能为空", trigger: "blur"}
    ],
  },
  //表格展示列
  columns: [
    {key: 0, label: '编号', visible: true},
    {key: 1, label: '合同名称', visible: true},
    {key: 2, label: '合同类型', visible: true},
    {key: 3, label: '合同文件', visible: true},
    {key: 4, label: '甲方', visible: true},
    {key: 5, label: '乙方', visible: true},
    {key: 6, label: '金额', visible: true},
    {key: 7, label: '条款补充', visible: true},
    {key: 8, label: '合同状态', visible: true},
    {key: 9, label: '密钥信息', visible: true},
    {key: 10, label: '签署时间', visible: true},
    {key: 11, label: '审核状态', visible: true},
    {key: 12, label: '审核人', visible: true},
    {key: 13, label: '审核时间', visible: false},
    {key: 14, label: '审核描述', visible: false},
    {key: 15, label: '备注', visible: true},
    {key: 16, label: '创建人', visible: true},
    {key: 17, label: '创建时间', visible: true},
    {key: 18, label: '更新人', visible: false},
    {key: 19, label: '更新时间', visible: false},
  ],
});

const {queryParams, form, rules, columns, exportUrl} = toRefs(data);

/** 查询合同信息列表 */
function getList() {
  loading.value = true;
  queryParams.value.params = {};
  if (null != daterangeAuditTime && '' != daterangeAuditTime) {
    queryParams.value.params["beginAuditTime"] = daterangeAuditTime.value[0];
    queryParams.value.params["endAuditTime"] = daterangeAuditTime.value[1];
  }
  if (null != daterangeCreateTime && '' != daterangeCreateTime) {
    queryParams.value.params["beginCreateTime"] = daterangeCreateTime.value[0];
    queryParams.value.params["endCreateTime"] = daterangeCreateTime.value[1];
  }
  listContractInfo(queryParams.value).then(response => {
    contractInfoList.value = response.rows;
    total.value = response.total;
    loading.value = false;
  });
}

// 取消按钮
function cancel() {
  open.value = false;
  openThirdParty.value = false;
  openAudit.value = false;
  openSign.value = false;
  reset();
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    name: null,
    type: null,
    fileUrl: null,
    partyA: null,
    partyB: null,
    amount: null,
    terms: null,
    status: null,
    keyId: null,
    auditStatus: null,
    auditUser: null,
    auditTime: null,
    auditDesc: null,
    remark: null,
    userId: null,
    createTime: null,
    updateBy: null,
    updateTime: null
  };
  proxy.resetForm("contractInfoRef");
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1;
  getList();
}

/** 重置按钮操作 */
function resetQuery() {
  daterangeAuditTime.value = [];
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
  title.value = "添加合同信息";
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset();
  const _id = row.id || ids.value
  getContractInfo(_id).then(response => {
    form.value = response.data;
    open.value = true;
    title.value = "修改合同信息";
  });
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["contractInfoRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateContractInfo(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功");
          open.value = false;
          getList();
        });
      } else {
        addContractInfo(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除合同信息编号为"' + _ids + '"的数据项？').then(function () {
    return delContractInfo(_ids);
  }).then(() => {
    getList();
    proxy.$modal.msgSuccess("删除成功");
  }).catch(() => {
  });
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download(exportUrl.value, {
    ...queryParams.value
  }, `contractInfo_${new Date().getTime()}.xlsx`)
}

getList();
getKeyList()
</script>

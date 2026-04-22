<template>
  <a-card title="DANH SÁCH USERS">
    <div
      style="
        margin-bottom: 20px;
        display: flex;
        align-items: center;
        flex-wrap: wrap;
        gap: 15px;
      "
    >
      <span
        style="
          font-weight: bold;
          color: #555;
          font-size: 14px;
          white-space: nowrap;
        "
      >
        Tim kiem
      </span>

      <a-input
        v-model:value="searchText"
        placeholder="Tìm theo mã, tiêu đề hoặc tác giả..."
        @keyup.enter="onSearch"
        allow-clear
        style="
          width: 300px;
          height: 32px;
          border: 1px solid #d9d9d9;
          border-radius: 4px;
          z-index: 1000;
        "
      />

      <a-button
        type="primary"
        @click="onSearch"
        style="
          width: 32px;
          height: 32px;
          display: flex;
          align-items: center;
          justify-content: center;
          border-radius: 50%;
          background-color: #1890ff;
        "
      >
        <SearchOutlined />
      </a-button>

      <a-button
        @click="resetSearch"
        style="
          width: 32px;
          height: 32px;
          display: flex;
          align-items: center;
          justify-content: center;
          background-color: #d9d;
          color: white;
          border-radius: 50%;
          border: none;
        "
      >
        <RedoOutlined />
      </a-button>

      <a-button
        @click="InSert"
        style="
          width: 32px;
          height: 32px;
          display: flex;
          align-items: center;
          justify-content: center;
          background-color: #d9d9d9;
          border-radius: 50%;
          border: none;
        "
      >
        <PlusOutlined />
      </a-button>
    </div>

    <a-table
      :dataSource="user"
      :columns="columns"
      rowKey="MATK"
      :loading="loading"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'PASSWORD'">
          <div style="display: flex; align-items: center; gap: 8px">
            <span>
              {{ record.showPassword ? record.PASSWORD : "********" }}
            </span>
            <a @click="record.showPassword = !record.showPassword">
              <EyeOutlined v-if="!record.showPassword" />
              <EyeInvisibleOutlined v-else />
            </a>
          </div>
        </template>

        <template v-if="column.key == 'action'">
          <div style="display: flex; gap: 10px; justify-content: center">
            <a-button
              type="primary"
              shape="circle"
              @click="openEditModal(record)"
              style="background-color: #1890ff; border-color: #1890ff"
            >
              <template #icon><EditOutlined /></template>
            </a-button>

            <a-popconfirm
              title="Bạn có chắc chắn muốn xóa sách này không?"
              ok-text="Xóa"
              cancel-text="Hủy"
              @confirm="handleDelete(record.MATK)"
            >
              <a-button type="primary" danger shape="circle">
                <template #icon><MinusOutlined /></template>
              </a-button>
            </a-popconfirm>
          </div>
        </template>
      </template>
    </a-table>
  </a-card>
  <a-modal
    v-model:open="isModalOpen"
    :title="formData.MATK ? 'CẬP NHẬT SÁCH:' + formData.MATK : 'THÊM SÁCH MỚI'"
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form-item label="USERNAME">
      <a-input v-model:value="formData.USERNAME" placeholder="Nhập ten tk..." />
    </a-form-item>

    <a-form-item label="EMAIL">
      <a-input v-model:value="formData.EMAIL" placeholder="Nhập EMAIL..." />
    </a-form-item>

    <a-form-item label="PASSWORD">
      <a-input-password
        v-model:value="formData.PASSWORD"
        placeholder="Nhập PASSWORD..."
        allow-clear
      />
    </a-form-item>

    <a-form-item
      label="CONFIRM PASSWORD"
      has-feedback
      :validate-status="
        formData.PASSWORD === confirmPassword ? 'success' : 'error'
      "
      :help="
        formData.PASSWORD !== confirmPassword ? 'Mật khẩu không khớp!' : ''
      "
    >
      <a-input-password
        v-model:value="confirmPassword"
        placeholder="Xác nhận lại PASSWORD..."
        allow-clear
      />
    </a-form-item>
    
    <a-form-item label="NAME">
      <a-input v-model:value="formData.NAME" placeholder="Nhap ho va ten..." />
    </a-form-item>
    <a-form-item label="Ma khach hang">
      <a-select
        v-model:value="formData.MAKH"
        placeholder="Nhập mã khach hang..."
        allow-clear
      >
        <a-select-option
          v-for="kh in customers"
          :key="kh.MAKH"
          :value="kh.MAKH"
        >
          <div
            style="
              display: flex;
              justify-content: space-between;
              align-items: center;
            "
          >
            <span>{{ kh.FULLNAME }}</span>

            <span style="color: red">{{ kh.MAKH }}</span>
          </div>
        </a-select-option>
      </a-select>
    </a-form-item>

    <a-form-item label="ROLE">
      <a-select v-model:value="formData.ROLE" placeholder="Chọn vai trò">
        <a-select-option v-for="role in roleOptions" :key="role" :value="role">
          {{ role }}
        </a-select-option>
      </a-select>
    </a-form-item>
  </a-modal>
</template>

<script>
import axios from "axios";
import { useMenu } from "../../../stores/use-menu.js";
import {
  SearchOutlined,
  RedoOutlined,
  MinusOutlined,
  EditOutlined,
  PlusOutlined,
  EyeOutlined,
  EyeInvisibleOutlined,
} from "@ant-design/icons-vue";
import { message } from "ant-design-vue";

export default {
  components: {
    SearchOutlined,
    RedoOutlined,
    MinusOutlined,
    EditOutlined,
    PlusOutlined,
    EyeOutlined,
    EyeInvisibleOutlined,
  },

  data() {
    return {
      user: [],
      loading: false,
      searchText: "",
      customers: [],
      columns: [
        { title: "MATK", dataIndex: "MATK", key: "MATK", width: 100 },
        {
          title: "USERNAME",
          dataIndex: "USERNAME",
          key: "USERNAME",
          width: 100,
        },
        {
          title: "EMAIL",
          dataIndex: "EMAIL",
          key: "EMAIL",
          width: 100,
        },
        {
          title: "PASSWORD",
          dataIndex: "PASSWORD",
          key: "PASSWORD",
          width: 100,
        },
        { title: "NAME", dataIndex: "NAME", key: "NAME", width: 100 },
        { title: "MAKH", dataIndex: ["MAKH", "MAKH"], key: "MAKH", width: 100 },
        { title: "ROLE", dataIndex: "ROLE", key: "ROLE", width: 100 },
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
      isModalOpen: false,
      roleOptions: ["ADMIN", "EMPLOYEE", "CUSTOMER"],
      confirmPassword: "",
      formData: {
        USERNAME: "",
        EMAIL: "",
        PASSWORD: "",
        NAME: "",
        MAKH: "",
        ROLE: "",
      },
    };
  },

  created() {
    this.getUser();
    this.getCustomers();
    useMenu().onSelectedKeys(["users-user"]);
  },
  methods: {
    InSert() {
      this.isModalOpen = true;
      ((this.confirmPassword = ""),
        (this.formData = {
          USERNAME: "",
          EMAIL: "",
          PASSWORD: "",
          NAME: "",
          MAKH: "",
          ROLE: "",
        }));
    },

    async openEditModal(record) {
      this.isModalOpen = true;
      this.confirmPassword = record.PASSWORD;
      this.formData = {
        ...record,
        MAKH: record.MAKH?.MAKH,
      };
    },

    async handleSave() {
      if (this.formData.PASSWORD !== this.confirmPassword) {
        message.error("Mật khẩu xác nhận không khớp, vui lòng kiểm tra lại!");
        return;
      }
      try {
        if (this.formData.MATK) {
          await axios.put(
            `http://localhost:8080/identity/user/${this.formData.MATK}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(
            "http://localhost:8080/identity/user",
            this.formData,
          );
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getUser();
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },
    async getUser(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/user/search?keyword=${keyword}`
          : "http://localhost:8080/identity/user";

        const response = await axios.get(url);
        this.user = response.data.map((u) => ({ ...u, showPassword: false }));
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },
    async handleDelete(userId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/user/${userId}`,
        );
        message.success(response.data);

        this.getUser();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    async getCustomers() {
      try {
        const response = await axios.get(
          "http://localhost:8080/identity/custom",
        );
        this.customers = response.data;
      } catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },
    onSearch() {
      this.getUser(this.searchText);
    },
    resetSearch() {
      this.searchText = "";
      this.getUser();
    },
  },
};
</script>

<template>
  <a-card title="DANH SÁCH CUSTOMERS ">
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
        Tìm kiếm sách:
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

      <!-- Tim kiem -->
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
      <!-- load du lieu -->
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

      <!-- Them du lieu -->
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
      :dataSource="customers"
      :loading="loading"
      rowKey="MAKH"
      :columns="columns"
    >
      <template #bodyCell="{ column, record }">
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
              @confirm="handleDelete(record.MAKH)"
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
    :title="formData.MAKH ? 'CẬP NHẬT SÁCH: ' + formData.MAKH :  'THÊM SÁCH MỚI'"
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form layout="vertical">
      <a-form-item label="HO TEN">
        <a-input
          v-model:value="formData.FULLNAME"
          placeholder="Nhập ho ten..."
        />
      </a-form-item>

      <a-form-item label="EMAIL">
        <a-input v-model:value="formData.EMAIL" placeholder="Nhập email..." />
      </a-form-item>

      <a-form-item label="PHONE" style="flex: 1">
        <a-input v-model:value="formData.PHONE" style="width: 100%" :min="0" />
      </a-form-item>
    
      <a-form-item label="ADDRESS">
        <a-input
          v-model:value="formData.ADDRESS"
          placeholder="Nhập address..."
        />
      </a-form-item>
    </a-form>
  </a-modal>
</template>
<script>
import axios from "axios";
import { useMenu } from "../../../stores/use-menu.js";
import {
  SearchOutlined,
  RedoOutlined,
  MinusOutlined,
  PlusOutlined,
  EditOutlined
} from "@ant-design/icons-vue";
import { message } from "ant-design-vue";

export default {
  components: {
    SearchOutlined,
    RedoOutlined,
    MinusOutlined,
    PlusOutlined,
    EditOutlined
  },

  data() {
    return {
      customers: [],
      loading: false,
      searchText: "",
      columns: [
        { title: "MAKH", dataIndex: "MAKH", key: "MAKH", width: 100 },
        {
          title: "FULLNAME",
          dataIndex: "FULLNAME",
          key: "FULLNAME",
          width: 100,
        },
        { title: "EMAIL", dataIndex: "EMAIL", key: "EMAIL", width: 100 },
        { title: "PHONE", dataIndex: "PHONE", key: "PHONE", width: 100 },
        { title: "ADDRESS", dataIndex: "ADDRESS", key: "ADDRESS", width: 100 },
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
      isModalOpen: false,
      formData: {
        FULLNAME: "",
        EMAIL: "",
        PHONE: 0,
        ADDRESS: "",
      },
    };
  },

  created() {
    this.getCustomers();
    useMenu().onSelectedKeys(["users-customers"]);
  },

  methods: {
    InSert() {
      this.isModalOpen = true;

      //reset form ve trang khi mo
      this.formData = {
        FULLNAME: "",
        EMAIL: "",
        PHONE: 0,
        ADDRESS: "",
      };
    },
    async handleSave() {
      try {
        if (this.formData.MAKH) {
          await axios.put(
            `http://localhost:8080/identity/custom/${this.formData.MAKH}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(
            "http://localhost:8080/identity/custom",
            this.formData,
          );
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getCustomers(); // Load lai ds
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },
    async openEditModal(record)
    {
      this.isModalOpen=true;
      
      this.formData={
        ...record,
      };
    },
    async getCustomers(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/custom/search?keyword=${keyword}`
          : "http://localhost:8080/identity/custom";

        const response = await axios.get(url);
        this.customers = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },
    async handleDelete(khachhangId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/custom/${khachhangId}`,
        );

        // Hien thong bao tu be, thong bao thanh cong
        message.success(response.data);

        // Load lai danh sach
        this.getCustomers();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getCustomers(this.searchText);
    },
    resetSearch() {
      this.searchText = "";
      this.getCustomers();
    },
  },
};
</script>

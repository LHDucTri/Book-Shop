<template>
  <a-card title="DANH SÁCH ORDERS">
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
      :dataSource="orders"
      :columns="columns"
      rowKey="MADATHANG"
      :loading="loading"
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
              @confirm="handleDelete(record.MADATHANG)"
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
    :title="
      formData.MADATHANG
        ? 'CẬP NHẬT SÁCH:' + formData.MADATHANG
        : 'THÊM SÁCH MỚI'
    "
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form-item label="MAKH">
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

    <a-form-item label="TOTALPRICE">
      <a-input
        v-model:value="formData.TOTALPRICE"
        placeholder="Nhập TOTALPRICE..."
      />
    </a-form-item>

    <a-form-item label="STATUS">
      <a-input v-model:value="formData.STATUS" placeholder="Nhập STATUS..." />
    </a-form-item>
  </a-modal>
</template>
<script>
import axios from "axios";
import { useMenu } from "../../../stores/use-menu.js";
import {
  RedoOutlined,
  SearchOutlined,
  MinusOutlined,
  EditOutlined,
  PlusOutlined,
} from "@ant-design/icons-vue";
import { message } from "ant-design-vue";

export default {
  components: {
    RedoOutlined,
    SearchOutlined,
    MinusOutlined,
    EditOutlined,
    PlusOutlined,
  },
  data() {
    return {
      orders: [],
      loading: false,
      searchText: "",
      customers: [],
      columns: [
        {
          title: "MÃ ĐẶT ",
          dataIndex: "MADATHANG",
          key: "MADATHANG",
          width: 100,
        },
        {
          title: "MÃ KHÁCH HÀNG",
          dataIndex: ["MAKH", "MAKH"],
          key: "MAKH",
          width: 100,
        },
        {
          title: "GIÁ TIỀN",
          dataIndex: "TOTALPRICE",
          key: "TOTALPRICE",
          width: 100,
        },
        { title: "STATUS", dataIndex: "STATUS", key: "STATUS", width: 100 },
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
      isModalOpen: false,
      formData: {
        MAKH: "",
        TOTALPRICE: "",
        STATUS: "",
      },
    };
  },

  created() {
    this.getOrders(); // Goi API
    this.getCustomers();
    useMenu().onSelectedKeys(["order-orders"]);
  },

  methods: {
    InSert() {
      this.isModalOpen = true;

      this.formData = {
        MAKH: "",
        TOTALPRICE: "",
        STATUS: "",
      };
    },

    async openEditModal(record) {
      this.isModalOpen = true;

      this.formData = {
        ...record,
        MAKH: record.MAKH?.MAKH,
      };
    },
    async handleSave() {
      try {
        if (this.formData.MADATHANG) {
          await axios.put(
            `http://localhost:8080/identity/orders/${this.formData.MADATHANG}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(
            "http://localhost:8080/identity/orders",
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

    async getOrders(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/orders/search?keyword=${keyword}`
          : "http://localhost:8080/identity/orders";

        const response = await axios.get(url);
        this.orders = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },
    async handleDelete(orderId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/orders/${orderId}`,
        );
        message.success(response.data);

        this.getOrders();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getOrders(this.searchText);
    },

    resetSearch() {
      ((this.searchText = ""), this.getOrders());
    },
  },
};
</script>

<template>
  <a-card title="DANH SÁCH ORDERITEM">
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
      </span>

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
      :dataSource="orderitem"
      rowKey="MACTDATHANG"
      :columns="columns"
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
              title=""
              ok-text="Xoa"
              cancel-text="Huy"
              @confirm="handleDelete(record.MACTDATHANG)"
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
      formData.MACTDATHANG ? 'CẬP NHẬT:' + formData.MACTDATHANG : 'THÊM MỚI'
    "
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form layout="vertical">
      <a-form-item label="MADATHANG">
        <a-select
          v-model:value="formData.MADATHANG"
          placeholder="Nhập mã"
          allow-clear
        >
          <a-select-option
            v-for="or in orders"
            :key="or.MADATHANG"
            :value="or.MADATHANG"
          >
            <div
              style="
                display: flex;
                justify-content: space-between;
                align-items: center;
              "
            >
              <span style="color: red">{{ or.MADATHANG }}</span>
            </div>
          </a-select-option>
        </a-select>
      </a-form-item>

      <a-form-item label="Mã ">
        <a-select
          v-model:value="formData.MASACH"
          placeholder="Nhập mã sach ..."
          allow-clear
        >
          <a-select-option v-for="b in book" :key="b.MASACH" :value="b.MASACH">
            <div
              style="
                display: flex;
                justify-content: space-between;
                align-items: center;
              "
            >
              <span>{{ b.TITLE }}</span>

              <span style="color: red">{{ b.MASACH }}</span>
            </div>
          </a-select-option>
        </a-select>
      </a-form-item>

      <a-form-item label="QUANTITY" style="flex: 1">
        <a-input
          v-model:value="formData.QUANTITY"
          style="width: 100%"
          :min="0"
        />
      </a-form-item>

      <a-form-item label="UNIT_PRICE" style="flex: 1">
        <a-input
          v-model:value="formData.UNIT_PRICE"
          style="width: 100%"
          :min="0"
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
  EditOutlined,
} from "@ant-design/icons-vue";
import { message } from "ant-design-vue";

export default {
  components: {
    RedoOutlined,
    SearchOutlined,
    MinusOutlined,
    PlusOutlined,
    EditOutlined,
  },

  data() {
    return {
      orders: [],
      book: [],
      orderitem: [],
      formData: {
        MADATHANG: "",
        MASACH: "",
        QUANTITY: 0,
        UNIT_PRICE: 0,
      },
      loading: false,
      searchText: "",
      orderitem: [],
      columns: [
        {
          title: "MACTDATHANG",
          dataIndex: "MACTDATHANG",
          key: "MACTDATHANG",
          width: 100,
        },
        {
          title: "MADATHANG",
          dataIndex: ["MADATHANG", "MADATHANG"],
          key: "MADATHANG",
          width: 100,
        },
        {
          title: "MASACH",
          dataIndex: ["MASACH", "MASACH"],
          key: "MASACH",
          width: 100,
        },
        {
          title: "QUANTITY",
          dataIndex: "QUANTITY",
          key: "QUANTITY",
          width: 100,
        },
        {
          title: "UNIT_PRICE",
          dataIndex: "UNIT_PRICE",
          key: "UNIT_PRICE",
          width: 100,
        },
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
      isModalOpen: false,
    };
  },
  created() {
    this.getOrderitem();
    this.getOrders();
    this.getBook();
    useMenu().onSelectedKeys(["order-orderitem"]);
  },
  methods: {
    InSert() {
      this.isModalOpen = true;

      this.formData = {
        MADATHANG: "",
        MASACH: "",
        QUANTITY: 0,
        UNIT_PRICE: 0,
      };
    },

    async openEditModal(record) {
      this.isModalOpen = true;

      this.formData = {
        ...record,
        MADATHANG: record.MADATHANG?.MADATHANG,
        MASACH: record.MASACH?.MASACH,
      };
    },
    async handleSave() {
      try {
        if (this.formData.MACTDATHANG) {
          await axios.put(
            `http://localhost:8080/identity/orders_item/${this.formData.MACTDATHANG}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(`http://localhost:8080/identity/orders_item`, this.formData);
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getOrderitem();
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },

    async handleDelete(orderitemId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/orders_item/${orderitemId}`,
        );

        // Hiện thông báo từ Backend trả về
        message.success(response.data);

        this.getOrderitem();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    async getOrders() {
      try {
        const response = await axios.get(
          "http://localhost:8080/identity/orders",
        );
        this.orders = response.data;
      } catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },

    async getBook() {
      try {
        const response = await axios.get("http://localhost:8080/identity/book");
        this.book = response.data;
      } catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },

    async getOrderitem(keyword = "") {
      this.loading = true; // Nay giup cho trai nghiem nguoi dung
      try {
        const url = keyword
          ? `http://localhost:8080/identity/orders_item/search?keyword=${keyword}`
          : "http://localhost:8080/identity/orders_item";

        const response = await axios.get(url);
        this.orderitem = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },

    onSearch() {
      const keyword = this.searchText.trim();
      this.getOrderitem(keyword);
    },
    resetSearch() {
      this.searchText = "";
      this.getOrderitem();
    },
  },
};
</script>

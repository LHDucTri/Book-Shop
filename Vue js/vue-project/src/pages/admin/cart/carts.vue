<template>
  <a-card title="DANH SÁCH CART">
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
      :dataSource="carts"
      :columns="columns"
      rowKey="MADONHANG"
      :loading="loading"
    >
      <!--Ham nay dung  -->

      <!-- <template #bodyCell="{column, record}">
                <template v-if="column.key == 'MAKH'">       
                        <span>
                            {{ record.MAKH?.MAKH }}
                        </span>
                </template>

            </template> -->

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
              ok-text="Xoa"
              cancel-text="Huy"
              @confirm="handleDelete(record.MADONHANG)"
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
      formData.MADONHANG
        ? 'CẬP NHẬT SÁCH:' + formData.MADONHANG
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
    SearchOutlined,
    RedoOutlined,
    MinusOutlined,
    PlusOutlined,
    EditOutlined,
  },

  data() {
    return {
      carts: [],
      customers: [],
      loading: false,
      searchText: "",
      columns: [
        {
          title: "MÃ ĐƠN HÀNG",
          dataIndex: "MADONHANG",
          key: "MADONHANG",
          width: 100,
        },
        {
          title: "MÃ KHÁCH HÀNG",
          dataIndex: ["MAKH", "MAKH"],
          key: "MAKH",
          width: 100,
        },
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
      isModalOpen: false,
      formData: {
        MAKH: "",
      },
    };
  },
  created() {
    this.getCart();
    this.getCustomers();
    useMenu().onSelectedKeys(["cart-carts"]);
  },
  methods: {
    InSert() {
      this.isModalOpen = true;

      this.formData = {
        MAKH: "",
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
        if (this.formData.MADONHANG) {
          await axios.put(
            `http://localhost:8080/identity/cart/${this.formData.MADONHANG}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(
            `http://localhost:8080/identity/cart`,
            this.formData,
          );
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getCart();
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

    async getCart(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/cart/search?keyword=${keyword}`
          : "http://localhost:8080/identity/cart";

        const response = await axios.get(url);
        this.carts = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },
    async handleDelete(cartId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/cart/${cartId}`,
        );
        message.success(response.data);

        this.getCart();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getCart(this.searchText);
    },

    resetSearch() {
      ((this.searchText = ""), this.getCart());
    },
  },
};
</script>

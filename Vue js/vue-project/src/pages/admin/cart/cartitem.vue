<template>
  <a-card title="DANH SÁCH CARTITEM">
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
        @keyup.enter="onSearch"
        v-model:value="searchText"
        placeholder="Tìm theo mã, tiêu đề hoặc tác giả..."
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
        @click="Insert"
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
      :dataSource="cartitem"
      :columns="columns"
      rowKey="MACTDONHANG"
      :loading="loading"
    >
      <template #bodyCell="{ record, column }">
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
              title="Bạn có chắc chắn muốn xóa"
              ok-text="Xoa"
              cancel-text="Huy"
              @confirm="handleDelete(record.MACTDONHANG)"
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
      formData.MACTDONHANG
        ? 'CẬP NHẬT SÁCH:' + formData.MACTDONHANG
        : 'THÊM SÁCH MỚI'
    "
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form-item label="MADONHANG">
      <a-select
        v-model:value="formData.MADONHANG"
        placeholder="Nhập mã..."
        allow-clear
      >
        <a-select-option
          v-for="cart in carts"
          :key="cart.MADONHANG"
          :value="cart.MADONHANG"
        >
          <div
            style="
              display: flex;
              justify-content: space-between;
              align-items: center;
            "
          >
            <span style="color: red">{{ cart.MADONHANG }}</span>
          </div>
        </a-select-option>
      </a-select>
    </a-form-item>

    <a-form-item label="MASACH">
      <a-select
        v-model:value="formData.MASACH"
        placeholder="Nhập mã.."
        allow-clear
      >
        <a-select-option
          v-for="sach in book"
          :key="sach.MASACH"
          :value="sach.MASACH"
        >
          <div
            style="
              display: flex;
              justify-content: space-between;
              align-items: center;
            "
          >
            <span>{{ sach.TITLE }}</span>
            <span style="color: red">{{ sach.MASACH }}</span>
          </div>
        </a-select-option>
      </a-select>
    </a-form-item>

    <a-form-item label="Số lượng" style="flex: 1">
          <a-input
            v-model:value="formData.QUANTITY"
            style="width: 100%"
            :min="0"
          />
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
      book: [],
      loading: false,
      cartitem: [],
      searchText: "",
      isModalOpen:false,
      formData: {
        MADONHANG: "",
        MASACH: "",
        QUANTITY: 0,
      },
      columns: [
        {
          title: "MACTDONHANG",
          dataIndex: "MACTDONHANG",
          key: "MACTDONHANG",
          width: 100,
        },
        {
          title: "MADONHANG",
          dataIndex: ["MADONHANG", "MADONHANG"],
          key: "MADONHANG",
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
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],
    };
  },
  created() {
    this.getCartitem();
    this.getCart();
    this.getBook();
    useMenu().onSelectedKeys(["cart-cartitem"]);
  },
  methods: {
    Insert() {
      this.isModalOpen = true;
      this.formData = {
        MADONHANG: "",
        MASACH: "",
        QUANTITY: 0,
      };
    },

    async handleSave() {
      try {
        if (this.formData.MACTDONHANG) {
          await axios.put(
            `http://localhost:8080/identity/cart_items/${this.formData.MACTDONHANG}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          await axios.post(
            `http://localhost:8080/identity/cart_items`,
            this.formData,
          );
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getCartitem();
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },

    async openEditModal(record) 
    {
      this.isModalOpen = true;

      this.formData = {
        ...record,
        MADONHANG: record.MADONHANG?.MADONHANG,
        MASACH: record.MASACH?.MASACH,
      };
    },

    async getCartitem(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/cart_items/search?keyword=${keyword}`
          : "http://localhost:8080/identity/cart_items";
        const response = await axios.get(url);
        this.cartitem = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },

    async getBook(){
    try{
        const response= await axios.get("http://localhost:8080/identity/book");
        this.book=response.data;

    }catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },

    async getCart(){
        try{
            const response= await axios.get("http://localhost:8080/identity/cart");
            this.carts=response.data;
        }catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },

    async handleDelete(cart_itemId) {
      try {
        // Gọi đến API bạn đã cung cấp: @DeleteMapping("/{bookId}")
        const response = await axios.delete(
          `http://localhost:8080/identity/cart_items/${cart_itemId}`,
        );

        // Hiện thông báo từ Backend trả về
        message.success(response.data);

        // Tải lại danh sách sau khi xóa thành công
        this.getCartitem();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getCartitem(this.searchText);
    },
    resetSearch() {
      this.searchText = "";
      this.getCartitem();
    },
  },
};
</script>

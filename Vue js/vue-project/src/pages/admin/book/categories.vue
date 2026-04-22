<template>
  <a-card title="DANH SÁCH CATEGORIES">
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
        @keyup.enter="onSearch"
        allow-clear
        placeholder="Tìm theo mã, tiêu đề hoặc tác giả..."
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
      :dataSource="categories"
      :columns="columns"
      rowKey="MATHELOAISACH"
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
              @confirm="handleDelete(record.MATHELOAISACH)"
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
    :title="formData.MAKH ? 'CẬP NHẬT : ' + formData.MAKH : 'THÊM MỚI'"
    @ok="handleSave"
    ok-text="Luu"
    cancel-text="Huy"
  >
    <a-form layout="vertical">
      <a-form-item label="NAME">
        <a-input v-model:value="formData.NAME" placeholder="Nhập ho ten..." />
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
    SearchOutlined,
    RedoOutlined,
    MinusOutlined,
    PlusOutlined,
    EditOutlined,
  },
  data() {
    return {
      categories: [],
      loading: false,
      searchText: "",

      columns: [
        {
          title: "MÃ THỂ LOẠI SÁCH",
          dataIndex: "MATHELOAISACH",
          key: "MATHELOAISACH",
          with: 100,
        },
        { title: "NAME", dataIndex: "NAME", key: "NAME", with: 100 },
        { title: "HANH DONG", key: "action", width: 100 },
      ],
      isModalOpen: false,
      formData: {
        NAME: "",
      },
    };
  },

  created() {
    this.getCategories();
    useMenu().onSelectedKeys(["book-categories"]);
  },

  methods: {
    Insert() {
      this.isModalOpen = true;

      this.formData = {
        NAME: "",
      };
    },

    async handleSave() {
      try {
        if (this.formData.MATHELOAISACH) {
          await axios.put(
            `http://localhost:8080/identity/categories/${this.formData.MATHELOAISACH}`,
            this.formData,
          );
          message.success("Cập nhật thành công!");
        } else {
          await axios.post(
            "http://localhost:8080/identity/categories",
            this.formData,
          );
          message.success("Thêm mới thành công!");
        }
        this.isModalOpen = false;
        this.getCategories(); // Load lai ds
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },

    async openEditModal(record) {
      this.isModalOpen = true;

      this.formData = {
        ...record,
      };
    },
    async getCategories(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/categories/search?keyword=${keyword}`
          : "http://localhost:8080/identity/categories";

        const response = await axios.get(url);
        this.categories = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },

    async handleDelete(cateId) {
      try {
        const response = await axios.delete(
          `http://localhost:8080/identity/categories/${cateId}`,
        );
        message.success(response.data);

        this.getCategories();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getCategories(this.searchText);
    },

    resetSearch() {
      ((this.searchText = ""), this.getCategories());
    },
  },
};
</script>

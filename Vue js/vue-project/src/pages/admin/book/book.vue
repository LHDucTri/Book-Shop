<template>
  <a-card title="DANH SÁCH BOOK">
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

      <!-- Xoa du lieu -->
      <!-- <a-button
         @click="Delete"
         style="width: 32px; height: 32px; display: flex; align-items: center; justify-content: center; background-color:aqua; border-radius: 50%; border: none;"
         > 
         <MinusOutlined />
        </a-button> -->
    </div>

    <a-table
      :dataSource="books"
      :columns="columns"
      rowKey="MASACH"
      :loading="loading"
    >
      <template #bodyCell="{ column, record }">
        <template v-if="column.key === 'IMAGE'">
          <img
            v-if="record.IMAGE"
            :src="'http://localhost:8080/identity/upload/' + record.IMAGE"
            style="width: 50px; height: 70px; object-fit: cover"
          />
          <span v-else>No image</span>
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
              @confirm="handleDelete(record.MASACH)"
            >
              <a-button type="primary" danger shape="circle">
                <template #icon><MinusOutlined /></template>
              </a-button>
            </a-popconfirm>
          </div>
        </template>

        <template v-if="column.key === 'PRICE'">
          {{ new Intl.NumberFormat("vi-VN").format(record.PRICE) }}đ
        </template>

        <template v-if="column.key === 'MATHELOAISACH'">
          {{ record.MATHELOAISACH?.NAME }} -- {{ record.MATHELOAISACH?.MATHELOAISACH }}
        </template>
      </template>
    </a-table>
  </a-card>

  <a-modal 
    v-model:open="isModalOpen"
    :title="formData.MASACH ? 'CẬP NHẬT SÁCH: ' + formData.MASACH : 'THÊM SÁCH MỚI'"
    @ok="handleSave"
    ok-text="Lưu"
    cancel-text="Hủy"
  >
    <a-form layout="vertical">
      <a-form-item label="Tiêu đề sách">
        <a-input
          v-model:value="formData.TITLE"
          placeholder="Nhập tên sách..."
        />
      </a-form-item>

      <a-form-item label="Tác giả">
        <a-input
          v-model:value="formData.AUTHOR"
          placeholder="Nhập tên tác giả..."
        />
      </a-form-item>

      <div style="display: flex; gap: 10px">
        <a-form-item label="Giá bán" style="flex: 1">
          <a-input
            v-model:value="formData.PRICE"
            style="width: 100%"
            :min="0"
          />
        </a-form-item>
        
        <a-form-item label="Số lượng" style="flex: 1">
          <a-input
            v-model:value="formData.STOCK"
            style="width: 100%"
            :min="0"
          />
        </a-form-item>
      </div>

      <a-form-item label="Mã thể loại">
        <a-select
          v-model:value="formData.MATHELOAISACH"
          placeholder="Nhập mã thể loại..."
          allow-clear
        >
          <a-select-option
            v-for="cat in categories"
            :key="cat.MATHELOAISACH"
            :value="cat.MATHELOAISACH"
          >
            <div
              style="
                display: flex;
                justify-content: space-between;
                align-items: center;
              "
            >
              <span>{{ cat.NAME }}</span>

              <span style="color: red">{{ cat.MATHELOAISACH }}</span>
            </div>
          </a-select-option>
        </a-select>
      </a-form-item>

      <a-form-item label="Link hình ảnh (URL)">
        <a-upload
          name="file"
          list-type="picture-card"
          :show-upload-list="false"
          action="http://localhost:8080/identity/book/upload"
          @change="handleUploadChange"
        >
          <img
            v-if="formData.IMAGE"
            :src="'http://localhost:8080/identity/upload/' + formData.IMAGE"
            style="
              width: 100%;
              height: 100%;
              object-fit: cover;
              border-radius: 10px;
            "
          />
          <div v-else>
            <plus-outlined />
            <div style="margin-top: 8px">Mở Folder ảnh</div>
          </div>
        </a-upload>
      </a-form-item>

      <a-form-item label="Mô tả sách">
        <a-textarea v-model:value="formData.DESCRIPTION" row="3" />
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
  PlusOutlined,
  MinusOutlined,
  EditOutlined,
} from "@ant-design/icons-vue";
import { message } from "ant-design-vue";

export default {
  components: {
    SearchOutlined,
    RedoOutlined,
    PlusOutlined,
    MinusOutlined,
    EditOutlined,
  },
  data() {
    return {
      books: [],
      categories: [],
      loading: false,
      searchText: "", // Biến lưu từ khóa người dùng nhập
      columns: [
        { title: "MÃ SÁCH", dataIndex: "MASACH", key: "MASACH", width: 100 },
        { title: "HÌNH ẢNH", dataIndex: "IMAGE", key: "IMAGE", width: 120 },
        { title: "TIÊU ĐỀ", dataIndex: "TITLE", key: "TITLE", width: 200 },
        { title: "TÁC GIẢ", dataIndex: "AUTHOR", key: "AUTHOR" },
        { title: "THỂ LOẠI", key: "MATHELOAISACH" },
        { title: "GIÁ", dataIndex: "PRICE", key: "PRICE" },
        { title: "SỐ LƯỢNG", dataIndex: "STOCK", key: "STOCK", width: 100 },
        {
          title: "MÔ TẢ",
          dataIndex: "DESCRIPTION",
          key: "DESCRIPTION",
          ellipsis: true,
          width: 200,
        },
        // THÊM DÒNG NÀY ĐỂ HIỆN NÚT XÓA
        { title: "HÀNH ĐỘNG", key: "action", width: 100 },
      ],

      isModalOpen: false, // Trạng thái ẩn/hiện Modal
      formData: {
        TITLE: "",
        AUTHOR: "",
        PRICE: 0,
        STOCK: 0,
        DESCRIPTION: "",
        IMAGE: "",
        MATHELOAISACH: "", // Truyền mã thể loại để Backend tìm kiếm Categories
      },
    };
  },
  created() {
    this.getBooks();
    this.getCategoryList();
    // Đảm bảo truyền mảng để tránh lỗi .forEach is not a function
    useMenu().onSelectedKeys(["admin-book"]);
  },
  methods: {
    // Khi ấn nút dấu cộng (+)

    InSert() {
      this.isModalOpen = true;

      // Reset form về trắng khi mở
      this.formData = {
        TITLE: "",
        AUTHOR: "",
        PRICE: 0,
        STOCK: 0,
        DESCRIPTION: "",
        IMAGE: "",
        MATHELOAISACH: "",
      };
    },

    // Hàm này dùng để đổ dữ liệu cũ vào Form khi bấm nút Sửa
    async openEditModal(record) {
      this.isModalOpen = true;

      // Gán dữ liệu của hàng (record) vào formData
      // Lưu ý: record.MATHELOAISACH là một object, nên ta chỉ lấy cái mã để hiển thị trong Select
      this.formData = {
        ...record,
        MATHELOAISACH: record.MATHELOAISACH?.MATHELOAISACH,
      };
    },
    
    // Xử lý gửi dữ liệu về Backend
    async handleSave() {
      try {
        if (this.formData.MASACH) {
          await axios.put(
            `http://localhost:8080/identity/book/${this.formData.MASACH}`,
            this.formData,
          );
          message.success("Cập nhật sách thành công!");
        } else {
          // Chế độ THÊM MỚI: Gọi @PostMapping
          await axios.post(
            "http://localhost:8080/identity/book",
            this.formData,
          );
          message.success("Thêm sách mới thành công!");
        }
        this.isModalOpen = false;
        this.getBooks(); // Load lại danh sách
      } catch (error) {
        message.error(
          "Lỗi: " + (error.response?.data || "Không thể lưu dữ liệu"),
        );
      }
    },

    async getBooks(keyword = "") {
      this.loading = true;
      try {
        const url = keyword
          ? `http://localhost:8080/identity/book/search?keyword=${keyword}`
          : "http://localhost:8080/identity/book";

        const response = await axios.get(url);
        this.books = response.data;
      } catch (error) {
        console.error("Lỗi:", error);
      } finally {
        this.loading = false;
      }
    },

    async getCategoryList() {
      try {
        // Gọi đến đúng hàm getcate() trong CategoriesController của bạn
        const response = await axios.get(
          "http://localhost:8080/identity/categories",
        );
        this.categories = response.data;
      } catch (error) {
        console.error("Lỗi lấy danh sách thể loại:", error);
      }
    },

    async handleUploadChange(info) {
      if (info.file.status === "done") {
        this.formData.IMAGE = info.file.response;
        message.success(`${info.file.name} đã tải lên thành công`);
      } else if (info.file.status === "error") {
        message.error(`${info.file.name} tải lên thất bại.`);
      }
    },

    async handleDelete(bookId) {
      try {
        // Gọi đến API bạn đã cung cấp: @DeleteMapping("/{bookId}")
        const response = await axios.delete(
          `http://localhost:8080/identity/book/${bookId}`,
        );

        // Hiện thông báo từ Backend trả về
        message.success(response.data);

        // Tải lại danh sách sau khi xóa thành công
        this.getBooks();
      } catch (error) {
        console.error("Lỗi khi xóa:", error);
        message.error("Xóa thất bại, vui lòng kiểm tra lại!");
      }
    },

    onSearch() {
      this.getBooks(this.searchText);
    },

    // Xử lý khi bấm nút Làm mới
    resetSearch() {
      this.searchText = "";
      this.getBooks(); // Tải lại toàn bộ danh sách
    },

    // Xử lý khi bấm nút Delete
  },
};
</script>

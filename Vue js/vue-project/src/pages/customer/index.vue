<template>
  <a-card title="CỬA HÀNG SÁCH">
    <div style="margin-bottom: 20px; display: flex; gap:10px;">
      <a-input
        v-model:value="searchText"
        placeholder="Tìm sách..."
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
      @click="onSearch"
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
        <SearchOutlined />
      </a-button>
    </div>

    <div class="row">
      <div
        class="col-12 col-md-3"
        v-for="book in books"
        :key="book.MASACH"
        style="margin-bottom: 20px;"
      >
        <a-card hoverable style="border-radius: 8px; overflow: hidden">
          <template #cover>
            <img :src="'http://localhost:8080/identity/upload/' + book.IMAGE" style="height: 250px; object-fit: cover;" />
          </template>

          <a-card-meta :title="book.TITLE">
            <template #description>
              <div style="color: #1890ff; font-weight: bold; font-size: 16px;">
                {{ formatPrice(book.PRICE) }}đ
              </div>
              <div style="font-size: 12px; color: #888;">Tác giả: {{ book.AUTHOR }}</div>
              <div style="font-size: 12px; color: #888;">Số lượng: {{ book.STOCK }}</div>
              <div style="font-size: 12px; color: #888; height: 40px; overflow: hidden;">
                {{ book.DESCRIPTION }}
              </div>
            </template>
          </a-card-meta>

          <template #actions>
            <a-button type="link">Xem chi tiết</a-button>
            <ShoppingCartOutlined key="cart" @click="addToCart(book)" style="font-size: 20px; color: #0c713d"/>
            
          </template>
        </a-card>
      </div>
    </div>
  </a-card>
</template>

<script>
import axios from "axios";
import {SearchOutlined, ShoppingCartOutlined} from "@ant-design/icons-vue";
import { message } from 'ant-design-vue';

export default{
    components: 
    {
        SearchOutlined,
        ShoppingCartOutlined
    },

    data() {
        return {
            books: [],
            searchText: "",
        };
    },

    created(){
        this.getBooks();
    },
    
    methods: {
    async getBooks(keyword="")
    {
        try {
        const url = keyword 
          ? `http://localhost:8080/identity/book/search?keyword=${keyword}` 
          : "http://localhost:8080/identity/book";
        const res = await axios.get(url);
        this.books = res.data;
      } catch (error) {
        message.error("Không thể tải danh sách sách");
      }
    },

    async addToCart(book) {
      const makh= localStorage.getItem("current_makh");
      if(!makh){
        message.warning("Vui lòng đăng nhập để mua hàng!");
        this.$router.push("/login");
        return;
      }      

      try{
        // 2. Chuẩn bị payload: Gửi MASACH và QUANTITY là 1
        // Lưu ý: Gửi thêm makh qua params hoặc trong body tùy theo Controller của bạn
        const payload = {
          MASACH: book.MASACH,
          QUANTITY: 1
        };

        // 3. Gọi API. Ở đây tôi truyền makh qua Query Parameter để khớp với @RequestParam ở Back-end
        const res= await axios.post(`http://localhost:8080/identity/cart_items/add?makh=${makh}`, payload);

        if (res.status === 200 || res.status === 201) {
        message.success(`Đã thêm "${book.TITLE}" vào giỏ hàng!`);
      }
      } catch (error) {
    console.error("Lỗi thêm giỏ hàng:", error);
      const errorMsg = error.response?.data || "Vui lòng thử lại!";
      message.error("Không thể thêm vào giỏ hàng: " + errorMsg);
      }
    },

    formatPrice(price) {
      return new Intl.NumberFormat("vi-VN").format(price);
    },
    

    onSearch()
    {
        this.getBooks(this.searchText)
    },
    
    },
};
</script>
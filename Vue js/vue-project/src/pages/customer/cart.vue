<template>
  <a-card title="GIỎ HÀNG CỦA BẠN">
    <div class="row">
      <div class="col-md-8">
        <a-table
          :dataSource="cartItems"
          :columns="columns"
          :loading="loading"
          rowKey="MACTDONHANG"
          :pagination="false"
        >
          <template #bodyCell="{ column, record }">
            <template v-if="column.key === 'IMAGE'">
              <div style="display: flex; align-items: center; gap: 10px">
                <img
                  v-if="record.MASACH?.IMAGE"
                  :src="
                    'http://localhost:8080/identity/upload/' +
                    record.MASACH.IMAGE
                  "
                  style="width: 100px; height: 100px; object-fit: cover"
                />
              </div>
            </template>

            <template v-if="column.key === 'TITLE'">
              <div style="display: flex; align-items: center; gap: 10px">
                <span>{{ record.MASACH?.TITLE }}</span>
              </div>
            </template>

            <template v-if="column.key === 'QUANTITY'">
              <div style="display: flex; align-items: center; gap: 5px">
                <a-button
                  size="small"
                  style="width: 50px"
                  @click="updateQty(record, -1)"
                  >-</a-button
                >
                <a-input-number
                  v-model:value="record.QUANTITY"
                  :min="1"
                  readonly
                  style="width: 60px; text-align: center"
                />
                <a-button
                  size="small"
                  style="width: 50px"
                  @click="updateQty(record, 1)"
                  >+</a-button
                >
              </div>
            </template>

            <template v-if="column.key === 'subtotal'">
              <span style="font-weight: bold; color: #ff4d4f">
                {{ formatPrice(record.MASACH?.PRICE * record.QUANTITY) }}đ
              </span>
            </template>

            <template v-if="column.key === 'action'">
              <a-popconfirm
                title="Xóa món hàng này khỏi giỏ?"
                @confirm="handleDelete(record.MACTDONHANG)"
              >
                <a-button type="primary" danger shape="circle">
                  <template #icon><MinusOutlined /></template>
                </a-button>
              </a-popconfirm>
            </template>
          </template>
        </a-table>
      </div>

      <div class="col-md-4">
        <a-card style="background-color: #fafafa">
          <h4 style="font-weight: bold">TỔNG CỘNG</h4>
          <hr />
          <div
            style="
              display: flex;
              justify-content: space-between;
              margin-bottom: 10px;
            "
          >
            <span>Tạm tính:</span>
            <span>{{ formatPrice(totalPrice) }}đ</span>
          </div>
          <div
            style="
              display: flex;
              justify-content: space-between;
              margin-bottom: 20px;
            "
          >
            <span style="font-weight: bold">Thành tiền:</span>
            <span style="font-size: 20px; color: #ff4d4f; font-weight: bold">
              {{ formatPrice(totalPrice) }}đ
            </span>
          </div>
          <a-button
            type="primary"
            block
            @click="goToPayment"
            size="large"
            style="background-color: #0c713d; border: none"
          >
            THANH TOÁN NGAY
          </a-button>
        </a-card>
      </div>
    </div>
  </a-card>
</template>

<script>
import axios from "axios";
import { message } from "ant-design-vue";
import { MinusOutlined } from "@ant-design/icons-vue";
import { useMenu } from "../../stores/use-menu.js";
// ĐÃ XÓA: import reduce (không cần thiết)

export default {
  components: {
    MinusOutlined,
  },
  data() {
    return {
      cartItems: [],
      loading: false,

      columns: [
        { title: "HÌNH ẢNH", key: "IMAGE", width: "20%" },
        { title: "SẢN PHẨM", key: "TITLE", width: "20%" },
        { title: "SỐ LƯỢNG", key: "QUANTITY", width: "20%" },
        { title: "THÀNH TIỀN", key: "subtotal", width: "25%" },
        { title: "HÀNH ĐỘNG", key: "action", width: "15%" },
      ],
    };
  },
  computed: {
    totalPrice() {
      return this.cartItems.reduce((total, item) => {
        return total + (item.MASACH?.PRICE * item.QUANTITY || 0);
      }, 0);
    },
  },
  created() {
    this.getCartItems();
    useMenu().onSelectedKeys(["cartItems"]);
  },
  methods: {
    async goToPayment() {
  if (this.cartItems.length === 0) {
    return message.warning("Giỏ hàng của bạn đang trống!");
  }
  try {
    this.loading = true;
    const makh = localStorage.getItem("current_makh");

    if (!makh) {
      return message.error("Vui lòng đăng nhập để thanh toán!");
    }

    // 1. Chuẩn bị dữ liệu
    const orderPayload = {
      MAKH: makh,
      ordersItemRequests: this.cartItems.map((item) => ({
        MASACH: item.MASACH.MASACH,
        QUANTITY: item.QUANTITY,
        UNIT_PRICE: item.MASACH.PRICE,
      })),
    };

    // 2. Gọi API tạo đơn hàng
    const response = await axios.post(
      "http://localhost:8080/identity/orders",
      orderPayload
    );

    // 3. Lấy mã đơn hàng từ Response
    const newOrderId = response.data.MADATHANG || response.data.madathang;

    if (newOrderId) {
      message.success("Đã tạo đơn hàng thành công!");
      
      // 4. CHUYỂN TRANG (Sửa lại cú pháp query chuẩn)
      this.$router.push({
        path: "/customer/pay",
        query: { orderId: newOrderId }, // Đã xóa dấu nháy "" ở đây
      });
    } else {
      message.error("Lỗi: Server không trả về mã đơn hàng!");
    }

  } catch (error) {
    console.error("Lỗi tạo đơn:", error);
    message.error("Có lỗi khi tạo đơn hàng, vui lòng thử lại!");
  } finally {
    this.loading = false;
  }
},
    async getCartItems() {
      this.loading = true;

      // Lấy mã khách hàng đã lưu khi đăng nhập
      const makh = localStorage.getItem("current_makh");

      if (!makh) {
        message.warning("Vui lòng đăng nhập!");
        return;
      }
      try {
        const response = await axios.get(
          `http://localhost:8080/identity/cart_items/by-khachhang?makh=${makh}`,
        );
        this.cartItems = response.data;
      } catch (error) {
        message.error("Lỗi khi tải giỏ hàng!");
      } finally {
        this.loading = false;
      }
    },
    async updateQty(record, change) {
      const newQty = record.QUANTITY + change;
      if (newQty < 1) return;

      try {
        const payload = {
          MADONHANG: record.MADONHANG?.MADONHANG,
          MASACH: record.MASACH.MASACH,
          QUANTITY: newQty,
        };
        await axios.post(
          "http://localhost:8080/identity/cart_items/update-quantity",
          payload,
        );
        record.QUANTITY = newQty;
      } catch (error) {
        console.error(error);
        message.error("Không thể cập nhật số lượng");
      }
    },
     async handleDelete(id) {
      try {
        await axios.delete(`http://localhost:8080/identity/cart_items/${id}`);
        message.success("Đã xóa khỏi giỏ hàng");
        this.getCartItems();
      } catch (error) {
        message.error("Xóa thất bại!");
      }
    },
    formatPrice(value) {
      return value ? value.toLocaleString("vi-VN") : 0;
    },
  },
};
</script>

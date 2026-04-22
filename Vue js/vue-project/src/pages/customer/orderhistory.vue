<template>            
  <div class="customer-orderhistory" style="padding: 20px;">
    <a-spin :spinning="loading">
      <h2 style="margin-bottom: 20px;">LỊCH SỬ MUA HÀNG</h2>

      <a-table
        :dataSource="orders_items"
        :columns="columns"
        rowKey="MACTDATHANG"
        :pagination="{ pageSize: 5 }"
      >
        <template #bodyCell="{ column, record }">
          
          <template v-if="column.key === 'IMAGE'">
            <img
              v-if="record.MASACH?.IMAGE"
              :src="'http://localhost:8080/identity/upload/' + record.MASACH.IMAGE"
              style="width: 50px; height: 70px; object-fit: cover; border-radius: 4px;"
            />
            <span v-else>No image</span>            
          </template>

          <template v-else-if="column.key === 'TITLE'">
            <span style="font-weight: 500">{{ record.MASACH?.TITLE }}</span>
          </template>

          <template v-else-if="column.key === 'QUANTITY'">
            {{ record.QUANTITY }}
          </template>

          <template v-else-if="column.key === 'TOTALPRICE'">
            <span style="color: #f5222d">{{ record.MADATHANG?.TOTALPRICE?.toLocaleString() }} VND</span>
          </template>

          <template v-else-if="column.key === 'STATUS'">
            <a-tag :color="getStatusColor(record.MADATHANG?.STATUS)">
              {{ record.MADATHANG?.STATUS }}
            </a-tag>
          </template>

          <template v-else-if="column.key === 'CREATED_AT'">
            {{ formatDate(record.MADATHANG?.CREATED_AT) }}
          </template>

        </template>
      </a-table>

      <a-empty v-if="orders_items.length === 0 && !loading" description="Bạn chưa có đơn hàng nào"/>
    </a-spin>
  </div>
</template>

<script>
import axios from "axios";
import { message } from "ant-design-vue";

export default {
  data() {
    return {
      orders_items: [], 
      loading: false,
      // KHAI BÁO CỘT Ở ĐÂY
      columns: [
        { title: 'Hình ảnh', dataIndex: 'IMAGE', key: 'IMAGE', width: 100 },
        { title: 'Tên sách', dataIndex: 'TITLE', key: 'TITLE' },
        { title: 'Số lượng', dataIndex: 'QUANTITY', key: 'QUANTITY', width: 100 },
        { title: 'Tổng tiền', dataIndex: 'TOTALPRICE', key: 'TOTALPRICE' },
        { title: 'Ngày đặt', dataIndex: 'CREATED_AT', key: 'CREATED_AT' },
        { title: 'Trạng thái', dataIndex: 'STATUS', key: 'STATUS' },
      ]
    }
  },
  created() {
    this.fetchOrderHistory();
  },
  methods: {
    async fetchOrderHistory() {
      const makh = localStorage.getItem("current_makh");
      if (!makh || makh === "undefined") {
        return message.warning("Vui lòng đăng nhập để xem lịch sử");
      }
      
      this.loading = true;
      try {
        const res = await axios.get(`http://localhost:8080/identity/orders_item/history/${makh}`);
        this.orders_items = res.data;
      } catch (error) {
        message.error("Không thể tải lịch sử mua hàng");
      } finally {
        this.loading = false;
      }
    },
    getStatusColor(status) {
      if (status === 'PAID') return 'green';
      if (status === 'CANCELLED') return 'red';
      return 'blue';
    },
    formatDate(dateStr) {
      if (!dateStr) return "N/A";
      return new Date(dateStr).toLocaleString('vi-VN');
    }
  }
}
</script>
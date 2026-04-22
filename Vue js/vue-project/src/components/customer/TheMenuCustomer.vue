<template>
  <a-menu
    v-model:openKeys="openKeys"
    v-model:selectedKeys="selectedKeys"
    mode="horizontal"
    theme="dark" 
    class="custom-customer-menu"
  >
    <a-menu-item key="customer-index">
      <router-link :to="{ name: 'customer-index' }">
        <!-- Duong link  -->
        <span> <UserOutlined class="me-1" /> TRANG CHỦ </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="customer-cart">
      <router-link :to="{ name: 'customer-cart' }">
        <!-- Duong link  -->
        <span> <AliwangwangOutlined class="me-1" /> GIỎ HÀNG </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="customer-bookdetail">
      <router-link :to="{ name: 'customer-bookdetail' }">
        <!-- Duong link  -->
        <span> <TeamOutlined class="me-1" /> BOOK DETAIL</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="customer-orderhistory">
      <router-link :to="{ name: 'customer-orderhistory' }">
        <!-- Duong link  -->
        <span> <ToolOutlined class="me-1" /> LỊCH SỬ </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="customer-pay">
      <router-link :to="{ name: 'customer-pay' }">
        <span><BookOutlined class="me-2" />PAY</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="customer-profile">
      <router-link :to="{ name: 'customer-profile' }">
        <span><CalendarOutlined class="me-2" />PROFILE</span>
      </router-link>
    </a-menu-item>
    </a-menu>
</template>

<script>
import {
  AliwangwangOutlined,
  UserOutlined,
  TeamOutlined,
  ToolOutlined,
  BookOutlined,
  CalendarOutlined,
  ShopOutlined,
  ShoppingCartOutlined,
  ShoppingOutlined,
  SkinOutlined,
} from "@ant-design/icons-vue"; // Dat ten theo nguyen tac PascalCase

import { defineComponent, reactive, toRefs } from "vue";
import { useMenu } from "../../stores/use-menu.js";
import { storeToRefs } from "pinia";
export default defineComponent({
  components: {
    UserOutlined,
    TeamOutlined,
    ToolOutlined,
    AliwangwangOutlined,
    BookOutlined,
    CalendarOutlined,
    ShopOutlined,
    ShoppingCartOutlined,
    ShoppingOutlined,
    SkinOutlined,
  },
  props:{
    mode:{
      type: String,
      default: "horizontal",
    },
  },
  setup(props) {
    const store = useMenu();
    const { selectedKeys, openKeys } = storeToRefs(store);

  // Đảm bảo selectedKeys không bao giờ bị null hoặc sai kiểu dữ liệu
  if (!Array.isArray(selectedKeys.value)) {
    selectedKeys.value = [];
  }

  return {
    selectedKeys,
    openKeys,
  };
  },
});
</script>

<style scoped>
.custom-customer-menu {
  background-color: transparent !important; /* Loại bỏ màu nền mặc định */
  border-bottom: none !important;
  flex: 1; /* Giúp menu giãn đều */
  min-width: 0; /* Quan trọng: Ngăn chặn việc tự động thu gọn vào dấu 3 chấm */
}

/* Chỉnh màu chữ và icon trắng để nổi trên nền xanh */
.custom-customer-menu :deep(.ant-menu-item),
.custom-customer-menu :deep(.ant-menu-item a) {
  color: white !important;
}

.custom-customer-menu :deep(.ant-menu-item-selected) {
  background-color: rgba(255, 255, 255, 0.2) !important;
}
</style>


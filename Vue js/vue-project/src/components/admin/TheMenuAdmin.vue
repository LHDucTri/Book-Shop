<template>
  <a-menu
    v-model:openKeys="openKeys"
    v-model:selectedKeys="selectedKeys"
    mode="inline"
  >
    <a-menu-item key="admin-users">
      <router-link :to="{ name: 'admin-users' }">
        <!-- Duong link  -->
        <span> <UserOutlined class="me-1" /> USERS </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-customers">
      <router-link :to="{ name: 'admin-customers' }">
        <!-- Duong link  -->
        <span> <AliwangwangOutlined class="me-1" /> KHACHHANG </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-roles">
      <router-link :to="{ name: 'admin-roles' }">
        <!-- Duong link  -->
        <span> <TeamOutlined class="me-1" /> VAI TRO</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-settings">
      <router-link :to="{ name: 'admin-settings' }">
        <!-- Duong link  -->
        <span> <ToolOutlined class="me-1" /> CAI DAT </span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-book">
      <router-link :to="{ name: 'admin-book' }">
        <span><BookOutlined class="me-2" />BOOK</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-categories">
      <router-link :to="{ name: 'admin-categories' }">
        <span><CalendarOutlined class="me-2" />CATEGORIES</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-cart">
      <router-link :to="{ name: 'admin-cart' }">
        <span><ShoppingCartOutlined class="me-2" />CART</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-cartitem">
      <router-link :to="{ name: 'admin-cartitem' }">
        <span><ShoppingOutlined class="me-2" />CART_ITEM</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-orders">
      <router-link :to="{ name: 'admin-orders' }">
        <span><ShopOutlined class="me-2" />ORDER</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="admin-orderitem">
      <router-link :to="{ name: 'admin-orderitem' }">
        <span><SkinOutlined class="me-2" />ORDER ITEM</span>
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
  setup() {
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

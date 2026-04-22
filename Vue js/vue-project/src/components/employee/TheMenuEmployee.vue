<template>
  <a-menu v-model:openKeys="openKeys" v-model:selectedKeys="selectedKeys" mode="inline">
    <a-menu-item key="employee-inventory">
      <router-link :to="{ name: 'employee-inventory' }">
        <span><UserOutlined class="me-1" /> inventory</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="employee-dashboard">
      <router-link :to="{ name: 'employee-dashboard' }">
        <span><AliwangwangOutlined class="me-1" /> dashboard</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="employee-customerlist">
      <router-link :to="{ name: 'employee-customerlist' }">
        <span><TeamOutlined class="me-1" /> customerlist</span>
      </router-link>
    </a-menu-item>

    <a-menu-item key="employee-ordermanage">
      <router-link :to="{ name: 'employee-ordermanager' }">
        <span><ToolOutlined class="me-1" /> ordermanage</span>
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
} from "@ant-design/icons-vue";

import { defineComponent } from "vue";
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

    // Kiểm tra tính hợp lệ của dữ liệu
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
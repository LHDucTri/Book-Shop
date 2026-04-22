<script>
import { defineComponent, ref } from "vue";
// 1. Đảm bảo đường dẫn đúng đến thư mục admin bạn mới tạo
import TheHeaderCustomer from "../components/customer/TheHeaderCustomer.vue";
import TheMenuCustomer from "../components/customer/TheMenuCustomer.vue";
import TheFooterCustomer from "../components/customer/TheFooterCustomer.vue";
import { message } from 'ant-design-vue';
import { useRouter } from "vue-router";

export default {
  components: {
    // 2. Tên ở đây phải giống hệt tên đã import ở trên
    TheMenuCustomer,
    TheHeaderCustomer,
    TheFooterCustomer,
  },

  setup() {
    const router=useRouter();
    const visible = ref(false);
    const visible_user = ref(false);
    const showDrawerUser = () => {
      visible_user.value = true;
    };
    const showDrawer = () => {
      visible.value = true;
    };

    const handleLogout = () => {
      localStorage.clear();
      message.success("Đã đăng xuất tài khoản");
      router.push("/login");
    };

    return { visible, visible_user, showDrawer, showDrawerUser, handleLogout };
  },
};
</script>

<template>
  <header class="app-header">
    <div class="container-fluid">
      <div
        class="row text-white align-items-center"
        style="background-color: #0c713d"
      >
        <div class="col-auto d-flex align-items-center">
          <img
            src="../../assets/logo.png"
            alt="logo"
            height="32"
            class="ms-3 me-2"
          />
          <span class="d-none d-lg-flex fw-bold">NHÀ SÁCH</span>
        </div>

        <div class="col d-none d-md-flex justify-content-center">
          <TheMenuCustomer mode="horizontal" />
        </div>

        <div class="col-auto d-flex align-items-center ms-auto">
          <div class="d-none d-sm-flex align-items-center me-3">
            <span class="me-2">Chào, Khách hàng</span>
          </div>

          <span @click="showDrawerUser()" class="cursor-pointer">
            <font-awesome-icon :icon="['fas', 'user']" />
          </span>

          <span @click="showDrawer()" class="d-md-none ms-3 cursor-pointer">
            <font-awesome-icon :icon="['fas', 'bars']" />
          </span>
        </div>
      </div>
    </div>
  </header>

  <div class="container-fluid mt-3">
    <div class="col-12">
      <router-view></router-view>
    </div>
  </div>

  <TheFooterCustomer/>
  <a-drawer v-model:open="visible" title="DANH MỤC"     
    placement="right"
    :width="300">
    <TheMenuCustomer mode="inline" />
  </a-drawer>

  <a-drawer v-model:open="visible_user" title="TÀI KHOẢN" placement="right">
    <div class="user-drawer-menu">
        <p class="menu-item py-2 border-bottom cursor-pointer">Hồ sơ nhân viên</p>
        <p class="menu-item py-2 border-bottom cursor-pointer">Đổi mật khẩu</p>
        <p @click="handleLogout" class="menu-item py-2 text-danger fw-bold cursor-pointer">Đăng xuất</p>
    </div>
  </a-drawer>
  <!-- <TheHeaderCustomer />
  <div class="container-fluid mt-3 main-content">
    <div class="row">
      <div class="col-sm-3 d-none d-sm-flex">
        <a-list bordered style="width: 100%">
          <TheMenuCustomer />
          <template #header>
            <div>BẢNG ĐIỀU KHIỂN</div>
          </template>
        </a-list>
      </div>
      <div class="col-12 col-sm-9">
        <router-view></router-view>
      </div>
    </div>
  </div> -->
</template>

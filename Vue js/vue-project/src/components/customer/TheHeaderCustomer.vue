<template>
  <header class="app-header">
    <div class="container-fluid">
      <div
        class="row text-white align-items-center"
        style="background-color: #0c713d; padding: 0.5rem 1rem"
      >
        <div class="col-auto d-flex align-items-center">
          <img
            src="../../assets/logo.png"
            alt="logo"
            height="32"
            width="34"
            class="ms-3 me-3"
          />
          <span class="d-none d-sm-flex fw-bold">NHÀ SÁCH</span>
        </div>

        <div class="col d-none d-md-flex justify-content-center">
          <TheMenuCustomer mode="horizontal" />
        </div>

        <div class="col-auto d-flex align-items-center ms-auto">
          <span class="d-none d-sm-flex me-3">Customer</span>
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

  <a-drawer v-model:open="visible" title="DANH MỤC" placement="left">
    <TheMenuCustomer mode="inline" />
  </a-drawer>
  
  </template>

<script>
import { defineComponent, ref } from "vue";
import TheMenuCustomer from "./TheMenuCustomer.vue";
export default defineComponent({
  components: {
    TheMenuCustomer,
  },
  setup() {
    const visible = ref(false);
    const visible_user = ref(false);
    const showDrawerUser = () => {
      visible_user.value = true;
    };
    const showDrawer = () => {
      visible.value = true;
    };
    return {
      visible,
      visible_user,
      showDrawer,
      showDrawerUser,
    };
  },
});
</script>

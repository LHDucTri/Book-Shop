<template>
  <header class="app-header">
  <div class="container-fluid">
    <div
      class="row text-white align-items-center"
      style="background-color: #0c713d; padding: 1rem"
    >
      <div
        class="col-1 d-flex d-sm-none align-items-center justify-content-center"
      >
        <span @click="showDrawer()">
          <font-awesome-icon :icon="['fas', 'bars']" />
        </span>
      </div>

      <div
        class="col-10 col-sm-9 d-flex align-items-center justify-content-center justify-content-sm-start"
      >
        <img
          src="../../assets/logo.png"
          alt="logo"
          height="32"
          width="34"
          class="ms-3 me-3"
        />
        <span class="d-none d-sm-flex">Employee</span>
      </div>

      <div
        class="col-sm-3 d-none d-sm-flex align-items-center justify-content-sm-end"
      >
        <span>Employee</span>
      </div>

      <div
        class="col-1 d-flex d-sm-none align-items-center justify-content-center"
      >
        <span @click="showDrawerUser()">
          <font-awesome-icon :icon="['fas', 'user']" />
        </span>
      </div>
    </div>
  </div>
  </header>

  <a-drawer v-model:open="visible" title="DANH MUC " placement="left">
    <TheMenuEmployee />
  </a-drawer>

  <a-drawer v-model:open="visible_user" title="TAI KHOAN " placement="right">
    <p>Some contents...</p>
    <p>Some contents...</p>
    <p>Some contents...</p>
  </a-drawer>
</template>

<script>
import { defineComponent, ref } from "vue";
import TheMenuEmployee from "./TheMenuEmployee.vue";
export default defineComponent({
  components: {
    TheMenuEmployee,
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

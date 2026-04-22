<template>Tao tai khoan</template>

<script>
import { defineComponent } from "vue";
import { useMenu } from "../../../stores/use-menu.js";
export default defineComponent({
  setup() {
    useMenu().onSelectedKeys("admin-users");
  },
});
</script>

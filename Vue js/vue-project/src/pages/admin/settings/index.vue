<template>
    Day la trang quan ly Setting
</template>

<script>
import {useMenu} from "../../../stores/use-menu.js";
export default{
    setup(){
        useMenu().onSelectedKeys("admin-settings");
    },
}
</script>
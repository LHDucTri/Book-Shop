<script>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { message } from 'ant-design-vue';
// Giữ nguyên các component dành riêng cho Employee
import TheHeaderEmployee from "../components/employee/TheHeaderEmployee.vue";
import TheMenuEmployee from "../components/employee/TheMenuEmployee.vue";


export default{
    components: {
        TheHeaderEmployee,
        TheMenuEmployee
    },

    setup(){
        const router = useRouter();
        const visible_employee = ref(false);
        const visible = ref(false);
        const username = ref("Nhân viên");

        // Đồng bộ việc lấy tên hiển thị
        onMounted(() => {
            const storedUser = localStorage.getItem("username");
            if(storedUser) username.value= storedUser;
        });

        const showDrawerEmployee =() => {
            visible_employee.value= true;
        };

        const showDrawer =() => {
            visible.value=true;
        };
        
        const handleLogout = () =>{
            localStorage.clear();
            message.success("Đã đăng xuất hệ thống quản trị");
            router.push("/login");
        };

        return {
            visible,
            visible_employee,
            handleLogout,
            showDrawer,
            showDrawerEmployee,
            username
        };
    }
};
</script>

<template>
    <header class="app-header">
        <div class="container-fluid">
            <div 
            class="row text-white align-items-center" 
            style="background-color: #0c713d; height: 50px;"
            >
            <div class="col-auto d-flex align-items-center">
                <img 
                        src="../../assets/logo.png" 
                        alt="logo" 
                        height="32" 
                        class="ms-3 me-2" 
                    />
                    <span class="d-none d-lg-flex fw-bold">NHÀ SÁCH - QUẢN TRỊ</span>
            </div>
            
            <div class="col-auto d-flex align-items-center ms-auto">
                <div class="d-none d-sm-flex align-items-center me-3">
                    <span class="me-2 text-white">Chào, {{ username }}</span>
                </div>

                <span @click="showDrawerEmployee()" class="cursor-pointer icon-user text-white">
                    <font-awesome-icon :icon="['fas', 'user']" />
                </span>

                <span @click="showDrawer()" class="d-md-none ms-3 cursor-pointer text-white">
                    <font-awesome-icon :icon="['fas', 'bars']" />
                </span>
            </div>
            </div>
        </div>
    </header>

    <div class="container-fluid mt-3 main-content">
        <div class="row">
            <div class="col-sm-3 d-none d-sm-flex">
                <a-list bordered style="width: 100%; background-color: white;">
                    <template #header>
                        <div class="fw-bold text-center">BẢNG ĐIỀU KHIỂN</div>
                    </template>
                    <TheMenuEmployee/>
                </a-list>
            </div>

            <div class="col-12 col-sm-9">
                <div class="p-3 border rounded bg-white" style="min-height: 80vh;"><router-view></router-view></div>
            </div>
        </div>
    </div>

    <a-drawer
    v-model:open="visible_employee"
    title="TÀI KHOẢN QUẢN TRỊ"
    placement="right"
    :width="300"
    >
    <div class="user-drawer-menu">
        <p class="menu-item py-2 border-bottom cursor-pointer"><router-link :to="{name:'profile-employee'}" >Hồ sơ nhân viên</router-link></p>
        <p class="menu-item py-2 border-bottom cursor-pointer">Đổi mật khẩu</p>
        <p @click="handleLogout" class="menu-item py-2 text-danger fw-bold cursor-pointer">Đăng xuất</p>
    </div>
    </a-drawer>

    <a-drawer v-model:open="visible" title="DANH MỤC QUẢN LÝ" placement="left">
        <TheMenuEmployee mode="inline"/>
    </a-drawer>
</template>

<style scoped>
.app-header {
    position: sticky;
    top: 0;
    z-index: 1000;
}
.cursor-pointer {
    cursor: pointer;
}
.icon-user {
    font-size: 1.2rem;
}
.menu-item:hover {
    color: #0c713d;
    background-color: #f5f5f5;
}
.main-content {
    background-color: #f0f2f5; /* Màu nền xám nhẹ để nổi bật khung trắng nội dung */
    padding-bottom: 20px;
} 
</style>
<template>
    <div class="login-container">
        <a-card title="ĐĂNG NHẬP HỆ THỐNG" style="width: 400px; margin: 100px auto;">
            <a-form layout="vertical" @submit.prevent="handleLogin">
                <a-form-item label="Tên đăng nhập">
                    <a-input v-model:value="form.username" placeholder="Nhập username..."/>
                </a-form-item>

                <a-form-item label="Mật khẩu">
                    <a-input-password v-model:value="form.password" placeholder="Nhập password..."/>
                </a-form-item>

                <a-button type="primary" html-type="submit" block :loading="loading">
                    Đăng nhập
                </a-button>

                <a-button block @click="$router.push('/register')" style="margin-top: 10px;">
                    Đăng ký tài khoản mới
                </a-button>
            </a-form>
        </a-card>
    </div>
</template>

<script>
import axios from 'axios';
import { message } from 'ant-design-vue';

export default {
    data(){
        return {
            form: {username: '', password: ''},
            loading: false
        };
    },
    methods: {
        async handleLogin(){
            this.loading = true;
            try {
                // Đảm bảo URL này khớp với Controller trong Java của bạn
                const res = await axios.post("http://localhost:8080/identity/user/login", this.form);
                
                
                console.log("Dữ liệu từ Backend:", res.data);
                
                const MATK= res.data.MATK || res.data.matk;
                const ROLE= res.data.ROLE || res.data.role;
                const USERNAME= res.data.USERNAME || res.data.username;
                const MAKH=res.data.MAKH || res.data.makh;

                if (!MATK) {
                message.error("Đăng nhập thất bại: Không nhận được mã tài khoản!");
                return;
                }

                // Xóa dữ liệu cũ để tránh lỗi "undefined" hoặc sai ID của phiên đăng nhập trước
                localStorage.clear();

                
                // 1. Lưu Role để phân quyền hướng trang
                localStorage.setItem("user_role", ROLE);
                localStorage.setItem("current_matk", MATK);
                localStorage.setItem("current_username", USERNAME);
                localStorage.setItem("is_logged_in", "true");
                
                // 3. Lưu MAKH (Chỉ dùng khi ROLE là CUSTOMER)
                if(ROLE === 'CUSTOMER')
                {
                    localStorage.setItem("current_makh", MAKH);
                }
                else if (ROLE === 'EMPLOYEE')
                {
                    localStorage.setItem("current_manv", MATK);
                }               
                    message.success(`Xin chào ${USERNAME}!`);
                // const role = res.data.ROLE;
                // const makh=res.data.MAKH;
                // // Lưu vào localStorage để đồng bộ với logic giỏ hàng
                // localStorage.setItem("user_role", role);
                // localStorage.setItem("current_makh",makh);
                // localStorage.setItem("is_logged_in", "true");

                // message.success(`Xin chào ${res.data.USERNAME}!`);

                // Điều hướng dựa trên path đã định nghĩa trong router/index.js
                
                if(ROLE === 'ADMIN'){
                    this.$router.push("/admin/users");
                }
                else if(ROLE === 'CUSTOMER'){
                    this.$router.push("/customer/index");
                }
                else {
                    this.$router.push("/employee/dashboard");
                }                            
            } catch(error) {
                console.error(error);
                message.error(error.response?.data || "Sai tài khoản hoặc mật khẩu");
            } finally {
                this.loading = false;
            }
        }
    }
}
</script>
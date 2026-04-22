<template>
    <div class="login-container">
        <a-card title="ĐĂNG KÝ" style="width: 400px; margin: 100px auto;">
            <a-form layout="vertical" @submit.prevent="handleRegister">
                <a-form-item label="username">
                     <a-input v-model:value="form.username" placeholder="Nhập username..."/>
                </a-form-item>

                <a-form-item label="password">
                    <a-input-password v-model:value="form.password" placeholder="Nhập password..."/>
                </a-form-item>

                <a-form-item label="CONFIRM PASSWORD"
                has-feedback
                :validate-status="
                    form.password === confirmpassword ? 'success' : 'error'
                "
                :help="
                    form.password !== confirmpassword ? 'Mật khẩu không khớp!' : ''
                "
                >
                <a-input-password
                v-model:value="confirmpassword"
                placeholder="Xác nhận lại PASSWORD..."
                allow-clear
                />
                </a-form-item>

                <a-form-item label="email">
                    <a-input v-model:value="form.email" placeholder="Nhập email..."/>
                </a-form-item>

                <a-form-item label="fullName">
                    <a-input v-model:value="form.fullName" placeholder="Nhập fullName..."/>
                </a-form-item>

                <a-form-item label="phone">
                    <a-input v-model:value="form.phone" placeholder="Nhập phone..."/>
                </a-form-item>

                <a-form-item label="address">
                    <a-input v-model:value="form.address" placeholder="Nhập address..."/>
                </a-form-item>

                <a-button type="primary" html-type="submit" block :loading="loading">
                    Đăng ký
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
        return{
            form: {username : '', password: '', email: '', fullName: '', phone: '', address: ''},
            loading: false,
            confirmpassword: "",
        }
    },
    methods: {
        
        async handleRegister(){

            if(this.form.password !== this.confirmpassword)
            {
                message.error("Mật khẩu xác nhận không trùng khớp!")
                return;
            }

            this.loading=true;
            const payload ={
                ...this.form
            };
            try {
                const response= await axios.post("http://localhost:8080/identity/custom/register", payload);
                message.success(response.data || "Đăng ký thành công!");
                this.$router.push("/login")
            }catch(error){
                console.error(error);
                message.error(error.response?.data || "Đăng ký thất bại!");
            } finally{this.loading= false};
        }
    }

}
</script>
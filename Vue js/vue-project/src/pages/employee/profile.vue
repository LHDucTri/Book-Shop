<template>
    <div class="profile-container" style="padding: 20px;">
        <a-card tit le="PROFILE CỦA BẠN" :loading="loading" v-if="user.MATK">
        <template #extra>
            <a-button type="primary" @click="openEditModal">Chỉnh sửa thông tin</a-button>
        </template>    

        <a-descriptions bordered :column="1">
        <a-descriptions-item label="Mã tài khoản">
          <a-tag color="blue">{{ user.MATK }}</a-tag>
        </a-descriptions-item>
        <a-descriptions-item label="Họ và tên">
          <strong>{{ user.NAME }}</strong>
        </a-descriptions-item>
        <a-descriptions-item label="Email">
          {{ user.EMAIL }}
        </a-descriptions-item>
        <a-descriptions-item label="Tên đăng nhập">
          {{ user.USERNAME }}
        </a-descriptions-item>
      </a-descriptions>
        
        <div style="margin-top: 20px;">
            <a-button @click="showChangePassword=true">Đổi mật khẩu</a-button>
        </div>
        </a-card>

        <a-modal
        v-model:open="isModalOpen"
        @ok="handleSave"
        ok-text="Luu"
        cancel-text="Huy"
        title="CẬP NHẬT THÔNG TIN"
        >
        
        <a-form layout="vertical">
        <a-form-item label="Họ và tên">
            <a-input v-model:value="formData.NAME" placeholder="Nhập họ tên..."/>
        </a-form-item>    
        <a-form-item>
            <a-input v-model:value="formData.EMAIL"  placeholder="Nhập EMAIL..."/>
        </a-form-item>
        </a-form>
        </a-modal>

        <a-modal
        v-model:open="showChangePassword"
         title="ĐỔI MẬT KHẨU" 
         @ok="handleChangePassword"
         ok-text="Xác nhận"
        cancel-text="Hủy"
        >
        <a-form layout="vertical">
            <a-form-item label="Mật khẩu hiện tại">
                <a-input-password v-model:value="passwordData.oldPass"/>
            </a-form-item>

            <a-form-item label="Mật khẩu mới" > 
                <a-input-password v-model:value="passwordData.newPass"/>
            </a-form-item>
            
            <a-form-item label="CONFIRM PASSWORD"
            has-feedback
            :validate-status="
                !confirmpassword ? '' : (passwordData.newPass === confirmpassword ? 'success' : 'error')
            "
            :help="
                (confirmpassword && passwordData.newPass !== confirmpassword)   ? 'Mật khẩu không khớp!' : ''
            "
            >
            <a-input-password
            v-model:value="confirmpassword"
            placeholder="Xác nhận lại PASSWORD..."
            allow-clear
            /> 
            </a-form-item>
            
        </a-form>
        </a-modal>
    </div>
</template>
<script>
import axios from "axios";
import { message } from "ant-design-vue";

export default{
    data(){
        return {
        user: {},
        loading: false,
        isModalOpen: false,
        formData: {NAME: "", EMAIL: ""},
        passwordData:{oldPass: "", newPass: ""},
        showChangePassword: false,
        confirmpassword: "",
        };
    },
    created(){
        this.fetchProfile();
    },
    methods:{
        async fetchProfile(){
           const manv = localStorage.getItem("current_manv");       
           const matk = localStorage.getItem("current_matk");
            
           const MATK = manv || matk;
           if(!MATK || MATK === "undefined") 
            {
            console.warn("Không tìm thấy mã tài khoản, đang chuyển hướng...");
            return this.$router.push("/login");
            }
            this.loading=true;

            try{
                // Lay thong tin nhan vien 
                const res=await axios.get(`http://localhost:8080/identity/user/${MATK}`);
                this.user=res.data;
            }catch (error) {
            message.error("Lỗi: Không thể tải thông tin cá nhân");
            } finally {
             this.loading = false;
            }
        },

        openEditModal(){
            this.formData = {
                NAME : this.user.NAME,
                EMAIL: this.user.EMAIL,
            };
            this.isModalOpen=true;
        },

        async handleSave(){     
            try{
                await axios.put(`http://localhost:8080/identity/user/${this.user.MATK}`, this.formData);
                message.success("Cập nhật thông tin thành công!");
                this.isModalOpen=false;
                this.fetchProfile(); 
        
            }catch (error) {
            message.error("Cập nhật thất bại");
      }
        },

        async handleChangePassword(){
            if(!this.passwordData.oldPass || !this.passwordData.newPass)
            message.warning("Vui lòng nhập đầy đủ thông tin");
        
            try{
                const payload={                  
                    PASSWORD:this.passwordData.newPass,
                };

                await axios.put(`http://localhost:8080/identity/user/${this.user.MATK}`, payload);
                message.success("Đổi mật khẩu thành công!");
                this.isModalOpen=false;
                this.passwordData={oldPass: "", newPass: ""};
                this.confirmpassword="";
            } catch (error) {
                message.error("Không thể đổi mật khẩu");
            }
        }
    }
}

</script>
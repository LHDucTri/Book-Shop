<template>
  <div class="profile-container" style="padding: 20px;">
    <a-card title="PROFILE CỦA BẠN" :loading="loading" v-if="customer.MAKH">
      <template #extra>
        <a-button type="primary" @click="openEditModal">Chỉnh sửa thông tin</a-button>
      </template>

      <a-descriptions bordered :column="1">
        <a-descriptions-item label="Mã khách hàng">
          <a-tag color="blue">{{ customer.MAKH }}</a-tag>
        </a-descriptions-item>
        
        <a-descriptions-item label="Họ và tên">
          <span style="font-weight: bold;">{{ customer.FULLNAME }}</span>
        </a-descriptions-item>
        
        <a-descriptions-item label="Số điện thoại">
          {{ customer.PHONE }}
        </a-descriptions-item>
        
        <a-descriptions-item label="Địa chỉ">
          {{ customer.ADDRESS }}
        </a-descriptions-item>
        
        <a-descriptions-item label="Email liên hệ">
          {{ customer.EMAIL }}
        </a-descriptions-item>
      </a-descriptions>

      <div style="margin-top: 20px;">
        <a-button @click="showChangePassword = true">Đổi mật khẩu</a-button>
      </div>
      

    </a-card>

    <a-modal
      v-model:open="isModalOpen"
      title="CẬP NHẬT THÔNG TIN"
      @ok="handleSave"
      ok-text="Lưu"
      cancel-text="Hủy"
    >
      <a-form layout="vertical">
        <a-form-item label="Họ và tên">
          <a-input v-model:value="formData.FULLNAME" placeholder="Nhập họ tên..." />
        </a-form-item>
        <a-form-item label="Email">
          <a-input v-model:value="formData.EMAIL" placeholder="Nhập email..." />
        </a-form-item>
        <a-form-item label="Số điện thoại">
          <a-input v-model:value="formData.PHONE" placeholder="Nhập số điện thoại..." />
        </a-form-item>
        <a-form-item label="Địa chỉ">
          <a-input v-model:value="formData.ADDRESS" placeholder="Nhập địa chỉ..." />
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
          <a-input-password v-model:value="passwordData.oldPass" />
        </a-form-item>
        <a-form-item label="Mật khẩu mới">
          <a-input-password v-model:value="passwordData.newPass" />
        </a-form-item>
        <a-form-item label="CONFIRM PASSWORD"
        has-feedback
        :validate-status="
          !confirmpassword ? '' :(passwordData.newPass === confirmpassword ? 'success' : 'error')          
        "
        :help="
          (confirmpassword && passwordData.newPass != confirmpassword) ? 'Mật khẩu không khớp!' : ''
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

export default {
  data() {
    return {
      customer: {},
      user: {},
      loading: false,
      formData: { FULLNAME: "", EMAIL: "", PHONE: "", ADDRESS: "" },
      passwordData: { oldPass: "", newPass: "" },
      isModalOpen: false,
      showChangePassword: false,
      confirmpassword: "",
    };
  },
  created() {
    this.fetchProfile();
  },
  methods: {
    async fetchProfile() {
      const MAKH = localStorage.getItem("current_makh");
      if (!MAKH) return this.$router.push("/login");

      this.loading = true;
      try {
        // Lấy thông tin khách hàng
        const res = await axios.get(`http://localhost:8080/identity/custom/${MAKH}`);
        this.customer = res.data;

        // Lấy thông tin tài khoản liên kết
        const matk = this.customer.MATK || this.customer.matk;
        if (matk) {
          const resUser = await axios.get(`http://localhost:8080/identity/user/${matk}`);
          this.user = resUser.data;
        }
      } catch (error) {
        message.error("Lỗi: Không thể tải thông tin cá nhân");
      } finally {
        this.loading = false;
      }
    },

    openEditModal() {
      this.formData = {
        FULLNAME: this.customer.FULLNAME,
        EMAIL: this.customer.EMAIL,
        PHONE: this.customer.PHONE,
        ADDRESS: this.customer.ADDRESS
      };
      this.isModalOpen = true;
    },

    async handleSave() {
      try {
        await axios.put(`http://localhost:8080/identity/custom/${this.customer.MAKH}`, this.formData);
        message.success("Cập nhật thông tin thành công!");
        this.isModalOpen = false;
        this.fetchProfile(); // Reload lại dữ liệu mới
      } catch (error) {
        message.error("Cập nhật thất bại");
      }
    },

    async handleChangePassword() {
      if (!this.passwordData.oldPass || !this.passwordData.newPass) {
        return message.warning("Vui lòng nhập đầy đủ thông tin");
      }

      try {
        const userId = this.user.MATK || this.user.matk || this.user.id;
        const payload = {
          ...this.user,
          password: this.passwordData.newPass
        };

        await axios.put(`http://localhost:8080/identity/user/${userId}`, payload);
        message.success("Đổi mật khẩu thành công!");
        this.showChangePassword = false;
        this.passwordData = { oldPass: "", newPass: "" };
        this.confirmpassword="";
      } catch (error) {
        message.error("Không thể đổi mật khẩu");
      }
    }
  }
}
</script>
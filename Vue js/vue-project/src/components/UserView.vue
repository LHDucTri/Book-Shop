<script setup>
import { ref } from "vue";
import axios from "axios";
import { useRouter } from "vue-router";

const router = useRouter();

const user = ref("");
const errorMessage = ref("");
const logoutMesssage = ref("");
const message = ref("");

const username = ref("");
const password = ref("");
const name = ref("");
const email = ref("");
const age = ref("");

//Bien dang ki tai khoan
const goRegister = () => {
  router.push("/register");
};

// Biến để lưu dữ liệu trả về từ API
const login = async () => {
  user.value = null;
  errorMessage.value = "";
 
  if (!username.value || !password.value) {
    errorMessage.value = "Vui lòng nhập đủ thông tin!";
    return;
  }

  try {
    const res = await axios.post("http://localhost:8080/auth/login", {
      username: username.value,
      password: password.value,
    });
    if (res.data) {
      user.value = res.data;
    } else {
      errorMessage.value = "Sai username hoặc password!";
    }
  } catch (e) {
    errorMessage.value = "Lỗi kết nối API!";
  }
};

const logout = () => {
  logoutMesssage.value = "Bạn đã đăng xuất";
  user.value = null;
  username.value = "";
  password.value = "";

  // Thời gian tắt, sau 2s
  setTimeout(() => {
    logoutMesssage.value = "";
  }, 2000);
};
// Hàm gọi API
</script>

<template>
  <div class="contaner">
    <h2>Đăng nhập hệ thống</h2>

    <p v-if="logoutMesssage" class="logout">{{ logoutMesssage }}</p>
    <!-- Hiển thị kết quả -->
    <div v-if="!user">
      <input type="text" v-model="username" placeholder="Username" />
      <input type="password" v-model="password" placeholder="Password" />

      <button @click="goRegister">Register</button>
      <button @click="login">Đăng nhập</button>
      <p class="error" v-if="errorMessage">{{ errorMessage }}</p>
    </div>
 
    <!-- Kết quả sau khi login -->
    <div v-else class="user-info">
      <h3>Xin chào, {{ user.name }}</h3>
      <p>Email: {{ user.email }}</p>
      <p>Tuổi: {{ user.age }}</p>

      <button @click="logout">Đăng xuất</button>
    </div>
  </div>
</template>

<style>
.container {
  max-width: 360px;
  margin: auto;
  padding: 20px;
  border: 1px solid #eee;
  border-radius: 8px;
}

input {
  display: block;
  width: 100%;
  margin-bottom: 12px;
  padding: 8px;
}

button {
  width: 100%;
  padding: 10px;
  background: #2979ff;
  color: white;
  border: none;
  border-radius: 5px;
  cursor: pointer;
}

button:hover {
  background: #1565c0;
}

.error {
  color: red;
  margin-top: 10px;
}

.user-info {
  text-align: center;
}
</style>

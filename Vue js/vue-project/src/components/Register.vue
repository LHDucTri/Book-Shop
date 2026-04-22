<script setup>
import axios from "axios";
import { ref } from "vue";
import { useRouter } from "vue-router";

const router = useRouter();

const email = ref("");
const age = ref("");
const username = ref("");
const password = ref("");
const name = ref("");
const message = ref("");

//Tao trang register
const register = async () => {
  try {
    const res = await axios.post("http://localhost:8080/auth/register", {
      name: name.value,
      email: email.value,
      age: age.value,
      password: password.value,
      username: username.value,
    });

    message.value = "Dang ky thanh cong| Chuyển về đăng nhập...";

    setTimeout(() => {
      router.push("/login");
    }, 2000);
  } catch (error) {
    message.value = "Loi dang ky ";
  }
};
</script>
<template>
  <div class="container">
    <h2>Dang ky tai khoan</h2>
    <input v-model="name" placeholder="Ho va ten" />
    <input v-model="email" placeholder="Gmail" />
    <input v-model="age" placeholder="Tuoi" type="number" />
    <input v-model="password" placeholder="Password" type="password" />
    <input v-model="username" placeholder="Username" />

    <button @click="register">Dang ky</button>
    <p>{{ message }}</p>
  </div>
</template>

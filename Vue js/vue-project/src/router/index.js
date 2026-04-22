import { createRouter, createWebHistory } from "vue-router";
import UserView from "../components/UserView.vue";
import Register from "../components/Register.vue";
import admin from "./admin.js";
import customer from "./customer.js";
import employee from "./employee.js";
const routes = [
  // { path: "/", name: "login", component: UserView },
  // { path: "/register", name: "register", component: Register },
  {path:"/login", name:"login", component: ()=> import("../pages/auth/login.vue")},
  {path:"/register", name:"register", component: () => import("../pages/auth/register.vue")},
  ...admin,
  ...customer,
  ...employee,
  {path:"/", redirect:"/login"} // Mặc định vào web là đẩy sang Login
];

const router = createRouter({
  history: createWebHistory(),
  routes,
});

// Hàm kiểm tra quyền truy cập (Navigation Guard)
router.beforeEach((to, from, next) => {
  const isLoggedIn = localStorage.getItem("is_logged_in");
  const userRole = localStorage.getItem("user_role");

  // Danh sách các trang không cần đăng nhập
  const publicPage= ['login','register'];
  const authRequired= !publicPage.includes(to.name);

  // 1. Nếu chưa đăng nhập mà cố vào các trang khác login
  if(authRequired && !isLoggedIn){
    next({name: 'login'});
  }

  // 2. Chống leo quyền: Nếu là CUSTOMER mà đòi vào /admin
  else if(to.path.startsWith('/admin') && userRole !=='ADMIN'){
    next('/customer/index');
  }
  else{
    next();
  }
})

export default router;

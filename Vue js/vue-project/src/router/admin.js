const admin = [
  {
    path: "/admin",
    component: () => import("../layout/admin.vue"),
    redirect: {name:"admin-index"},
    children: [
      {
        path: "users",
        name: "admin-users",
        component: () => import("../pages/admin/users/user.vue"), // Cau hinh bang users
      },
      {
        path: "users/create",
        name: "admin-users-create",
        component: () => import("../pages/admin/users/create.vue"), // Cau hinh bang users
      },
      {
        path: "customers",
        name: "admin-customers",
        component: () => import("../pages/admin/users/customers.vue"), // Cau hinh bang customers
      },
      {
        path: "book",
        name: "admin-book",
        component: () => import("../pages/admin/book/book.vue"),
      },
      {
        path: "categories",
        name: "admin-categories",
        component: () => import("../pages/admin/book/categories.vue"),
      },
      {
        path: "roles",
        name: "admin-roles",
        component: () => import("../pages/admin/roles/index.vue"),
      },
      {
        path: "settings",
        name: "admin-settings",
        component: () => import("../pages/admin/settings/index.vue"),
      },
      {
        path: "cart",
        name: "admin-cart",
        component: () => import("../pages/admin/cart/carts.vue"),
      },
      {
        path: "cartitem",
        name: "admin-cartitem",
        component: () => import("../pages/admin/cart/cartitem.vue"),
      },
      {
        path: "orders",
        name: "admin-orders",
        component: () => import("../pages/admin/order/orders.vue"),
      },
      {
        path: "orderitem",
        name: "admin-orderitem",
        component: () => import("../pages/admin/order/orderitem.vue"),
      },
    ],
  },
];

export default admin;

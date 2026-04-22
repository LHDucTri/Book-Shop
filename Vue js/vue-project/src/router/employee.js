const employee =[
    {
        path:"/employee",
        component: () => import ("../layout/employee.vue"),
        children: [
        {
            path: "customerlist",
            name: "employee-customerlist",
            component: () => import("../pages/employee/customerlist.vue"), // Cau hinh bang users
        },
        {
            path: "dashboard",
            name: "employee-dashboard",
            component: () => import("../pages/employee/dashboard.vue"), // Cau hinh bang users
        },
        {
            path: "inventory",
            name: "employee-inventory",
            component: () => import("../pages/employee/inventory.vue"), // Cau hinh bang users
        },
        {
            path: "ordermanager",
            name: "employee-ordermanager",
            component: () => import("../pages/employee/ordermanager.vue"), // Cau hinh bang users
        },
        {
            path: "profile",
            name: "profile-employee",
            component: () => import("../pages/employee/profile.vue"),
        },
        ]
    }
];

export default employee;
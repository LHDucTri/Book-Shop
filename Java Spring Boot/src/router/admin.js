const admin =[
    {
        path: "/admin",
        component: () =>import ("../layout/admin.vue"),
        children: [
            {
                path:"user",
                name:"admin-users",
                component: () => import("../pages/admin/user/")
            }
        ]
    }
]

export default admin;
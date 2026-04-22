const customer =[
    {
        path:"/customer",
        component: () => import("../layout/customer.vue"),
        children: [
            {
                path:   "index",
                name:   "customer-index",
                component: () =>import("../pages/customer/index.vue"),
            },
            {
                path:   "cart",
                name:   "customer-cart",
                component: () =>import("../pages/customer/cart.vue"),
            },
            {
                path:   "bookdetail",
                name:   "customer-bookdetail",
                component: () =>import("../pages/customer/bookdetail.vue"),
            },
            {
                path:   "pay",
                name:   "customer-pay",
                component: () =>import("../pages/customer/pay.vue"),
            },
            {
                path:   "orderhistory",
                name:   "customer-orderhistory",
                component: () =>import("../pages/customer/orderhistory.vue"),
            },
            {
                path:   "profile",
                name:   "customer-profile",
                component: () =>import("../pages/customer/profile.vue"),
            },          
        ]
    }
];

export default customer;
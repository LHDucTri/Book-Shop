import { createApp } from "vue";
import {
  Menu,
  List,
  Drawer,
  Button,
  message,
  Table,
  Card,
  Input,
  Popconfirm,
  Modal,
  Form,
  InputNumber,
  Select,
  Upload,
  Descriptions
} from "ant-design-vue";
import { createPinia } from "pinia";

import App from "./App.vue";
import router from "./router/index.js";

// cach 1: import "./static/fontawesome/css/all.min.css";
// cach 2:
import { library } from "@fortawesome/fontawesome-svg-core";
import { FontAwesomeIcon } from "@fortawesome/vue-fontawesome";
import { fas } from "@fortawesome/free-solid-svg-icons";
import { fab } from "@fortawesome/free-brands-svg-icons";
import { far } from "@fortawesome/free-regular-svg-icons";
library.add(fas, fab, far);

import "bootstrap/dist/css/bootstrap-grid.min.css";
import "bootstrap/dist/css/bootstrap-utilities.min.css";
import "ant-design-vue/dist/reset.css";

const app = createApp(App);

// 1. Đăng ký tất cả các Plugin và Component TRƯỚC
app.use(createPinia());
app.use(router);
app.component("font-awesome-icon", FontAwesomeIcon);

// 2. Đăng ký các Component của Ant Design
app.use(Menu);
app.use(List);
app.use(Drawer);
app.use(Button);
app.use(Table);
app.use(Card);
app.use(Input);
app.use(Popconfirm);
app.use(Modal);
app.use(Form);
app.use(InputNumber);
app.use(Select);
app.use(Upload);
app.use(Descriptions);


// 3. Cấu hình Global Properties
app.config.globalProperties.$message = message;

// 4. CUỐI CÙNG mới mount ứng dụng
app.mount("#app");

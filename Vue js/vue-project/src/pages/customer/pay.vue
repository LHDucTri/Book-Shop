<template>
    <a-card title="THANH TOÁN"> 
       <div style="text-align: center; padding: 20px;">
            <p>Mã đơn hàng: <b>{{ orderId }}</b></p>
            <p v-if="bookNames">Sản phẩm: <span style="color: #555;">{{ bookNames }}</span></p>
           <a-button type="primary" size="large" @click="handlePayment">MỞ MÃ QR THANH TOÁN</a-button>
       </div>

       <a-modal v-model:open="showQR" title="Quét mã VietQR để thanh toán" @cancel="stopTimer" :footer="null">
        <div style="text-align:center">
            <h3 v-if="timeLeft > 0">Mã QR hết hạn sau: <span style="color:red">{{ formatTime(timeLeft) }}</span></h3>
            <h3 v-else style="color:red">Mã QR đã hết hạn!</h3>

            <div v-if="timeLeft > 0" style="margin: 20px 0;">
                <img :src="vietQRString" alt="VietQR" style="width: 250px; border: 1px solid #eee; border-radius: 8px;"/>
                <p style="color: #666; font-size: 12px; margin-top: 5px;">Dùng App Ngân hàng hoặc Momo để quét</p>
            </div>

            <p style="margin-top: 15px;">Tổng tiền cần thanh toán: <b style="color: red; font-size: 18px;">{{ formatPrice(totalPrice) }}đ</b></p>

            <a-button type="primary" block size="large" :disabled="timeLeft <= 0" @click="confirmPayment">
                XÁC NHẬN ĐÃ THANH TOÁN
            </a-button>
        </div>
       </a-modal>
    </a-card>
</template>

<script>
import { message } from 'ant-design-vue';
import axios from 'axios';

export default {
    data() {
        return {
            showQR: false,
            vietQRString: '',
            totalPrice: 0,
            timeLeft: 300,
            timer: null,
            orderId: '', // Sửa từ [] thành ''
            currentMAKH: '',
            bookNames: ''
        }; 
    },
    created() {
        // Lấy orderId từ URL (được truyền từ trang Cart sang)
        this.orderId = this.$route.query.orderId;

        if (this.orderId) {
            // Tự động gọi API lấy thông tin đơn hàng khi vừa vào trang
            this.fetchOrderData();
        } else {
            message.error("Không tìm thấy mã đơn hàng!");
            this.$router.push('/customer/cart');
        }
    },
    methods: {
        async fetchOrderData() {          
            try {
                // Gọi API lấy chi tiết đơn hàng từ Backend
                const res = await axios.get(`http://localhost:8080/identity/orders/${this.orderId}`);
                
                // Khớp với tên field trong DTO/Entity của bạn
                this.totalPrice = Number(res.data.totalprice || res.data.TOTALPRICE || 0);
                
                const items= data.ordersItems || data.ordersItems || [];

                // Nối tên các sách lại thành một chuỗi, cách nhau bởi dấu phẩy
                this.book= item.map(item => item.MASACH?.TITLE || item.masach?.title).join(', ');

                // Tạo link ảnh VietQR
                if(this.totalPrice > 0){
                    this.generateVietQR();
                    // TỰ ĐỘNG HIỆN QR LUÔN
                    this.showQR=true;
                    this.startTimer();
                }
            } catch (e) {
                message.error("Không thể lấy thông tin đơn hàng từ máy chủ");
                console.error(e);
            }
        },

        handlePayment() {
            if (this.totalPrice > 0) {
                this.showQR = true;
                this.startTimer();
            } else {
                message.warning("Đang tải dữ liệu đơn hàng, vui lòng đợi...");
            }
        },

        generateVietQR() {
            const bankId = '970422'; // MB Bank
            const accountNo = "0386826641";
            // Link này sẽ trả về 1 tấm ảnh QR chuẩn
            this.vietQRString = `https://img.vietqr.io/image/${bankId}-${accountNo}-compact.png?amount=${this.totalPrice}&addInfo=THANH TOAN ${this.orderId}`;
        },

        startTimer() {
            this.timeLeft = 300;
            if (this.timer) clearInterval(this.timer);
            this.timer = setInterval(() => {
                if (this.timeLeft > 0) {
                    this.timeLeft--;
                } else {
                    this.cancelOrder();
                }
            }, 1000);
        },

        async confirmPayment() {
            message.success("Thanh toán đang được xác thực!");
            this.stopTimer();
            this.$router.push('/customer/orderhistory');
        },

        async cancelOrder() {
            this.stopTimer();
            try {
                // Cập nhật trạng thái đơn hàng thành CANCELLED ở BE
                await axios.put(`http://localhost:8080/identity/orders/${this.orderId}`, { status: 'CANCELLED' });
                message.error("Đã hết thời gian thanh toán, đơn hàng bị hủy.");
            } catch (e) {
                console.error("Lỗi hủy đơn:", e);
            } finally {
                this.showQR = false;
            }
        },

        formatTime(seconds) {
            const m = Math.floor(seconds / 60);
            const s = seconds % 60;
            return `${m}:${s < 10 ? '0' : ''}${s}`;
        },

        formatPrice(val) {
            return val ? val.toLocaleString('vi-VN') : 0;
        },

        stopTimer() {
            if (this.timer) {
                clearInterval(this.timer);
                this.timer = null;
            }
        }
    },
    beforeUnmount() {
        this.stopTimer(); // Xóa timer khi người dùng rời khỏi trang
    }
}
</script>
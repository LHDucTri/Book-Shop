package com.example.demo.api.service;

import com.example.demo.api.dto.request.OrdersCreationRequest;
import com.example.demo.api.dto.request.Orders_ItemCreationRequest;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.entity.ORDERS;
import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.respository.KhachHangRespository;
import com.example.demo.api.respository.OrdersRespository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;


@Service

public class OrdersService {
    @Autowired
    private OrdersRespository ordersRespository;

    @Autowired
    private KhachHangRespository khachHangRespository;

    @Autowired
    private Orders_ItemService orders_ItemService;


    @Transactional
    public ORDERS createOrders(OrdersCreationRequest request)
    {
        // 1. Tìm thể loại từ Database dựa trên mã gửi lên
        KHACHHANG khachhang = khachHangRespository.findById(request.getMAKH())
                .orElseThrow(()->new RuntimeException("Không tìm thấy mã:" + request.getMAKH()));

        ORDERS orders= new ORDERS();

        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String MaDH_lon=ordersRespository.findmaxOrders();
        String MaDH_tieptheo=Taomamoi(MaDH_lon);

        //Match thong tin lai voi nhau
        orders.setMADATHANG(MaDH_tieptheo);
        orders.setMAKH(khachhang);
        orders.setSTATUS("PENDING");
        orders.setTOTALPRICE(BigDecimal.ZERO);
        orders.setCREATED_AT(new Timestamp(System.currentTimeMillis()));
        ORDERS savedOrders = ordersRespository.save(orders);

        // Giả sử request.getOrderItemRequests() trả về List<Orders_ItemCreationRequest>
        if (request.getOrdersItemRequests() != null) {
            for (Orders_ItemCreationRequest itemReq : request.getOrdersItemRequests()) {

                // SỬA TẠI ĐÂY: Gán vào mã đơn hàng cha, không phải mã chi tiết
                itemReq.setMADATHANG(savedOrders.getMADATHANG());

                // Gọi service xử lý (Hàm này sẽ tự sinh MACTDATHANG và lấy giá từ BOOK)
                orders_ItemService.createOrders_items(itemReq);
            }
        }

        return ordersRespository.findById(savedOrders.getMADATHANG()).get();
    }

    private String Taomamoi(String MaDH_lon)
    {
        if(MaDH_lon==null || !MaDH_lon.startsWith("DAT")) {
            return "DAT001";
        }
        try {
            int Sohientai=Integer.parseInt(MaDH_lon.substring(3));
            int Sotieptheo=Sohientai+1;

            //Gop lai voi nhau
            return String.format("DAT%03d", Sotieptheo);
        }
        catch (NumberFormatException e) {
            return "DAT001";
        }
    }

    public List<ORDERS> laytatca()
    {
        return ordersRespository.findAll();
    }

    public List<ORDERS> searchKeyword(String keyword)
    {
        List<ORDERS>  orders = ordersRespository.searchByKeyword(keyword);
        if(orders.isEmpty()) //Dung de dem so luong
        {
            throw new RuntimeException("Không tìm thấy Order nào trong danh sách cung cấp");
        }
        return orders;
    }

    public ORDERS getOneorder(String orderId)
    {
        return ordersRespository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Not found Order"));
    }

    public ORDERS updateOrder(String orderId, OrdersCreationRequest request)
    {
        KHACHHANG khachhang=khachHangRespository.findById(request.getMAKH())
                .orElseThrow(() -> new RuntimeException("Not found"));

        ORDERS orders= getOneorder(orderId);

        orders.setMAKH(khachhang);
        orders.setTOTALPRICE(request.getTOTALPRICE());
        orders.setSTATUS(request.getSTATUS());

        return ordersRespository.save(orders);

    }

    public void deleteOrder(String orderId)
    {
        if(!ordersRespository.existsById(orderId))
        {
            throw new RuntimeException("Not found Order" + orderId);
        }
        ordersRespository.deleteById(orderId);
    }

}

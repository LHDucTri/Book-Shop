package com.example.demo.api.service;

import com.example.demo.api.dto.request.Orders_ItemCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.ORDERS;
import com.example.demo.api.entity.ORDERS_ITEMS;
import com.example.demo.api.respository.BookRespository;
import com.example.demo.api.respository.OrdersRespository;
import com.example.demo.api.respository.Orders_ItemsRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;

@Service
public class Orders_ItemService {
    @Autowired
    OrdersRespository ordersRespository;

    @Autowired
    BookRespository bookRespository;

    @Autowired
    Orders_ItemsRespository orders_itemsRespository;

    public ORDERS_ITEMS createOrders_items(Orders_ItemCreationRequest request)
    {
        // 1. Tìm Orders
        ORDERS orders = ordersRespository.findById(request.getMADATHANG())
                .orElseThrow(() -> new RuntimeException("orders not found" + request.getMADATHANG()));

        // 1. Tìm Book
        BOOK book= bookRespository.findById(request.getMASACH())
                .orElseThrow(() -> new RuntimeException("book not found" + request.getMASACH()));

        ORDERS_ITEMS orders_items=new ORDERS_ITEMS();


        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String Mactdathang_lon= orders_itemsRespository.findMAX_MACTDATHANG();
        String Mactdathang_tieptheo = Taomamoi(Mactdathang_lon);

//        //Match thong tin lai voi nha
        orders_items.setMACTDATHANG(Mactdathang_tieptheo);
        orders_items.setMADATHANG(orders);
        orders_items.setMASACH(book);
        orders_items.setQUANTITY(request.getQUANTITY());

         orders_items.setUNIT_PRICE(book.getPRICE());

        return orders_itemsRespository.save(orders_items);
    }


    // Xu ly chuoi them tu dong
    private String Taomamoi(String Mactdathang_lon)
    {
        if(Mactdathang_lon==null || !Mactdathang_lon.startsWith("CTDAT"))
        {
            return "CTDAT001";
        }
        try
        {
            int Sohientai=Integer.parseInt(Mactdathang_lon.substring(5));
            int Sotieptheo= Sohientai+1;

            //Gop lai
            return String.format("CTDAT%03d", Sotieptheo);
        } catch (RuntimeException e) {
            return "CTDAT001";
        }
    }

    // GET tat ca thong tin order_item
    public List<ORDERS_ITEMS> laytatca()
    {
        return orders_itemsRespository.findAll();
    }

    // GET lay thong tin theo id
    public List<ORDERS_ITEMS> searchBykeyword(String keyword)
    {
        List<ORDERS_ITEMS> orders_items= orders_itemsRespository.searchBykeyword(keyword);

        //Kiem tra kiểm tra xem một danh sách (List), một tập hợp (Set) hoặc một chuỗi (String) có đang "trống rỗng" hay không.

        if (orders_items.isEmpty())
        {
            throw new RuntimeException("Không tìm thấy Order_item nào trong danh sách cung cấp");
        }

        return orders_items;
    }

    public List<ORDERS_ITEMS> getLichSuMuaHang(String makh)
    {
        List<ORDERS_ITEMS> licsumuahang=orders_itemsRespository.findHistoryByMakh(makh);

        if(licsumuahang.isEmpty() || licsumuahang == null){
            return new ArrayList<>();
        }
        return licsumuahang;
    }

    public ORDERS_ITEMS getOneOrders_item(String order_itemsId)
    {
        return orders_itemsRespository.findById(order_itemsId)
                .orElseThrow(() -> new RuntimeException("Not found"));
    }

    public ORDERS_ITEMS updateOrders_item( String order_itemsId ,Orders_ItemCreationRequest request)
    {
        ORDERS orders=ordersRespository.findById(request.getMADATHANG())
                .orElseThrow(() -> new RuntimeException("Not found" + request.getMADATHANG()));

        BOOK book=bookRespository.findById(request.getMASACH())
                .orElseThrow(() -> new RuntimeException("Not found" + request.getMASACH()));

        ORDERS_ITEMS orders_items= getOneOrders_item(order_itemsId);
        orders_items.setMADATHANG(orders);
        orders_items.setMASACH(book);
        orders_items.setQUANTITY(request.getQUANTITY());
        orders_items.setUNIT_PRICE(request.getUNIT_PRICE());

        return orders_itemsRespository.save(orders_items);
    }

    public void deleteOrders_item(String order_itemId)
    {
        if(!orders_itemsRespository.existsById(order_itemId))
        {
            throw new RuntimeException("Not found" + order_itemId);
        }

        orders_itemsRespository.deleteById(order_itemId);
    }
}

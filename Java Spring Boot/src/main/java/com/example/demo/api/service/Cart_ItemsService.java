package com.example.demo.api.service;

import com.example.demo.api.dto.request.Cart_ItemsCreationRequest;
import com.example.demo.api.entity.*;
import com.example.demo.api.respository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Optional;


import java.util.List;

@Service
public class Cart_ItemsService {

    @Autowired
    private Cart_ItemsRespository cartItemsRespository;

    @Autowired
    private CartsRespository cartsRespository;

    @Autowired
    private KhachHangRespository khachHangRespository;

    @Autowired
    private BookRespository bookRespository;

    public CART_ITEMS createcart_itmes(Cart_ItemsCreationRequest request){
        // 1. Tìm CARTS
        CARTS carts= cartsRespository.findById(request.getMADONHANG())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã:" + request.getMADONHANG()));

        // 1. Tìm Book
        BOOK book= bookRespository.findById(request.getMASACH())
                .orElseThrow(()-> new RuntimeException("Không tìm thấy mã:" + request.getMASACH()));

        CART_ITEMS cart_items= new CART_ITEMS();

        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String MACTDONHANG_lon=cartItemsRespository.findMaxMACTDONHANG();
        String MACTDONHANG_tieptheo=Taomamoi(MACTDONHANG_lon);

        //Match thong tin lai voi nhau
        cart_items.setMACTDONHANG(MACTDONHANG_tieptheo);
        cart_items.setMADONHANG(carts);
        cart_items.setMASACH(book);
        cart_items.setQUANTITY(request.getQUANTITY());

        //luu lai
        return cartItemsRespository.save(cart_items);
    }

    // Xu ly chuoi them tu dong
    private String Taomamoi(String MACTDONHANG_lon)
    {
        if(MACTDONHANG_lon == null || !MACTDONHANG_lon.startsWith("CTD"))
        {
            return "CTD001";
        }
        try{
            int sohientai=Integer.parseInt(MACTDONHANG_lon.substring(3));
            int sotieptheo=sohientai+1;

            //Gop chung lai
            return String.format("CTD%03d", sotieptheo);
        }
        catch (NumberFormatException e)
        {
            return "CTD001";
        }
    }

    private String Taotmamoi_DH(String maDH_lonnhat)
    {
        if(maDH_lonnhat == null || !maDH_lonnhat.startsWith("DH"))
        {
            return "DH001";
        }
        try{
            int sohientai=Integer.parseInt(maDH_lonnhat.substring(2));
            int sotieptheo=sohientai+1;

            //Gop chung lai
            return String.format("DH%03d", sotieptheo);
        }
        catch (NumberFormatException e)
        {
            return "DH%03d";
        }
    }


    public List<CART_ITEMS> laytatca()
    {
        return cartItemsRespository.findAll();
    }

    public List<CART_ITEMS> searchBykeyword(String keyword)
    {
        List<CART_ITEMS> cart_items =  cartItemsRespository.searchBykeyword(keyword);
        if(cart_items.isEmpty())
        {
            throw new RuntimeException("Không tìm thấy CART_ITEMS nào trong danh sách cung cấp");
        }
        return cart_items;
    }

    public CART_ITEMS getOnecart_Items(String cartItemId)
    {
        return cartItemsRespository.findById(cartItemId).orElseThrow(()-> new RuntimeException(" Not found"));
    }

    public CART_ITEMS updatecart_items(String cartItemId,Cart_ItemsCreationRequest request)
    {
        // 1. Tìm CARTS
        CARTS carts= cartsRespository.findById(request.getMADONHANG())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã:" + request.getMADONHANG()));

        // 2. Tìm Book
        BOOK book= bookRespository.findById(request.getMASACH())
                .orElseThrow(()-> new RuntimeException("Không tìm thấy mã:" + request.getMASACH()));

        CART_ITEMS cart_items=getOnecart_Items(cartItemId);

        cart_items.setMADONHANG(carts);
        cart_items.setMASACH(book);
        cart_items.setQUANTITY(request.getQUANTITY());

        //luu lai
        return cartItemsRespository.save(cart_items);
    }


    public CART_ITEMS addOrUpdateItem(Cart_ItemsCreationRequest request, String makh) {
        // 1. Tìm đơn hàng mới nhất của khách hàng
        List<CARTS> cartsList = cartsRespository.findByMAKH_MAKH(makh);
        CARTS activeCart;

        if (cartsList.isEmpty()) {
            // TRƯỜNG HỢP CHƯA CÓ ĐƠN HÀNG: Tạo mới bằng hàm Taotmamoi_DH
            activeCart = new CARTS();

            // Lấy mã lớn nhất hiện tại từ DB để tạo mã tiếp theo
            String maMaxDH = cartsRespository.findMaxMaDH();
            activeCart.setMADONHANG(Taotmamoi_DH(maMaxDH));

            KHACHHANG kh = khachHangRespository.findById(makh)
                    .orElseThrow(() -> new RuntimeException("Khách hàng không tồn tại"));
            activeCart.setMAKH(kh);
            activeCart.setCREATE_AT(new java.sql.Timestamp(System.currentTimeMillis()));
            activeCart = cartsRespository.save(activeCart);
        } else {
            // TRƯỜNG HỢP ĐÃ CÓ: Lấy đơn hàng mới nhất và cập nhật thời gian tương tác
            activeCart = cartsList.get(0);
            activeCart.setCREATE_AT(new java.sql.Timestamp(System.currentTimeMillis()));
            activeCart = cartsRespository.save(activeCart);
        }

        // 2. Kiểm tra xem sách đã có trong chi tiết đơn hàng (CART_ITEMS) chưa
        Optional<CART_ITEMS> existingItem = cartItemsRespository
                .findByMaDHAndMaSach(activeCart.getMADONHANG(), request.getMASACH());

        if (existingItem.isPresent()) {
            // NẾU ĐÃ CÓ: Cộng dồn số lượng
            CART_ITEMS item = existingItem.get();
            item.setQUANTITY(item.getQUANTITY() + request.getQUANTITY());
            return cartItemsRespository.save(item);
        } else {
            // NẾU CHƯA CÓ: Tạo mới chi tiết đơn hàng (CTD) bằng hàm Taomamoi
            CART_ITEMS newItem = new CART_ITEMS();

            // Lấy mã CTD lớn nhất hiện tại từ DB
            String maMaxCTD = cartItemsRespository.findMaxMACTDONHANG();
            newItem.setMACTDONHANG(Taomamoi(maMaxCTD));

            newItem.setMADONHANG(activeCart);

            BOOK book = bookRespository.findById(request.getMASACH())
                    .orElseThrow(() -> new RuntimeException("Sách không tồn tại"));
            newItem.setMASACH(book);
            newItem.setQUANTITY(request.getQUANTITY());

            return cartItemsRespository.save(newItem);
        }
    }

    public CART_ITEMS updatesoluong(Cart_ItemsCreationRequest request) {
        // 1. Tìm bản ghi CART_ITEMS dựa trên mã đơn hàng và mã sách
        CART_ITEMS cart_items= cartItemsRespository.findByMaDHAndMaSach(request.getMADONHANG(), request.getMASACH())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm trong giỏ hàng"));

        // 2. Cập nhật TRỰC TIẾP số lượng mới từ request
        // Lưu ý: Request ở trang giỏ hàng nên gửi giá trị cuối cùng (vd: 13), không phải +1/-1
        cart_items.setQUANTITY(request.getQUANTITY());

        // Luu lai
        return cartItemsRespository.save(cart_items);
    }

    public List<CART_ITEMS> layTheoKhachHang(String maKH)
    {
        List<CARTS> cartsList=cartsRespository.findByMAKH_MAKH(maKH);
        if(cartsList.isEmpty())
        {
            return new java.util.ArrayList<>();
        }

        // 2. Lấy đơn hàng hiện tại (thường là đơn đầu tiên trong list được sắp xếp)
        String maDH=cartsList.get(0).getMADONHANG();

        // 3. Truy vấn các món hàng thuộc đơn hàng này
        return cartItemsRespository.findByMADONHANG_MADONHANG(maDH);
    }
    
    public void deletecart_items(String cart_itemId)
    {
        if (!cartItemsRespository.existsById(cart_itemId))
        {
            throw new RuntimeException(" Not found" + cart_itemId);
        }

        cartItemsRespository.deleteById(cart_itemId);
    }
}

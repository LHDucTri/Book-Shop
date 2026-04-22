package com.example.demo.api.service;

import com.example.demo.api.dto.request.CartCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.CARTS;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.respository.CartsRespository;
import com.example.demo.api.respository.KhachHangRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Service
public class CartService {
    @Autowired
    private KhachHangRespository khachHangRespository;

    @Autowired
    private CartsRespository cartsRespository;

    public CARTS createCart(CartCreationRequest request)
    {
        //1. Tim ma khach hang
        KHACHHANG khachhang = khachHangRespository.findById(request.getMAKH())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã: " + request.getMAKH()));

        CARTS carts =new CARTS();

        //2. Tu dong tao ma
        String maDH_lonnhat=cartsRespository.findMaxMaDH();
        String DH_tieptheo= Taotmamoi(maDH_lonnhat);

        //Match thong tin lai voi nhau
        carts.setMADONHANG(DH_tieptheo);
        carts.setMAKH(khachhang);

        return cartsRespository.save(carts);
    }


    private String Taotmamoi(String maDH_lonnhat)
    {
        if(maDH_lonnhat==null || !maDH_lonnhat.startsWith("DH"))
        {
            return "DH001";
        }
        try{
            // Cắt bỏ phần "DH", lấy phần số đằng sau
            int sohientai=Integer.parseInt(maDH_lonnhat.substring(2));
            int sotieptheo=sohientai+1;

            //Gom lại với tiền tố MS và 3 chữ số
            return String.format("DH%03d", sotieptheo);
        }
        catch(NumberFormatException e)
        {
            return "DH001";// Fallback nếu dữ liệu trong DB không đúng định dạng
        }
    }

    public List<CARTS>  laytatca()
    {
        return cartsRespository.findAll();
    }


    public List<CARTS> searchKeyword(String keyword)
    {
        List<CARTS> cart=cartsRespository.searByKeyword(keyword);
        if(cart.isEmpty())
        {
            throw new RuntimeException("Không tìm thấy Cart nào trong danh sách cung cấp");
        }
        return cart;
    }

    public CARTS getOneCart(String cartId)
    {
        return cartsRespository.findById(cartId)
                .orElseThrow(()->new RuntimeException("Không tìm thấy Cart này"));
    }

    public CARTS updateCart(String cartId, CartCreationRequest request)
    {
        KHACHHANG khachhang= khachHangRespository.findById(request.getMAKH())
                .orElseThrow(() -> new RuntimeException("Not found" + request.getMAKH()));

        CARTS carts = getOneCart(cartId);
        carts.setMAKH(khachhang);

        return cartsRespository.save(carts);
    }

    public void deleteCart(String cartId)
    {
        if(!cartsRespository.existsById(cartId))
        {
            throw new RuntimeException("Not found" + cartId);
        }

        cartsRespository.deleteById(cartId);
    }
}

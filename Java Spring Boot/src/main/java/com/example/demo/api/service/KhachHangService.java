package com.example.demo.api.service;

import com.example.demo.api.dto.request.KhachHangCreationRequest;
import com.example.demo.api.dto.request.RegisterRequest;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.entity.USER;
import com.example.demo.api.respository.KhachHangRespository;

import com.example.demo.api.service.UserService;
import com.example.demo.api.respository.UserRespository;
import com.example.demo.api.dto.request.UserCreationRequest;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;

import java.util.List;

@Service
public class KhachHangService {

    @Autowired
    private KhachHangRespository khachHangRespository;

    @Autowired
    private UserRespository userRespository;

    @Autowired
    private UserService userService;

    public KHACHHANG createKH(KhachHangCreationRequest request){
        KHACHHANG khachhang = new KHACHHANG();

        // 1. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String maxKhachHang = khachHangRespository.findMaxMaKH();
        String nextMaKH=gernerateNextMaKH(maxKhachHang);

        //Match thong tin lai voi nhau
        khachhang.setMAKH(nextMaKH);
        khachhang.setFULLNAME(request.getFULLNAME());
        khachhang.setEMAIL(request.getEMAIL());
        khachhang.setPHONE(request.getPHONE());
        khachhang.setADDRESS(request.getADDRESS());

        return khachHangRespository.save(khachhang);
    }

    // HAM XU LY CHUOI
    public String gernerateNextMaKH(String maxKhachHang){
        if(maxKhachHang == null || !maxKhachHang.startsWith("KH")){
            return "KH001";
        }
        try{
            // Cắt bỏ phần "KH", lấy phần số đằng sau
            int currentNumber=Integer.parseInt(maxKhachHang.substring(2));
            int nextNumber=currentNumber+1;

            return String.format("KH%03d", nextNumber);
        }
        catch (NumberFormatException e)
        {
            return "KH001"; // Fallback nếu dữ liệu trong DB không đúng định dạng
        }
    }

    public List<KHACHHANG> laytatca()
    {
        return khachHangRespository.findAll();
    }

    public List<KHACHHANG> searchKH(String keyword)
    {
        List<KHACHHANG> khachhang=khachHangRespository.searchByKeyword(keyword);

        if(khachhang.isEmpty())
        {
            throw new RuntimeException("Không tìm thấy KhachHang nào trong danh sách cung cấp");
        }
        return khachhang;
    }

    @Transactional
    public void handleRegister(RegisterRequest request)
    {
        // 1. TẠO KHACHHANG MỚI
        KHACHHANG khachhang= new KHACHHANG();

        String maxKH = khachHangRespository.findMaxMaKH();
        String nextMaKH= gernerateNextMaKH(maxKH);

        khachhang.setMAKH(nextMaKH);
        khachhang.setFULLNAME(request.getFullName()); // Lấy từ DTO RegisterRequest
        khachhang.setEMAIL(request.getEmail());
        khachhang.setPHONE(request.getPhone());
        khachhang.setADDRESS(request.getAddress());

        khachHangRespository.save(khachhang);

        // 2. TẠO USER MỚI (Liên kết với Khách hàng vừa tạo)
        USER user= new USER();

        // Giả sử bạn cũng có hàm tìm mã TK lớn nhất tương tự như KH
        String maxTK= userRespository.findMaxUser();
        String nextMaTK= userService.gernerateNextUser(maxTK);

        user.setMATK(nextMaTK);
        user.setUSERNAME(request.getUsername());
        user.setEMAIL(request.getEmail());
        user.setPASSWORD(request.getPassword()); // Nên có PasswordEncoder.encode() ở đây
        user.setNAME(request.getFullName());
        user.setMAKH(khachhang);
        user.setROLE("CUSTOMER");

        userRespository.save(user);
    }

    public KHACHHANG getOneKH(String khachhangId)
    {
        return khachHangRespository.findById(khachhangId)
                .orElseThrow(()-> new RuntimeException("Not found KhachHang" ));
    }

    public KHACHHANG updateKH(String khachhangId, KhachHangCreationRequest request)
    {
        KHACHHANG khachhang=getOneKH(khachhangId);

        khachhang.setFULLNAME(request.getFULLNAME());
        khachhang.setEMAIL(request.getEMAIL());
        khachhang.setPHONE(request.getPHONE());
        khachhang.setADDRESS(request.getADDRESS());

        return khachHangRespository.save(khachhang);
    }

    public void deleteKH(String khachhangId)
    {
        if(!khachHangRespository.existsById(khachhangId))
        {
            throw new RuntimeException("Not found KhachHang" + khachhangId);
        }

        khachHangRespository.deleteById(khachhangId);
    }
}

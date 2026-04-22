package com.example.demo.api.service;

import com.example.demo.api.dto.request.LoginRequest;
import com.example.demo.api.dto.request.UserCreationRequest;
import com.example.demo.api.entity.BOOK;
import com.example.demo.api.entity.KHACHHANG;
import com.example.demo.api.entity.USER;

import com.example.demo.api.respository.KhachHangRespository;
import com.example.demo.api.respository.UserRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserRespository userRespository;

    @Autowired
    private KhachHangRespository khachHangRespository;

    public USER createUser(UserCreationRequest request)
    {
        // 1. Tìm thể loại từ Database dựa trên mã gửi lên từ bookCreationRequest
        KHACHHANG khachhang= khachHangRespository.findById(request.getMAKH())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy mã khách hàng: " + request.getMAKH()));

        USER user= new USER();

        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String maxUser= userRespository.findMaxUser();
        String nextUser= gernerateNextUser(maxUser);

        //Match thong tin lai voi nha
        user.setMATK(nextUser); // ma da duoc tinh toan
        user.setUSERNAME(request.getUSERNAME());
        user.setEMAIL(request.getEMAIL());
        user.setPASSWORD(request.getPASSWORD());
        user.setNAME(request.getNAME());
        user.setMAKH(khachhang);
        user.setROLE(request.getROLE());

        return userRespository.save(user);
    }

    public String gernerateNextUser(String maxUser)
    {
        if(maxUser==null || !maxUser.startsWith("TK"))
        {
            return "TK001";
        }
        try{
            int currentNumber= Integer.parseInt(maxUser.substring(2));
            int nextNumber= currentNumber +1;

            return String.format("TK%03d", nextNumber);
        }
        catch(NumberFormatException e)
        {
            return "TK001";
        }
    }

    public List<USER> Laytatca(){
        return userRespository.findAll();
    }

    public List <USER> searchBykeyword(String keyword)
    {
        List<USER> users=userRespository.searchBykeyword(keyword);
        if (users.isEmpty()) {
            throw new RuntimeException("Không tìm thấy User nào trong danh sách cung cấp");
        }

        return users;
    }

    public USER getOneUser(String userId)
    {
        return userRespository.findById(userId)
                .orElseThrow(()-> new RuntimeException("Not found UserId"));
    }

    public USER updateUser(String userId, UserCreationRequest request)
    {

        USER user=getOneUser(userId);

        // 2. Chỉ cập nhật những trường có dữ liệu gửi lên (Tránh ghi đè null)
        if(request.getUSERNAME()!=null) user.setUSERNAME(request.getUSERNAME());
        if(request.getEMAIL()!=null) user.setEMAIL(request.getEMAIL());
        if(request.getNAME()!=null) user.setNAME(request.getNAME());
        if(request.getROLE()!=null) user.setROLE(request.getROLE());

        // Cập nhật mật khẩu nếu có
        if (request.getPASSWORD() != null && !request.getPASSWORD().isEmpty()) {
            user.setPASSWORD(request.getPASSWORD());
        }

        if (request.getMAKH()!=null && !request.getMAKH().trim().isEmpty())
        {
            KHACHHANG khachhang=khachHangRespository.findById(request.getMAKH())
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy khách hàng với ID: " + request.getMAKH()));
            user.setMAKH(khachhang);
        }

        return userRespository.save(user);
    }

    public USER updatePassword(String userId, UserCreationRequest request)
    {
        USER user= getOneUser(userId);

        // Chỉ cập nhật mật khẩu nếu request có gửi mật khẩu mới
        if(request.getPASSWORD()!= null &&  !request.getPASSWORD().isEmpty())
        {
            user.setPASSWORD(request.getPASSWORD());
        }

        // Các thông tin khác giữ nguyên nếu không truyền vào request
        if(request.getMAKH()!= null){
            KHACHHANG khachhang=khachHangRespository.findById(request.getMAKH())
                    .orElseThrow(() -> new RuntimeException("Not found MAKH: " + request.getMAKH()));
            user.setMAKH(khachhang);
        }
        return userRespository.save(user);
    }

    public void deleteUser(String userId)
    {
        if(!userRespository.existsById(userId))
        {
            throw new RuntimeException("Not found UserId" +userId);
        }

        userRespository.deleteById(userId);
    }

    // Phuc vu cho viec login
    public Map<String, Object> login(LoginRequest request)
    {
        USER user=userRespository.findByUSERNAME(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Tên đăng nhập không tồn tại"));

        // 2. Kiểm tra mật khẩu (Lưu ý: Bạn nên dùng BCrypt, ở đây tôi làm so sánh chuỗi để khớp code hiện tại của bạn)
        if (!user.getPASSWORD().equals(request.getPassword())){
            throw new RuntimeException("Mật khẩu không chính xác");
        }

        // 3. Trả về thông tin cần thiết cho Frontend
        Map<String, Object> response= new HashMap<>();
        response.put("USERNAME", user.getUSERNAME());
        response.put("ROLE", user.getROLE());
        response.put("MAKH", user.getMAKH().getMAKH());
        response.put("MATK", user.getMATK());

        return response;
    }

}

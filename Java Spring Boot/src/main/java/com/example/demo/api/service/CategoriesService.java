package com.example.demo.api.service;

import com.example.demo.api.dto.request.CategoriesRequest;
import com.example.demo.api.entity.CATEGORIES;
import com.example.demo.api.respository.CategoriesRespository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriesService {
    @Autowired
    CategoriesRespository categoriesRespository;

    public CATEGORIES createTL(CategoriesRequest request)
    {
        CATEGORIES categories=new CATEGORIES();

        // 2. Tự động tạo mã sách bằng cách lấy mã lớn nhất từ DB
        String MTL_lon=categoriesRespository.findMaxMTL();
        String MTL_tieptheo=Taoma(MTL_lon);

        //Match thong tin lai voi nha
        categories.setMATHELOAISACH(MTL_tieptheo);
        categories.setNAME(request.getNAME());

        return categoriesRespository.save(categories);
    }

    //Xu ly ham tao
    public String Taoma(String MTL_lon)
    {
        if (MTL_lon==null || !MTL_lon.startsWith("TL"))
        {
            return "TL001";
        }
        try
        {
            // Cắt bỏ phần "TL", lấy phần số đằng sau
            int soht=Integer.parseInt(MTL_lon.substring(2));
            int sotieptheo=soht+1;

            //Gop lai voi nhau
            return String.format("TL%03d", sotieptheo);
        }
        catch (NumberFormatException e)
        {
            return "TL001";
        }
    }

    public List<CATEGORIES> laytatca()
    {
        return categoriesRespository.findAll();
    }

    public List<CATEGORIES> searchBykeyword(String keyword)
    {
        List<CATEGORIES> categories=categoriesRespository.searchBykeyword(keyword);
        if(categories.isEmpty())
        {
            throw new RuntimeException("Không tìm thấy categories nào trong danh sách cung cấp");
        }
        return categories;
    }

    public CATEGORIES getOnecate(String cateId)
    {
        return categoriesRespository.findById(cateId)
                .orElseThrow(() -> new RuntimeException("Not Found"));
    }

    public CATEGORIES updateCate(String cateId, CategoriesRequest request)
    {
        CATEGORIES categories=getOnecate(cateId);

        categories.setNAME(request.getNAME());

        return categoriesRespository.save(categories);
    }

    public void deleteCate(String cateId)
    {
        if (!categoriesRespository.existsById(cateId))
        {
            throw new RuntimeException("Not found" + cateId);
        }
        categoriesRespository.deleteById(cateId);

    }
}

package ra.com.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@Service
public class UploadService {
    @Autowired
    private Cloudinary cloudinary;

    public String upload(MultipartFile file){
        //1 lay ten anh
        String originalFilename = file.getOriginalFilename();
        if(originalFilename != null && !originalFilename.isEmpty() && file.getOriginalFilename().contains(".")){
            originalFilename = originalFilename.substring(0 , originalFilename.lastIndexOf("."));
        }
        //2 upload anh

        Map cloudinaryParams = ObjectUtils.asMap("public_id" , originalFilename);
        Map clodinaryResult = null;
        try {
            clodinaryResult = cloudinary.uploader().upload(file.getBytes(), cloudinaryParams);
        }catch (Exception e){
            e.printStackTrace();
        }
        return clodinaryResult.get("url").toString();
    }

}

package ra.tsu_pton_jv241226.service;

import com.cloudinary.utils.ObjectUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ra.tsu_pton_jv241226.config.Cloundinary;


import java.io.IOException;
import java.util.Map;

@Service
public class CloundinaryService {
    @Autowired
    private Cloundinary cloundinary;

    public String upload(MultipartFile file) {
        try {
            Map<String, Object> result = cloundinary.cloudinary().uploader().upload(file.getBytes(), ObjectUtils.emptyMap());
            return result.get("url").toString();
        } catch (IOException e) {
            throw new RuntimeException("Cloundinary upload failed");
        }
    }
}

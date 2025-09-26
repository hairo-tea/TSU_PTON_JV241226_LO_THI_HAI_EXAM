package ra.tsu_pton_jv241226.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Cloundinary {
    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(

                "cloud_name", "dy0rttwe1",
                "api_key", "796711355435646",
                "api_secret", "GYqFxSGomLLTut0tZq9RewgKuNM",
                "secure", true

        ));
    }
}


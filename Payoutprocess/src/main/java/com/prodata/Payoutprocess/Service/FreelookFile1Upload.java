package com.prodata.Payoutprocess.Service;

import javax.servlet.http.HttpSession;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.prodata.Payoutprocess.Service.UploadProcessor;

@Service // Isse Spring ko pata chalta hai ki ye ek Bean hai
public class FreelookFile1Upload implements UploadProcessor {

    @Override
    public String processFile(MultipartFile file, HttpSession s) {
        
        // 1. Yahan aap Excel/CSV read karne ka logic likhenge
        // 2. Data ko database mein save karenge
        
        System.out.println("Freelook File 1 processing start...");

        try {
            // Aapka logic yahan aayega...
            
            return "FreelookFile1sucess"; // Ye string Controller ke 'if' condition se match honi chahiye
        } catch (Exception e) {
            e.printStackTrace();
            return "error";
        }
    }
}
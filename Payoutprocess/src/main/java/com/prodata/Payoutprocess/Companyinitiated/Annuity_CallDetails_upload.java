//package com.prodata.Payoutprocess.Companyinitiated;
//
//import java.io.File;
//
//import javax.servlet.http.HttpSession;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//import org.springframework.web.multipart.MultipartFile;
//
//import com.prodata.Payoutprocess.Service.UploadProcessor;
//import com.prodata.Payoutprocess.repo.AnnuityRepo;
//
//@Service
//public class Annuity_CallDetails_upload implements UploadProcessor {
//
//    @Autowired
//    AnnuityRepo annuityRepo;
//
//    @Override
//    public String processFile(MultipartFile file, HttpSession s) {
//
//        try {
//
//            // ===== FILE PATH =====
//            String uploadPath = "\\\\192.168.6.211\\upload\\Payout Upload\\";
//
//            // ===== FILE NAME =====
//            String fileName = file.getOriginalFilename();
//
//            // ===== VALIDATION =====
//            if (fileName == null || fileName.trim().isEmpty()) {
//                return "failed";
//            }
//
//            // ===== UNIQUE FILE NAME (PREVENT OVERWRITE) =====
//            String newFileName = System.currentTimeMillis() + "_" + fileName;
//
//            // ===== SAVE FILE =====
//            File dest = new File(uploadPath + newFileName);
//            file.transferTo(dest);
//
//            System.out.println("FILE SAVED : " + newFileName);
//
//            // ===== CALL STORED PROCEDURE =====
//            boolean flag = annuityRepo.uploadAnnuityCallDetails(newFileName);
//
//            if (flag) {
//                return "CallDetails success";
//            }
//
//        } catch (Exception e) {
//
//            e.printStackTrace();
//            return "failed";
//        }
//
//        return "failed";
//    }
//}
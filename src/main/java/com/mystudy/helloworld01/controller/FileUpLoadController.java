package com.mystudy.helloworld01.controller;

import com.mystudy.helloworld01.common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
@RestController
@RequestMapping("/file")
@CrossOrigin
public class FileUpLoadController {
    @PostMapping("/upload-no")
    public Result<?> upload(MultipartFile file, HttpServletRequest request) {
        try {
            System.out.println("接收到文件上传请求");
            System.out.println("文件名: " + file.getOriginalFilename());
            System.out.println("文件类型: " + file.getContentType());
            System.out.println("文件大小: " + file.getSize());
            // 获取文件名和扩展名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            
            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + fileExtension;
            
            // 设置文件保存路径
            String realPath = request.getServletContext().getRealPath("/upload/");
            System.out.println("文件保存路径: " + realPath);
            
            // 确保目录存在
            File uploadDir = new File(realPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            // 保存文件
            File dest = new File(realPath + fileName);
            file.transferTo(dest);
            
            // 构建返回数据
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("fileName", fileName);
            responseData.put("originalName", originalFilename);
            responseData.put("imageUrl", request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/upload/" + fileName);
            responseData.put("fileSize", file.getSize());
            responseData.put("message", "文件上传成功");
            
            return Result.ok(responseData);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.fail("文件上传失败：" + e.getMessage());
        }
    }
    // 文件上传方法 - 修复返回图片URL
    @PostMapping("/upload")
    public Result<?> up(@RequestParam("file") MultipartFile file, HttpServletRequest request) throws IOException{
        try {
            System.out.println("接收到文件上传请求");
            System.out.println("文件名: " + file.getOriginalFilename());
            System.out.println("文件类型: " + file.getContentType());
            System.out.println("文件大小: " + file.getSize());
            
            // 获取文件名和扩展名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            
            // 生成唯一文件名
            String fileName = UUID.randomUUID().toString() + fileExtension;
            
            // 设置文件保存路径 - 使用项目根目录下的upload文件夹
            String uploadPath = System.getProperty("user.dir") + "/upload/";
            System.out.println("文件保存路径: " + uploadPath);
            
            // 确保目录存在
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            
            // 保存文件
            File dest = new File(uploadPath + fileName);
            file.transferTo(dest);
            
            // 构建返回数据 - 返回可访问的图片URL
            Map<String, Object> responseData = new HashMap<>();
            responseData.put("fileName", fileName);
            responseData.put("originalName", originalFilename);
            responseData.put("imageUrl", request.getScheme() + "://" + request.getServerName() + ":" + request.getServerPort() + "/upload/" + fileName);
            responseData.put("fileSize", file.getSize());
            responseData.put("message", "文件上传成功");
            
            return Result.ok(responseData);
        } catch (IOException e) {
            e.printStackTrace();
            return Result.fail("文件上传失败：" + e.getMessage());
        }
    }
    public String save(MultipartFile photo, String path) throws IOException{
        File dir = new File(path);
        if(!dir.exists()){
            dir.mkdir();
        }
        String fileName = photo.getOriginalFilename();
        File file = new File(path + fileName);
        photo.transferTo(file);
        // 返回文件的完整存储路径
        return file.getAbsolutePath();
    }
}

package com.sourleaf.S3DemoApplication.service;

import com.sourleaf.S3DemoApplication.Model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import software.amazon.awssdk.awscore.exception.AwsServiceException;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.core.sync.RequestBody;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class S3Service {

    @Autowired
    private S3Client s3Client;

    @Autowired
    private CsvParserService csvParserService;

    @Value("${aws.bucket.name}")
    private String bucketName;

    public String uploadFile(MultipartFile file){
        String foldername = "";
        String filename = file.getOriginalFilename();
        if (filename != null) {
            if(filename.endsWith(".csv"))
                foldername = "reports/";
            else if(filename.endsWith(".png"))
                foldername = "images/";
        }

        String key = foldername +filename;
        try {
            s3Client.putObject(PutObjectRequest.builder()
                    .bucket(bucketName)
                    .key(key)
                    .build(),
                    RequestBody.fromBytes(file.getBytes()));
            return "File upload successful";
        } catch (AwsServiceException e) {
            return "File upload unsuccessful" + e.getMessage();
        } catch (SdkClientException e) {
            return "File upload unsuccessful"+ e.getMessage();
        } catch (IOException e) {
            return "File upload unsuccessful"+ e.getMessage();
        }
        catch (Exception e) {
            return "File upload unsuccessful" + e.getMessage();
        }
    }

    public byte[] downloadFile(String key) {
        ResponseBytes<GetObjectResponse> objectAsBytes = s3Client.
                getObjectAsBytes(GetObjectRequest.builder()
                .bucket(bucketName)
                .key(key)
                .build());

       byte[] fileBytes = objectAsBytes.asByteArray();
       if(key.endsWith(".csv")){
//           String csvContent = new String(fileBytes, StandardCharsets.UTF_8);
//           System.out.println(csvContent);
           List<User> users = null;
           try {
               users = csvParserService.parseCsvBytes(fileBytes);
           } catch (IOException e) {
               throw new RuntimeException(e);
           }

           users.forEach(user -> System.out.println("Mapped " + user));
       }
       return fileBytes;
    }
}

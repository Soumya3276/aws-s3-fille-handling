package com.sourleaf.S3DemoApplication.service;

import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;
import com.sourleaf.S3DemoApplication.Model.User;
import org.springframework.stereotype.Service;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
public class CsvParserService {

    public List<User> parseCsvBytes(byte[] csvBytes) throws IOException{
        InputStream inputStream = new ByteArrayInputStream(csvBytes);
        Reader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);

        CsvToBean<User> csvToBean = new CsvToBeanBuilder<User>(reader)
                .withType(User.class)
                .withIgnoreLeadingWhiteSpace(true)
                .withIgnoreEmptyLine(true)
                .build();
        return csvToBean.parse();
    }
}

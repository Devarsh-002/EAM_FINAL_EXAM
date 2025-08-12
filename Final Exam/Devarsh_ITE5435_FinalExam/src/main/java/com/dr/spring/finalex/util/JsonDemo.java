package com.dr.spring.finalex.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.nio.file.Files;

@Component
@RequiredArgsConstructor          
public class JsonDemo {

  private final ObjectMapper mapper;  

  public <T> T readStaticJson(String path, Class<T> type) throws Exception {
    var res = new ClassPathResource(path);
    var json = Files.readString(res.getFile().toPath());
    return mapper.readValue(json, type);
  }
}

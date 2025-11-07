package com.ucsc.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.FileIO;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class BaseTest {

    protected String dataSourcePath;

    @DataProvider
    public Object[][] commonDataProvider(Method method) throws IOException {
        Class<?> paramType = Arrays.stream(method.getParameterTypes()).findFirst().get();
        List<Map<String, String>> sourceData = FileIO.readExcelData(dataSourcePath,
                method.getAnnotation(Test.class).description());
        ObjectMapper objectMapper = new ObjectMapper();
        Object[][] returnObject = new Object[sourceData.size()][1];

        IntStream.range(0, sourceData.size()).forEach(index -> {
            returnObject[index][0] = objectMapper.convertValue(sourceData.get(index),
                    paramType);
        });
        return returnObject;
    }
}

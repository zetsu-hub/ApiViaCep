package com.emanuel.ApiProcurandoCep.Models;

import com.emanuel.ApiProcurandoCep.Interface.IConverteDados;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

/* A classe a seguir faz a conversão do Json para uma String  */


public class ConverteDados implements IConverteDados {

    private final ObjectMapper mapper = new ObjectMapper();
    @Override
    public <T> T converter(String json, Class<T> classe) throws JsonProcessingException {
        try {
            return mapper.readValue(json, classe);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

        public <T> T converter(String json, TypeReference<T> typeReference) throws JsonProcessingException {
            try {
                return mapper.readValue(json, typeReference);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        }
}

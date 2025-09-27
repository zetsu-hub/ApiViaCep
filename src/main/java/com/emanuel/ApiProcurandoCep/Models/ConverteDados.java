package com.emanuel.ApiProcurandoCep.Models;

import com.emanuel.ApiProcurandoCep.Interface.IConverteDados;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.CollectionType;

import java.util.List;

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
    @Override
    public <T> List<T> obterLista(String json, Class<T> classe) throws JsonProcessingException {
        CollectionType lista = mapper.getTypeFactory()
                .constructCollectionType(List.class, classe);
        try {
            return mapper.readValue(json, lista);
        }catch (JsonProcessingException e){
            throw new RuntimeException(e);
        }
    }
}



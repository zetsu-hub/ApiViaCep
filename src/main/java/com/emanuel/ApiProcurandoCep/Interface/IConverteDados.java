package com.emanuel.ApiProcurandoCep.Interface;

import com.fasterxml.jackson.core.JsonProcessingException;

public interface IConverteDados {
    <T> T converter(String json, Class<T> classe) throws JsonProcessingException;}

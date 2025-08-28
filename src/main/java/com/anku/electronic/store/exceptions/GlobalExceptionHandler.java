package com.anku.electronic.store.exceptions;


import com.anku.electronic.store.dtos.ApiResponseMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler{


    private Logger log= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    //handle Resource not found exception
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseMessage> resourceNotFoundExceptionHandler(ResourceNotFoundException ex){
        log.info("Resource Not Found Exception Handler Invoked!!");
        ApiResponseMessage response=ApiResponseMessage.builder().message(ex.getMessage())
                .success(true)
                .status(HttpStatus.NOT_FOUND).build();
        return new ResponseEntity<>(response,HttpStatus.NOT_FOUND);
    }



    //handle BadAPiException
    @ExceptionHandler(BadApiRequestException.class)
    public ResponseEntity<ApiResponseMessage> handleBadApiException(BadApiRequestException ex){
        log.info("Bad API Request");
        ApiResponseMessage res=ApiResponseMessage.builder().message(ex.getMessage()).status(HttpStatus.BAD_REQUEST).
                success(false).build();
        return new ResponseEntity<>(res,HttpStatus.BAD_REQUEST);
    }


    //MethodArgumentNotValidException
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>>  MethodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex){
        List<ObjectError> allErrors=ex.getBindingResult().getAllErrors();
        Map<String,Object> response=new LinkedHashMap<>();
        allErrors.stream().forEach(objectError->{
            String message=objectError.getDefaultMessage();
            String field=((FieldError)objectError).getField();
            response.put(field,message);
        });
        return new ResponseEntity<>(response,HttpStatus.BAD_REQUEST);
    }

    //PropertyReferenceException




}

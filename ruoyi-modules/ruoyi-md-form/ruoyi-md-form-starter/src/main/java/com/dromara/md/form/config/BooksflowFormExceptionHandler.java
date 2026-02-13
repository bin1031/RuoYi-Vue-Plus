//package com.pcloud.booksflow.form.config;
//
//import com.pcloud.common.core.exception.GlobalExceptionHandler;
//import com.pcloud.common.dto.ResponseDto;
//import com.pcloud.common.exceptions.BizException;
//import com.pcloud.common.permission.PermissionException;
//import lombok.extern.slf4j.Slf4j;
//import org.mybatis.spring.MyBatisSystemException;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.BindException;
//import org.springframework.web.bind.annotation.ControllerAdvice;
//import org.springframework.web.bind.annotation.ExceptionHandler;
//
//import javax.servlet.http.HttpServletRequest;
//import java.util.stream.Collectors;
//
//@ControllerAdvice
//@Slf4j
//public class BooksflowFormExceptionHandler {
//
//    @Autowired
//    private GlobalExceptionHandler globalExceptionHandler;
//
//    @ExceptionHandler(BindException.class)
//    public ResponseEntity<?> handleBindException(BindException e) {
//        String errorMsg = "参数校验失败: " + e.getBindingResult().getFieldErrors()
//                .stream()
//                .map(error -> error.getField() + ": " + error.getDefaultMessage())
//                .collect(Collectors.joining(", "));
//        log.warn(errorMsg, e);
//        ResponseDto<Object> responseDto = new ResponseDto<>(HttpStatus.BAD_REQUEST.value(), errorMsg);
//        return new ResponseEntity<>(responseDto, HttpStatus.BAD_REQUEST);
//    }
//
//    @ExceptionHandler(BizException.class)
//    public ResponseEntity<?> bizException(BizException e) {
//        log.error("错误:", e);
//        ResponseDto<Object> responseDto = new ResponseDto<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage());
//        return new ResponseEntity<>(responseDto, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//
//    @ExceptionHandler(MyBatisSystemException.class)
//    public ResponseEntity<?> myBatisSystemException(HttpServletRequest request, MyBatisSystemException e) throws Exception {
//        Throwable cause = e.getCause().getCause();
//        if (cause instanceof PermissionException) {
//            return globalExceptionHandler.exceptionHandler(request, (PermissionException) cause);
//        }
//        log.warn("MyBatisSystemException:", e);
//        ResponseDto<Object> responseDto = new ResponseDto<>(HttpStatus.INTERNAL_SERVER_ERROR.value(), "系统繁忙,请稍后再试!");
//        return new ResponseEntity<>(responseDto, HttpStatus.INTERNAL_SERVER_ERROR);
//    }
//
//}

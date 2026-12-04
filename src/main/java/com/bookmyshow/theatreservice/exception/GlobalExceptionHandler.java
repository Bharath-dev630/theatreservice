package com.bookmyshow.theatreservice.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.bookmyshow.theatreservice.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(TheatreAlreadyExistWithContactException.class)
	public ResponseEntity<ResponseStructure<String>> handlingTheatreAlreadyExistWithContactException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Theatre Already Present");
		rs.setData("Already Exist");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(TheatreNotFoundWithIdException.class)
	public ResponseEntity<ResponseStructure<String>> handlingTheatreNotFoundWithIdException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Theatre Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(TheatreNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlingTheatreNotFoundException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Theatre Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(MovieNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlingMovieNotFoundException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Movie Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(ShowAlreadyExistException.class)
	public ResponseEntity<ResponseStructure<String>> handlingShowAlreadyExistsException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Show already exists for this date, time and screen in this theatre");
		rs.setData("Show Already occupied");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.FOUND);
	}
	
	@ExceptionHandler(ShowNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> handlingShowNotFoundException() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatuscode(HttpStatus.NOT_FOUND.value());
		rs.setMessage("Show Not Found");
		rs.setData(null);
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.NOT_FOUND);
	}
	 @ExceptionHandler(RuntimeException.class)
	    public ResponseEntity<ResponseStructure<String>> handleException(RuntimeException e) {

	        ResponseStructure<String> response = new ResponseStructure<>();

	        response.setStatuscode(400);
	        response.setMessage(e.getMessage());
	        response.setData(null);

	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
	 
	// --------------- Handling User Validation Exception -----------------------
		
		@ExceptionHandler(MethodArgumentNotValidException.class)
		public ResponseStructure<Map<String, String>> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
			ResponseStructure<Map<String, String>> rs = new ResponseStructure<Map<String,String>>();
			rs.setStatuscode(HttpStatus.BAD_REQUEST.value());
			rs.setMessage("Data Validation Failed, Error count: "+ex.getErrorCount());
			Map<String, String> map = new HashMap<String, String>();
			List<ObjectError> objectErrors = ex.getAllErrors();    // ObjectError is an object it contains all the errors.
			for (ObjectError objectError : objectErrors) {
				FieldError fielderror = (FieldError)objectError;   // FieldError is an object it contains all the fields.
				map.put(fielderror.getField(), objectError.getDefaultMessage());
			}
			rs.setData(map);

			return rs;
		}	 
}

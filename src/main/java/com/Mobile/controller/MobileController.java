package com.Mobile.controller;

import java.util.List;
//import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GobalExceptionHandler.NameNotFoundException;
import com.GobalExceptionHandler.PriceNotFoundException;
import com.Mobile.service.MobileService;
import com.Moblie.entity.MobileEntity;

@RestController
@RequestMapping(value="/mob/api")

public class MobileController {
	@Autowired
	
	MobileService ms;
	@PostMapping (value = "/postvalue")
	public String postAll(@RequestBody List<MobileEntity> a)
	{
		return ms.postAll(a);
	}
	@GetMapping(value="/getvalue")
	public List<MobileEntity>getAll() {
		return ms.getAll();
	}
	@GetMapping(value="/getid/{a}")
	public MobileEntity getId(@PathVariable Integer a){
		return ms.getId(a);
	}
	@PutMapping (value="/getId/{a}")
	public String putvalue(@RequestBody MobileEntity m, @PathVariable Integer a)
	{
		return ms.putvalue(m,a);
}
	@PatchMapping(value="/update/{price}/{id}")
	public String patchvalue(@PathVariable Integer price,@PathVariable Integer id) {
		return ms.patchvalue(price,id);
	}
	@DeleteMapping(value="/delete/{a}")
	public String delete(@PathVariable Integer price,@PathVariable Integer id) {
		return ms.delete(price,id);
	}
	
	@GetMapping(value="/getmax")
	public MobileEntity getMax() {
		return ms.getMax();
	}
	
	@GetMapping(value="/getMax")
	public Integer getmax() {
		return ms.getmax();
	}
		
	
	
@GetMapping(value="/getBrand/{a}")
public List<MobileEntity>getExcept(@PathVariable String a)throws NameNotFoundException{
	return ms.getExcept(a);
	
}
@GetMapping(value="/getPrice/{a}")
public List<MobileEntity>getExcept1(@PathVariable Integer a)throws PriceNotFoundException{
	return ms.getExcept1(a);
	
}
}
	
	



package com.Mobile.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GobalExceptionHandler.NameNotFoundException;
import com.GobalExceptionHandler.PriceNotFoundException;
import com.Mobile.dao.MobileDao;
import com.Moblie.entity.MobileEntity;

@Service
public class MobileService {
@Autowired
MobileDao md;
public String postAll(List<MobileEntity> a)
{
	return md.postAll(a);
}
public List<MobileEntity> getAll() {
	 
	return md.getAll();
}
public MobileEntity getId(Integer a)
{
	return md.getId(a);
}

public String putvalue(MobileEntity m, java.lang.Integer a) {
 
	return md.putvalue(m,a);
}
 public String patchvalue(Integer price,Integer id) {
	 return md.patchvalue(price,id);
 }

 public String delete(Integer price,Integer id) {
	 return md.delete(price,id);
 }
 public MobileEntity getMax() {
	 List<MobileEntity> x=md.getAll();
	 return x.stream().max(Comparator.comparing(MobileEntity::getPrice)).get();
 }
 public Integer getmax() {
	 return md.getmax();
 }



public List<MobileEntity> getExcept(String a) throws NameNotFoundException{
	List<MobileEntity> x = md.getExcept(a);
	if (x.isEmpty()) {
		throw new NameNotFoundException("Not Found");
	}
	else
	{
		return md.getExcept(a);
	}
}
public List<MobileEntity> getExcept1(Integer a) throws PriceNotFoundException{
	List<MobileEntity> x = md.getExcept1(a);
	if (x.isEmpty()) {
		throw new PriceNotFoundException("Not Found");
	}
	else
	{
		return md.getExcept1(a);
	}
}

	}

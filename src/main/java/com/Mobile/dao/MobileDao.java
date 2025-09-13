package com.Mobile.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Mobile.Repository.MobileRespository;
import com.Moblie.entity.MobileEntity;

@Repository
public class MobileDao {
	@Autowired
	MobileRespository mr;
	public String postAll(List<MobileEntity> a) {
		mr.saveAll(a);
		return"saved Successfully";
	
	}
	
public List<MobileEntity> getAll()
{
	return mr.findAll();
}
public MobileEntity getId(Integer a) {
	return mr.findById(a).orElse(null);
}
public String putvalue (MobileEntity m,Integer a) {
MobileEntity x=mr.findById(a).get();
x.setBrand(m.getBrand());
x.setPrice(m.getPrice());
x.setSize(m.getSize());
x.setColor(m.getColor());
mr.save(x);
return "updated Succesfully";
}
public String patchvalue(Integer price,Integer id) {
	MobileEntity s =mr.findById(id).get();
	s.setPrice(price);
	mr.save(s);
	return "Successfuly changed";
	
}
 public String deletebyid(Integer id) {
	 mr.deleteById(id);
	 
	 return"successfully deleted";
	 
 }

 public String delete(Integer price, Integer id) {
mr.deleteById(id);
	 
	 return"successfully deleted";
	 
	 
 }
 
  public Integer getmax() {
	  return mr.getMax();
  }

  public List<MobileEntity> getExcept(String a) {
	  return mr.getExcept(a);
  }
  public List<MobileEntity> getExcept1(Integer a) {
	  return mr.getExcept1(a);   
  }
 
}



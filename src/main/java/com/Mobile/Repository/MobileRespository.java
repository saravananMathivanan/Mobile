package com.Mobile.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Moblie.entity.MobileEntity;

public interface MobileRespository extends JpaRepository<MobileEntity,Integer> {

@Query(value="select Max(price) from mobiletable",nativeQuery=true)
public Integer getMax();


@Query(value ="select*From mobileTable where price =?1 ",nativeQuery=true)
public MobileEntity getPricevalue(Integer a);
 
@Query(value ="select e from MobileEntity e where e.price=?1")
public MobileEntity getPriceValue(Integer a);




@Query(value="select e from MobileEntity e where e.brand=?1")
public List<MobileEntity> getExcept(String a);

@Query(value ="select e from MobileEntity e where e.price=?1")
public List<MobileEntity> getExcept1(Integer a); 


}
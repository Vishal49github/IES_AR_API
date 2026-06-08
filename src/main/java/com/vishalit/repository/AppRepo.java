package com.vishalit.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.vishalit.entity.AppEntity;

@Repository
public interface AppRepo extends JpaRepository<AppEntity, Long> {

	public List<AppEntity> featchUserApps();
	
	@Query(value= "from AppEntity where userId=:userId")
	public List<AppEntity> featchCwApps(Integer userId);
}

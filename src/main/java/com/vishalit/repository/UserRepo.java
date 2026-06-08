package com.vishalit.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.vishalit.entity.UserEntity;

import jakarta.transaction.Transactional;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Integer>{

    @Modifying
    @Transactional
    @Query("UPDATE UserEntity u SET u.accountStatus = :accStatus WHERE u.userId = :userId")
    public Integer updateAccStatus(Integer userId, String accStatus);
    
    
    public UserEntity findByEmail(String email);
    
    public UserEntity findByEmailAndPwd(String email, String pwd);
}

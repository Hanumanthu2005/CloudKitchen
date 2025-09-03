package com.hanu.CloudKitchen.Dao;

import com.hanu.CloudKitchen.Data.UserData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserDataDao extends JpaRepository<UserData, String> {
    UserData findByEmail(String email);
}

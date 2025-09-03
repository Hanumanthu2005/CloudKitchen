package com.hanu.CloudKitchen.Service;

import com.hanu.CloudKitchen.Dao.UserDataDao;
import com.hanu.CloudKitchen.Data.UserData;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserDataService {

    @Autowired
    UserDataDao userDataDao;

    public boolean loginCheck(UserData data) {
        System.out.println("inside login check service");
        UserData res = userDataDao.findByEmail(data.getEmail());
        if(res != null) {
            System.out.println(res.getPassword()+" "+data.getPassword());
            return res.getPassword().equals(data.getPassword());
        }
        return false;
    }
}

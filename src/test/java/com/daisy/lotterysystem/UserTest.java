package com.daisy.lotterysystem;

import com.daisy.lotterysystem.service.UserService;
import com.daisy.lotterysystem.service.dto.UserDTO;
import com.daisy.lotterysystem.service.enums.UserIdentityEnum;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class UserTest {
    @Autowired
     UserService userService;
    @Test
    void findUserList(){
        List<UserDTO> userDTOList = userService.findUserInfo(UserIdentityEnum.ADMIN);
        for(UserDTO userDTO:userDTOList){
            System.out.println(userDTO.getUserName()+", "+userDTO.getUserId()+", "+userDTO.getPhoneNumber()+", "+userDTO.getEmail());
        }
    }
}

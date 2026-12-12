package com.shio.usercenter.service;

import com.shio.usercenter.model.domain.User;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * 用户服务测试
 *
 * @author shio
 */
@SpringBootTest
class UserServiceTest {
    @Resource
    private UserService userService;

    @Test
    public void testAddUser() {
        User user = new User();
        user.setUsername("testUser");
        user.setUserAccount("123");
        user.setAvatarUrl("https://t.bilibili.com/?spm_id_from=333.1007.0.0");
        user.setGender(0);
        user.setUserPassword("123");
        user.setPhone("18888888888");
        user.setEmail("1@1.com");

        boolean save = userService.save(user);
        System.out.println(user.getId());

        Assertions.assertTrue(save);
    }

    @Test
    void userRegister() {
        String userAccount = "shioAccount1";
        String userPassword = "12345678";
        String checkPassword = "1234567";
        long result = userService.userRegister(userAccount, userPassword, checkPassword);
        System.out.println("result:" + result);
        Assertions.assertEquals(-1, result);

        checkPassword = "12345678";
        long result1 = userService.userRegister(userAccount, userPassword, checkPassword);
        System.out.println("result1:" + result1);
        Assertions.assertTrue(result1 > 0);
    }
}
package com.mwu.backend.controller;

import com.mwu.backend.model.entity.User;
import com.mwu.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;
import java.util.Set;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final RedisTemplate<String, Object> redisTemplate;
    private final UserRepository repository;
    @GetMapping("/test")
    public String test() {
        return "Test hello";
    }

    @GetMapping("/test2")
 //   @Cacheable(value = "testCache", key="#root.methodName")
    public String test2() {
        System.out.println("test2 222222222222222222222");
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        System.out.println("test2 username ==== " + username);
        Optional<User> user = repository.findByUserName(username);
        if (user.isPresent()) {
            System.out.println("33333333333333333333333333 user found ==== " + user.get().getUserName());
        }

        return "Test 2222222222  hello";
    }

    @GetMapping("/test3")
    public void test3() {
        Set<String> keys= redisTemplate.keys("testCache*");
        if (keys == null || keys.isEmpty()) {
            System.out.println("No keys found in cache with prefix testCache");
            return;
        }
        for (String key : keys) {
            System.out.println(" cache key: " + key + " type of key " + redisTemplate.type(key));
            Object value = redisTemplate.opsForValue().get(key);
            System.out.println(" cache value: " + value + " expiration:  " + redisTemplate.getExpire(key));
            System.out.println("-----------------------------");
        }
        return;
    }
}

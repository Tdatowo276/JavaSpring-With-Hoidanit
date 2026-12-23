package vn.hoidanit.laptopshop.service;

import org.springframework.stereotype.Service;

@Service
public class UserService {
    public String handleHello() {
        return "Hello from Service";
    }

    public String HandleHi() {
        return "Handle Hi from Service forward by Tomcat";
    }
}

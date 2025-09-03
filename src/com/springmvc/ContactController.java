package com.springmvc;

import com.springmvc.DAO.UserService;
import com.springmvc.USER.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import com.springmvc.USER.user;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class ContactController {
    @Autowired
    private UserService userService;

    @RequestMapping("/contact")
    public String showForm(Model model) {
        model.addAttribute("Header", "Jenil gabani");
        return "contact";
    }

    @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(@ModelAttribute user user, Model model) {
        System.out.println(user);
        model.addAttribute("user", user);
        int user1 = this.userService.createUser(user);
        return "success";
    }

}

/*
 @RequestMapping(path = "/processform", method = RequestMethod.POST)
    public String handleForm(
            @RequestParam("userEmail") String userEmail,
            @RequestParam("userName") String userName,
            @RequestParam("userPassword") String userPassword,
            Model model) {
     user user = new user();
     user.setUserEmail(userEmail);
     user.setUserName(userName);
     user.setUserPassword(userPassword);
     System.out.println(user);

    System.out.println("User Email: " + userEmail);
        System.out.println("User Name: " + userName);
        System.out.println("User Password: [Hidden for security]");


        model.addAttribute("userEmail", userEmail);
        model.addAttribute("userName", userName);
     model.addAttribute("user", user);
        return "success";
    }
}*/


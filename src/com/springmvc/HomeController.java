package com.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("first")
public class HomeController {
    @RequestMapping("/home")
    public String home(Model model)
    {
        System.out.println("This is home url");
        return "index";
    }
    @RequestMapping("/about")
    public String about()
    {
        System.out.println("This is about url");
        return "about";
    }
    @RequestMapping("/help")
    public ModelAndView help(){
        System.out.println("This is help url");
        ModelAndView mav = new ModelAndView();
        mav.addObject("name","jenil gabani");
        mav.addObject("age","18");
        LocalDateTime now = LocalDateTime.now();
        mav.addObject("time",now);

        //marks
        List<Integer> list = new ArrayList<Integer>();
        list.add(18);
        list.add(19);
        list.add(20);

        mav.addObject("list",list);


        mav.setViewName("help");
        return mav;
    }
}

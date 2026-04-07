package org.spring;


import org.spring.entity.User;
import org.spring.service.IuserService;
import org.spring.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
public class HomeController_2 {
    @Autowired
    IuserService iuserService;

    @RequestMapping("/home")
    public String home(Model model) { return "home"; }


    @RequestMapping("/register")
    public String register(Model model) {return "register"; }

    @RequestMapping(path="/createUser", method = RequestMethod.POST)       // из файла register.jsp нужно полногстью тк метод .POST
    public String register(@ModelAttribute User user, @RequestParam("fullName") String fn, Model model)   // передали значения из формы
    {
        iuserService.registerUser(user);
 //       model.addAttribute("msg", "Пользователь зарегистрировался успешно");
        model.addAttribute("user", user);
        return "success"; //
    }




}
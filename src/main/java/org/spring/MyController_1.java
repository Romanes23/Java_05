package org.spring;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/site")
public class MyController_1 {
//   @ResponseBody
     @RequestMapping("/home")
    public String home(Model model){
      model.addAttribute("name", "hello Dady");
         model.addAttribute("age", 32);
         List<String> list= new ArrayList<>();
            list.add("Java");
            list.add("JS");
            list.add("c");
            list.add("1c");
         model.addAttribute("nameList", list);
        return  "home"; //   "home" может выступать как hnml стрпаница
    }

 //       @ResponseBody
        @RequestMapping("/login")
        public ModelAndView login() {
            ModelAndView model = new ModelAndView();
            model.addObject("address", "ул. Ленина");
            model.addObject("house", 56);
            model.setViewName("login");
            return model;
        }
}

// Настроить Том Кэт!!!!
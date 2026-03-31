package com.mytests.spring.mvc.pureXmlConfiguration;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.ui.ModelMap;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;


public class Controller1 implements Controller {
    private final String message1;
    private final String message2;

    public Controller1(Bean1 bean1, Bean2 bean2) {
        this.message1 = bean1.getMessage();
        this.message2 = bean2.getMessage();
    }

    @Override
    public ModelAndView handleRequest(HttpServletRequest request, HttpServletResponse response) throws Exception {
        ModelMap myModel = new ModelMap();
        myModel.addAttribute("message1", this.message1);
        myModel.addAttribute("message2",this.message2);
        return new ModelAndView("view1", myModel);
    }

}

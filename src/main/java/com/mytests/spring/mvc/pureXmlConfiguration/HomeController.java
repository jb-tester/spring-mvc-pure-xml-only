package com.mytests.spring.mvc.pureXmlConfiguration;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.AbstractController;


public class HomeController extends AbstractController {
    public ModelAndView handleRequestInternal(HttpServletRequest request, HttpServletResponse response) throws Exception {

        ModelAndView modelAndView = new ModelAndView("index","homeattr1","homeAttribute1");
        modelAndView.addObject("homeattr2","homeAttribute2");
        return modelAndView;
    }

}

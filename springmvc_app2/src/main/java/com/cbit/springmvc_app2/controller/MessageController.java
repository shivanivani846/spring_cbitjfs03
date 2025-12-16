package com.cbit.springmvc_app2.controller;

import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.Controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class MessageController implements Controller {
	@Override
	public ModelAndView handleRequest(HttpServletRequest request,HttpServletResponse response)throws Exception{
		ModelAndView mav = new ModelAndView();
		mav.addObject("Message","Welcome To Spring MVC");
		mav.setViewName("display");//WEB-INF/page/=>prefix + view name + suffix
		return mav;
	}

}

package com.backend.project.filter;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.backend.project.service.BruteForceService;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class BruteFilter implements Filter {
	@Autowired
	private BruteForceService service;

	@Override
	public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
			throws IOException, ServletException {
		HttpServletRequest request = (HttpServletRequest) req;
		HttpServletResponse response = (HttpServletResponse) res;
		String ip =  request.getRemoteAddr();
		
		if(request.getRequestURI().equals("/api/login") &&
				service.isBanned(ip)) {
			response.setStatus(429);
			response.getWriter().write("Too Many Requests - Ip banned for next 24 hrs");
			return;
		}
		chain.doFilter(req, res);
	}
}

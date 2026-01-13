package com.backend.project.service;

import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.backend.project.entity.IpAttempt;

@Service
public class BruteForceService {
	private static final int MAX_ATTEMPTS = 5;
	private static final long BAN_TIME = 24 * 60 * 60 * 1000;
	
	private final ConcurrentHashMap<String, IpAttempt> 
	mapForIpConcurrentHashMap = new ConcurrentHashMap<>();
	
	public boolean isBanned(String ip) {
		IpAttempt i = mapForIpConcurrentHashMap.get(ip);
		
		if(i == null || i.bannedAttemptAt == 0) return false;
		
		if(System.currentTimeMillis() - i.bannedAttemptAt > BAN_TIME) {
			mapForIpConcurrentHashMap.remove(ip);
			return false;
		}
		return true;
	}
	
	public void loginFailed(String ip) {
		IpAttempt i = mapForIpConcurrentHashMap
				.computeIfAbsent(ip, k -> new IpAttempt());
		i.count++;
		
		if (i.count >= MAX_ATTEMPTS) {
			i.bannedAttemptAt = System.currentTimeMillis();
		}
	}
	
	public void loginSuccess(String ip) {
		mapForIpConcurrentHashMap.remove(ip);
	}
}

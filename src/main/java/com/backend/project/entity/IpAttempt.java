package com.backend.project.entity;
public class IpAttempt {
	
	public int count;
	public long bannedAttemptAt;
	
	public IpAttempt() {
		this.count = 0;
		this.bannedAttemptAt = 0;
	}

}

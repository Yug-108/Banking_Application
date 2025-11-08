package com.Bank.Banking.Exception;

import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

@Component
public class ErrorDetails {
	private LocalDateTime date;
	private String msg;
	private String deatils;
	private String code;
	public ErrorDetails(LocalDateTime date, String msg, String deatils, String code) {
		super();
		this.date = date;
		this.msg = msg;
		this.deatils = deatils;
		this.code = code;
	}
	public ErrorDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "ErrorDetails [date=" + date + ", msg=" + msg + ", deatils=" + deatils + ", code=" + code + "]";
	}
	public LocalDateTime getDate() {
		return date;
	}
	public void setDate(LocalDateTime date) {
		this.date = date;
	}
	public String getMsg() {
		return msg;
	}
	public void setMsg(String msg) {
		this.msg = msg;
	}
	public String getDeatils() {
		return deatils;
	}
	public void setDeatils(String deatils) {
		this.deatils = deatils;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	
	
}

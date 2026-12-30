package com.test.memory;

public class MemoryLeakEmployee {

	private String employeeName;

	private byte[] data;

	public MemoryLeakEmployee(int id) {
		this.employeeName = "EMS-Employee-" + id;
		this.data = new byte[1024]; // 1 KB
	}
}
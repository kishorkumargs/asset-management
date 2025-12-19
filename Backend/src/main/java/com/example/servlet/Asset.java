package com.example.servlet;

public class Asset {
	private String name;
	private String dept;
	private String assetGroup;
	private String serialNumber;
	
	public Asset(String name, String dept, String assetGroup) {
		this.name = name;
		this.dept = dept;
		this.assetGroup = assetGroup;
		this.serialNumber = assetGroup + "-" + dept;
	}
	
	public String getName() {
		return name;
	}
	
	public String getDept() {
		return dept;
	}
	
	public String getAssetGroup() {
		return assetGroup;
	}
	
	public String getSerialNumber() {
		return serialNumber;
	}
	
	public String toJson() {
		return String.format(
				"{\"name\":\"%s\", \"dept\":\"%s\", \"assetGroup\":\"%s\", \"serialNumber\":\"%s\"}",
				name, dept, assetGroup, serialNumber
				);
	}
}

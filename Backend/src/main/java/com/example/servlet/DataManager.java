package com.example.servlet;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class DataManager {
	private static volatile DataManager instance;
	private final List<Asset> assets;
	private DataManager() {
		assets = new CopyOnWriteArrayList<>();
		assets.add(new Asset("Laptop", "IT", "HWR"));
		assets.add(new Asset("Desktop", "IT", "NYC"));
		assets.add(new Asset("Keyboard", "IT", "HWR"));
		assets.add(new Asset("Mouse", "IT", "NYC"));
		assets.add(new Asset("Scanner", "IT", "HWR"));
	}
	// Double checking
	public static DataManager getInstance() {
		if(instance == null) {
			synchronized (DataManager.class) {
				if(instance == null) {
					instance  = new DataManager();
				}
			}
		}
		return instance;
	}
	// Add method
	public Asset addAsset(String name, String dept, String assetGroup) {
		Asset asset = new Asset(name, dept, assetGroup);
		assets.add(asset);
		return asset;
	}
	// Search function
	public List<Asset> searchAssets(String query){
		if(query == null || query.trim().isEmpty()) return assets;
		String q = query.toLowerCase();
		return assets.stream()
				.filter(a -> a.getName().toLowerCase().contains(q) || a.getSerialNumber().toLowerCase().contains(q))
				.collect(Collectors.toList());
	}
}

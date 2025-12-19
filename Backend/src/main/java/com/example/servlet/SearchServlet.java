package com.example.servlet;

import jakarta.servlet.ServletException;
import org.json.JSONObject;
import jakarta.servlet.http.*;

import java.io.IOException;
import java.util.List;

public class SearchServlet extends HttpServlet {
	/**
	 * 
	 */
	private static final long serialVersionUID = -644773590744621388L;

	private void setCorsHeaders(HttpServletResponse res) {
	    res.setHeader("Access-Control-Allow-Origin", "http://localhost:3000");
	    res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
	    res.setHeader("Access-Control-Allow-Headers", "Content-Type");
	}

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
			
		setCorsHeaders(res);
		res.setContentType("application/json");
		res.setCharacterEncoding("UTF-8");
		
		String q = req.getParameter("q");
		DataManager manager = DataManager.getInstance();
		
		List<Asset> results = manager.searchAssets(q);
		StringBuilder JSON = new StringBuilder("[");
		for(int i = 0; i < results.size(); i++) {
			JSON.append(results.get(i).toJson());
			if(i < results.size()-1) JSON.append(",");
		}
		JSON.append("]");
		res.getWriter().write(JSON.toString());
	}
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
			
		setCorsHeaders(res);
		res.setContentType("application/json");
		res.setCharacterEncoding("UTF-8");
		
		StringBuilder body = new StringBuilder();
		String line;
		while((line = req.getReader().readLine()) != null) {
			body.append(line);
		}
		System.out.println(body.toString());
		try {
	        JSONObject json = new JSONObject(body.toString());

	        String name = json.getString("name");
	        String dept = json.getString("dept");
	        String assetGroup = json.getString("assetGroup");
	        System.out.println(name + " " + dept + " " + assetGroup);
	        DataManager manager = DataManager.getInstance();
	        Asset asset = manager.addAsset(name, dept, assetGroup);

	        res.setStatus(HttpServletResponse.SC_CREATED);
	        res.getWriter().write(asset.toJson());

	    } catch (Exception e) {
	        res.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        res.getWriter().write(
	            "{\"error\":\"Invalid request body\"}"
	        );
	    }
		res.getWriter().write("{\"status\": \"received\"}");
	}
	
	@Override
	protected void doOptions(HttpServletRequest req, HttpServletResponse res) {
		res.setHeader("Access-Control-Allow-Origin", "http://localhost:3000");
		res.setHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
		res.setHeader("Access-Control-Allow-Headers", "Content-Type");
		res.setStatus(HttpServletResponse.SC_OK);
	}
}
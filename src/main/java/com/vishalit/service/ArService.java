package com.vishalit.service;

import java.util.List;

import com.vishalit.bindings.App;

public interface ArService {
	
	public String createApplication(App app);
	
	//who logged in our application based on that will fetch data
	public List<App> featchApps(Integer userId);

}

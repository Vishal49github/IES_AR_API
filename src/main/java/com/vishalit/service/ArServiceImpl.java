package com.vishalit.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.vishalit.bindings.App;
import com.vishalit.constant.AppConstants;
import com.vishalit.entity.AppEntity;
import com.vishalit.entity.UserEntity;
import com.vishalit.exception.SsaWebException;
import com.vishalit.repository.AppRepo;
import com.vishalit.repository.UserRepo;

@Service
public class ArServiceImpl implements ArService{
	
	@Autowired
	private AppRepo appRepo;
	
	@Autowired
	private UserRepo userRepo;
	
	private static final String SSA_WEB_API_URL = "https://ssa.web.app/{ssn}";

	@Override
	public String createApplication(App app) {
		
		try {
			WebClient webClient= WebClient.create();
			
			String statename = webClient.get()
							 .uri(SSA_WEB_API_URL,app.getSsn())
							 .retrieve()
							 .bodyToMono(String.class)
							 .block();
			
			if(AppConstants.RI.equals(statename)) {
				//valid citizen application
				
			    UserEntity userEntity= userRepo.findById(app.getUserId()).get();
			
				AppEntity appEntity = new AppEntity();
				BeanUtils.copyProperties(app, appEntity);	
				appEntity.setUser(userEntity);
				appEntity = appRepo.save(appEntity);	
				return "App Created with case Number" +appEntity.getCaseNum();
			}
			
			
		}catch(Exception e){
			throw new SsaWebException(e.getMessage());
		}
		
		return AppConstants.INVALID_SSN_TEXT;
	}

	@Override
	public List<App> featchApps(Integer userId) {
		UserEntity userEntity = userRepo.findById(userId).get();
	    Integer roleId = userEntity.getRoleId();
	    
	    List<AppEntity> appEntities=null;
	    
	    if(1==roleId) {
	    	appEntities = appRepo.featchUserApps();
	    }else {
	    	appEntities =	appRepo.featchCwApps(userId);
	    }
	    
	    List<App> apps= new ArrayList<>();
	    
	    for(AppEntity appEntity : appEntities) {
	    	App app = new App();
	    	BeanUtils.copyProperties(appEntity, apps);
	    	apps.add(app);
	    }
	    	    
		return apps;
	}

	
}

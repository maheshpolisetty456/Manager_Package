package com.example.demo.Service;

import java.util.List;

import com.example.demo.DTO.ManagerDTO;
import com.example.demo.Respository.ManagerRepository;

public interface ManagerService {

	ManagerDTO createManager(ManagerDTO dto);
	List<ManagerDTO> getManager();
	ManagerDTO getManagerId(Long id);
	ManagerDTO updateManager(Long id,ManagerDTO dto);
	void deleteManager(Long id);
	
}

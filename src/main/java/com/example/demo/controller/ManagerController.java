package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.DTO.ManagerDTO;
import com.example.demo.Service.ManagerService;

@RestController
@RequestMapping("/api/")
public class ManagerController {

	private final ManagerService managerService;
	
	public ManagerController(ManagerService managerService) {
		this.managerService=managerService;
	}
	
	@PostMapping("create")
	public ResponseEntity<ManagerDTO> createManager(@RequestBody ManagerDTO dto){
		return ResponseEntity.ok(managerService.createManager(dto));
	}
	
	@GetMapping("all")
	public ResponseEntity<List<ManagerDTO>> getallManager(){
		return ResponseEntity.ok(managerService.getManager());
	}
	@GetMapping("id/{id}")
	public ResponseEntity<ManagerDTO> getManager(@PathVariable Long id){
		ManagerDTO dto = managerService.getManagerId(id);
		return ResponseEntity.ok(dto);
	}
	
}

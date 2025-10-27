package com.example.demo.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import com.example.demo.DTO.ManagerDTO;
import com.example.demo.Entity.Manager;
import com.example.demo.Respository.ManagerRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class ManangerServiceImpl  implements ManagerService{

	private final ManagerRepository repo;
	
	public ManangerServiceImpl (ManagerRepository repo) {
		this.repo= repo;
	}
	
	private ManagerDTO mapToDTO(Manager emp) {
		return new ManagerDTO(emp.getId(),emp.getName(),emp.getEmail(),emp.getSalary());
	}
	
	private Manager mapToEntity(ManagerDTO dto) {
		Manager emp = new Manager();
		
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setSalary(dto.getSalary());
		
		return emp;
	}
	
	
	@Override
	public ManagerDTO createManager(ManagerDTO dto) {
		Manager emp = mapToEntity(dto);
		Manager saved = repo.save(emp);
		
		return mapToDTO(saved);
	}

	@Override
	public List<ManagerDTO> getManager() {
		
		return repo.findAll().stream().map(this::mapToDTO).collect(Collectors.toList());
	}

	@Override
	public ManagerDTO getManagerId(Long id) {
		
		Manager emp = repo.findById(id).orElseThrow(null);
		if(emp == null) return null;
		return mapToDTO(emp);
	}

	@Override
	public ManagerDTO updateManager(Long id, ManagerDTO dto) {
		Manager  emp = repo.findById(id).orElseThrow(null);
		if(emp == null)return null;
		emp.setName(dto.getName());
		emp.setEmail(dto.getEmail());
		emp.setSalary(dto.getSalary());
		Manager updated = repo.save(emp);
		return mapToDTO(updated);
	}

	@Override
	public void deleteManager(Long id) {	
		repo.deleteById(id);
		
	}

}

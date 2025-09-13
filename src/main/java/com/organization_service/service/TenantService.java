package com.organization_service.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.organization_service.exceptions.TenantNotFoundException;
import com.organization_service.payload.Tenant;
import com.organization_service.repo.TenantRepository;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class TenantService {

	@Autowired
    private TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository) {
        this.tenantRepository = tenantRepository;
    }

    public Tenant createTenant(Tenant tenant) {
        return tenantRepository.save(tenant);
    }

    public List<Tenant> getAllTenants() {
        return tenantRepository.findAll();
    }

    public Tenant getTenantById(UUID id) {
        return tenantRepository.findById(id)
                .orElseThrow(() -> new TenantNotFoundException("Tenant not found with id: " + id));
    }

    public Tenant updateTenant(UUID id, Tenant updated) {
        Tenant existing = getTenantById(id);
        existing.setName(updated.getName());
        existing.setContactEmail(updated.getContactEmail());
        existing.setContactPhone(updated.getContactPhone());
        return tenantRepository.save(existing);
    }

    public void deleteTenant(UUID id) {
        Tenant existing = getTenantById(id);
        tenantRepository.delete(existing);
    }
}

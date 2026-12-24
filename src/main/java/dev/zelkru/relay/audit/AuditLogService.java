package dev.zelkru.relay.audit;

import dev.zelkru.relay.domain.AuditLog;
import dev.zelkru.relay.domain.Organization;
import dev.zelkru.relay.repository.AuditLogRepository;
import org.springframework.stereotype.Component;

@Component
public class AuditLogService {

    private final AuditLogRepository auditLogRepository;

    public AuditLogService(AuditLogRepository auditLogRepository) {
        this.auditLogRepository = auditLogRepository;
    }

    public void record(Organization organization, String action, String details) {
        auditLogRepository.save(new AuditLog(organization, action, details));
    }
}

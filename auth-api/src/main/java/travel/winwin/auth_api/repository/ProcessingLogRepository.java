package travel.winwin.auth_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import travel.winwin.auth_api.model.ProcessingLog;

import java.util.UUID;

public interface ProcessingLogRepository extends JpaRepository<ProcessingLog, UUID> {
}

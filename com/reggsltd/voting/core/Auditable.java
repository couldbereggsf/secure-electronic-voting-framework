package com.reggsltd.voting.core;
import java.util.UUID;

/**
 * Construct for any auditable entity within the election system.
 */
public interface Auditable {

    String generateAuditId();

    default boolean verifyIntegrity(String auditId) {
        if(auditId == null || auditId.isEmpty()) {
            System.out.println("SECURITY ALERT: Null or empty audit ID detected.");
            return false;
        }
    }
}

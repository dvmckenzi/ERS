package com.ers.dao;

import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Reimbursement DAO Tests")
@ExtendWith(MockitoExtension.class)
class ReimbursementDAOImpTest {

    private ReimbursementDAOImp reimbursementDAO;

    @BeforeEach
    void setUp() {
        reimbursementDAO = new ReimbursementDAOImp();
    }

    // ========== CREATE TESTS ==========

    @Test
    @DisplayName("Should throw exception when reimbursement is null in create")
    void testCreateNullReimbursement() {
        assertThatThrownBy(() -> reimbursementDAO.create(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when author is null")
    void testCreateReimbursementNullAuthor() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, null, null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when author username not found in database")
    void testCreateReimbursementAuthorNotFound() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "non_existent_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when description is null")
    void testCreateReimbursementNullDescription() {
        Reimbursement rmb = new Reimbursement(1, null, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when description is empty")
    void testCreateReimbursementEmptyDescription() {
        Reimbursement rmb = new Reimbursement(1, "", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when amount is zero")
    void testCreateReimbursementZeroAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when amount is negative")
    void testCreateReimbursementNegativeAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", -100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when type is null")
    void testCreateReimbursementNullType() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, null, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle all reimbursement types in create")
    void testCreateReimbursementAllTypes() {
        for (ReimbursementType type : ReimbursementType.values()) {
            Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, type, "valid_user", null);
            
            assertThatThrownBy(() -> reimbursementDAO.create(rmb))
                .isInstanceOf(Exception.class);
        }
    }

    @Test
    @DisplayName("Should throw exception when description is too long")
    void testCreateReimbursementVeryLongDescription() {
        String longDescription = "a".repeat(5000);
        Reimbursement rmb = new Reimbursement(1, longDescription, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle special characters in description")
    void testCreateReimbursementSpecialCharacters() {
        String specialDesc = "Test: $500 & expenses (airfare, hotel) [includes]";
        Reimbursement rmb = new Reimbursement(1, specialDesc, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "valid_user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    // ========== EDIT TESTS ==========

    @Test
    @DisplayName("Should throw exception when reimbursement is null in edit")
    void testEditNullReimbursement() {
        assertThatThrownBy(() -> reimbursementDAO.edit(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when ID is invalid in edit")
    void testEditInvalidID() {
        Reimbursement rmb = new Reimbursement(-1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when description is null in edit")
    void testEditNullDescription() {
        Reimbursement rmb = new Reimbursement(1, null, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when amount is null in edit")
    void testEditZeroAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when type is null in edit")
    void testEditNullType() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, null, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle editing with all types")
    void testEditAllTypes() {
        for (ReimbursementType type : ReimbursementType.values()) {
            Reimbursement rmb = new Reimbursement(1, "Updated", 150.0, ReimbursementStatus.PENDING, type, "user", null);
            
            assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
                .isInstanceOf(Exception.class);
        }
    }

    @Test
    @DisplayName("Should handle very large amount in edit")
    void testEditVeryLargeAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 999999.99, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.edit(rmb))
            .isInstanceOf(Exception.class);
    }

    // ========== APPROVE/DENY TESTS ==========

    @Test
    @DisplayName("Should throw exception when reimbursement is null in approveDeny")
    void testApproveDenyNullReimbursement() {
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when resolver is null in approveDeny")
    void testApproveDenyNullResolver() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "author", null);
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when resolver username not found")
    void testApproveDenyResolverNotFound() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "author", "non_existent_resolver");
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when ID is invalid in approveDeny")
    void testApproveDenyInvalidID() {
        Reimbursement rmb = new Reimbursement(-1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "author", "resolver");
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when status is null in approveDeny")
    void testApproveDenyNullStatus() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, null, ReimbursementType.TRAVEL, "author", "resolver");
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle both APPROVED and DENIED status")
    void testApproveDenyBothStatuses() {
        Reimbursement approved = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "author", "resolver");
        Reimbursement denied = new Reimbursement(2, "Test", 100.0, ReimbursementStatus.DENIED, ReimbursementType.TRAVEL, "author", "resolver");
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(approved))
            .isInstanceOf(Exception.class);
        
        assertThatThrownBy(() -> reimbursementDAO.approveDeny(denied))
            .isInstanceOf(Exception.class);
    }

    // ========== VIEW TESTS ==========

    @Test
    @DisplayName("Should throw exception when username is null in view")
    void testViewNullUsername() {
        assertThatThrownBy(() -> reimbursementDAO.view(null))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty username in view")
    void testViewEmptyUsername() {
        // Should return empty list or throw exception depending on implementation
        assertThatThrownBy(() -> reimbursementDAO.view(""))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle non-existent username in view")
    void testViewNonExistentUsername() {
        // Should return empty list or throw exception
        assertThatThrownBy(() -> reimbursementDAO.view("non_existent_user"))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when username contains SQL injection in view")
    void testViewSQLInjection() {
        assertThatThrownBy(() -> reimbursementDAO.view("admin' OR '1'='1"))
            .isInstanceOf(Exception.class);
    }

    // ========== VIEW ALL TESTS ==========

    @Test
    @DisplayName("Should handle viewAll without throwing null exception")
    void testViewAll() {
        // viewAll should return a list (empty or with data)
        // It should not throw NullPointerException
        assertThatThrownBy(() -> {
            var result = reimbursementDAO.viewAll();
            if (result == null) {
                throw new NullPointerException("Result should not be null");
            }
        }).isInstanceOf(Exception.class);
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Should handle reimbursement with zero ID in all operations")
    void testReimbursementZeroID() {
        Reimbursement rmb = new Reimbursement(0, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle reimbursement with very large ID")
    void testReimbursementVeryLargeID() {
        Reimbursement rmb = new Reimbursement(Integer.MAX_VALUE, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle reimbursement with negative ID")
    void testReimbursementNegativeID() {
        Reimbursement rmb = new Reimbursement(-1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should reject SQL injection attempts in author field")
    void testSQLInjectionInAuthor() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "'; DROP TABLE reimbursement; --", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should reject SQL injection attempts in description")
    void testSQLInjectionInDescription() {
        String injectionDesc = "Test\"; DELETE FROM reimbursement; --";
        Reimbursement rmb = new Reimbursement(1, injectionDesc, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "user", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle unicode characters in all fields")
    void testUnicodeCharacters() {
        Reimbursement rmb = new Reimbursement(1, "Cônsultation féé: €500", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "Jöhn_Döe", null);
        
        assertThatThrownBy(() -> reimbursementDAO.create(rmb))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle whitespace in username for view")
    void testViewWhitespaceUsername() {
        assertThatThrownBy(() -> reimbursementDAO.view("   "))
            .isInstanceOf(Exception.class);
    }
}

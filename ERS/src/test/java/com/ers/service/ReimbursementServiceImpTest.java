package com.ers.service;

import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Reimbursement Service Tests")
class ReimbursementServiceImpTest {

    private ReimbursementServiceImp reimbursementService;
    private Reimbursement validReimbursement;

    @BeforeEach
    void setUp() {
        reimbursementService = new ReimbursementServiceImp();
        validReimbursement = new Reimbursement(1, "Flight to NYC", 500.00, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
    }

    // ========== CREATE TESTS ==========

    @Test
    @DisplayName("Should successfully create a valid reimbursement")
    void testCreateValidReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Business lunch", 50.00, ReimbursementStatus.PENDING, ReimbursementType.FOOD, "alice_smith", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should throw exception when amount is zero")
    void testCreateReimbursementZeroAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> reimbursementService.create(rmb))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Amount must be a positive value");
    }

    @Test
    @DisplayName("Should throw exception when amount is negative")
    void testCreateReimbursementNegativeAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", -100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> reimbursementService.create(rmb))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Amount must be a positive value");
    }

    @Test
    @DisplayName("Should create reimbursement with very small positive amount")
    void testCreateReimbursementSmallAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.01, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should create reimbursement with very large amount")
    void testCreateReimbursementLargeAmount() {
        Reimbursement rmb = new Reimbursement(1, "Test", 999999.99, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle null reimbursement object")
    void testCreateNullReimbursement() {
        assertThatThrownBy(() -> reimbursementService.create(null))
            .isInstanceOf(NullPointerException.class);
    }

    @ParameterizedTest
    @ValueSource(doubles = {0.1, 1.0, 10.0, 100.0, 1000.0, 9999.99})
    @DisplayName("Should create reimbursements with various positive amounts")
    void testCreateReimbursementsWithVariousAmounts(double amount) {
        Reimbursement rmb = new Reimbursement(1, "Test", amount, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @ParameterizedTest
    @ValueSource(strings = {"TRAVEL", "FOOD", "LODGING", "OTHER"})
    @DisplayName("Should create reimbursements with all types")
    void testCreateReimbursementsWithAllTypes(String typeString) {
        ReimbursementType type = ReimbursementType.valueOf(typeString);
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, type, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    // ========== EDIT TESTS ==========

    @Test
    @DisplayName("Should successfully edit a reimbursement with PENDING status")
    void testEditPendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Original description", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.edit(rmb));
    }

    @Test
    @DisplayName("Should throw exception when editing APPROVED reimbursement")
    void testEditApprovedReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "john_doe", "manager_alice");
        
        assertThatThrownBy(() -> reimbursementService.edit(rmb))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be PENDING");
    }

    @Test
    @DisplayName("Should throw exception when editing DENIED reimbursement")
    void testEditDeniedReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.DENIED, ReimbursementType.TRAVEL, "john_doe", "manager_bob");
        
        assertThatThrownBy(() -> reimbursementService.edit(rmb))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be PENDING");
    }

    @Test
    @DisplayName("Should handle null reimbursement in edit")
    void testEditNullReimbursement() {
        assertThatThrownBy(() -> reimbursementService.edit(null))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should edit description of PENDING reimbursement")
    void testEditDescriptionOfPendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Original", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setDescription("Updated description");
        
        assertThatNoException().isThrownBy(() -> reimbursementService.edit(rmb));
    }

    @Test
    @DisplayName("Should edit amount of PENDING reimbursement")
    void testEditAmountOfPendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setAmount(250.0);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.edit(rmb));
    }

    @Test
    @DisplayName("Should edit type of PENDING reimbursement")
    void testEditTypeOfPendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setType(ReimbursementType.FOOD);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.edit(rmb));
    }

    // ========== APPROVE/DENY TESTS ==========

    @Test
    @DisplayName("Should approve a PENDING reimbursement")
    void testApprovePendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setResolver("manager_alice");
        
        assertThatNoException().isThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "APPROVED")
        );
    }

    @Test
    @DisplayName("Should deny a PENDING reimbursement")
    void testDenyPendingReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setResolver("manager_bob");
        
        assertThatNoException().isThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "DENIED")
        );
    }

    @Test
    @DisplayName("Should throw exception when approving already APPROVED reimbursement")
    void testApproveAlreadyApprovedReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.APPROVED, ReimbursementType.TRAVEL, "john_doe", "manager_alice");
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "APPROVED")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be PENDING");
    }

    @Test
    @DisplayName("Should throw exception when denying already DENIED reimbursement")
    void testDenyAlreadyDeniedReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.DENIED, ReimbursementType.TRAVEL, "john_doe", "manager_bob");
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "DENIED")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be PENDING");
    }

    @Test
    @DisplayName("Should throw exception when approving DENIED reimbursement")
    void testApproveDeniedReimbursement() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.DENIED, ReimbursementType.TRAVEL, "john_doe", "manager_bob");
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "APPROVED")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be PENDING");
    }

    @Test
    @DisplayName("Should throw exception with invalid status string")
    void testApproveDenyInvalidStatus() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "INVALID_STATUS")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be APPROVED or DENIED");
    }

    @Test
    @DisplayName("Should throw exception with empty status string")
    void testApproveDenyEmptyStatus() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be APPROVED or DENIED");
    }

    @Test
    @DisplayName("Should throw exception with lowercase status string")
    void testApproveDenyLowercaseStatus() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, "approved")
        ).isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Status must be APPROVED or DENIED");
    }

    @Test
    @DisplayName("Should throw exception when status is null")
    void testApproveDenyNullStatus() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(rmb, null)
        ).isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should throw exception when reimbursement is null in approve/deny")
    void testApproveDenyNullReimbursement() {
        assertThatThrownBy(() -> 
            reimbursementService.approveDenyReimbursement(null, "APPROVED")
        ).isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should set correct status when approving")
    void testApproveStatusIsSet() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setResolver("manager_alice");
        
        reimbursementService.approveDenyReimbursement(rmb, "APPROVED");
        
        assertThat(rmb.getStatus()).isEqualTo(ReimbursementStatus.APPROVED);
    }

    @Test
    @DisplayName("Should set correct status when denying")
    void testDenyStatusIsSet() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        rmb.setResolver("manager_bob");
        
        reimbursementService.approveDenyReimbursement(rmb, "DENIED");
        
        assertThat(rmb.getStatus()).isEqualTo(ReimbursementStatus.DENIED);
    }

    // ========== VIEW TESTS ==========

    @Test
    @DisplayName("Should handle null username in view")
    void testViewWithNullUsername() {
        assertThatThrownBy(() -> reimbursementService.view(null))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should handle empty username in view")
    void testViewWithEmptyUsername() {
        assertThatNoException().isThrownBy(() -> reimbursementService.view(""));
    }

    @Test
    @DisplayName("Should handle whitespace username in view")
    void testViewWithWhitespaceUsername() {
        assertThatNoException().isThrownBy(() -> reimbursementService.view("   "));
    }

    @Test
    @DisplayName("Should view all reimbursements")
    void testViewAll() {
        assertThatNoException().isThrownBy(() -> reimbursementService.viewAll());
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Should handle reimbursement with zero ID")
    void testReimbursementZeroID() {
        Reimbursement rmb = new Reimbursement(0, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle reimbursement with negative ID")
    void testReimbursementNegativeID() {
        Reimbursement rmb = new Reimbursement(-1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle reimbursement with very large ID")
    void testReimbursementVeryLargeID() {
        Reimbursement rmb = new Reimbursement(Integer.MAX_VALUE, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle null description")
    void testReimbursementNullDescription() {
        Reimbursement rmb = new Reimbursement(1, null, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle null type")
    void testReimbursementNullType() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, null, "john_doe", null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }

    @Test
    @DisplayName("Should handle null author")
    void testReimbursementNullAuthor() {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, null, null);
        
        assertThatNoException().isThrownBy(() -> reimbursementService.create(rmb));
    }
}

package com.ers.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.*;

@DisplayName("Reimbursement Model Tests")
class ReimbursementTest {

    private Reimbursement reimbursement;

    @BeforeEach
    void setUp() {
        reimbursement = new Reimbursement();
    }

    @Test
    @DisplayName("Should create reimbursement with constructor")
    void testReimbursementConstructor() {
        Reimbursement rmb = new Reimbursement(1, "Flight to NYC", 500.00, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        assertThat(rmb.getID()).isEqualTo(1);
        assertThat(rmb.getDescription()).isEqualTo("Flight to NYC");
        assertThat(rmb.getAmount()).isEqualTo(500.00);
        assertThat(rmb.getStatus()).isEqualTo(ReimbursementStatus.PENDING);
        assertThat(rmb.getType()).isEqualTo(ReimbursementType.TRAVEL);
        assertThat(rmb.getAuthor()).isEqualTo("john_doe");
        assertThat(rmb.getResolver()).isNull();
    }

    @Test
    @DisplayName("Should create empty reimbursement with default constructor")
    void testEmptyReimbursementConstructor() {
        assertThat(reimbursement.getID()).isEqualTo(0);
        assertThat(reimbursement.getDescription()).isNull();
        assertThat(reimbursement.getAmount()).isEqualTo(0.0);
        assertThat(reimbursement.getStatus()).isNull();
    }

    @Test
    @DisplayName("Should set and get ID")
    void testSetAndGetID() {
        reimbursement.setID(42);
        assertThat(reimbursement.getID()).isEqualTo(42);
    }

    @Test
    @DisplayName("Should set and get description")
    void testSetAndGetDescription() {
        reimbursement.setDescription("Business lunch meeting");
        assertThat(reimbursement.getDescription()).isEqualTo("Business lunch meeting");
    }

    @Test
    @DisplayName("Should set and get amount")
    void testSetAndGetAmount() {
        reimbursement.setAmount(150.75);
        assertThat(reimbursement.getAmount()).isEqualTo(150.75);
    }

    @Test
    @DisplayName("Should set and get status")
    void testSetAndGetStatus() {
        reimbursement.setStatus(ReimbursementStatus.APPROVED);
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.APPROVED);
    }

    @Test
    @DisplayName("Should set and get type")
    void testSetAndGetType() {
        reimbursement.setType(ReimbursementType.FOOD);
        assertThat(reimbursement.getType()).isEqualTo(ReimbursementType.FOOD);
    }

    @Test
    @DisplayName("Should set and get author")
    void testSetAndGetAuthor() {
        reimbursement.setAuthor("alice_smith");
        assertThat(reimbursement.getAuthor()).isEqualTo("alice_smith");
    }

    @Test
    @DisplayName("Should set and get resolver")
    void testSetAndGetResolver() {
        reimbursement.setResolver("manager_bob");
        assertThat(reimbursement.getResolver()).isEqualTo("manager_bob");
    }

    @Test
    @DisplayName("Should set and get department")
    void testSetAndGetDepartment() {
        reimbursement.setDepartment("Engineering");
        assertThat(reimbursement.getDepartment()).isEqualTo("Engineering");
    }

    @Test
    @DisplayName("Should handle zero amount")
    void testZeroAmount() {
        reimbursement.setAmount(0.0);
        assertThat(reimbursement.getAmount()).isZero();
    }

    @Test
    @DisplayName("Should handle negative amount")
    void testNegativeAmount() {
        reimbursement.setAmount(-100.50);
        assertThat(reimbursement.getAmount()).isNegative();
    }

    @Test
    @DisplayName("Should handle very large amount")
    void testVeryLargeAmount() {
        reimbursement.setAmount(Double.MAX_VALUE);
        assertThat(reimbursement.getAmount()).isEqualTo(Double.MAX_VALUE);
    }

    @Test
    @DisplayName("Should handle very small positive amount")
    void testVerySmallAmount() {
        reimbursement.setAmount(0.01);
        assertThat(reimbursement.getAmount()).isEqualTo(0.01);
    }

    @Test
    @DisplayName("Should handle precision issues with floating point amounts")
    void testFloatingPointPrecision() {
        reimbursement.setAmount(0.1 + 0.2);
        assertThat(reimbursement.getAmount()).isCloseTo(0.3, within(0.0001));
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "\t", "\n"})
    @DisplayName("Should handle empty and whitespace descriptions")
    void testEmptyAndWhitespaceDescription(String description) {
        reimbursement.setDescription(description);
        assertThat(reimbursement.getDescription()).isEqualTo(description);
    }

    @Test
    @DisplayName("Should handle null description")
    void testNullDescription() {
        reimbursement.setDescription(null);
        assertThat(reimbursement.getDescription()).isNull();
    }

    @Test
    @DisplayName("Should handle very long description")
    void testVeryLongDescription() {
        String longDescription = "a".repeat(5000);
        reimbursement.setDescription(longDescription);
        assertThat(reimbursement.getDescription()).isEqualTo(longDescription);
    }

    @Test
    @DisplayName("Should handle special characters in description")
    void testSpecialCharactersInDescription() {
        String specialDesc = "Client meeting @NYC: $500 & expenses (lunch, hotel) [conference]";
        reimbursement.setDescription(specialDesc);
        assertThat(reimbursement.getDescription()).isEqualTo(specialDesc);
    }

    @Test
    @DisplayName("Should handle all reimbursement statuses")
    void testAllReimbursementStatuses() {
        reimbursement.setStatus(ReimbursementStatus.PENDING);
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.PENDING);
        
        reimbursement.setStatus(ReimbursementStatus.APPROVED);
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.APPROVED);
        
        reimbursement.setStatus(ReimbursementStatus.DENIED);
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.DENIED);
    }

    @Test
    @DisplayName("Should handle all reimbursement types")
    void testAllReimbursementTypes() {
        for (ReimbursementType type : ReimbursementType.values()) {
            reimbursement.setType(type);
            assertThat(reimbursement.getType()).isEqualTo(type);
        }
    }

    @Test
    @DisplayName("Should handle null author")
    void testNullAuthor() {
        reimbursement.setAuthor(null);
        assertThat(reimbursement.getAuthor()).isNull();
    }

    @Test
    @DisplayName("Should handle null resolver")
    void testNullResolver() {
        reimbursement.setResolver(null);
        assertThat(reimbursement.getResolver()).isNull();
    }

    @Test
    @DisplayName("Should transition from PENDING to APPROVED")
    void testStatusTransitionPendingToApproved() {
        reimbursement.setStatus(ReimbursementStatus.PENDING);
        reimbursement.setResolver("manager_alice");
        reimbursement.setStatus(ReimbursementStatus.APPROVED);
        
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.APPROVED);
        assertThat(reimbursement.getResolver()).isEqualTo("manager_alice");
    }

    @Test
    @DisplayName("Should transition from PENDING to DENIED")
    void testStatusTransitionPendingToDenied() {
        reimbursement.setStatus(ReimbursementStatus.PENDING);
        reimbursement.setResolver("manager_bob");
        reimbursement.setStatus(ReimbursementStatus.DENIED);
        
        assertThat(reimbursement.getStatus()).isEqualTo(ReimbursementStatus.DENIED);
        assertThat(reimbursement.getResolver()).isEqualTo("manager_bob");
    }

    @Test
    @DisplayName("Should handle edge case: negative ID")
    void testNegativeID() {
        reimbursement.setID(-1);
        assertThat(reimbursement.getID()).isEqualTo(-1);
    }

    @Test
    @DisplayName("Should handle edge case: zero ID")
    void testZeroID() {
        reimbursement.setID(0);
        assertThat(reimbursement.getID()).isZero();
    }

    @Test
    @DisplayName("Should handle edge case: very large ID")
    void testVeryLargeID() {
        reimbursement.setID(Integer.MAX_VALUE);
        assertThat(reimbursement.getID()).isEqualTo(Integer.MAX_VALUE);
    }

    @Test
    @DisplayName("Should maintain state through multiple updates")
    void testMultipleUpdates() {
        reimbursement.setID(1);
        reimbursement.setDescription("Original description");
        reimbursement.setAmount(100.0);
        reimbursement.setAuthor("user1");
        
        assertThat(reimbursement.getID()).isEqualTo(1);
        assertThat(reimbursement.getDescription()).isEqualTo("Original description");
        assertThat(reimbursement.getAmount()).isEqualTo(100.0);
        
        reimbursement.setDescription("Updated description");
        reimbursement.setAmount(150.0);
        
        assertThat(reimbursement.getID()).isEqualTo(1);
        assertThat(reimbursement.getDescription()).isEqualTo("Updated description");
        assertThat(reimbursement.getAmount()).isEqualTo(150.0);
    }
}

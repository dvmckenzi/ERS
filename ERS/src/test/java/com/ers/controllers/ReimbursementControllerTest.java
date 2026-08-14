package com.ers.controllers;

import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import com.ers.service.ReimbursementServiceImp;
import io.javalin.http.Context;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@DisplayName("Reimbursement Controller Tests")
@ExtendWith(MockitoExtension.class)
class ReimbursementControllerTest {

    @Mock
    private Context mockContext;

    private ReimbursementController reimbursementController;

    @BeforeEach
    void setUp() {
        reimbursementController = new ReimbursementController();
    }

    // ========== CREATE REIMBURSEMENT TESTS ==========

    @Test
    @DisplayName("Should successfully create a reimbursement with valid data")
    void testCreateReimbursementSuccess() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Flight to NYC", 500.00, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should throw exception when reimbursement is null")
    void testCreateReimbursementNull() throws Exception {
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(null);
        
        assertThatThrownBy(() -> reimbursementController.createReimbursement(mockContext))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when amount is zero")
    void testCreateReimbursementZeroAmount() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        assertThatThrownBy(() -> reimbursementController.createReimbursement(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should throw exception when amount is negative")
    void testCreateReimbursementNegativeAmount() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", -100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        assertThatThrownBy(() -> reimbursementController.createReimbursement(mockContext))
            .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("Should successfully create reimbursement with very small amount")
    void testCreateReimbursementSmallAmount() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 0.01, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should successfully create reimbursement with large amount")
    void testCreateReimbursementLargeAmount() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 9999.99, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should create reimbursement with all types")
    void testCreateReimbursementAllTypes() throws Exception {
        for (ReimbursementType type : ReimbursementType.values()) {
            Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, type, "john_doe", null);
            
            when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
            when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
            
            reimbursementController.createReimbursement(mockContext);
            
            verify(mockContext).status(201);
        }
    }

    @Test
    @DisplayName("Should set status 201 on successful creation")
    void testCreateReimbursementStatusCode() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should handle null author from session")
    void testCreateReimbursementNullAuthorFromSession() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn(null);
        
        reimbursementController.createReimbursement(mockContext);
        
        // Should set author to null from session
        verify(mockContext).status(201);
    }

    // ========== EDIT REIMBURSEMENT TESTS ==========

    @Test
    @DisplayName("Should successfully edit a pending reimbursement")
    void testEditReimbursementSuccess() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Updated description", 150.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.pathParam("id")).thenReturn("1");
        
        reimbursementController.editReimbursement(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should throw exception when editing null reimbursement")
    void testEditReimbursementNull() throws Exception {
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(null);
        
        assertThatThrownBy(() -> reimbursementController.editReimbursement(mockContext))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when ID param is invalid")
    void testEditReimbursementInvalidIDParam() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.pathParam("id")).thenReturn("invalid");
        
        assertThatThrownBy(() -> reimbursementController.editReimbursement(mockContext))
            .isInstanceOf(NumberFormatException.class);
    }

    @Test
    @DisplayName("Should set status 200 on successful edit")
    void testEditReimbursementStatusCode() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Updated", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.pathParam("id")).thenReturn("1");
        
        reimbursementController.editReimbursement(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should edit all reimbursement types")
    void testEditReimbursementAllTypes() throws Exception {
        for (ReimbursementType type : ReimbursementType.values()) {
            Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, type, "john_doe", null);
            
            when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
            when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
            when(mockContext.pathParam("id")).thenReturn("1");
            
            reimbursementController.editReimbursement(mockContext);
            
            verify(mockContext).status(200);
        }
    }

    // ========== APPROVE/DENY REIMBURSEMENT TESTS ==========

    @Test
    @DisplayName("Should successfully approve a pending reimbursement")
    void testApproveReimbursementSuccess() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", "manager");
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.pathParam("id")).thenReturn("1");
        when(mockContext.pathParam("status")).thenReturn("APPROVED");
        
        reimbursementController.approveDenyReimbursement(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should successfully deny a pending reimbursement")
    void testDenyReimbursementSuccess() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", "manager");
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.pathParam("id")).thenReturn("1");
        when(mockContext.pathParam("status")).thenReturn("DENIED");
        
        reimbursementController.approveDenyReimbursement(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should throw exception when reimbursement is null in approve/deny")
    void testApproveDenyNullReimbursement() throws Exception {
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(null);
        
        assertThatThrownBy(() -> reimbursementController.approveDenyReimbursement(mockContext))
            .isInstanceOf(NullPointerException.class);
    }

    @Test
    @DisplayName("Should throw exception when ID param is invalid")
    void testApproveDenyInvalidIDParam() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", "manager");
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.pathParam("id")).thenReturn("invalid");
        when(mockContext.pathParam("status")).thenReturn("APPROVED");
        
        assertThatThrownBy(() -> reimbursementController.approveDenyReimbursement(mockContext))
            .isInstanceOf(NumberFormatException.class);
    }

    @Test
    @DisplayName("Should set status 200 on successful approve/deny")
    void testApproveDenyStatusCode() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", "manager");
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.pathParam("id")).thenReturn("1");
        when(mockContext.pathParam("status")).thenReturn("APPROVED");
        
        reimbursementController.approveDenyReimbursement(mockContext);
        
        verify(mockContext).status(200);
    }

    // ========== VIEW REIMBURSEMENT TESTS ==========

    @Test
    @DisplayName("Should successfully view reimbursements for a user")
    void testViewMyReimbursementsSuccess() throws Exception {
        List<Reimbursement> reimbursements = new ArrayList<>();
        reimbursements.add(new Reimbursement(1, "Test", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null));
        
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.json(reimbursements)).thenReturn(mockContext);
        
        reimbursementController.viewMyReimbursements(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should return empty list when user has no reimbursements")
    void testViewMyReimbursementsEmpty() throws Exception {
        List<Reimbursement> emptyList = new ArrayList<>();
        
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.json(emptyList)).thenReturn(mockContext);
        
        reimbursementController.viewMyReimbursements(mockContext);
        
        verify(mockContext).json(emptyList);
    }

    @Test
    @DisplayName("Should throw exception when username is null in view")
    void testViewMyReimbursementsNullUsername() throws Exception {
        when(mockContext.sessionAttribute("username")).thenReturn(null);
        
        assertThatThrownBy(() -> reimbursementController.viewMyReimbursements(mockContext))
            .isInstanceOf(Exception.class);
    }

    @Test
    @DisplayName("Should set status 200 on successful view")
    void testViewMyReimbursementsStatusCode() throws Exception {
        List<Reimbursement> reimbursements = new ArrayList<>();
        
        when(mockContext.sessionAttribute("username")).thenReturn("john_doe");
        when(mockContext.json(reimbursements)).thenReturn(mockContext);
        
        reimbursementController.viewMyReimbursements(mockContext);
        
        verify(mockContext).status(200);
    }

    // ========== VIEW ALL REIMBURSEMENT TESTS ==========

    @Test
    @DisplayName("Should successfully view all reimbursements")
    void testViewAllReimbursementsSuccess() throws Exception {
        List<Reimbursement> allReimbursements = new ArrayList<>();
        allReimbursements.add(new Reimbursement(1, "Test1", 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null));
        allReimbursements.add(new Reimbursement(2, "Test2", 200.0, ReimbursementStatus.APPROVED, ReimbursementType.FOOD, "jane_smith", "manager"));
        
        when(mockContext.json(allReimbursements)).thenReturn(mockContext);
        
        reimbursementController.viewAllReimbursements(mockContext);
        
        verify(mockContext).status(200);
    }

    @Test
    @DisplayName("Should return empty list when no reimbursements exist")
    void testViewAllReimbursementsEmpty() throws Exception {
        List<Reimbursement> emptyList = new ArrayList<>();
        
        when(mockContext.json(emptyList)).thenReturn(mockContext);
        
        reimbursementController.viewAllReimbursements(mockContext);
        
        verify(mockContext).json(emptyList);
    }

    @Test
    @DisplayName("Should set status 200 on successful viewAll")
    void testViewAllReimbursementsStatusCode() throws Exception {
        List<Reimbursement> reimbursements = new ArrayList<>();
        
        when(mockContext.json(reimbursements)).thenReturn(mockContext);
        
        reimbursementController.viewAllReimbursements(mockContext);
        
        verify(mockContext).status(200);
    }

    // ========== EDGE CASES ==========

    @Test
    @DisplayName("Should handle reimbursement with special characters in description")
    void testCreateReimbursementSpecialCharacters() throws Exception {
        String specialDesc = "Meeting @NYC: $500 & expenses (lunch, hotel) [conference]";
        Reimbursement rmb = new Reimbursement(1, specialDesc, 500.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should handle reimbursement with unicode characters")
    void testCreateReimbursementUnicodeCharacters() throws Exception {
        Reimbursement rmb = new Reimbursement(1, "Cônsultation féé: €500", 500.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "Jöhn_Döe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("Jöhn_Döe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }

    @Test
    @DisplayName("Should handle very long description")
    void testCreateReimbursementVeryLongDescription() throws Exception {
        String longDesc = "a".repeat(5000);
        Reimbursement rmb = new Reimbursement(1, longDesc, 100.0, ReimbursementStatus.PENDING, ReimbursementType.TRAVEL, "john_doe", null);
        
        when(mockContext.bodyAsClass(Reimbursement.class)).thenReturn(rmb);
        when(mockContext.sessionAttribute("currentUser")).thenReturn("john_doe");
        
        reimbursementController.createReimbursement(mockContext);
        
        verify(mockContext).status(201);
    }
}

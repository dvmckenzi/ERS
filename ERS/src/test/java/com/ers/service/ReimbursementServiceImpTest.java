package com.ers.service;

import com.ers.dao.ReimbursementDAOImp;
import com.ers.model.Reimbursement;
import com.ers.model.ReimbursementStatus;
import com.ers.model.ReimbursementType;
import com.ers.utils.CreateReimbursementException;
import com.ers.utils.UserLoginException;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ReimbursementServiceImpTest {

    @Test
    void create_WhenAuthorIsMissing_ThrowsUserLoginException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setAmount(100.0);

        assertThrows(UserLoginException.class, () -> service.create(reimbursement));
        verifyNoInteractions(mockDao);
    }

    @Test
    void create_WhenAmountIsNotPositive_ThrowsCreateReimbursementException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setAuthor("alice");
        reimbursement.setAmount(0.0);

        assertThrows(CreateReimbursementException.class, () -> service.create(reimbursement));
        verifyNoInteractions(mockDao);
    }

    @Test
    void create_WhenReimbursementIsValid_CallsDaoCreate() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setAuthor("alice");
        reimbursement.setAmount(75.50);
        reimbursement.setDescription("Conference travel");
        reimbursement.setType(ReimbursementType.TRAVEL);

        service.create(reimbursement);

        verify(mockDao).create(reimbursement);
    }

    @Test
    void edit_WhenStatusIsApproved_ThrowsIllegalArgumentException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setStatus(ReimbursementStatus.APPROVED);

        assertThrows(IllegalArgumentException.class, () -> service.edit(reimbursement));
        verifyNoInteractions(mockDao);
    }

    @Test
    void edit_WhenStatusIsPending_InvokesDaoEdit() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setStatus(ReimbursementStatus.PENDING);

        service.edit(reimbursement);

        verify(mockDao).edit(reimbursement);
    }

    @Test
    void approveDenyReimbursement_WhenStatusIsNotPending_ThrowsIllegalArgumentException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setStatus(ReimbursementStatus.APPROVED);

        assertThrows(IllegalArgumentException.class, () -> service.approveDenyReimbursement(reimbursement, "APPROVED"));
    }

    @Test
    void approveDenyReimbursement_WhenStatusValueIsUnsupported_ThrowsIllegalArgumentException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setStatus(ReimbursementStatus.PENDING);

        assertThrows(IllegalArgumentException.class, () -> service.approveDenyReimbursement(reimbursement, "PENDING"));
    }

    @Test
    void approveDenyReimbursement_WhenStatusIsValid_UpdatesStatusAndCallsDao() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setStatus(ReimbursementStatus.PENDING);
        reimbursement.setResolver("manager");

        service.approveDenyReimbursement(reimbursement, "APPROVED");

        assertEquals(ReimbursementStatus.APPROVED, reimbursement.getStatus());
        verify(mockDao).approveDeny(reimbursement);
    }

    @Test
    void view_WhenUsernameIsNull_ThrowsUserLoginException() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);

        assertThrows(UserLoginException.class, () -> service.view(null));
    }

    @Test
    void view_WhenUsernameIsProvided_ReturnsDaoList() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        Reimbursement reimbursement = new Reimbursement();
        reimbursement.setAuthor("alice");
        List<Reimbursement> expected = List.of(reimbursement);

        when(mockDao.view("alice")).thenReturn(expected);

        assertEquals(expected, service.view("alice"));
        verify(mockDao).view("alice");
    }

    @Test
    void viewAll_ReturnsDaoList() {
        ReimbursementDAOImp mockDao = mock(ReimbursementDAOImp.class);
        ReimbursementServiceImp service = new ReimbursementServiceImp(mockDao);
        List<Reimbursement> expected = List.of(new Reimbursement());

        when(mockDao.viewAll()).thenReturn(expected);

        assertEquals(expected, service.viewAll());
        verify(mockDao).viewAll();
    }
}

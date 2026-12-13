package com.vizsga.lumi.repository.twoFactorCode;

import com.vizsga.lumi.model.TwoFactorCode;
import jakarta.persistence.EntityManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class TwoFactorCodeStoredRepository {

    private final EntityManager entityManager;

    public void invalidateActiveCodes(Integer userIdIN, LocalDateTime nowIN){

        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("InvalidateActiveTwoFactorCodes", TwoFactorCode.class);

        query.registerStoredProcedureParameter(1,Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2,LocalDateTime.class, ParameterMode.IN);

        query.setParameter(1,userIdIN);
        query.setParameter(2,nowIN);

        query.execute();

    }
}

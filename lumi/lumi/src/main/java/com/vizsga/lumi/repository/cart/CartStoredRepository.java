package com.vizsga.lumi.repository.cart;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class CartStoredRepository {
    private final EntityManager entityManager;

    public int markReserved(Integer idIN,Integer quantityIN ){
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("MarkCartReserved");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);

        query.setParameter(1, idIN);
        query.setParameter(2, quantityIN);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();

    }
    public int markUnreserved(Integer idIN,Integer quantityIN ){
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("MarkCartUnreserved");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);

        query.setParameter(1, idIN);
        query.setParameter(2, quantityIN);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();

    }
    public int updateQuantity(Integer idIN,Integer oldQuantityIN,Integer newQuantityIN,Boolean reservedIN ){
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("UpdateCartQuantity");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(3, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(4, Boolean.class, ParameterMode.IN);

        query.setParameter(1, idIN);
        query.setParameter(2, oldQuantityIN);
        query.setParameter(3, newQuantityIN);
        query.setParameter(4, reservedIN);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();

    }
    public int markDeleted(Integer idIN, Integer quantityIN, Boolean reservedIN, LocalDateTime nowIN ){
        StoredProcedureQuery query = entityManager.createStoredProcedureQuery("MarkCartDeleted");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(3, Boolean.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(4, LocalDateTime.class, ParameterMode.IN);

        query.setParameter(1, idIN);
        query.setParameter(2, quantityIN);
        query.setParameter(3, reservedIN);
        query.setParameter(4, nowIN);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();

    }
}

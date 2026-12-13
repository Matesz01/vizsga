package com.vizsga.lumi.repository.event;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureQuery;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;


import java.util.List;


@Repository
@RequiredArgsConstructor
public class EventStoredRepository {

    private final EntityManager entityManager;

    public int decreaseCapacity(Integer eventId, Integer count) {
        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("DecreaseEventCapacity");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);

        query.setParameter(1, eventId);
        query.setParameter(2, count);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();
    }
    public int increaseCapacity(Integer eventId, Integer count) {
        StoredProcedureQuery query =
                entityManager.createStoredProcedureQuery("IncreaseEventCapacity");

        query.registerStoredProcedureParameter(1, Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter(2, Integer.class, ParameterMode.IN);

        query.setParameter(1, eventId);
        query.setParameter(2, count);
        query.execute();

        List<?> rows = query.getResultList();

        if (rows.isEmpty()) {
            return 0;
        }

        return ((Number) rows.get(0)).intValue();
    }
}


package org.example.assignment7_3.dao;

import org.example.assignment7_3.datasource.MariaDbJpaConnection;
import org.example.assignment7_3.entity.Currency;
import jakarta.persistence.EntityManager;
import java.util.List;

public class CurrencyDao {

    public List<Currency> getAllCurrencies() {
        EntityManager em = MariaDbJpaConnection.getInstance();

        return em.createQuery("SELECT c FROM Currency c", Currency.class)
                .getResultList();
    }

    public void addCurrency(Currency currency) {
        EntityManager em = MariaDbJpaConnection.getInstance();

        em.getTransaction().begin();
        em.persist(currency);
        em.getTransaction().commit();
    }
}


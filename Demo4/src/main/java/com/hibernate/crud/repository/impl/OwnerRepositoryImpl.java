package com.hibernate.crud.repository.impl;

import com.hibernate.crud.entity.OwnerPetPrimaryKey;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.hibernate.crud.config.DatabaseConfig;
import com.hibernate.crud.entity.Owner;
import com.hibernate.crud.repository.OwnerRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class OwnerRepositoryImpl implements OwnerRepository {
    private SessionFactory sessionFactory = DatabaseConfig.getSessionFactory();

    @Override
    public void saveOwner(Owner owner) {
        try(Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            session.persist(owner);
            transaction.commit();
        }
    }

    @Override
    public Owner findOwner(OwnerPetPrimaryKey ownerPetId) {
        try(Session session = sessionFactory.openSession()) {
            return session.find(Owner.class, ownerPetId);
        }
    }

    @Override
    public void updatePetDetails(OwnerPetPrimaryKey ownerPetId, String petName) {
        try(Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            var owner = session.find(Owner.class, ownerPetId);
            owner.setPetName(petName);
            session.merge(owner);
            transaction.commit();
        }
    }

    @Override
    public void deleteOwner(OwnerPetPrimaryKey ownerPetId) {
        try(Session session = sessionFactory.openSession()) {
            Transaction transaction = session.beginTransaction();
            var owner = session.find(Owner.class, ownerPetId);
            session.remove(owner);
            transaction.commit();
        }
    }

    @Override
    public List<Owner> findAllOwners() {
        try(Session session = sessionFactory.openSession()) {
            return session
                    .createQuery("from Owner", Owner.class)
                    .getResultList();
        }
    }
}
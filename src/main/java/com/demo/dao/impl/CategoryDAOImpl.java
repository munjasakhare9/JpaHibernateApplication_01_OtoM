package com.demo.dao.impl;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.demo.dao.CategoryDAO;
import com.demo.entity.CategoryEntity;

public class CategoryDAOImpl implements CategoryDAO {
	EntityManagerFactory factory = Persistence.createEntityManagerFactory("test");

	@Override
	public void saveCategory(CategoryEntity categoryEntity) {
		EntityManager em = factory.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();

		try {
			em.persist(categoryEntity);
			tx.commit();
			System.out.println("record added successfully...");
		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
		}
		em.close();
	}

	@Override
	public CategoryEntity retriveCategory(Integer categoryId) {

		EntityManager em = factory.createEntityManager();
		CategoryEntity ce = em.find(CategoryEntity.class, categoryId);
		em.close();
		return ce;

	}

	@Override
	public void deleteCategory(Integer categoryId) {
		EntityManager em = factory.createEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		try {
			CategoryEntity ce = em.find(CategoryEntity.class, categoryId);
			em.remove(ce);
			tx.commit();
			System.out.println("record deleted successfully...");
		} catch (Exception e) {
			tx.rollback();
			e.printStackTrace();
		}
		em.close();
	}

}

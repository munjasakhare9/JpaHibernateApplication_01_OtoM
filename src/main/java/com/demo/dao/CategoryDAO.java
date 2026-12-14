package com.demo.dao;

import com.demo.entity.CategoryEntity;

public interface CategoryDAO {

	public void saveCategory(CategoryEntity categoryEntity);

	public CategoryEntity retriveCategory(Integer categoryId);

	public void deleteCategory(Integer categoryId);
}

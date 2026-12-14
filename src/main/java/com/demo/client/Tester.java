package com.demo.client;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

import com.demo.dao.CategoryDAO;
import com.demo.dao.impl.CategoryDAOImpl;
import com.demo.entity.CategoryEntity;
import com.demo.entity.ProductEntity;

public class Tester {
	public static void main(String[] args) throws IOException {
		CategoryDAO cdao = new CategoryDAOImpl();

		// insert record

		/*
		 * CategoryEntity ce = new CategoryEntity(); ce.setCategoryId(11112);
		 * ce.setCategoryName("Electronics");
		 * 
		 * // product 1 ProductEntity p1 = new ProductEntity(); p1.setProductId(33331);
		 * p1.setProductName("TV");
		 * 
		 * File f1 = new File("D:\\HibernateApplication_Relationship_01\\tv1.jpg");
		 * FileInputStream fis1 = new FileInputStream(f1); byte[] productImage1 = new
		 * byte[(int) f1.length()]; fis1.read(productImage1);
		 * p1.setProductImage(productImage1);
		 * 
		 * // product 2 ProductEntity p2 = new ProductEntity(); p2.setProductId(33332);
		 * p2.setProductName("Mobile");
		 * 
		 * File f2 = new File("D:\\HibernateApplication_Relationship_01\\mobile2.jpg");
		 * FileInputStream fis2 = new FileInputStream(f2); byte[] productImage2 = new
		 * byte[(int) f2.length()]; fis2.read(productImage2);
		 * p2.setProductImage(productImage2);
		 * 
		 * List<ProductEntity> lstProducts = Arrays.asList(p1, p2);
		 * ce.setLstProducts(lstProducts);
		 * 
		 * 
		 * cdao.saveCategory(ce);
		 */

		// retrieve record

		/*
		 * CategoryEntity ce = cdao.retriveCategory(11111);
		 * 
		 * System.out.println(ce.getCategoryId());
		 * System.out.println(ce.getCategoryName()); List<ProductEntity> lstProducts =
		 * ce.getLstProducts(); ProductEntity pEntity = lstProducts.get(0);
		 * System.out.println(pEntity.getProductId());
		 * System.out.println(pEntity.getProductName()); byte[] productImage =
		 * pEntity.getProductImage(); File f1 = new File(
		 * "D:\\HibernateApplication_Relationship_01\\imgages_from_db\\mobileDB1.jpg");
		 * FileOutputStream fos1 = new FileOutputStream(f1); fos1.write(productImage);
		 * System.out.println("Please check the image at : " + f1.getAbsolutePath());
		 */

		/*
		 * System.out.println(ce + " -->");
		 * 
		 * for (ProductEntity p : ce.getLstProducts()) { System.out.println("	" + p);
		 * }
		 */

		// delete record

		cdao.deleteCategory(11112);

		System.out.println("program end");
	}
}

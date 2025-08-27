package com.example.product_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
	
	@Entity
	public class Product {
		@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;
	    
	    private String productName;
	    private String productDescription;
	    private String mrp;
	    
	    
		public Product() {
			super();
		}
		public Product(Long id, String productName, String productDescription, String mrp) {
			super();
			this.id = id;
			this.productName = productName;
			this.productDescription = productDescription;
			this.mrp = mrp;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getProductName() {
			return productName;
		}
		public void setProductName(String productName) {
			this.productName = productName;
		}
		public String getProductDescription() {
			return productDescription;
		}
		public void setProductDescription(String productDescription) {
			this.productDescription = productDescription;
		}
		public String getMrp() {
			return mrp;
		}
		public void setMrp(String mrp) {
			this.mrp = mrp;
		}
		@Override
		public String toString() {
			return "Product [id=" + id + ", productName=" + productName + ", productDescription=" + productDescription
					+ ", mrp=" + mrp + "]";
		}
	    
//	    @OneToMany(mappedBy = "customer")
//	    private List<Order> orders;
	 
	    // Getters and Setters
	   
	    
	}

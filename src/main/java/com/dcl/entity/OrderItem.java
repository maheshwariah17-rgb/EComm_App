package com.dcl.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class OrderItem {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer OrderItemId;
	
	private Integer Quantity;
	
	private Double TotalAmountPerProduct;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="Order_Id")
	private Orders order;
	
	@ManyToOne(fetch=FetchType.LAZY)
	@JoinColumn(name="Product_Id")
	private Product product;
}

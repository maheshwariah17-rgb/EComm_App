package com.dcl.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.dcl.entity.CartItem;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer>{
	CartItem findByCart_CartIdAndProduct_ProductId(
            Integer cartId,
            Integer productId
    );
}

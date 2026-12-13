	package com.dcl;
	
	import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.boot.SpringApplication;
	import org.springframework.boot.autoconfigure.SpringBootApplication;
	import org.springframework.context.ConfigurableApplicationContext;
	
	import com.dcl.entity.Cart;
import com.dcl.entity.CartItem;
import com.dcl.entity.OrderItem;
import com.dcl.entity.Orders;
import com.dcl.entity.Payment;
import com.dcl.entity.Product;
import com.dcl.entity.Profile;
	import com.dcl.entity.Role;
	import com.dcl.entity.User;
	import com.dcl.enums.RoleName;
import com.dcl.repository.CartItemRepository;
import com.dcl.repository.CartRepository;
	import com.dcl.repository.OrderItemRepository;
	import com.dcl.repository.OrdersRepository;
import com.dcl.repository.PaymentRepository;
import com.dcl.repository.ProductRepository;
	import com.dcl.repository.ProfileRepository;
	import com.dcl.repository.RoleRepository;
	import com.dcl.repository.UserRepository;
	
	@SpringBootApplication
	public class ECommAppApplication {
	
		public static void main(String[] args) {
			ConfigurableApplicationContext context=SpringApplication.run(ECommAppApplication.class, args);
			UserRepository urepo=context.getBean(UserRepository.class);
			ProfileRepository prepo=context.getBean(ProfileRepository.class);
			CartRepository crepo=context.getBean(CartRepository.class);
			RoleRepository rrepo=context.getBean(RoleRepository.class);
			OrdersRepository orepo=context.getBean(OrdersRepository.class);
			ProductRepository prrepo=context.getBean(ProductRepository.class);
			OrderItemRepository oirepo=context.getBean(OrderItemRepository.class);
			PaymentRepository payrepo=context.getBean(PaymentRepository.class);
			CartItemRepository cirepo=context.getBean(CartItemRepository.class);
			
//			 User u1 = new User();
//	       u1.setEmail("mahi@gmail.com");
//	       u1.setPassword("Mahi123");
//	       u1 = urepo.save(u1);
//	       
//	       User u2 = new User();
//	       u2.setEmail("teju@gmail.com");
//	       u2.setPassword("Teju123");
//	       u2 = urepo.save(u2);
	
//			 Profile p1 = new Profile();
//	       p1.setFirstName("Maheshwari");
//	       p1.setLastName("A H");
//	       p1.setPhone("8296857673");
//	       p1.setDob(LocalDate.of(2005, 5, 17));
//	       p1.setUser(u1);
//	       prepo.save(p1);
//	
//	       
//	          Profile p2 = new Profile();
//	       p2.setFirstName("Tejashwini");
//	       p2.setLastName("A H");
//	       p2.setPhone("9611741968");
//	       p2.setDob(LocalDate.of(2003, 8, 23));
//	       p2.setUser(u2);
//	       prepo.save(p2);
			 
//			 Cart c1 = new Cart();
//	       c1.setQuantity(2);
//	       c1.setTotalPriceofProduct(2000.0);
//	       c1.setFinalAmount(1800.0);
//	       c1.setUser(u1);
//	       crepo.save(c1);
//	
//	       Cart c2 = new Cart();
//	       c2.setQuantity(3);
//	       c2.setTotalPriceofProduct(4500.0);
//	       c2.setFinalAmount(4050.0);
//	       c2.setUser(u2);
//	       crepo.save(c2);
//			 
//	       System.out.println("2 Users inserted successfully");
//	       System.out.println("2 Profiles inserted successfully");
//	       System.out.println("2 Carts inserted successfully");
//	       
//	       Cart c11 = crepo.findById(3).orElse(null);
//	       System.out.println(c11.getCartId());
//	       
//			 Role r = new Role();
//				r.setRolename(RoleName.CUSTOMER);
//				r = rrepo.save(r);
			
//			Product shirt = new Product();
//			shirt.setProductName("shirt");
//			shirt.setPrice(1000.0);
//			shirt = prrepo.save(shirt);
//
//			Product pant = new Product();
//			pant.setProductName("Pant");
//			pant.setPrice(1500.0);
//			pant = prrepo.save(pant);
//			
//			Orders o2=new Orders();
//			User u=urepo.findById(3).orElse(null);
//			o2.setUser(u);
//			
//			OrderItem item1=new OrderItem();
//			Product shirt=prrepo.findById(1).orElse(null);
//			item1.setProduct(shirt);
//			item1.setQuantity(2);
//			item1.setTotalAmountPerProduct(shirt.getPrice()*item1.getQuantity());
//			
//			OrderItem item2=new OrderItem();
//			Product pant=prrepo.findById(2).orElse(null);
//			item2.setProduct(pant);
//			item2.setQuantity(3);
//			item2.setTotalAmountPerProduct(pant.getPrice()*item2.getQuantity());
//			
//			o2.setFinalAmount(item1.getTotalAmountPerProduct()*item2.getTotalAmountPerProduct());
//			o2=orepo.save(o2);
//			
//			item1.setOrder(o2);
//			item2.setOrder(o2);
//			
//			oirepo.save(item1);
//			oirepo.save(item2);
			 
			Orders order = orepo.findById(1).orElse(null);

			Payment payment = new Payment();

			payment.setPaymentMethod("UPI");
			payment.setPaymentStatus("SUCCESS");
			payment.setPaymentAmount(order.getFinalAmount());
			payment.setTransactionId("TXN1001");
			payment.setPaymentDate(LocalDateTime.now());

			payment.setOrders(order);

			payrepo.save(payment);
			
//			CartItem item =cirepo.findByCart_CartIdAndProduct_ProductId(
//				        Cart.getCartId(), ProductId);
//
//				if (item != null) {
//
//				    item.setQuantity(item.getQuantity() + quantity);
//
//				} else {
//
//				    item = new CartItem();
//				    item.setCart(Cart);
//				    item.setProduct(product);
//				    item.setQuantity(quantity);
//				}
//
//				cirepo.save(item);
			
/**
	        // 1. Get existing Cart
	        Integer cartId = 1;

	        Cart cart = crepo.findById(cartId)
	                .orElseThrow(() ->
	                    new RuntimeException("Cart not found"));

	        // 2. Get selected Product
	        Integer productId = 2;

	        Product product = prrepo.findById(productId)
	                .orElseThrow(() ->
	                    new RuntimeException("Product not found"));

	        // 3. Select quantity
	        Integer quantity = 2;

	        // 4. Check whether product already exists
	        CartItem item =
	                cirepo.findByCart_CartIdAndProduct_ProductId(
	                        cartId, productId);

	        if (item != null) {

	            // Product already exists
	            item.setQuantity(item.getQuantity() + quantity);

	            System.out.println("Quantity updated");

	        } else {

	            // 5. Create new CartItem object
	            item = new CartItem();

	            item.setCart(cart);
	            item.setProduct(product);
	            item.setQuantity(quantity);

	            System.out.println("New CartItem created");
	        }

	        // 6. Save CartItem
	        cirepo.save(item);

	        // 7. Update Cart total
	        double total = cart.getTotalPriceOfProduct()
	                + (product.getPrice() * quantity);

	        cart.setTotalPriceOfProduct(total);
	        cart.setFinalAmount(total);

	        crepo.save(cart);

	        System.out.println("Product added to Cart successfully!");

	        System.out.println("Product: " + product.getProductName());
	        System.out.println("Brand: " + product.getBrand());
	        System.out.println("Quantity: " + item.getQuantity());
	        System.out.println("Total Price: " + cart.getTotalPriceOfProduct());
**/			
		}
	
	}

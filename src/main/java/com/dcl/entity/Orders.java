package com.dcl.entity;

import java.util.List;

import com.dcl.enums.RoleName;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Orders {
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Integer OrderId;
		
		private Double finalAmount;
		
		@ManyToOne(fetch=FetchType.LAZY)
		@JoinColumn(name = "user_id")
		private User user;
		
		@OneToOne(mappedBy="orders")
		private Payment payment;		
}

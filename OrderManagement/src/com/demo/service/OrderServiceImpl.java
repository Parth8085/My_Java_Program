package com.demo.service;

import com.demo.dao.OrderDao;
import com.demo.dao.OrderDaoImpl;

public class OrderServiceImpl implements OrderService{

	private OrderDao odao;
	
	public OrderServiceImpl() {
		super();
		odao = new OrderDaoImpl();
	}

	@Override
	public boolean addNewcustomer() {
		// TODO Auto-generated method stub
		return odao.addnew();
	}
	
	
	
}

package com.app.product.controller;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.app.Action;
import com.app.Result;
import com.app.dao.ProductDAO;
import com.app.vo.ProductVO;

public class ProductupdateOkController implements Action {

	@Override
	public Result excute(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
		Result result = new Result();
		
		ProductDAO productDAO = new ProductDAO();
		ProductVO productVO = new ProductVO();
		
//		화면에서 받은 값을 DB에 올려 줘야 한다.
	    String id = req.getParameter("id");
	    String productName = req.getParameter("productName");
	    Integer productPrice = req.getParameter("productPrice");
	    Integer productStock; = req.getParameter("productStock");
		
	    productVO.setId(Long.parseLong(id));
	    productVO.setProductName(productName);
	    productVO.setProductPrice(Integer.parseInt(productPrice));
	    productVO.setProductStock(Integer.parseInt(productStock));
	    
	    productDAO.update(productVO);
	    
//	    어디로, 어떻게 정의
	      result.setPath("/mvc/read.product?id=" + id);
	      result.setRedirect(true);
		
		return result;
	}

}

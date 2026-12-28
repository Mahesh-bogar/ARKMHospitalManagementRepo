package com.arkm.service;

import java.util.List;
import com.arkm.dto.BillDto;
import com.arkm.request.AddBillRequest;
import com.arkm.request.UpdateBillRequest;

public interface BillService {

	BillDto addBill(AddBillRequest request);

	List<BillDto> getAllBills();

	BillDto getBillById(Integer billId);

	BillDto updateBill(Integer billId, UpdateBillRequest request);

	void deleteBill(Integer billId);
}

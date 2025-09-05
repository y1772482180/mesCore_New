package com.hebeutr.mesproj.service;


import com.hebeutr.mesproj.mapper.FundRequestMapper;
import com.hebeutr.mesproj.model.FundRequest;
import com.hebeutr.mesproj.model.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FundRequestService {
    @Autowired
    FundRequestMapper fundRequestMapper;


    public Result insertFundRequest(FundRequest fundRequest) {
        try {
            fundRequestMapper.insertFundRequest(fundRequest);
            return Result.success("Fund request created successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while creating the fund request: " + e.getMessage());
        }
    }

    public Result updateFundRequest(FundRequest fundRequest) {
        FundRequest fundRequest1 = fundRequestMapper.selectFundRequestById(fundRequest.getId());
        if (fundRequest1 == null){
            return Result.error("Fund request not found");
        }
        if (fundRequest1.getApplicant() != fundRequest.getApplicant()){
            return Result.error("无权修改");
        }
        if (fundRequest1.getStatus() != 1 || fundRequest1.getStatus() != 2){
            return Result.error("资金审批已通过,无法修改");
        }

        try {
            fundRequestMapper.updateFundRequest(fundRequest);
            return Result.success("Fund request updated successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while updating the fund request: " + e.getMessage());
        }
    }

    public Result deleteFundRequest(int id) {
        try {
            fundRequestMapper.deleteFundRequest(id);
            return Result.success("Fund request deleted successfully");
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while deleting the fund request: " + e.getMessage());
        }
    }

    public Result selectFundRequestById(int id) {
        try {
            FundRequest fundRequest = fundRequestMapper.selectFundRequestById(id);
            if (fundRequest != null) {
                return Result.success(fundRequest);
            } else {
                return Result.error("No fund request found with id: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while fetching the fund request: " + e.getMessage());
        }
    }

    public Result selectAllFundRequests() {
        try {
            List<FundRequest> fundRequests = fundRequestMapper.selectAllFundRequests();
            if (fundRequests != null && !fundRequests.isEmpty()) {
                return Result.success(fundRequests);
            } else {
                return Result.error("No fund requests found");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while fetching all fund requests: " + e.getMessage());
        }
    }

    public Result selectAllFundRequestsByGroup(int type, int groupId) {
        try {
            List<FundRequest> fundRequests = fundRequestMapper.selectAllFundRequestsByGroup(type, groupId);
            if (fundRequests != null && !fundRequests.isEmpty()) {
                return Result.success(fundRequests);
            } else {
                return Result.error("No fund requests found for group type: " + type + " and group id: " + groupId);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("An error occurred while fetching fund requests by group: " + e.getMessage());
        }
    }

}

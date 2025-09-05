package com.hebeutr.mesproj.service;
import com.hebeutr.mesproj.mapper.TransportMapper;
import com.hebeutr.mesproj.model.Result;
import com.hebeutr.mesproj.model.Transport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TransportService {


    @Autowired
    private TransportMapper transportMapper;

    /**
     * 根据ID获取运输记录
     */
    public Result getTransportById(int id) {
        try {
            Transport transport = transportMapper.selectTransportById(id);
            if (transport != null) {
                return Result.success(transport);
            } else {
                return Result.error("No transport record found for ID: " + id);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while fetching transport by ID: " + e.getMessage());
        }
    }

    /**
     * 插入新的运输记录
     */
    public Result createTransport(Transport transport) {
        try {
            // 插入运输记录到数据库中
            transportMapper.insertTransport(transport);

            return Result.success("Transport created successfully with ID: " + transport.getId());
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while creating the transport: " + e.getMessage());
        }
    }

    /**
     * 更新现有运输记录
     */
    public Result updateTransport(Transport transport) {
        try {
            int result = transportMapper.updateTransport(transport);
            if (result > 0) {
                return Result.success("Transport updated successfully");
            } else {
                return Result.error("Failed to update transport");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while updating transport: " + e.getMessage());
        }
    }

    /**
     * 删除运输记录
     */
    public Result deleteTransport(int id) {
        try {
            transportMapper.deleteTransport(id);
            return Result.success("Transport deleted successfully");
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while deleting transport: " + e.getMessage());
        }
    }

    /**
     * 获取所有运输记录
     */
    public Result getAllTransports() {
        try {
            List<Transport> transports = transportMapper.getAllTransports();
            if (transports != null && !transports.isEmpty()) {
                return Result.success(transports);
            } else {
                return Result.error("No transport records found");
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while fetching all transports: " + e.getMessage());
        }
    }

    /**
     * 根据状态获取运输记录
     */
    public Result getTransportsByStatus(int status) {
        try {
            List<Transport> transports = transportMapper.getTransportsByStatus(status);
            if (transports != null && !transports.isEmpty()) {
                return Result.success(transports);
            } else {
                return Result.error("No transport records found for status: " + status);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while fetching transports by status: " + e.getMessage());
        }
    }

    /**
     * 根据组获取运输记录
     */
    public Result getTransportsByGroup(int type, int group) {
        try {
            List<Transport> transports = transportMapper.getTransportsByGroup(type, group);
            if (transports != null && !transports.isEmpty()) {
                return Result.success(transports);
            } else {
                return Result.error("No transport records found for group: " + group + " and type: " + type);
            }
        } catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while fetching transports by group: " + e.getMessage());
        }
    }

    public Result getTransportsByManagerId(int managerId) {
        try {
            List<Transport> transports = transportMapper.getTransportsByManagerId(managerId);
            if (transports != null && !transports.isEmpty()) {
                return Result.success(transports);
            }else{
                return Result.error("No transport records found for manager: " + managerId);
            }
        }catch (Exception e) {
            // Log the exception details here for debugging purposes
            e.printStackTrace();
            return Result.error("An error occurred while fetching transports by manager: " + e.getMessage());
        }
    }
}

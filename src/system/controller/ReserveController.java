package system.controller;

import system.common.Result;
import system.common.BusinessException;
import system.entity.ReserveRecord;
import system.entity.ResourceStatDTO;
import system.service.ReserveRecordService;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 预约控制器
 */
public class ReserveController {

    private static final ReserveController INSTANCE = new ReserveController();
    private ReserveController() {}
    public static ReserveController getInstance() {
        return INSTANCE;
    }

    private final ReserveRecordService reserveService = ReserveRecordService.getInstance();

    public Result<Void> handleSubmitReserve(String resourceId, String username,
                                            LocalDateTime start, LocalDateTime end, String remark) {
        try {
            return reserveService.submitReserve(resourceId, username, start, end, remark);
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    public Result<List<ReserveRecord>> handleGetMyReserves(String username) {
        try {
            return reserveService.getMyReserves(username);
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    public Result<Void> handleCancelReserve(String recordId, String username) {
        try {
            return reserveService.cancelReserve(recordId, username);
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    public Result<Void> handleAuditReserve(String recordId, boolean isPass, String rejectReason) {
        try {
            return reserveService.auditReserve(recordId, isPass, rejectReason);
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    public Result<List<ReserveRecord>> handleGetAllReserves() {
        try {
            return reserveService.getAllReserves();
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    public Result<List<ReserveRecord>> handleSearchReserves(String username, String status) {
        try {
            return reserveService.searchReserves(username, status);
        }
        catch (BusinessException e) {
            return Result.fail(e.getMessage());
        }
    }

    // ================= V4.1 新增统计转发 =================
    public Result<List<ResourceStatDTO>> handleResourceStats() {
        try {
            return reserveService.calculateResourceStats();
        }
        catch (Exception e) {
            return Result.fail("统计异常：" + e.getMessage());
        }
    }

    public Result<List<ResourceStatDTO>> handlePopularResourceRank(int topN) {
        try {
            return reserveService.rankPopularResources(topN);
        }
        catch (Exception e) {
            return Result.fail("排行异常：" + e.getMessage());
        }
    }

    public Result<List<String>> handleUserStats() {
        try {
            return reserveService.calculateUserStats();
        }
        catch (Exception e) {
            return Result.fail("统计异常：" + e.getMessage());
        }
    }

    public Result<String> handleGlobalStatusStats() {
        try {
            return reserveService.calculateGlobalStatusStats();
        }
        catch (Exception e) {
            return Result.fail("统计异常：" + e.getMessage());
        }
    }
}
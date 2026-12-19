package system.entity;

/**
 * 资源统计数据传输对象 (DTO)
 * 职责：仅承载统计报表结果，不做持久化
 */
@SuppressWarnings("unused")
public class ResourceStatDTO {
    private String resourceId;       // 资源编号
    private String resourceName;     // 资源名称
    private long totalApplyCount;    // 总预约申请次数
    private long passCount;          // 审核通过次数
    private long rejectCount;        // 驳回次数
    private long cancelCount;        // 取消次数
    private double passRate;         // 通过率

    public ResourceStatDTO() {}

    public ResourceStatDTO(String resourceId, String resourceName,
                           long totalApplyCount, long passCount,
                           long rejectCount, long cancelCount, double passRate) {
        this.resourceId = resourceId;
        this.resourceName = resourceName;
        this.totalApplyCount = totalApplyCount;
        this.passCount = passCount;
        this.rejectCount = rejectCount;
        this.cancelCount = cancelCount;
        this.passRate = passRate;
    }

    public String getResourceId() {
        return resourceId;
    }
    public void setResourceId(String resourceId) {
        this.resourceId = resourceId;
    }

    public String getResourceName() {
        return resourceName;
    }
    public void setResourceName(String resourceName) {
        this.resourceName = resourceName;
    }

    public long getTotalApplyCount() {
        return totalApplyCount;
    }
    public void setTotalApplyCount(long totalApplyCount) {
        this.totalApplyCount = totalApplyCount;
    }

    public long getPassCount() {
        return passCount;
    }
    public void setPassCount(long passCount) {
        this.passCount = passCount;
    }

    public long getRejectCount() {
        return rejectCount;
    }
    public void setRejectCount(long rejectCount) {
        this.rejectCount = rejectCount;
    }

    public long getCancelCount() {
        return cancelCount;
    }
    public void setCancelCount(long cancelCount) {
        this.cancelCount = cancelCount;
    }

    public double getPassRate() {
        return passRate;
    }
    public void setPassRate(double passRate) {
        this.passRate = passRate;
    }

    @Override
    public String toString() {
        return "资源ID:" + resourceId + " | 名称:" + resourceName +
                " | 总申请:" + totalApplyCount + " | 通过:" + passCount +
                " | 驳回:" + rejectCount + " | 取消:" + cancelCount +
                " | 通过率:" + String.format("%.2f%%", passRate * 100);
    }
}
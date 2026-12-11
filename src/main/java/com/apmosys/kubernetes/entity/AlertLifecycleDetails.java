package com.apmosys.kubernetes.entity;

import java.sql.Timestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "alert_lifecycle_details")
public class AlertLifecycleDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "pid")
    private Long pid;

    @Column(name = "health_rule_id")
    private Integer healthRuleId;

    @Column(name = "service_type_id")
    private Integer serviceTypeId;

    @Column(name = "application_id")
    private Integer applicationId;

    @Column(name = "alert_id")
    private Integer alertId;

    @Column(name = "alert_state")
    private String alertState;

    @Column(name = "createdon")
    private Timestamp createdon;

    @Column(name = "resolvedon")
    private Timestamp resolvedon;

    public Long getPid() {
        return pid;
    }

    public void setPid(Long pid) {
        this.pid = pid;
    }

    public Integer getHealthRuleId() {
        return healthRuleId;
    }

    public void setHealthRuleId(Integer healthRuleId) {
        this.healthRuleId = healthRuleId;
    }

    public Integer getServiceTypeId() {
        return serviceTypeId;
    }

    public void setServiceTypeId(Integer serviceTypeId) {
        this.serviceTypeId = serviceTypeId;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public Integer getAlertId() {
        return alertId;
    }

    public void setAlertId(Integer alertId) {
        this.alertId = alertId;
    }

    public String getAlertState() {
        return alertState;
    }

    public void setAlertState(String alertState) {
        this.alertState = alertState;
    }

    public Timestamp getCreatedon() {
        return createdon;
    }

    public void setCreatedon(Timestamp createdon) {
        this.createdon = createdon;
    }

    public Timestamp getResolvedon() {
        return resolvedon;
    }

    public void setResolvedon(Timestamp resolvedon) {
        this.resolvedon = resolvedon;
    }

    @Override
    public String toString() {
        return "AlertLifecycleDetails [pid=" + pid + ", healthRuleId=" + healthRuleId + ", serviceTypeId="
                + serviceTypeId + ", applicationId=" + applicationId + ", alertState=" + alertState + ", createdon="
                + createdon + ", resolvedon=" + resolvedon + "]";
    }

}

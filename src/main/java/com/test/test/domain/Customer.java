package com.test.test.domain;

public class Customer {
    private Integer customerId;
    private String customerName;
    private String managerName;
    private String cubridVersion;

    public Integer getCustomerId() { return customerId; }
    public void setCustomerId(Integer customerId) { this.customerId = customerId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getManagerName() { return managerName; }
    public void setManagerName(String managerName) { this.managerName = managerName; }

    public String getCubridVersion() { return cubridVersion; }
    public void setCubridVersion(String cubridVersion) { this.cubridVersion = cubridVersion; }
}

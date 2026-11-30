package com.finance.model;

import java.time.LocalDate;
import java.math.BigDecimal;

public class Goal {
    private int id,userId;
    private String description;
    private BigDecimal targetAmount,savedAmount;
    private LocalDate deadline;

    public Goal(){}
    public Goal(int id,int userId,String description,BigDecimal targetAmount,BigDecimal savedAmount,LocalDate deadline){this.id=id;this.userId=userId;this.description=description;this.targetAmount=targetAmount;this.savedAmount=savedAmount;this.deadline=deadline;}
    public int getId(){return id;}
    public void setId(int id){this.id=id;}
    public int getUserId(){return userId;}
    public void setUserId(int userId){this.userId=userId;}
    public String getDescription(){return description;}
    public void setDescription(String description){this.description=description;}
    public BigDecimal getTargetAmount(){return targetAmount;}
    public void setTargetAmount(BigDecimal targetAmount){this.targetAmount=targetAmount;}
    public BigDecimal getSavedAmount(){return savedAmount;}
    public void setSavedAmount(BigDecimal savedAmount){this.savedAmount=savedAmount;}
    public LocalDate getDeadline(){return deadline;}
    public void setDeadline(LocalDate deadline){this.deadline=deadline;}
    public double getProgress(){return targetAmount.signum()==0?0:savedAmount.multiply(BigDecimal.valueOf(100)).divide(targetAmount,2,java.math.RoundingMode.HALF_UP).doubleValue();}
}

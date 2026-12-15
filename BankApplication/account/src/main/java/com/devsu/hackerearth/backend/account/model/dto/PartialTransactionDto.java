package com.devsu.hackerearth.backend.account.model.dto;
import lombok.Data;
import java.util.Date;

@Data
public class PartialTransactionDto {

    private Date date;
  private String type;
  private Double amount;
  private Double balance;
  private Long accountid;
}

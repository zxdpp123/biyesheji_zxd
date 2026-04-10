package org.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("parking_fee")
@Schema(description = "停车费记录")
public class ParkingFee {
    
    @TableId(type = IdType.AUTO)
    @Schema(description = "ID")
    private Long id;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "车位id")
    private Long parkingSpaceId;

    @Schema(description = "车牌号码")
    private String plateNumber;

    @Schema(description = "车主姓名")
    private String ownerName;

    @Schema(description = "车主电话")
    private String ownerPhone;

    @Schema(description = "停车时间")
    private LocalDateTime entryTime;

    @Schema(description = "出场时间")
    private LocalDateTime exitTime;

    @Schema(description = "停车费用")
    private BigDecimal feeAmount;

    @Schema(description = "收费状态")
    private Status status;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;

    @TableField(exist = false)
    private ParkingSpace parkingSpace;

    public enum Status {
        PAID,    // 已缴费
        UNPAID   // 未缴费
    }
} 
package org.example.springboot.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@TableName("property_fee")
@Schema(description = "物业费记录")
public class PropertyFee {
    
    @TableId(type = IdType.AUTO)
    @Schema(description = "ID")
    private Long id;

    @Schema(description = "订单编号")
    private String orderNo;

    @Schema(description = "房屋id")
    private Long houseId;
    @Schema(description = "业主Id")
    private Long ownerId;

    @Schema(description = "物业费所属年月")
    private LocalDate feeDate;

    @Schema(description = "物业费金额")
    private BigDecimal amount;

    @Schema(description = "缴费状态")
    private Status status;

    @Schema(description = "缴费时间")
    private LocalDateTime paymentTime;

    @Schema(description = "缴费备注")
    private String remarks;

    @Schema(description = "创建时间")
    private LocalDateTime createdAt;

    @Schema(description = "更新时间")
    private LocalDateTime updatedAt;

    @TableField(exist = false)
    @Schema(description = "关联的业主信息")
    private  Owner owner;
    @TableField(exist = false)
    @Schema(description = "关联的房屋信息")
    private House house;

    public enum Status {
        PAID,    // 已缴费
        UNPAID   // 未缴费
    }
} 
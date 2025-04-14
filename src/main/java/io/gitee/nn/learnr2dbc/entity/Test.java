package io.gitee.nn.learnr2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.sql.Date;
import java.sql.Timestamp;

/**
 * <br>
 * Create by IDEA.
 *
 * @author 李会祥
 * @since 2025/4/14
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("test")
public class Test {
    @Id
    private Integer c2;
    private Integer c1;
    private Byte c3;
    private Short c4;
    private Integer c5;
    private Long c6;
    private BigInteger c7;
    private Short c8;
    private Long c9;
    private String c10;
    private String c11;
    private String c12;
    private String c13;
    private String c14;
    private String c15;
    private String c16;
    private String c17;
    private byte[] c18;
    private Float c19;
    private Double c20;
    private Double c21;
    private Float c22;
    private BigDecimal c23;
    private BigDecimal c24;
    private Boolean c25;
    private Date c26;
    private Timestamp c27;
    private Object c28;
}

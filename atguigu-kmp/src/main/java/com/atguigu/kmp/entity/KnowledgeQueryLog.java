package com.atguigu.kmp.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 直接知识查询日志表
 * </p>
 *
 * @author atguigu
 * @since 2026-12-03
 */
@Data
@TableName("kmp_knowledge_query_log")
public class KnowledgeQueryLog implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 查询日志主键ID
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 全局查询请求ID，应用级幂等键
     */
    private String requestId;

    /**
     * 发起查询的平台用户ID
     */
    private Long userId;

    /**
     * 请求开始时间，Asia/Shanghai
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime requestStartTime;

    /**
     * 首个响应Token产生时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime firstTokenTime;

    /**
     * 输入Token数，未知为NULL
     */
    private Long inputTokenCount;

    /**
     * 输出Token数，未知为NULL
     */
    private Long outputTokenCount;

    /**
     * ?????????????????
     */
    private String itemNames;

    /**
     * 查询终态：1-成功，2-失败
     */
    private Integer queryStatus;

    /**
     * 反馈效果：`0`-未反馈，`1`-有帮助，`2`-无帮助。
     */
    private Integer feedbackStatus;

    /**
     * `0`-正常回答，`1`-资料缺失拒答，`2`-权限拒答，`3`-澄清追问。
     */
    private Integer answerType;

    /**
     * 创建时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime createTime;

    /**
     * 最后修改时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime updateTime;

    /**
     * 逻辑删除：0-未删除，1-已删除
     */
    @TableLogic
    private Integer isDeleted;
}

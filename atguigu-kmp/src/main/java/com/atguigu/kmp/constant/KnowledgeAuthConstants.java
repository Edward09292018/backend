package com.atguigu.kmp.constant;

/**
 * 知识权限业务常量。
 */
public final class KnowledgeAuthConstants
{
    /** 全局授权。 */
    public static final int AUTH_TYPE_GLOBAL = 1;

    /** 部门授权。 */
    public static final int AUTH_TYPE_DEPARTMENT = 2;

    /** 角色授权。 */
    public static final int AUTH_TYPE_ROLE = 3;

    /** 个人授权。 */
    public static final int AUTH_TYPE_USER = 4;

    /** 单次对外权限检测允许的最大候选数。 */
    public static final int MAX_CHECK_DOCUMENT_COUNT = 200;

}

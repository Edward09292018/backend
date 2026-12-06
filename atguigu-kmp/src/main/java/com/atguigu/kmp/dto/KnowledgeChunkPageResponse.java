package com.atguigu.kmp.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 外部知识库切片分页响应契约。
 *
 * <p>该对象不映射平台数据表</p>
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class KnowledgeChunkPageResponse implements Serializable
{
    private static final long serialVersionUID = 1L;

    /** 外部文档 ID，从知识单元读取。 */
    @JsonProperty("document_id")
    private String documentId;

    /** 切片总数（分页总数）。 */
    @JsonProperty("total")
    private Long total;

    /** 文档有效切片数（权威统计）。 */
    @JsonProperty("chunk_count")
    private Long chunkCount;

    /** 文档切片总文本长度（权威统计）。 */
    @JsonProperty("total_text_length")
    private Long totalTextLength;

    /** 当前页切片。 */
    @JsonProperty("rows")
    private List<KnowledgeChunk> rows;
}
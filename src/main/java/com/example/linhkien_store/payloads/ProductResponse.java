package com.example.linhkien_store.payloads;

import com.example.linhkien_store.payloads.ProductDTO;
import java.util.List;
import lombok.Generated;

public class ProductResponse {
    private List<ProductDTO> content;

    private Integer pageNumber;

    private Integer pageSize;

    private Long totalElements;

    private Integer totalPages;

    private boolean lastPage;

    @Generated
    public void setContent(List<ProductDTO> content) {
        this.content = content;
    }

    @Generated
    public void setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
    }

    @Generated
    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    @Generated
    public void setTotalElements(Long totalElements) {
        this.totalElements = totalElements;
    }

    @Generated
    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    @Generated
    public void setLastPage(boolean lastPage) {
        this.lastPage = lastPage;
    }

    @Generated
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof com.example.linhkien_store.payloads.ProductResponse))
            return false;
        com.example.linhkien_store.payloads.ProductResponse other = (com.example.linhkien_store.payloads.ProductResponse) o;
        if (!other.canEqual(this))
            return false;
        if (isLastPage() != other.isLastPage())
            return false;
        Object this$pageNumber = getPageNumber(), other$pageNumber = other.getPageNumber();
        if ((this$pageNumber == null) ? (other$pageNumber != null) : !this$pageNumber.equals(other$pageNumber))
            return false;
        Object this$pageSize = getPageSize(), other$pageSize = other.getPageSize();
        if ((this$pageSize == null) ? (other$pageSize != null) : !this$pageSize.equals(other$pageSize))
            return false;
        Object this$totalElements = getTotalElements(), other$totalElements = other.getTotalElements();
        if ((this$totalElements == null) ? (other$totalElements != null)
                : !this$totalElements.equals(other$totalElements))
            return false;
        Object this$totalPages = getTotalPages(), other$totalPages = other.getTotalPages();
        if ((this$totalPages == null) ? (other$totalPages != null) : !this$totalPages.equals(other$totalPages))
            return false;
        List<ProductDTO> this$content = (List<ProductDTO>) getContent(),
                other$content = (List<ProductDTO>) other.getContent();
        return !((this$content == null) ? (other$content != null) : !this$content.equals(other$content));
    }

    @Generated
    protected boolean canEqual(Object other) {
        return other instanceof com.example.linhkien_store.payloads.ProductResponse;
    }

    @Generated
    @Override
    public int hashCode() {
        int PRIME = 59;
        int result = 1;
        result = result * 59 + (isLastPage() ? 79 : 97);
        Object $pageNumber = getPageNumber();
        result = result * 59 + (($pageNumber == null) ? 43 : $pageNumber.hashCode());
        Object $pageSize = getPageSize();
        result = result * 59 + (($pageSize == null) ? 43 : $pageSize.hashCode());
        Object $totalElements = getTotalElements();
        result = result * 59 + (($totalElements == null) ? 43 : $totalElements.hashCode());
        Object $totalPages = getTotalPages();
        result = result * 59 + (($totalPages == null) ? 43 : $totalPages.hashCode());
        List<ProductDTO> $content = (List<ProductDTO>) getContent();
        return result * 59 + (($content == null) ? 43 : $content.hashCode());
    }

    @Generated
    @Override
    public String toString() {
        return "ProductResponse(content=" + String.valueOf(getContent()) + ", pageNumber=" + getPageNumber()
                + ", pageSize=" + getPageSize() + ", totalElements=" + getTotalElements() + ", totalPages="
                + getTotalPages() + ", lastPage=" + isLastPage() + ")";
    }

    @Generated
    public ProductResponse() {
    }

    @Generated
    public ProductResponse(List<ProductDTO> content, Integer pageNumber, Integer pageSize, Long totalElements,
            Integer totalPages, boolean lastPage) {
        this.content = content;
        this.pageNumber = pageNumber;
        this.pageSize = pageSize;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
        this.lastPage = lastPage;
    }

    @Generated
    public List<ProductDTO> getContent() {
        return this.content;
    }

    @Generated
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    @Generated
    public Integer getPageSize() {
        return this.pageSize;
    }

    @Generated
    public Long getTotalElements() {
        return this.totalElements;
    }

    @Generated
    public Integer getTotalPages() {
        return this.totalPages;
    }

    @Generated
    public boolean isLastPage() {
        return this.lastPage;
    }
}

/*
 * Decompiled with CFR 0.152.
 */
package com.dstz.cloud.bpm.client.dto;

import com.dstz.cloud.bpm.client.dto.AbQueryParam;
import java.io.Serializable;
import java.util.Set;

public class AbPageDTO<Q extends AbQueryParam>
implements Serializable {
    private static final long serialVersionUID = -1442052466122644840L;
    public static final Long DEFAULT_PAGE_SIZE = 10L;
    private Long pageSize = DEFAULT_PAGE_SIZE;
    private Long currentPage;
    private String sortColumn;
    private String sortOrder;
    private Boolean searchCount;
    private Set<String> columnNames;
    private Q queryParam;

    public Long getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(Long pageSize) {
        this.pageSize = pageSize;
    }

    public Long getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(Long currentPage) {
        this.currentPage = currentPage;
    }

    public String getSortColumn() {
        return this.sortColumn;
    }

    public void setSortColumn(String sortColumn) {
        this.sortColumn = sortColumn;
    }

    public String getSortOrder() {
        return this.sortOrder;
    }

    public void setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
    }

    public Boolean getSearchCount() {
        return this.searchCount;
    }

    public void setSearchCount(Boolean searchCount) {
        this.searchCount = searchCount;
    }

    public Set<String> getColumnNames() {
        return this.columnNames;
    }

    public void setColumnNames(Set<String> columnNames) {
        this.columnNames = columnNames;
    }

    public Q getQueryParam() {
        return this.queryParam;
    }

    public void setQueryParam(Q queryParam) {
        this.queryParam = queryParam;
    }

    public AbPageDTO<Q> withPageSize(Long pageSize) {
        this.setPageSize(pageSize);
        return this;
    }

    public AbPageDTO<Q> withCurrentPage(Long currentPage) {
        this.setCurrentPage(currentPage);
        return this;
    }

    public AbPageDTO<Q> withSortColumn(String sortColumn) {
        this.setSortColumn(sortColumn);
        return this;
    }

    public AbPageDTO<Q> withSortOrder(String sortOrder) {
        this.setSortOrder(sortOrder);
        return this;
    }

    public AbPageDTO<Q> withSearchCount(Boolean searchCount) {
        this.setSearchCount(searchCount);
        return this;
    }

    public AbPageDTO<Q> withColumnNames(Set<String> columnNames) {
        this.setColumnNames(columnNames);
        return this;
    }

    public AbPageDTO<Q> withQueryParam(Q queryParam) {
        this.setQueryParam(queryParam);
        return this;
    }

    public String toString() {
        return "AbPageDTO{pageSize=" + this.pageSize + ", currentPage=" + this.currentPage + ", sortColumn='" + this.sortColumn + '\'' + ", sortOrder='" + this.sortOrder + '\'' + ", searchCount=" + this.searchCount + ", columnNames=" + this.columnNames + ", queryParam=" + this.queryParam + '}';
    }
}


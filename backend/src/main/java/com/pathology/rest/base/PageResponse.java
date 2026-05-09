package com.pathology.rest.base;

import java.util.List;

public class PageResponse<T> {
    private List<T> data;
    private long totalCount;
    private int offset;
    private int size;

    public PageResponse(List<T> data, long totalCount, int offset, int size) {
        this.data = data;
        this.totalCount = totalCount;
        this.offset = offset;
        this.size = size;
    }

    public List<T> getData() { return data; }
    public long getTotalCount() { return totalCount; }
    public int getOffset() { return offset; }
    public int getSize() { return size; }
}

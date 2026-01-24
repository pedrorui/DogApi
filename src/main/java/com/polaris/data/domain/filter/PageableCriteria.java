package com.polaris.data.domain.filter;

public class PageableCriteria {
    private final int pageNumber;
    private final int pageSize;

    public PageableCriteria(int pageNumber, int pageSize) {
       this.pageNumber = pageNumber;
       this.pageSize = pageSize;
    }

    public int getPageLimit() {
        if (pageSize <= 0) {
            return Integer.MAX_VALUE;
        }
        return pageSize;
    }

    public int getPageOffset() {
        int pageOffset = 0;  //initial offset

        if (pageNumber != 1) {
            pageOffset = (pageNumber * pageSize) - pageSize;

        }
        return Math.max(pageOffset, 0);
    }
}

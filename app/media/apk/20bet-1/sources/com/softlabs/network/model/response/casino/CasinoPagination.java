package com.softlabs.network.model.response.casino;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
/* compiled from: CasinoGamesResponse.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J1\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/softlabs/network/model/response/casino/CasinoPagination;", "", "page", "", "perPage", "totalPages", "", "totalCount", "(IIJJ)V", "getPage", "()I", "getPerPage", "getTotalCount", "()J", "getTotalPages", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CasinoPagination {
    private final int page;
    private final int perPage;
    private final long totalCount;
    private final long totalPages;

    public static /* synthetic */ CasinoPagination copy$default(CasinoPagination casinoPagination, int i, int i2, long j, long j2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            i = casinoPagination.page;
        }
        if ((i3 & 2) != 0) {
            i2 = casinoPagination.perPage;
        }
        int i4 = i2;
        if ((i3 & 4) != 0) {
            j = casinoPagination.totalPages;
        }
        long j3 = j;
        if ((i3 & 8) != 0) {
            j2 = casinoPagination.totalCount;
        }
        return casinoPagination.copy(i, i4, j3, j2);
    }

    public final int component1() {
        return this.page;
    }

    public final int component2() {
        return this.perPage;
    }

    public final long component3() {
        return this.totalPages;
    }

    public final long component4() {
        return this.totalCount;
    }

    public final CasinoPagination copy(int i, int i2, long j, long j2) {
        return new CasinoPagination(i, i2, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CasinoPagination) {
            CasinoPagination casinoPagination = (CasinoPagination) obj;
            return this.page == casinoPagination.page && this.perPage == casinoPagination.perPage && this.totalPages == casinoPagination.totalPages && this.totalCount == casinoPagination.totalCount;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.page * 31) + this.perPage) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.totalPages)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.totalCount);
    }

    public String toString() {
        int i = this.page;
        int i2 = this.perPage;
        long j = this.totalPages;
        long j2 = this.totalCount;
        return "CasinoPagination(page=" + i + ", perPage=" + i2 + ", totalPages=" + j + ", totalCount=" + j2 + ")";
    }

    public CasinoPagination(int i, int i2, long j, long j2) {
        this.page = i;
        this.perPage = i2;
        this.totalPages = j;
        this.totalCount = j2;
    }

    public final int getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final long getTotalPages() {
        return this.totalPages;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }
}

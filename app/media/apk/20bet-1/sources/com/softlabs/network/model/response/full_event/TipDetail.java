package com.softlabs.network.model.response.full_event;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TipDetail.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J=\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000e¨\u0006\u001d"}, d2 = {"Lcom/softlabs/network/model/response/full_event/TipDetail;", "", "text", "", "marketId", "", "vendorId", "outcomeId", "specifier", "(Ljava/lang/String;JLjava/lang/String;JLjava/lang/String;)V", "getMarketId", "()J", "getOutcomeId", "getSpecifier", "()Ljava/lang/String;", "getText", "getVendorId", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TipDetail {
    private final long marketId;
    private final long outcomeId;
    private final String specifier;
    private final String text;
    private final String vendorId;

    public static /* synthetic */ TipDetail copy$default(TipDetail tipDetail, String str, long j, String str2, long j2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tipDetail.text;
        }
        if ((i & 2) != 0) {
            j = tipDetail.marketId;
        }
        long j3 = j;
        if ((i & 4) != 0) {
            str2 = tipDetail.vendorId;
        }
        String str4 = str2;
        if ((i & 8) != 0) {
            j2 = tipDetail.outcomeId;
        }
        long j4 = j2;
        if ((i & 16) != 0) {
            str3 = tipDetail.specifier;
        }
        return tipDetail.copy(str, j3, str4, j4, str3);
    }

    public final String component1() {
        return this.text;
    }

    public final long component2() {
        return this.marketId;
    }

    public final String component3() {
        return this.vendorId;
    }

    public final long component4() {
        return this.outcomeId;
    }

    public final String component5() {
        return this.specifier;
    }

    public final TipDetail copy(String text, long j, String vendorId, long j2, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        return new TipDetail(text, j, vendorId, j2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TipDetail) {
            TipDetail tipDetail = (TipDetail) obj;
            return Intrinsics.areEqual(this.text, tipDetail.text) && this.marketId == tipDetail.marketId && Intrinsics.areEqual(this.vendorId, tipDetail.vendorId) && this.outcomeId == tipDetail.outcomeId && Intrinsics.areEqual(this.specifier, tipDetail.specifier);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = ((((((this.text.hashCode() * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.marketId)) * 31) + this.vendorId.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outcomeId)) * 31;
        String str = this.specifier;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        String str = this.text;
        long j = this.marketId;
        String str2 = this.vendorId;
        long j2 = this.outcomeId;
        String str3 = this.specifier;
        return "TipDetail(text=" + str + ", marketId=" + j + ", vendorId=" + str2 + ", outcomeId=" + j2 + ", specifier=" + str3 + ")";
    }

    public TipDetail(String text, long j, String vendorId, long j2, String str) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(vendorId, "vendorId");
        this.text = text;
        this.marketId = j;
        this.vendorId = vendorId;
        this.outcomeId = j2;
        this.specifier = str;
    }

    public final String getText() {
        return this.text;
    }

    public final long getMarketId() {
        return this.marketId;
    }

    public final String getVendorId() {
        return this.vendorId;
    }

    public final long getOutcomeId() {
        return this.outcomeId;
    }

    public final String getSpecifier() {
        return this.specifier;
    }
}

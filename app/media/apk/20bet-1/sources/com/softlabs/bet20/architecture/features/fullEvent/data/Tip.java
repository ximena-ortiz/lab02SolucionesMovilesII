package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.full_event.TipDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JK\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006#"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/Tip;", "", "id", "", GlobalKt.ARG_EVENT_ID, "vendorFixtureId", "createdAtRaw", "", "updatedAtRaw", "tips", "", "Lcom/softlabs/network/model/response/full_event/TipDetail;", "(JJJLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getCreatedAtRaw", "()Ljava/lang/String;", "getEventId", "()J", "getId", "getTips", "()Ljava/util/List;", "getUpdatedAtRaw", "getVendorFixtureId", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class Tip {
    public static final int $stable = 8;
    private final String createdAtRaw;
    private final long eventId;
    private final long id;
    private final List<TipDetail> tips;
    private final String updatedAtRaw;
    private final long vendorFixtureId;

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.eventId;
    }

    public final long component3() {
        return this.vendorFixtureId;
    }

    public final String component4() {
        return this.createdAtRaw;
    }

    public final String component5() {
        return this.updatedAtRaw;
    }

    public final List<TipDetail> component6() {
        return this.tips;
    }

    public final Tip copy(long j, long j2, long j3, String createdAtRaw, String updatedAtRaw, List<TipDetail> tips) {
        Intrinsics.checkNotNullParameter(createdAtRaw, "createdAtRaw");
        Intrinsics.checkNotNullParameter(updatedAtRaw, "updatedAtRaw");
        Intrinsics.checkNotNullParameter(tips, "tips");
        return new Tip(j, j2, j3, createdAtRaw, updatedAtRaw, tips);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Tip) {
            Tip tip = (Tip) obj;
            return this.id == tip.id && this.eventId == tip.eventId && this.vendorFixtureId == tip.vendorFixtureId && Intrinsics.areEqual(this.createdAtRaw, tip.createdAtRaw) && Intrinsics.areEqual(this.updatedAtRaw, tip.updatedAtRaw) && Intrinsics.areEqual(this.tips, tip.tips);
        }
        return false;
    }

    public int hashCode() {
        return (((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.vendorFixtureId)) * 31) + this.createdAtRaw.hashCode()) * 31) + this.updatedAtRaw.hashCode()) * 31) + this.tips.hashCode();
    }

    public String toString() {
        long j = this.id;
        long j2 = this.eventId;
        long j3 = this.vendorFixtureId;
        String str = this.createdAtRaw;
        String str2 = this.updatedAtRaw;
        List<TipDetail> list = this.tips;
        return "Tip(id=" + j + ", eventId=" + j2 + ", vendorFixtureId=" + j3 + ", createdAtRaw=" + str + ", updatedAtRaw=" + str2 + ", tips=" + list + ")";
    }

    public Tip(long j, long j2, long j3, String createdAtRaw, String updatedAtRaw, List<TipDetail> tips) {
        Intrinsics.checkNotNullParameter(createdAtRaw, "createdAtRaw");
        Intrinsics.checkNotNullParameter(updatedAtRaw, "updatedAtRaw");
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.id = j;
        this.eventId = j2;
        this.vendorFixtureId = j3;
        this.createdAtRaw = createdAtRaw;
        this.updatedAtRaw = updatedAtRaw;
        this.tips = tips;
    }

    public final long getId() {
        return this.id;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final long getVendorFixtureId() {
        return this.vendorFixtureId;
    }

    public final String getCreatedAtRaw() {
        return this.createdAtRaw;
    }

    public final String getUpdatedAtRaw() {
        return this.updatedAtRaw;
    }

    public final List<TipDetail> getTips() {
        return this.tips;
    }
}

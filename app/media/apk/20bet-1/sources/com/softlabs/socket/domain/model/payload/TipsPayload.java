package com.softlabs.socket.domain.model.payload;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.full_event.TipDetail;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TipsPayload.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/softlabs/socket/domain/model/payload/TipsPayload;", "", GlobalKt.ARG_EVENT_ID, "", "lang", "", "tips", "", "Lcom/softlabs/network/model/response/full_event/TipDetail;", "(JLjava/lang/String;Ljava/util/List;)V", "getEventId", "()J", "getLang", "()Ljava/lang/String;", "getTips", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "socket_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TipsPayload {
    private final long eventId;
    private final String lang;
    private final List<TipDetail> tips;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TipsPayload copy$default(TipsPayload tipsPayload, long j, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            j = tipsPayload.eventId;
        }
        if ((i & 2) != 0) {
            str = tipsPayload.lang;
        }
        if ((i & 4) != 0) {
            list = tipsPayload.tips;
        }
        return tipsPayload.copy(j, str, list);
    }

    public final long component1() {
        return this.eventId;
    }

    public final String component2() {
        return this.lang;
    }

    public final List<TipDetail> component3() {
        return this.tips;
    }

    public final TipsPayload copy(long j, String str, List<TipDetail> tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        return new TipsPayload(j, str, tips);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TipsPayload) {
            TipsPayload tipsPayload = (TipsPayload) obj;
            return this.eventId == tipsPayload.eventId && Intrinsics.areEqual(this.lang, tipsPayload.lang) && Intrinsics.areEqual(this.tips, tipsPayload.tips);
        }
        return false;
    }

    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.eventId) * 31;
        String str = this.lang;
        return ((m + (str == null ? 0 : str.hashCode())) * 31) + this.tips.hashCode();
    }

    public String toString() {
        long j = this.eventId;
        String str = this.lang;
        List<TipDetail> list = this.tips;
        return "TipsPayload(eventId=" + j + ", lang=" + str + ", tips=" + list + ")";
    }

    public TipsPayload(long j, String str, List<TipDetail> tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        this.eventId = j;
        this.lang = str;
        this.tips = tips;
    }

    public final long getEventId() {
        return this.eventId;
    }

    public final String getLang() {
        return this.lang;
    }

    public final List<TipDetail> getTips() {
        return this.tips;
    }
}

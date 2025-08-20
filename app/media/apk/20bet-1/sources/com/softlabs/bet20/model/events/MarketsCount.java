package com.softlabs.bet20.model.events;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
/* compiled from: MarketsCount.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001e\u0010\t\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/model/events/MarketsCount;", "", "()V", GlobalKt.ARG_EVENT_ID, "", "getEventId", "()J", "setEventId", "(J)V", "marketsCount", "", "getMarketsCount", "()I", "setMarketsCount", "(I)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MarketsCount {
    public static final int $stable = 8;
    @SerializedName(GlobalKt.ARG_EVENT_ID)
    private long eventId;
    @SerializedName("marketsCount")
    private int marketsCount;

    public final long getEventId() {
        return this.eventId;
    }

    public final void setEventId(long j) {
        this.eventId = j;
    }

    public final int getMarketsCount() {
        return this.marketsCount;
    }

    public final void setMarketsCount(int i) {
        this.marketsCount = i;
    }
}

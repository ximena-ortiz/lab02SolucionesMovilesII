package com.softlabs.bet20.model.events;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.gson.annotations.SerializedName;
import com.softlabs.network.model.response.events.Event;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EventData.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R$\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR\u001e\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR\u001e\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR \u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/model/events/EventData;", "", "()V", "events", "", "Lcom/softlabs/network/model/response/events/Event;", "getEvents", "()Ljava/util/List;", "setEvents", "(Ljava/util/List;)V", "firstPage", "", "getFirstPage", "()I", "setFirstPage", "(I)V", "lastPage", "getLastPage", "setLastPage", "limit", "getLimit", "setLimit", "page", "getPage", "setPage", "relations", "Lcom/softlabs/bet20/model/events/Relations;", "getRelations", "()Lcom/softlabs/bet20/model/events/Relations;", "setRelations", "(Lcom/softlabs/bet20/model/events/Relations;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class EventData {
    public static final int $stable = 8;
    @SerializedName(FirebaseAnalytics.Param.ITEMS)
    private List<Event> events = CollectionsKt.emptyList();
    @SerializedName("firstPage")
    private int firstPage;
    @SerializedName("lastPage")
    private int lastPage;
    @SerializedName("limit")
    private int limit;
    @SerializedName("page")
    private int page;
    @SerializedName("relations")
    private Relations relations;

    public final int getPage() {
        return this.page;
    }

    public final void setPage(int i) {
        this.page = i;
    }

    public final int getFirstPage() {
        return this.firstPage;
    }

    public final void setFirstPage(int i) {
        this.firstPage = i;
    }

    public final int getLastPage() {
        return this.lastPage;
    }

    public final void setLastPage(int i) {
        this.lastPage = i;
    }

    public final int getLimit() {
        return this.limit;
    }

    public final void setLimit(int i) {
        this.limit = i;
    }

    public final List<Event> getEvents() {
        return this.events;
    }

    public final void setEvents(List<Event> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.events = list;
    }

    public final Relations getRelations() {
        return this.relations;
    }

    public final void setRelations(Relations relations) {
        this.relations = relations;
    }
}

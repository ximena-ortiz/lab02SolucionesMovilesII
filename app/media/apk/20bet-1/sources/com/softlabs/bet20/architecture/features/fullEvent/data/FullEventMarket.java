package com.softlabs.bet20.architecture.features.fullEvent.data;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventDataDataModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010\"\u001a\u00020\u0005HÆ\u0003J\t\u0010#\u001a\u00020\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\u0005HÆ\u0003J\t\u0010)\u001a\u00020\bHÆ\u0003Jy\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010.\u001a\u00020\u0005HÖ\u0001J\t\u0010/\u001a\u00020\bHÖ\u0001R\u0011\u0010\u000f\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015¨\u00060"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventMarket;", "", "id", "", "type", "", "status", "specifiers", "", "outcomes", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/data/FullEventOutcome;", "groupIndex", "groupName", "order", "displayName", "subText", "(JIILjava/lang/String;Ljava/util/List;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDisplayName", "()Ljava/lang/String;", "getGroupIndex", "()I", "getGroupName", "getId", "()J", "getOrder", "getOutcomes", "()Ljava/util/List;", "getSpecifiers", "getStatus", "getSubText", "getType", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventMarket {
    public static final int $stable = 8;
    private final String displayName;
    private final int groupIndex;
    private final String groupName;
    private final long id;
    private final int order;
    private final List<FullEventOutcome> outcomes;
    private final String specifiers;
    private final int status;
    private final String subText;
    private final int type;

    public FullEventMarket() {
        this(0L, 0, 0, null, null, 0, null, 0, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final long component1() {
        return this.id;
    }

    public final String component10() {
        return this.subText;
    }

    public final int component2() {
        return this.type;
    }

    public final int component3() {
        return this.status;
    }

    public final String component4() {
        return this.specifiers;
    }

    public final List<FullEventOutcome> component5() {
        return this.outcomes;
    }

    public final int component6() {
        return this.groupIndex;
    }

    public final String component7() {
        return this.groupName;
    }

    public final int component8() {
        return this.order;
    }

    public final String component9() {
        return this.displayName;
    }

    public final FullEventMarket copy(long j, int i, int i2, String str, List<FullEventOutcome> list, int i3, String groupName, int i4, String displayName, String str2) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        return new FullEventMarket(j, i, i2, str, list, i3, groupName, i4, displayName, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventMarket) {
            FullEventMarket fullEventMarket = (FullEventMarket) obj;
            return this.id == fullEventMarket.id && this.type == fullEventMarket.type && this.status == fullEventMarket.status && Intrinsics.areEqual(this.specifiers, fullEventMarket.specifiers) && Intrinsics.areEqual(this.outcomes, fullEventMarket.outcomes) && this.groupIndex == fullEventMarket.groupIndex && Intrinsics.areEqual(this.groupName, fullEventMarket.groupName) && this.order == fullEventMarket.order && Intrinsics.areEqual(this.displayName, fullEventMarket.displayName) && Intrinsics.areEqual(this.subText, fullEventMarket.subText);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.type) * 31) + this.status) * 31;
        String str = this.specifiers;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        List<FullEventOutcome> list = this.outcomes;
        int hashCode2 = (((((((((hashCode + (list == null ? 0 : list.hashCode())) * 31) + this.groupIndex) * 31) + this.groupName.hashCode()) * 31) + this.order) * 31) + this.displayName.hashCode()) * 31;
        String str2 = this.subText;
        return hashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        int i = this.type;
        int i2 = this.status;
        String str = this.specifiers;
        List<FullEventOutcome> list = this.outcomes;
        int i3 = this.groupIndex;
        String str2 = this.groupName;
        int i4 = this.order;
        String str3 = this.displayName;
        String str4 = this.subText;
        return "FullEventMarket(id=" + j + ", type=" + i + ", status=" + i2 + ", specifiers=" + str + ", outcomes=" + list + ", groupIndex=" + i3 + ", groupName=" + str2 + ", order=" + i4 + ", displayName=" + str3 + ", subText=" + str4 + ")";
    }

    public FullEventMarket(long j, int i, int i2, String str, List<FullEventOutcome> list, int i3, String groupName, int i4, String displayName, String str2) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        this.id = j;
        this.type = i;
        this.status = i2;
        this.specifiers = str;
        this.outcomes = list;
        this.groupIndex = i3;
        this.groupName = groupName;
        this.order = i4;
        this.displayName = displayName;
        this.subText = str2;
    }

    public /* synthetic */ FullEventMarket(long j, int i, int i2, String str, List list, int i3, String str2, int i4, String str3, String str4, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        this((i5 & 1) != 0 ? 0L : j, (i5 & 2) != 0 ? 0 : i, (i5 & 4) != 0 ? 0 : i2, (i5 & 8) != 0 ? null : str, (i5 & 16) != 0 ? null : list, (i5 & 32) != 0 ? 0 : i3, (i5 & 64) != 0 ? "" : str2, (i5 & 128) == 0 ? i4 : 0, (i5 & 256) == 0 ? str3 : "", (i5 & 512) == 0 ? str4 : null);
    }

    public final long getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final List<FullEventOutcome> getOutcomes() {
        return this.outcomes;
    }

    public final int getGroupIndex() {
        return this.groupIndex;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final String getSubText() {
        return this.subText;
    }
}

package com.softlabs.bet20.architecture.features.preMatch.domain.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OutrightsDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J3\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\bHÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightSportDataModel;", "", "id", "", "name", "", "alias", "countEvents", "", "(JLjava/lang/String;Ljava/lang/String;I)V", "getAlias", "()Ljava/lang/String;", "getCountEvents", "()I", "getId", "()J", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightSportDataModel {
    public static final int $stable = 0;
    private final String alias;
    private final int countEvents;
    private final long id;
    private final String name;

    public static /* synthetic */ OutrightSportDataModel copy$default(OutrightSportDataModel outrightSportDataModel, long j, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = outrightSportDataModel.id;
        }
        long j2 = j;
        if ((i2 & 2) != 0) {
            str = outrightSportDataModel.name;
        }
        String str3 = str;
        if ((i2 & 4) != 0) {
            str2 = outrightSportDataModel.alias;
        }
        String str4 = str2;
        if ((i2 & 8) != 0) {
            i = outrightSportDataModel.countEvents;
        }
        return outrightSportDataModel.copy(j2, str3, str4, i);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.alias;
    }

    public final int component4() {
        return this.countEvents;
    }

    public final OutrightSportDataModel copy(long j, String name, String str, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new OutrightSportDataModel(j, name, str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightSportDataModel) {
            OutrightSportDataModel outrightSportDataModel = (OutrightSportDataModel) obj;
            return this.id == outrightSportDataModel.id && Intrinsics.areEqual(this.name, outrightSportDataModel.name) && Intrinsics.areEqual(this.alias, outrightSportDataModel.alias) && this.countEvents == outrightSportDataModel.countEvents;
        }
        return false;
    }

    public int hashCode() {
        int m = ((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31;
        String str = this.alias;
        return ((m + (str == null ? 0 : str.hashCode())) * 31) + this.countEvents;
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        String str2 = this.alias;
        int i = this.countEvents;
        return "OutrightSportDataModel(id=" + j + ", name=" + str + ", alias=" + str2 + ", countEvents=" + i + ")";
    }

    public OutrightSportDataModel(long j, String name, String str, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.alias = str;
        this.countEvents = i;
    }

    public /* synthetic */ OutrightSportDataModel(long j, String str, String str2, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, (i2 & 4) != 0 ? null : str2, i);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getAlias() {
        return this.alias;
    }

    public final int getCountEvents() {
        return this.countEvents;
    }
}

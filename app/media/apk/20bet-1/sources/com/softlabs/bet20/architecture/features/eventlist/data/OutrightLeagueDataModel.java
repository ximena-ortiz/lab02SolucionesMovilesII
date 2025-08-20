package com.softlabs.bet20.architecture.features.eventlist.data;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OutrightsDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001a\u001a\u00020\bHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/eventlist/data/OutrightLeagueDataModel;", "", "id", "", FullLeagueFragmentKt.OUTRIGHT_ID, "outrightType", "", "name", "", "(JJILjava/lang/String;)V", "getId", "()J", "getName", "()Ljava/lang/String;", "getOutrightId", "getOutrightType", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightLeagueDataModel {
    public static final int $stable = 0;
    private final long id;
    private final String name;
    private final long outrightId;
    private final int outrightType;

    public static /* synthetic */ OutrightLeagueDataModel copy$default(OutrightLeagueDataModel outrightLeagueDataModel, long j, long j2, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            j = outrightLeagueDataModel.id;
        }
        long j3 = j;
        if ((i2 & 2) != 0) {
            j2 = outrightLeagueDataModel.outrightId;
        }
        long j4 = j2;
        if ((i2 & 4) != 0) {
            i = outrightLeagueDataModel.outrightType;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str = outrightLeagueDataModel.name;
        }
        return outrightLeagueDataModel.copy(j3, j4, i3, str);
    }

    public final long component1() {
        return this.id;
    }

    public final long component2() {
        return this.outrightId;
    }

    public final int component3() {
        return this.outrightType;
    }

    public final String component4() {
        return this.name;
    }

    public final OutrightLeagueDataModel copy(long j, long j2, int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new OutrightLeagueDataModel(j, j2, i, name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightLeagueDataModel) {
            OutrightLeagueDataModel outrightLeagueDataModel = (OutrightLeagueDataModel) obj;
            return this.id == outrightLeagueDataModel.id && this.outrightId == outrightLeagueDataModel.outrightId && this.outrightType == outrightLeagueDataModel.outrightType && Intrinsics.areEqual(this.name, outrightLeagueDataModel.name);
        }
        return false;
    }

    public int hashCode() {
        return (((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outrightId)) * 31) + this.outrightType) * 31) + this.name.hashCode();
    }

    public String toString() {
        long j = this.id;
        long j2 = this.outrightId;
        int i = this.outrightType;
        String str = this.name;
        return "OutrightLeagueDataModel(id=" + j + ", outrightId=" + j2 + ", outrightType=" + i + ", name=" + str + ")";
    }

    public OutrightLeagueDataModel(long j, long j2, int i, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.outrightId = j2;
        this.outrightType = i;
        this.name = name;
    }

    public final long getId() {
        return this.id;
    }

    public final long getOutrightId() {
        return this.outrightId;
    }

    public final int getOutrightType() {
        return this.outrightType;
    }

    public final String getName() {
        return this.name;
    }
}

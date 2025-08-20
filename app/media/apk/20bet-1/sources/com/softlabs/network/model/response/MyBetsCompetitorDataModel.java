package com.softlabs.network.model.response;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: MyBetsDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/softlabs/network/model/response/MyBetsCompetitorDataModel;", "", "id", "", "name", "", "countryId", "(JLjava/lang/String;J)V", "getCountryId", "()J", "getId", "getName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class MyBetsCompetitorDataModel {
    private final long countryId;
    private final long id;
    private final String name;

    public static /* synthetic */ MyBetsCompetitorDataModel copy$default(MyBetsCompetitorDataModel myBetsCompetitorDataModel, long j, String str, long j2, int i, Object obj) {
        if ((i & 1) != 0) {
            j = myBetsCompetitorDataModel.id;
        }
        long j3 = j;
        if ((i & 2) != 0) {
            str = myBetsCompetitorDataModel.name;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            j2 = myBetsCompetitorDataModel.countryId;
        }
        return myBetsCompetitorDataModel.copy(j3, str2, j2);
    }

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final long component3() {
        return this.countryId;
    }

    public final MyBetsCompetitorDataModel copy(long j, String name, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new MyBetsCompetitorDataModel(j, name, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MyBetsCompetitorDataModel) {
            MyBetsCompetitorDataModel myBetsCompetitorDataModel = (MyBetsCompetitorDataModel) obj;
            return this.id == myBetsCompetitorDataModel.id && Intrinsics.areEqual(this.name, myBetsCompetitorDataModel.name) && this.countryId == myBetsCompetitorDataModel.countryId;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.countryId);
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        long j2 = this.countryId;
        return "MyBetsCompetitorDataModel(id=" + j + ", name=" + str + ", countryId=" + j2 + ")";
    }

    public MyBetsCompetitorDataModel(long j, String name, long j2) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.id = j;
        this.name = name;
        this.countryId = j2;
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final long getCountryId() {
        return this.countryId;
    }
}

package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\fJ\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0004HÆ\u0003JK\u0010\u001a\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0014¨\u0006 "}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventPresentationModel;", "", "groups", "", "", "generalFields", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;", "isMarketSuspended", "", "betsOneGroup", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/BetsOneGroup;", "broadCastLink", "(Ljava/util/List;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;ZLjava/util/List;Ljava/lang/String;)V", "getBetsOneGroup", "()Ljava/util/List;", "getBroadCastLink", "()Ljava/lang/String;", "getGeneralFields", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/GeneralFields;", "getGroups", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventPresentationModel {
    public static final int $stable = 8;
    private final List<BetsOneGroup> betsOneGroup;
    private final String broadCastLink;
    private final GeneralFields generalFields;
    private final List<String> groups;
    private final boolean isMarketSuspended;

    public static /* synthetic */ FullEventPresentationModel copy$default(FullEventPresentationModel fullEventPresentationModel, List list, GeneralFields generalFields, boolean z, List list2, String str, int i, Object obj) {
        List<String> list3 = list;
        if ((i & 1) != 0) {
            list3 = fullEventPresentationModel.groups;
        }
        if ((i & 2) != 0) {
            generalFields = fullEventPresentationModel.generalFields;
        }
        GeneralFields generalFields2 = generalFields;
        if ((i & 4) != 0) {
            z = fullEventPresentationModel.isMarketSuspended;
        }
        boolean z2 = z;
        List<BetsOneGroup> list4 = list2;
        if ((i & 8) != 0) {
            list4 = fullEventPresentationModel.betsOneGroup;
        }
        List list5 = list4;
        if ((i & 16) != 0) {
            str = fullEventPresentationModel.broadCastLink;
        }
        return fullEventPresentationModel.copy(list3, generalFields2, z2, list5, str);
    }

    public final List<String> component1() {
        return this.groups;
    }

    public final GeneralFields component2() {
        return this.generalFields;
    }

    public final boolean component3() {
        return this.isMarketSuspended;
    }

    public final List<BetsOneGroup> component4() {
        return this.betsOneGroup;
    }

    public final String component5() {
        return this.broadCastLink;
    }

    public final FullEventPresentationModel copy(List<String> list, GeneralFields generalFields, boolean z, List<BetsOneGroup> betsOneGroup, String str) {
        Intrinsics.checkNotNullParameter(generalFields, "generalFields");
        Intrinsics.checkNotNullParameter(betsOneGroup, "betsOneGroup");
        return new FullEventPresentationModel(list, generalFields, z, betsOneGroup, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventPresentationModel) {
            FullEventPresentationModel fullEventPresentationModel = (FullEventPresentationModel) obj;
            return Intrinsics.areEqual(this.groups, fullEventPresentationModel.groups) && Intrinsics.areEqual(this.generalFields, fullEventPresentationModel.generalFields) && this.isMarketSuspended == fullEventPresentationModel.isMarketSuspended && Intrinsics.areEqual(this.betsOneGroup, fullEventPresentationModel.betsOneGroup) && Intrinsics.areEqual(this.broadCastLink, fullEventPresentationModel.broadCastLink);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        List<String> list = this.groups;
        int hashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.generalFields.hashCode()) * 31;
        boolean z = this.isMarketSuspended;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode2 = (((hashCode + i) * 31) + this.betsOneGroup.hashCode()) * 31;
        String str = this.broadCastLink;
        return hashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        List<String> list = this.groups;
        GeneralFields generalFields = this.generalFields;
        boolean z = this.isMarketSuspended;
        List<BetsOneGroup> list2 = this.betsOneGroup;
        String str = this.broadCastLink;
        return "FullEventPresentationModel(groups=" + list + ", generalFields=" + generalFields + ", isMarketSuspended=" + z + ", betsOneGroup=" + list2 + ", broadCastLink=" + str + ")";
    }

    public FullEventPresentationModel(List<String> list, GeneralFields generalFields, boolean z, List<BetsOneGroup> betsOneGroup, String str) {
        Intrinsics.checkNotNullParameter(generalFields, "generalFields");
        Intrinsics.checkNotNullParameter(betsOneGroup, "betsOneGroup");
        this.groups = list;
        this.generalFields = generalFields;
        this.isMarketSuspended = z;
        this.betsOneGroup = betsOneGroup;
        this.broadCastLink = str;
    }

    public final List<String> getGroups() {
        return this.groups;
    }

    public final GeneralFields getGeneralFields() {
        return this.generalFields;
    }

    public final boolean isMarketSuspended() {
        return this.isMarketSuspended;
    }

    public final List<BetsOneGroup> getBetsOneGroup() {
        return this.betsOneGroup;
    }

    public final String getBroadCastLink() {
        return this.broadCastLink;
    }
}

package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0002\u0010\nJ\t\u0010\u0012\u001a\u00020\u0004HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J4\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0004HÖ\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/BetsOneGroup;", "", "()V", "groupName", "", "bottomPadding", "", "betsOneCategory", "", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBetsOneCategory;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getBetsOneCategory", "()Ljava/util/List;", "getBottomPadding", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getGroupName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;)Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/BetsOneGroup;", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetsOneGroup {
    public static final int $stable = 8;
    private final List<FullEventBetsOneCategory> betsOneCategory;
    private final Integer bottomPadding;
    private final String groupName;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BetsOneGroup copy$default(BetsOneGroup betsOneGroup, String str, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = betsOneGroup.groupName;
        }
        if ((i & 2) != 0) {
            num = betsOneGroup.bottomPadding;
        }
        if ((i & 4) != 0) {
            list = betsOneGroup.betsOneCategory;
        }
        return betsOneGroup.copy(str, num, list);
    }

    public final String component1() {
        return this.groupName;
    }

    public final Integer component2() {
        return this.bottomPadding;
    }

    public final List<FullEventBetsOneCategory> component3() {
        return this.betsOneCategory;
    }

    public final BetsOneGroup copy(String groupName, Integer num, List<FullEventBetsOneCategory> betsOneCategory) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(betsOneCategory, "betsOneCategory");
        return new BetsOneGroup(groupName, num, betsOneCategory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BetsOneGroup) {
            BetsOneGroup betsOneGroup = (BetsOneGroup) obj;
            return Intrinsics.areEqual(this.groupName, betsOneGroup.groupName) && Intrinsics.areEqual(this.bottomPadding, betsOneGroup.bottomPadding) && Intrinsics.areEqual(this.betsOneCategory, betsOneGroup.betsOneCategory);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.groupName.hashCode() * 31;
        Integer num = this.bottomPadding;
        return ((hashCode + (num == null ? 0 : num.hashCode())) * 31) + this.betsOneCategory.hashCode();
    }

    public String toString() {
        String str = this.groupName;
        Integer num = this.bottomPadding;
        List<FullEventBetsOneCategory> list = this.betsOneCategory;
        return "BetsOneGroup(groupName=" + str + ", bottomPadding=" + num + ", betsOneCategory=" + list + ")";
    }

    public BetsOneGroup(String groupName, Integer num, List<FullEventBetsOneCategory> betsOneCategory) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(betsOneCategory, "betsOneCategory");
        this.groupName = groupName;
        this.bottomPadding = num;
        this.betsOneCategory = betsOneCategory;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final Integer getBottomPadding() {
        return this.bottomPadding;
    }

    public final List<FullEventBetsOneCategory> getBetsOneCategory() {
        return this.betsOneCategory;
    }

    public BetsOneGroup() {
        this("", null, CollectionsKt.emptyList());
    }
}

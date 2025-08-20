package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import com.softlabs.bet20.GlobalKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchFilter.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\tHÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\t\u0010\u001c\u001a\u00020\fHÆ\u0003JO\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020#HÖ\u0001R\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006$"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilter;", "", "nameData", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", GlobalKt.ARG_DISPLAY_MODE, "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "secondaryFilters", "", "isSelected", "", "isEnable", "type", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "(Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;Ljava/util/List;ZZLcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;)V", "()Z", "getMode", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchMode;", "getNameData", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "getSecondaryFilters", "()Ljava/util/List;", "getType", "()Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFilter {
    public static final int $stable = 8;
    private final boolean isEnable;
    private final boolean isSelected;
    private final PreMatchMode mode;
    private final PreMatchFilterNameData nameData;
    private final List<PreMatchFilter> secondaryFilters;
    private final PreMatchFilterType type;

    public static /* synthetic */ PreMatchFilter copy$default(PreMatchFilter preMatchFilter, PreMatchFilterNameData preMatchFilterNameData, PreMatchMode preMatchMode, List list, boolean z, boolean z2, PreMatchFilterType preMatchFilterType, int i, Object obj) {
        if ((i & 1) != 0) {
            preMatchFilterNameData = preMatchFilter.nameData;
        }
        if ((i & 2) != 0) {
            preMatchMode = preMatchFilter.mode;
        }
        PreMatchMode preMatchMode2 = preMatchMode;
        List<PreMatchFilter> list2 = list;
        if ((i & 4) != 0) {
            list2 = preMatchFilter.secondaryFilters;
        }
        List list3 = list2;
        if ((i & 8) != 0) {
            z = preMatchFilter.isSelected;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = preMatchFilter.isEnable;
        }
        boolean z4 = z2;
        if ((i & 32) != 0) {
            preMatchFilterType = preMatchFilter.type;
        }
        return preMatchFilter.copy(preMatchFilterNameData, preMatchMode2, list3, z3, z4, preMatchFilterType);
    }

    public final PreMatchFilterNameData component1() {
        return this.nameData;
    }

    public final PreMatchMode component2() {
        return this.mode;
    }

    public final List<PreMatchFilter> component3() {
        return this.secondaryFilters;
    }

    public final boolean component4() {
        return this.isSelected;
    }

    public final boolean component5() {
        return this.isEnable;
    }

    public final PreMatchFilterType component6() {
        return this.type;
    }

    public final PreMatchFilter copy(PreMatchFilterNameData nameData, PreMatchMode preMatchMode, List<PreMatchFilter> list, boolean z, boolean z2, PreMatchFilterType type) {
        Intrinsics.checkNotNullParameter(nameData, "nameData");
        Intrinsics.checkNotNullParameter(type, "type");
        return new PreMatchFilter(nameData, preMatchMode, list, z, z2, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreMatchFilter) {
            PreMatchFilter preMatchFilter = (PreMatchFilter) obj;
            return Intrinsics.areEqual(this.nameData, preMatchFilter.nameData) && Intrinsics.areEqual(this.mode, preMatchFilter.mode) && Intrinsics.areEqual(this.secondaryFilters, preMatchFilter.secondaryFilters) && this.isSelected == preMatchFilter.isSelected && this.isEnable == preMatchFilter.isEnable && this.type == preMatchFilter.type;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.nameData.hashCode() * 31;
        PreMatchMode preMatchMode = this.mode;
        int hashCode2 = (hashCode + (preMatchMode == null ? 0 : preMatchMode.hashCode())) * 31;
        List<PreMatchFilter> list = this.secondaryFilters;
        int hashCode3 = (hashCode2 + (list != null ? list.hashCode() : 0)) * 31;
        boolean z = this.isSelected;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode3 + i) * 31;
        boolean z2 = this.isEnable;
        return ((i2 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.type.hashCode();
    }

    public String toString() {
        PreMatchFilterNameData preMatchFilterNameData = this.nameData;
        PreMatchMode preMatchMode = this.mode;
        List<PreMatchFilter> list = this.secondaryFilters;
        boolean z = this.isSelected;
        boolean z2 = this.isEnable;
        PreMatchFilterType preMatchFilterType = this.type;
        return "PreMatchFilter(nameData=" + preMatchFilterNameData + ", mode=" + preMatchMode + ", secondaryFilters=" + list + ", isSelected=" + z + ", isEnable=" + z2 + ", type=" + preMatchFilterType + ")";
    }

    public PreMatchFilter(PreMatchFilterNameData nameData, PreMatchMode preMatchMode, List<PreMatchFilter> list, boolean z, boolean z2, PreMatchFilterType type) {
        Intrinsics.checkNotNullParameter(nameData, "nameData");
        Intrinsics.checkNotNullParameter(type, "type");
        this.nameData = nameData;
        this.mode = preMatchMode;
        this.secondaryFilters = list;
        this.isSelected = z;
        this.isEnable = z2;
        this.type = type;
    }

    public /* synthetic */ PreMatchFilter(PreMatchFilterNameData preMatchFilterNameData, PreMatchMode preMatchMode, List list, boolean z, boolean z2, PreMatchFilterType preMatchFilterType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(preMatchFilterNameData, preMatchMode, (i & 4) != 0 ? null : list, (i & 8) != 0 ? false : z, (i & 16) != 0 ? true : z2, preMatchFilterType);
    }

    public final PreMatchFilterNameData getNameData() {
        return this.nameData;
    }

    public final PreMatchMode getMode() {
        return this.mode;
    }

    public final List<PreMatchFilter> getSecondaryFilters() {
        return this.secondaryFilters;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final boolean isEnable() {
        return this.isEnable;
    }

    public final PreMatchFilterType getType() {
        return this.type;
    }
}

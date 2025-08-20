package com.softlabs.bet20.architecture.features.preMatch.data.models.filters;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PreMatchFilter.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0002\u0010\nJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\bHÆ\u0003JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "", "id", "", "resId", "", "calendarKey", "showFire", "", "showCup", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZ)V", "getCalendarKey", "()Ljava/lang/String;", "getId", "getResId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getShowCup", "()Z", "getShowFire", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;ZZ)Lcom/softlabs/bet20/architecture/features/preMatch/data/models/filters/PreMatchFilterNameData;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PreMatchFilterNameData {
    public static final int $stable = 0;
    private final String calendarKey;
    private final String id;
    private final Integer resId;
    private final boolean showCup;
    private final boolean showFire;

    public static /* synthetic */ PreMatchFilterNameData copy$default(PreMatchFilterNameData preMatchFilterNameData, String str, Integer num, String str2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = preMatchFilterNameData.id;
        }
        if ((i & 2) != 0) {
            num = preMatchFilterNameData.resId;
        }
        Integer num2 = num;
        if ((i & 4) != 0) {
            str2 = preMatchFilterNameData.calendarKey;
        }
        String str3 = str2;
        if ((i & 8) != 0) {
            z = preMatchFilterNameData.showFire;
        }
        boolean z3 = z;
        if ((i & 16) != 0) {
            z2 = preMatchFilterNameData.showCup;
        }
        return preMatchFilterNameData.copy(str, num2, str3, z3, z2);
    }

    public final String component1() {
        return this.id;
    }

    public final Integer component2() {
        return this.resId;
    }

    public final String component3() {
        return this.calendarKey;
    }

    public final boolean component4() {
        return this.showFire;
    }

    public final boolean component5() {
        return this.showCup;
    }

    public final PreMatchFilterNameData copy(String id, Integer num, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new PreMatchFilterNameData(id, num, str, z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreMatchFilterNameData) {
            PreMatchFilterNameData preMatchFilterNameData = (PreMatchFilterNameData) obj;
            return Intrinsics.areEqual(this.id, preMatchFilterNameData.id) && Intrinsics.areEqual(this.resId, preMatchFilterNameData.resId) && Intrinsics.areEqual(this.calendarKey, preMatchFilterNameData.calendarKey) && this.showFire == preMatchFilterNameData.showFire && this.showCup == preMatchFilterNameData.showCup;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        Integer num = this.resId;
        int hashCode2 = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.calendarKey;
        int hashCode3 = (hashCode2 + (str != null ? str.hashCode() : 0)) * 31;
        boolean z = this.showFire;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode3 + i) * 31;
        boolean z2 = this.showCup;
        return i2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        String str = this.id;
        Integer num = this.resId;
        String str2 = this.calendarKey;
        boolean z = this.showFire;
        boolean z2 = this.showCup;
        return "PreMatchFilterNameData(id=" + str + ", resId=" + num + ", calendarKey=" + str2 + ", showFire=" + z + ", showCup=" + z2 + ")";
    }

    public PreMatchFilterNameData(String id, Integer num, String str, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.resId = num;
        this.calendarKey = str;
        this.showFire = z;
        this.showCup = z2;
    }

    public /* synthetic */ PreMatchFilterNameData(String str, Integer num, String str2, boolean z, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : str2, (i & 8) != 0 ? false : z, (i & 16) != 0 ? false : z2);
    }

    public final String getId() {
        return this.id;
    }

    public final Integer getResId() {
        return this.resId;
    }

    public final String getCalendarKey() {
        return this.calendarKey;
    }

    public final boolean getShowFire() {
        return this.showFire;
    }

    public final boolean getShowCup() {
        return this.showCup;
    }
}

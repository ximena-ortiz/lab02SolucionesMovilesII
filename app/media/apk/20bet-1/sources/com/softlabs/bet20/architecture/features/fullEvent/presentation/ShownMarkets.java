package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\u001d\u0010\"\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fHÆ\u0003Ju\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fHÆ\u0001J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020\u0006HÖ\u0001J\t\u0010(\u001a\u00020\bHÖ\u0001R%\u0010\u000b\u001a\u0016\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u001aR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014¨\u0006)"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ShownMarkets;", "", "isNeedAnimation", "", "isMarketsShown", "image", "", "groupName", "", "categoryTitle", "tabName", "animateMarkets", "Lkotlin/Function2;", "", "clearMarkets", "Lkotlin/Function0;", "(ZZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;)V", "getAnimateMarkets", "()Lkotlin/jvm/functions/Function2;", "getCategoryTitle", "()Ljava/lang/String;", "getClearMarkets", "()Lkotlin/jvm/functions/Function0;", "getGroupName", "getImage", "()I", "()Z", "getTabName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShownMarkets {
    public static final int $stable = 0;
    private final Function2<String, String, Unit> animateMarkets;
    private final String categoryTitle;
    private final Function0<Unit> clearMarkets;
    private final String groupName;
    private final int image;
    private final boolean isMarketsShown;
    private final boolean isNeedAnimation;
    private final String tabName;

    public final boolean component1() {
        return this.isNeedAnimation;
    }

    public final boolean component2() {
        return this.isMarketsShown;
    }

    public final int component3() {
        return this.image;
    }

    public final String component4() {
        return this.groupName;
    }

    public final String component5() {
        return this.categoryTitle;
    }

    public final String component6() {
        return this.tabName;
    }

    public final Function2<String, String, Unit> component7() {
        return this.animateMarkets;
    }

    public final Function0<Unit> component8() {
        return this.clearMarkets;
    }

    public final ShownMarkets copy(boolean z, boolean z2, int i, String groupName, String categoryTitle, String tabName, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        return new ShownMarkets(z, z2, i, groupName, categoryTitle, tabName, function2, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShownMarkets) {
            ShownMarkets shownMarkets = (ShownMarkets) obj;
            return this.isNeedAnimation == shownMarkets.isNeedAnimation && this.isMarketsShown == shownMarkets.isMarketsShown && this.image == shownMarkets.image && Intrinsics.areEqual(this.groupName, shownMarkets.groupName) && Intrinsics.areEqual(this.categoryTitle, shownMarkets.categoryTitle) && Intrinsics.areEqual(this.tabName, shownMarkets.tabName) && Intrinsics.areEqual(this.animateMarkets, shownMarkets.animateMarkets) && Intrinsics.areEqual(this.clearMarkets, shownMarkets.clearMarkets);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    public int hashCode() {
        boolean z = this.isNeedAnimation;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isMarketsShown;
        int hashCode = (((((((((i + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.image) * 31) + this.groupName.hashCode()) * 31) + this.categoryTitle.hashCode()) * 31) + this.tabName.hashCode()) * 31;
        Function2<String, String, Unit> function2 = this.animateMarkets;
        int hashCode2 = (hashCode + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<Unit> function0 = this.clearMarkets;
        return hashCode2 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.isNeedAnimation;
        boolean z2 = this.isMarketsShown;
        int i = this.image;
        String str = this.groupName;
        String str2 = this.categoryTitle;
        String str3 = this.tabName;
        Function2<String, String, Unit> function2 = this.animateMarkets;
        Function0<Unit> function0 = this.clearMarkets;
        return "ShownMarkets(isNeedAnimation=" + z + ", isMarketsShown=" + z2 + ", image=" + i + ", groupName=" + str + ", categoryTitle=" + str2 + ", tabName=" + str3 + ", animateMarkets=" + function2 + ", clearMarkets=" + function0 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShownMarkets(boolean z, boolean z2, int i, String groupName, String categoryTitle, String tabName, Function2<? super String, ? super String, Unit> function2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        this.isNeedAnimation = z;
        this.isMarketsShown = z2;
        this.image = i;
        this.groupName = groupName;
        this.categoryTitle = categoryTitle;
        this.tabName = tabName;
        this.animateMarkets = function2;
        this.clearMarkets = function0;
    }

    public /* synthetic */ ShownMarkets(boolean z, boolean z2, int i, String str, String str2, String str3, Function2 function2, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, z2, i, str, str2, str3, function2, function0);
    }

    public final boolean isNeedAnimation() {
        return this.isNeedAnimation;
    }

    public final boolean isMarketsShown() {
        return this.isMarketsShown;
    }

    public final int getImage() {
        return this.image;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final String getTabName() {
        return this.tabName;
    }

    public final Function2<String, String, Unit> getAnimateMarkets() {
        return this.animateMarkets;
    }

    public final Function0<Unit> getClearMarkets() {
        return this.clearMarkets;
    }
}

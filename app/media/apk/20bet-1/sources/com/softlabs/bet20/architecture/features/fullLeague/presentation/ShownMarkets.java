package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.R;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002BY\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0016\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\u0002\u0010\u0010J\t\u0010\u001b\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0004HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\tHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J\u0019\u0010 \u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fHÆ\u0003Ji\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0018\b\u0002\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000fHÆ\u0001J\u0013\u0010#\u001a\u00020\u00042\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020\tHÖ\u0001R!\u0010\u000b\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\t\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0019R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0019R\u0013\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0014¨\u0006'"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ShownMarkets;", "", "()V", "isNeedAnimation", "", "isMarketsShown", "image", "", "categoryTitle", "", "marketSpecifiers", "animateMarkets", "Lkotlin/Function1;", "", "clearMarkets", "Lkotlin/Function0;", "(ZZILjava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "getAnimateMarkets", "()Lkotlin/jvm/functions/Function1;", "getCategoryTitle", "()Ljava/lang/String;", "getClearMarkets", "()Lkotlin/jvm/functions/Function0;", "getImage", "()I", "()Z", "getMarketSpecifiers", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShownMarkets {
    public static final int $stable = 0;
    private final Function1<String, Unit> animateMarkets;
    private final String categoryTitle;
    private final Function0<Unit> clearMarkets;
    private final int image;
    private final boolean isMarketsShown;
    private final boolean isNeedAnimation;
    private final String marketSpecifiers;

    public static /* synthetic */ ShownMarkets copy$default(ShownMarkets shownMarkets, boolean z, boolean z2, int i, String str, String str2, Function1 function1, Function0 function0, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            z = shownMarkets.isNeedAnimation;
        }
        if ((i2 & 2) != 0) {
            z2 = shownMarkets.isMarketsShown;
        }
        boolean z3 = z2;
        if ((i2 & 4) != 0) {
            i = shownMarkets.image;
        }
        int i3 = i;
        if ((i2 & 8) != 0) {
            str = shownMarkets.categoryTitle;
        }
        String str3 = str;
        if ((i2 & 16) != 0) {
            str2 = shownMarkets.marketSpecifiers;
        }
        String str4 = str2;
        Function1<String, Unit> function12 = function1;
        if ((i2 & 32) != 0) {
            function12 = shownMarkets.animateMarkets;
        }
        Function1 function13 = function12;
        Function0<Unit> function02 = function0;
        if ((i2 & 64) != 0) {
            function02 = shownMarkets.clearMarkets;
        }
        return shownMarkets.copy(z, z3, i3, str3, str4, function13, function02);
    }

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
        return this.categoryTitle;
    }

    public final String component5() {
        return this.marketSpecifiers;
    }

    public final Function1<String, Unit> component6() {
        return this.animateMarkets;
    }

    public final Function0<Unit> component7() {
        return this.clearMarkets;
    }

    public final ShownMarkets copy(boolean z, boolean z2, int i, String categoryTitle, String str, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        return new ShownMarkets(z, z2, i, categoryTitle, str, function1, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ShownMarkets) {
            ShownMarkets shownMarkets = (ShownMarkets) obj;
            return this.isNeedAnimation == shownMarkets.isNeedAnimation && this.isMarketsShown == shownMarkets.isMarketsShown && this.image == shownMarkets.image && Intrinsics.areEqual(this.categoryTitle, shownMarkets.categoryTitle) && Intrinsics.areEqual(this.marketSpecifiers, shownMarkets.marketSpecifiers) && Intrinsics.areEqual(this.animateMarkets, shownMarkets.animateMarkets) && Intrinsics.areEqual(this.clearMarkets, shownMarkets.clearMarkets);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean z = this.isNeedAnimation;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int i = r0 * 31;
        boolean z2 = this.isMarketsShown;
        int hashCode = (((((i + (z2 ? 1 : z2 ? 1 : 0)) * 31) + this.image) * 31) + this.categoryTitle.hashCode()) * 31;
        String str = this.marketSpecifiers;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Function1<String, Unit> function1 = this.animateMarkets;
        int hashCode3 = (hashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.clearMarkets;
        return hashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.isNeedAnimation;
        boolean z2 = this.isMarketsShown;
        int i = this.image;
        String str = this.categoryTitle;
        String str2 = this.marketSpecifiers;
        Function1<String, Unit> function1 = this.animateMarkets;
        Function0<Unit> function0 = this.clearMarkets;
        return "ShownMarkets(isNeedAnimation=" + z + ", isMarketsShown=" + z2 + ", image=" + i + ", categoryTitle=" + str + ", marketSpecifiers=" + str2 + ", animateMarkets=" + function1 + ", clearMarkets=" + function0 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShownMarkets(boolean z, boolean z2, int i, String categoryTitle, String str, Function1<? super String, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(categoryTitle, "categoryTitle");
        this.isNeedAnimation = z;
        this.isMarketsShown = z2;
        this.image = i;
        this.categoryTitle = categoryTitle;
        this.marketSpecifiers = str;
        this.animateMarkets = function1;
        this.clearMarkets = function0;
    }

    public /* synthetic */ ShownMarkets(boolean z, boolean z2, int i, String str, String str2, Function1 function1, Function0 function0, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? false : z, z2, i, str, str2, function1, function0);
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

    public final String getCategoryTitle() {
        return this.categoryTitle;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final Function1<String, Unit> getAnimateMarkets() {
        return this.animateMarkets;
    }

    public final Function0<Unit> getClearMarkets() {
        return this.clearMarkets;
    }

    public ShownMarkets() {
        this(false, false, R.drawable.ic_plus_full_event, "", "", null, null);
    }
}

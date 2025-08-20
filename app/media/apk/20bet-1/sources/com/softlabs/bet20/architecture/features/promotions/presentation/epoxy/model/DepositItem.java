package com.softlabs.bet20.architecture.features.promotions.presentation.epoxy.model;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionEpoxyModel.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J+\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/presentation/epoxy/model/DepositItem;", "", "promocode", "", "action", "Lkotlin/Function1;", "", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "getAction", "()Lkotlin/jvm/functions/Function1;", "getPromocode", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DepositItem {
    public static final int $stable = 0;
    private final Function1<String, Unit> action;
    private final String promocode;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DepositItem copy$default(DepositItem depositItem, String str, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            str = depositItem.promocode;
        }
        if ((i & 2) != 0) {
            function1 = depositItem.action;
        }
        return depositItem.copy(str, function1);
    }

    public final String component1() {
        return this.promocode;
    }

    public final Function1<String, Unit> component2() {
        return this.action;
    }

    public final DepositItem copy(String promocode, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(promocode, "promocode");
        return new DepositItem(promocode, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DepositItem) {
            DepositItem depositItem = (DepositItem) obj;
            return Intrinsics.areEqual(this.promocode, depositItem.promocode) && Intrinsics.areEqual(this.action, depositItem.action);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.promocode.hashCode() * 31;
        Function1<String, Unit> function1 = this.action;
        return hashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public String toString() {
        String str = this.promocode;
        Function1<String, Unit> function1 = this.action;
        return "DepositItem(promocode=" + str + ", action=" + function1 + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DepositItem(String promocode, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(promocode, "promocode");
        this.promocode = promocode;
        this.action = function1;
    }

    public /* synthetic */ DepositItem(String str, Function1 function1, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : function1);
    }

    public final String getPromocode() {
        return this.promocode;
    }

    public final Function1<String, Unit> getAction() {
        return this.action;
    }
}

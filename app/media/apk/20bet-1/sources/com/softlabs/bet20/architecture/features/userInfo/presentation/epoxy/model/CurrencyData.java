package com.softlabs.bet20.architecture.features.userInfo.presentation.epoxy.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.network.model.response.common.Currency;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CurrencyEpoxyModel.kt */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\u0017\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\tHÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\tHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/userInfo/presentation/epoxy/model/CurrencyData;", "", "currency", "Lcom/softlabs/network/model/response/common/Currency;", "action", "Lkotlin/Function1;", "", "", FirebaseAnalytics.Param.INDEX, "", "(Lcom/softlabs/network/model/response/common/Currency;Lkotlin/jvm/functions/Function1;I)V", "getAction", "()Lkotlin/jvm/functions/Function1;", "getCurrency", "()Lcom/softlabs/network/model/response/common/Currency;", "getIndex", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrencyData {
    public static final int $stable = 8;
    private final Function1<String, Unit> action;
    private final Currency currency;
    private final int index;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CurrencyData copy$default(CurrencyData currencyData, Currency currency, Function1 function1, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            currency = currencyData.currency;
        }
        if ((i2 & 2) != 0) {
            function1 = currencyData.action;
        }
        if ((i2 & 4) != 0) {
            i = currencyData.index;
        }
        return currencyData.copy(currency, function1, i);
    }

    public final Currency component1() {
        return this.currency;
    }

    public final Function1<String, Unit> component2() {
        return this.action;
    }

    public final int component3() {
        return this.index;
    }

    public final CurrencyData copy(Currency currency, Function1<? super String, Unit> function1, int i) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new CurrencyData(currency, function1, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CurrencyData) {
            CurrencyData currencyData = (CurrencyData) obj;
            return Intrinsics.areEqual(this.currency, currencyData.currency) && Intrinsics.areEqual(this.action, currencyData.action) && this.index == currencyData.index;
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.currency.hashCode() * 31;
        Function1<String, Unit> function1 = this.action;
        return ((hashCode + (function1 == null ? 0 : function1.hashCode())) * 31) + this.index;
    }

    public String toString() {
        Currency currency = this.currency;
        Function1<String, Unit> function1 = this.action;
        int i = this.index;
        return "CurrencyData(currency=" + currency + ", action=" + function1 + ", index=" + i + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CurrencyData(Currency currency, Function1<? super String, Unit> function1, int i) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.action = function1;
        this.index = i;
    }

    public /* synthetic */ CurrencyData(Currency currency, Function1 function1, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(currency, (i2 & 2) != 0 ? null : function1, i);
    }

    public final Currency getCurrency() {
        return this.currency;
    }

    public final Function1<String, Unit> getAction() {
        return this.action;
    }

    public final int getIndex() {
        return this.index;
    }
}

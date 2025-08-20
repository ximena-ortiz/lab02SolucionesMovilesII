package com.softlabs.network.model.response.exchange;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ExchangeDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/softlabs/network/model/response/exchange/ExchangeDataModel;", "", "amount", "", "currency", "", "exchangedPoints", "(DLjava/lang/String;D)V", "getAmount", "()D", "getCurrency", "()Ljava/lang/String;", "getExchangedPoints", "setExchangedPoints", "(D)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ExchangeDataModel {
    @SerializedName("amount")
    private final double amount;
    @SerializedName("currency")
    private final String currency;
    @SerializedName("exchangedPoints")
    private double exchangedPoints;

    public static /* synthetic */ ExchangeDataModel copy$default(ExchangeDataModel exchangeDataModel, double d, String str, double d2, int i, Object obj) {
        if ((i & 1) != 0) {
            d = exchangeDataModel.amount;
        }
        double d3 = d;
        if ((i & 2) != 0) {
            str = exchangeDataModel.currency;
        }
        String str2 = str;
        if ((i & 4) != 0) {
            d2 = exchangeDataModel.exchangedPoints;
        }
        return exchangeDataModel.copy(d3, str2, d2);
    }

    public final double component1() {
        return this.amount;
    }

    public final String component2() {
        return this.currency;
    }

    public final double component3() {
        return this.exchangedPoints;
    }

    public final ExchangeDataModel copy(double d, String currency, double d2) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new ExchangeDataModel(d, currency, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ExchangeDataModel) {
            ExchangeDataModel exchangeDataModel = (ExchangeDataModel) obj;
            return Double.compare(this.amount, exchangeDataModel.amount) == 0 && Intrinsics.areEqual(this.currency, exchangeDataModel.currency) && Double.compare(this.exchangedPoints, exchangeDataModel.exchangedPoints) == 0;
        }
        return false;
    }

    public int hashCode() {
        return (((EventListDomainData$$ExternalSyntheticBackport0.m(this.amount) * 31) + this.currency.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.exchangedPoints);
    }

    public String toString() {
        double d = this.amount;
        String str = this.currency;
        double d2 = this.exchangedPoints;
        return "ExchangeDataModel(amount=" + d + ", currency=" + str + ", exchangedPoints=" + d2 + ")";
    }

    public ExchangeDataModel(double d, String currency, double d2) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.amount = d;
        this.currency = currency;
        this.exchangedPoints = d2;
    }

    public final double getAmount() {
        return this.amount;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final double getExchangedPoints() {
        return this.exchangedPoints;
    }

    public final void setExchangedPoints(double d) {
        this.exchangedPoints = d;
    }
}

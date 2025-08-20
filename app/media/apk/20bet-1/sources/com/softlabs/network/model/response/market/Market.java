package com.softlabs.network.model.response.market;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Market.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b+\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0014J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u000b\u0010*\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u0010,\u001a\u00020\u0005HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u00100\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bHÆ\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u00102\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010\u001cJ\u0010\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u009e\u0001\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u000f2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\u0005HÖ\u0001J\t\u00109\u001a\u00020\bHÖ\u0001R\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b\u000e\u0010\u001cR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0018R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001d\u001a\u0004\b%\u0010\u001cR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0016R\u001a\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b'\u0010\u0018¨\u0006:"}, d2 = {"Lcom/softlabs/network/model/response/market/Market;", "", "id", "", "type", "", "status", "specifiers", "", "extendedSpecifiers", "outcomes", "", "Lcom/softlabs/network/model/response/market/Outcome;", "favourite", "isVariant", "", "product", "variant", "variantVendorId", "vendorMarketId", "(JIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)V", "getExtendedSpecifiers", "()Ljava/lang/String;", "getFavourite", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "()J", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getOutcomes", "()Ljava/util/List;", "getProduct", "getSpecifiers", "getStatus", "()I", "getType", "getVariant", "getVariantVendorId", "getVendorMarketId", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(JIILjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Integer;)Lcom/softlabs/network/model/response/market/Market;", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Market {
    @SerializedName("extendedSpecifiers")
    private final String extendedSpecifiers;
    @SerializedName("favourite")
    private final Integer favourite;
    @SerializedName("id")
    private final long id;
    @SerializedName("isVariant")
    private final Boolean isVariant;
    @SerializedName("outcomes")
    private final List<Outcome> outcomes;
    @SerializedName("product")
    private final Integer product;
    @SerializedName("specifiers")
    private final String specifiers;
    @SerializedName("status")
    private final int status;
    @SerializedName("type")
    private final int type;
    @SerializedName("variant")
    private final Boolean variant;
    @SerializedName("variantVendorId")
    private final String variantVendorId;
    @SerializedName("vendorMarketId")
    private final Integer vendorMarketId;

    public final long component1() {
        return this.id;
    }

    public final Boolean component10() {
        return this.variant;
    }

    public final String component11() {
        return this.variantVendorId;
    }

    public final Integer component12() {
        return this.vendorMarketId;
    }

    public final int component2() {
        return this.type;
    }

    public final int component3() {
        return this.status;
    }

    public final String component4() {
        return this.specifiers;
    }

    public final String component5() {
        return this.extendedSpecifiers;
    }

    public final List<Outcome> component6() {
        return this.outcomes;
    }

    public final Integer component7() {
        return this.favourite;
    }

    public final Boolean component8() {
        return this.isVariant;
    }

    public final Integer component9() {
        return this.product;
    }

    public final Market copy(long j, int i, int i2, String str, String str2, List<Outcome> list, Integer num, Boolean bool, Integer num2, Boolean bool2, String str3, Integer num3) {
        return new Market(j, i, i2, str, str2, list, num, bool, num2, bool2, str3, num3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Market) {
            Market market = (Market) obj;
            return this.id == market.id && this.type == market.type && this.status == market.status && Intrinsics.areEqual(this.specifiers, market.specifiers) && Intrinsics.areEqual(this.extendedSpecifiers, market.extendedSpecifiers) && Intrinsics.areEqual(this.outcomes, market.outcomes) && Intrinsics.areEqual(this.favourite, market.favourite) && Intrinsics.areEqual(this.isVariant, market.isVariant) && Intrinsics.areEqual(this.product, market.product) && Intrinsics.areEqual(this.variant, market.variant) && Intrinsics.areEqual(this.variantVendorId, market.variantVendorId) && Intrinsics.areEqual(this.vendorMarketId, market.vendorMarketId);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.type) * 31) + this.status) * 31;
        String str = this.specifiers;
        int hashCode = (m + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.extendedSpecifiers;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Outcome> list = this.outcomes;
        int hashCode3 = (hashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.favourite;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.isVariant;
        int hashCode5 = (hashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num2 = this.product;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool2 = this.variant;
        int hashCode7 = (hashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str3 = this.variantVendorId;
        int hashCode8 = (hashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.vendorMarketId;
        return hashCode8 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        int i = this.type;
        int i2 = this.status;
        String str = this.specifiers;
        String str2 = this.extendedSpecifiers;
        List<Outcome> list = this.outcomes;
        Integer num = this.favourite;
        Boolean bool = this.isVariant;
        Integer num2 = this.product;
        Boolean bool2 = this.variant;
        String str3 = this.variantVendorId;
        Integer num3 = this.vendorMarketId;
        return "Market(id=" + j + ", type=" + i + ", status=" + i2 + ", specifiers=" + str + ", extendedSpecifiers=" + str2 + ", outcomes=" + list + ", favourite=" + num + ", isVariant=" + bool + ", product=" + num2 + ", variant=" + bool2 + ", variantVendorId=" + str3 + ", vendorMarketId=" + num3 + ")";
    }

    public Market(long j, int i, int i2, String str, String str2, List<Outcome> list, Integer num, Boolean bool, Integer num2, Boolean bool2, String str3, Integer num3) {
        this.id = j;
        this.type = i;
        this.status = i2;
        this.specifiers = str;
        this.extendedSpecifiers = str2;
        this.outcomes = list;
        this.favourite = num;
        this.isVariant = bool;
        this.product = num2;
        this.variant = bool2;
        this.variantVendorId = str3;
        this.vendorMarketId = num3;
    }

    public final long getId() {
        return this.id;
    }

    public final int getType() {
        return this.type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getSpecifiers() {
        return this.specifiers;
    }

    public final String getExtendedSpecifiers() {
        return this.extendedSpecifiers;
    }

    public final List<Outcome> getOutcomes() {
        return this.outcomes;
    }

    public final Integer getFavourite() {
        return this.favourite;
    }

    public final Boolean isVariant() {
        return this.isVariant;
    }

    public final Integer getProduct() {
        return this.product;
    }

    public final Boolean getVariant() {
        return this.variant;
    }

    public final String getVariantVendorId() {
        return this.variantVendorId;
    }

    public final Integer getVendorMarketId() {
        return this.vendorMarketId;
    }
}

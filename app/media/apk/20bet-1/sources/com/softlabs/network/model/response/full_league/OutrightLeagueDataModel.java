package com.softlabs.network.model.response.full_league;

import com.google.gson.annotations.SerializedName;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeagueDataModel.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b \b\u0086\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0002\u0010\u0012J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0007HÆ\u0003J\t\u0010&\u001a\u00020\u0007HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\fHÆ\u0003J\t\u0010*\u001a\u00020\u0007HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0001HÆ\u0003Jy\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u00072\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00012\u0010\b\u0002\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001J\u0013\u0010-\u001a\u00020\u00032\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\u0007HÖ\u0001J\t\u00100\u001a\u00020\fHÖ\u0001R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0019R\u0019\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0016R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0016¨\u00061"}, d2 = {"Lcom/softlabs/network/model/response/full_league/OutrightLeagueDataModel;", "", "isVariant", "", "id", "", "product", "", "vendorMarketId", "type", "status", "specifiers", "", "favourite", "extendedSpecifiers", "outcomes", "", "Lcom/softlabs/network/model/response/full_league/OutrightOutcome;", "(ZJIIIILjava/lang/String;ILjava/lang/Object;Ljava/util/List;)V", "getExtendedSpecifiers", "()Ljava/lang/Object;", "getFavourite", "()I", "getId", "()J", "()Z", "getOutcomes", "()Ljava/util/List;", "getProduct", "getSpecifiers", "()Ljava/lang/String;", "getStatus", "getType", "getVendorMarketId", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightLeagueDataModel {
    private final Object extendedSpecifiers;
    private final int favourite;
    private final long id;
    @SerializedName("variant")
    private final boolean isVariant;
    private final List<OutrightOutcome> outcomes;
    private final int product;
    private final String specifiers;
    private final int status;
    private final int type;
    private final int vendorMarketId;

    public final boolean component1() {
        return this.isVariant;
    }

    public final List<OutrightOutcome> component10() {
        return this.outcomes;
    }

    public final long component2() {
        return this.id;
    }

    public final int component3() {
        return this.product;
    }

    public final int component4() {
        return this.vendorMarketId;
    }

    public final int component5() {
        return this.type;
    }

    public final int component6() {
        return this.status;
    }

    public final String component7() {
        return this.specifiers;
    }

    public final int component8() {
        return this.favourite;
    }

    public final Object component9() {
        return this.extendedSpecifiers;
    }

    public final OutrightLeagueDataModel copy(boolean z, long j, int i, int i2, int i3, int i4, String str, int i5, Object obj, List<OutrightOutcome> list) {
        return new OutrightLeagueDataModel(z, j, i, i2, i3, i4, str, i5, obj, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightLeagueDataModel) {
            OutrightLeagueDataModel outrightLeagueDataModel = (OutrightLeagueDataModel) obj;
            return this.isVariant == outrightLeagueDataModel.isVariant && this.id == outrightLeagueDataModel.id && this.product == outrightLeagueDataModel.product && this.vendorMarketId == outrightLeagueDataModel.vendorMarketId && this.type == outrightLeagueDataModel.type && this.status == outrightLeagueDataModel.status && Intrinsics.areEqual(this.specifiers, outrightLeagueDataModel.specifiers) && this.favourite == outrightLeagueDataModel.favourite && Intrinsics.areEqual(this.extendedSpecifiers, outrightLeagueDataModel.extendedSpecifiers) && Intrinsics.areEqual(this.outcomes, outrightLeagueDataModel.outcomes);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    public int hashCode() {
        boolean z = this.isVariant;
        ?? r0 = z;
        if (z) {
            r0 = 1;
        }
        int m = ((((((((((r0 * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.id)) * 31) + this.product) * 31) + this.vendorMarketId) * 31) + this.type) * 31) + this.status) * 31;
        String str = this.specifiers;
        int hashCode = (((m + (str == null ? 0 : str.hashCode())) * 31) + this.favourite) * 31;
        Object obj = this.extendedSpecifiers;
        int hashCode2 = (hashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        List<OutrightOutcome> list = this.outcomes;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        boolean z = this.isVariant;
        long j = this.id;
        int i = this.product;
        int i2 = this.vendorMarketId;
        int i3 = this.type;
        int i4 = this.status;
        String str = this.specifiers;
        int i5 = this.favourite;
        Object obj = this.extendedSpecifiers;
        List<OutrightOutcome> list = this.outcomes;
        return "OutrightLeagueDataModel(isVariant=" + z + ", id=" + j + ", product=" + i + ", vendorMarketId=" + i2 + ", type=" + i3 + ", status=" + i4 + ", specifiers=" + str + ", favourite=" + i5 + ", extendedSpecifiers=" + obj + ", outcomes=" + list + ")";
    }

    public OutrightLeagueDataModel(boolean z, long j, int i, int i2, int i3, int i4, String str, int i5, Object obj, List<OutrightOutcome> list) {
        this.isVariant = z;
        this.id = j;
        this.product = i;
        this.vendorMarketId = i2;
        this.type = i3;
        this.status = i4;
        this.specifiers = str;
        this.favourite = i5;
        this.extendedSpecifiers = obj;
        this.outcomes = list;
    }

    public /* synthetic */ OutrightLeagueDataModel(boolean z, long j, int i, int i2, int i3, int i4, String str, int i5, Object obj, List list, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this((i6 & 1) != 0 ? false : z, j, i, i2, i3, i4, str, i5, obj, list);
    }

    public final boolean isVariant() {
        return this.isVariant;
    }

    public final long getId() {
        return this.id;
    }

    public final int getProduct() {
        return this.product;
    }

    public final int getVendorMarketId() {
        return this.vendorMarketId;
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

    public final int getFavourite() {
        return this.favourite;
    }

    public final Object getExtendedSpecifiers() {
        return this.extendedSpecifiers;
    }

    public final List<OutrightOutcome> getOutcomes() {
        return this.outcomes;
    }
}

package com.softlabs.bet20.architecture.features.promotions.domain.models;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.network.model.response.promotions.MobileImageData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionsDomainData.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003Jg\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006("}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsDomainData;", "", "id", "", "mobileImageData", "Lcom/softlabs/network/model/response/promotions/MobileImageData;", GlobalKt.ARG_TITLE, "typeData", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionTypeData;", "bonusId", "landing", "description", "externalLink", "(Ljava/lang/String;Lcom/softlabs/network/model/response/promotions/MobileImageData;Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionTypeData;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBonusId", "()Ljava/lang/String;", "getDescription", "getExternalLink", "getId", "getLanding", "getMobileImageData", "()Lcom/softlabs/network/model/response/promotions/MobileImageData;", "getTitle", "getTypeData", "()Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionTypeData;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionsDomainData {
    public static final int $stable = 8;
    private final String bonusId;
    private final String description;
    private final String externalLink;
    private final String id;
    private final String landing;
    private final MobileImageData mobileImageData;
    private final String title;
    private final PromotionTypeData typeData;

    public final String component1() {
        return this.id;
    }

    public final MobileImageData component2() {
        return this.mobileImageData;
    }

    public final String component3() {
        return this.title;
    }

    public final PromotionTypeData component4() {
        return this.typeData;
    }

    public final String component5() {
        return this.bonusId;
    }

    public final String component6() {
        return this.landing;
    }

    public final String component7() {
        return this.description;
    }

    public final String component8() {
        return this.externalLink;
    }

    public final PromotionsDomainData copy(String id, MobileImageData mobileImageData, String str, PromotionTypeData promotionTypeData, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(id, "id");
        return new PromotionsDomainData(id, mobileImageData, str, promotionTypeData, str2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionsDomainData) {
            PromotionsDomainData promotionsDomainData = (PromotionsDomainData) obj;
            return Intrinsics.areEqual(this.id, promotionsDomainData.id) && Intrinsics.areEqual(this.mobileImageData, promotionsDomainData.mobileImageData) && Intrinsics.areEqual(this.title, promotionsDomainData.title) && Intrinsics.areEqual(this.typeData, promotionsDomainData.typeData) && Intrinsics.areEqual(this.bonusId, promotionsDomainData.bonusId) && Intrinsics.areEqual(this.landing, promotionsDomainData.landing) && Intrinsics.areEqual(this.description, promotionsDomainData.description) && Intrinsics.areEqual(this.externalLink, promotionsDomainData.externalLink);
        }
        return false;
    }

    public int hashCode() {
        int hashCode = this.id.hashCode() * 31;
        MobileImageData mobileImageData = this.mobileImageData;
        int hashCode2 = (hashCode + (mobileImageData == null ? 0 : mobileImageData.hashCode())) * 31;
        String str = this.title;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        PromotionTypeData promotionTypeData = this.typeData;
        int hashCode4 = (hashCode3 + (promotionTypeData == null ? 0 : promotionTypeData.hashCode())) * 31;
        String str2 = this.bonusId;
        int hashCode5 = (hashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.landing;
        int hashCode6 = (hashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.externalLink;
        return hashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        String str = this.id;
        MobileImageData mobileImageData = this.mobileImageData;
        String str2 = this.title;
        PromotionTypeData promotionTypeData = this.typeData;
        String str3 = this.bonusId;
        String str4 = this.landing;
        String str5 = this.description;
        String str6 = this.externalLink;
        return "PromotionsDomainData(id=" + str + ", mobileImageData=" + mobileImageData + ", title=" + str2 + ", typeData=" + promotionTypeData + ", bonusId=" + str3 + ", landing=" + str4 + ", description=" + str5 + ", externalLink=" + str6 + ")";
    }

    public PromotionsDomainData(String id, MobileImageData mobileImageData, String str, PromotionTypeData promotionTypeData, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.id = id;
        this.mobileImageData = mobileImageData;
        this.title = str;
        this.typeData = promotionTypeData;
        this.bonusId = str2;
        this.landing = str3;
        this.description = str4;
        this.externalLink = str5;
    }

    public final String getId() {
        return this.id;
    }

    public final MobileImageData getMobileImageData() {
        return this.mobileImageData;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PromotionTypeData getTypeData() {
        return this.typeData;
    }

    public final String getBonusId() {
        return this.bonusId;
    }

    public final String getLanding() {
        return this.landing;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getExternalLink() {
        return this.externalLink;
    }
}

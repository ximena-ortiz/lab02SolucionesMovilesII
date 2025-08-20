package com.softlabs.network.model.response.promotions;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.core.domain.enums.PromotionsType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromotionData.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0097\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\u000b\u0010.\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u0010\u00100\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010'J\u000b\u00101\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u00104\u001a\u00020\u0015HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u00109\u001a\u00020\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0004HÆ\u0003J¾\u0001\u0010=\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001¢\u0006\u0002\u0010>J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020\tHÖ\u0001J\t\u0010C\u001a\u00020\u0004HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0018R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0004¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001aR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0001¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u0018R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u0006D"}, d2 = {"Lcom/softlabs/network/model/response/promotions/PromotionData;", "", "backgroundImageData", "bonusId", "", "description", "externalLink", "foregroundImageData", "id", "", "imageData", "Lcom/softlabs/network/model/response/promotions/ImageData;", "landing", "mobileDescription", "mobileImageData", "Lcom/softlabs/network/model/response/promotions/MobileImageData;", "promotionType", FirebaseAnalytics.Param.TERM, GlobalKt.ARG_TITLE, "tournamentFrontendIdentifier", "type", "Lcom/softlabs/core/domain/enums/PromotionsType;", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ILcom/softlabs/network/model/response/promotions/ImageData;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/promotions/MobileImageData;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/softlabs/core/domain/enums/PromotionsType;)V", "getBackgroundImageData", "()Ljava/lang/Object;", "getBonusId", "()Ljava/lang/String;", "getDescription", "getExternalLink", "getForegroundImageData", "getId", "()I", "getImageData", "()Lcom/softlabs/network/model/response/promotions/ImageData;", "getLanding", "getMobileDescription", "getMobileImageData", "()Lcom/softlabs/network/model/response/promotions/MobileImageData;", "getPromotionType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTerm", "getTitle", "getTournamentFrontendIdentifier", "getType", "()Lcom/softlabs/core/domain/enums/PromotionsType;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;ILcom/softlabs/network/model/response/promotions/ImageData;Ljava/lang/String;Ljava/lang/String;Lcom/softlabs/network/model/response/promotions/MobileImageData;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Lcom/softlabs/core/domain/enums/PromotionsType;)Lcom/softlabs/network/model/response/promotions/PromotionData;", "equals", "", "other", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromotionData {
    private final Object backgroundImageData;
    private final String bonusId;
    private final String description;
    private final String externalLink;
    private final Object foregroundImageData;
    private final int id;
    private final ImageData imageData;
    private final String landing;
    private final String mobileDescription;
    private final MobileImageData mobileImageData;
    private final Integer promotionType;
    private final String term;
    private final String title;
    private final Object tournamentFrontendIdentifier;
    private final PromotionsType type;

    public final Object component1() {
        return this.backgroundImageData;
    }

    public final MobileImageData component10() {
        return this.mobileImageData;
    }

    public final Integer component11() {
        return this.promotionType;
    }

    public final String component12() {
        return this.term;
    }

    public final String component13() {
        return this.title;
    }

    public final Object component14() {
        return this.tournamentFrontendIdentifier;
    }

    public final PromotionsType component15() {
        return this.type;
    }

    public final String component2() {
        return this.bonusId;
    }

    public final String component3() {
        return this.description;
    }

    public final String component4() {
        return this.externalLink;
    }

    public final Object component5() {
        return this.foregroundImageData;
    }

    public final int component6() {
        return this.id;
    }

    public final ImageData component7() {
        return this.imageData;
    }

    public final String component8() {
        return this.landing;
    }

    public final String component9() {
        return this.mobileDescription;
    }

    public final PromotionData copy(Object obj, String str, String str2, String str3, Object obj2, int i, ImageData imageData, String str4, String str5, MobileImageData mobileImageData, Integer num, String str6, String str7, Object obj3, PromotionsType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new PromotionData(obj, str, str2, str3, obj2, i, imageData, str4, str5, mobileImageData, num, str6, str7, obj3, type);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PromotionData) {
            PromotionData promotionData = (PromotionData) obj;
            return Intrinsics.areEqual(this.backgroundImageData, promotionData.backgroundImageData) && Intrinsics.areEqual(this.bonusId, promotionData.bonusId) && Intrinsics.areEqual(this.description, promotionData.description) && Intrinsics.areEqual(this.externalLink, promotionData.externalLink) && Intrinsics.areEqual(this.foregroundImageData, promotionData.foregroundImageData) && this.id == promotionData.id && Intrinsics.areEqual(this.imageData, promotionData.imageData) && Intrinsics.areEqual(this.landing, promotionData.landing) && Intrinsics.areEqual(this.mobileDescription, promotionData.mobileDescription) && Intrinsics.areEqual(this.mobileImageData, promotionData.mobileImageData) && Intrinsics.areEqual(this.promotionType, promotionData.promotionType) && Intrinsics.areEqual(this.term, promotionData.term) && Intrinsics.areEqual(this.title, promotionData.title) && Intrinsics.areEqual(this.tournamentFrontendIdentifier, promotionData.tournamentFrontendIdentifier) && this.type == promotionData.type;
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.backgroundImageData;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        String str = this.bonusId;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.externalLink;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Object obj2 = this.foregroundImageData;
        int hashCode5 = (((hashCode4 + (obj2 == null ? 0 : obj2.hashCode())) * 31) + this.id) * 31;
        ImageData imageData = this.imageData;
        int hashCode6 = (hashCode5 + (imageData == null ? 0 : imageData.hashCode())) * 31;
        String str4 = this.landing;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.mobileDescription;
        int hashCode8 = (hashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        MobileImageData mobileImageData = this.mobileImageData;
        int hashCode9 = (hashCode8 + (mobileImageData == null ? 0 : mobileImageData.hashCode())) * 31;
        Integer num = this.promotionType;
        int hashCode10 = (hashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str6 = this.term;
        int hashCode11 = (hashCode10 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.title;
        int hashCode12 = (hashCode11 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Object obj3 = this.tournamentFrontendIdentifier;
        return ((hashCode12 + (obj3 != null ? obj3.hashCode() : 0)) * 31) + this.type.hashCode();
    }

    public String toString() {
        Object obj = this.backgroundImageData;
        String str = this.bonusId;
        String str2 = this.description;
        String str3 = this.externalLink;
        Object obj2 = this.foregroundImageData;
        int i = this.id;
        ImageData imageData = this.imageData;
        String str4 = this.landing;
        String str5 = this.mobileDescription;
        MobileImageData mobileImageData = this.mobileImageData;
        Integer num = this.promotionType;
        String str6 = this.term;
        String str7 = this.title;
        Object obj3 = this.tournamentFrontendIdentifier;
        PromotionsType promotionsType = this.type;
        return "PromotionData(backgroundImageData=" + obj + ", bonusId=" + str + ", description=" + str2 + ", externalLink=" + str3 + ", foregroundImageData=" + obj2 + ", id=" + i + ", imageData=" + imageData + ", landing=" + str4 + ", mobileDescription=" + str5 + ", mobileImageData=" + mobileImageData + ", promotionType=" + num + ", term=" + str6 + ", title=" + str7 + ", tournamentFrontendIdentifier=" + obj3 + ", type=" + promotionsType + ")";
    }

    public PromotionData(Object obj, String str, String str2, String str3, Object obj2, int i, ImageData imageData, String str4, String str5, MobileImageData mobileImageData, Integer num, String str6, String str7, Object obj3, PromotionsType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.backgroundImageData = obj;
        this.bonusId = str;
        this.description = str2;
        this.externalLink = str3;
        this.foregroundImageData = obj2;
        this.id = i;
        this.imageData = imageData;
        this.landing = str4;
        this.mobileDescription = str5;
        this.mobileImageData = mobileImageData;
        this.promotionType = num;
        this.term = str6;
        this.title = str7;
        this.tournamentFrontendIdentifier = obj3;
        this.type = type;
    }

    public final Object getBackgroundImageData() {
        return this.backgroundImageData;
    }

    public final String getBonusId() {
        return this.bonusId;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getExternalLink() {
        return this.externalLink;
    }

    public final Object getForegroundImageData() {
        return this.foregroundImageData;
    }

    public final int getId() {
        return this.id;
    }

    public final ImageData getImageData() {
        return this.imageData;
    }

    public final String getLanding() {
        return this.landing;
    }

    public final String getMobileDescription() {
        return this.mobileDescription;
    }

    public final MobileImageData getMobileImageData() {
        return this.mobileImageData;
    }

    public final Integer getPromotionType() {
        return this.promotionType;
    }

    public final String getTerm() {
        return this.term;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Object getTournamentFrontendIdentifier() {
        return this.tournamentFrontendIdentifier;
    }

    public final PromotionsType getType() {
        return this.type;
    }
}

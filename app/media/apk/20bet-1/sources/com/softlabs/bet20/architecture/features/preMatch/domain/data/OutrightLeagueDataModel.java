package com.softlabs.bet20.architecture.features.preMatch.domain.data;

import com.google.firebase.remoteconfig.RemoteConfigConstants;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullLeague.presentation.FullLeagueFragmentKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OutrightsDataModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b4\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u009d\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000e\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u0006\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u0016J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0006HÆ\u0003J\t\u0010,\u001a\u00020\u0006HÆ\u0003J\t\u0010-\u001a\u00020\u0006HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u0010/\u001a\u00020\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\bHÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0006HÆ\u0003J\t\u00105\u001a\u00020\bHÆ\u0003J\t\u00106\u001a\u00020\bHÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0006HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\bHÆ\u0003J½\u0001\u0010;\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00062\b\b\u0002\u0010\u000f\u001a\u00020\u00062\b\b\u0002\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\u0006HÖ\u0001J\t\u0010@\u001a\u00020\bHÖ\u0001R\u0011\u0010\f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0018R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0011\u0010\u0010\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0018R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001cR\u0011\u0010\u000f\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0018R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001a¨\u0006A"}, d2 = {"Lcom/softlabs/bet20/architecture/features/preMatch/domain/data/OutrightLeagueDataModel;", "", "id", "", FullLeagueFragmentKt.OUTRIGHT_ID, "outrightType", "", "name", "", "translationSlug", GlobalKt.ARG_SPORT_ID, "sportCategoryId", "countEvents", "flagCode", "isTop", "topLive", "order", "countryName", "countryId", RemoteConfigConstants.RequestFieldKey.COUNTRY_CODE, "flag", "flagURL", "(JJILjava/lang/String;Ljava/lang/String;JJILjava/lang/String;IIILjava/lang/String;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountEvents", "()I", "getCountryCode", "()Ljava/lang/String;", "getCountryId", "()J", "getCountryName", "getFlag", "getFlagCode", "getFlagURL", "getId", "getName", "getOrder", "getOutrightId", "getOutrightType", "getSportCategoryId", "getSportId", "getTopLive", "getTranslationSlug", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OutrightLeagueDataModel {
    public static final int $stable = 0;
    private final int countEvents;
    private final String countryCode;
    private final long countryId;
    private final String countryName;
    private final String flag;
    private final String flagCode;
    private final String flagURL;
    private final long id;
    private final int isTop;
    private final String name;
    private final int order;
    private final long outrightId;
    private final int outrightType;
    private final long sportCategoryId;
    private final long sportId;
    private final int topLive;
    private final String translationSlug;

    public final long component1() {
        return this.id;
    }

    public final int component10() {
        return this.isTop;
    }

    public final int component11() {
        return this.topLive;
    }

    public final int component12() {
        return this.order;
    }

    public final String component13() {
        return this.countryName;
    }

    public final long component14() {
        return this.countryId;
    }

    public final String component15() {
        return this.countryCode;
    }

    public final String component16() {
        return this.flag;
    }

    public final String component17() {
        return this.flagURL;
    }

    public final long component2() {
        return this.outrightId;
    }

    public final int component3() {
        return this.outrightType;
    }

    public final String component4() {
        return this.name;
    }

    public final String component5() {
        return this.translationSlug;
    }

    public final long component6() {
        return this.sportId;
    }

    public final long component7() {
        return this.sportCategoryId;
    }

    public final int component8() {
        return this.countEvents;
    }

    public final String component9() {
        return this.flagCode;
    }

    public final OutrightLeagueDataModel copy(long j, long j2, int i, String name, String translationSlug, long j3, long j4, int i2, String str, int i3, int i4, int i5, String str2, long j5, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(translationSlug, "translationSlug");
        return new OutrightLeagueDataModel(j, j2, i, name, translationSlug, j3, j4, i2, str, i3, i4, i5, str2, j5, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightLeagueDataModel) {
            OutrightLeagueDataModel outrightLeagueDataModel = (OutrightLeagueDataModel) obj;
            return this.id == outrightLeagueDataModel.id && this.outrightId == outrightLeagueDataModel.outrightId && this.outrightType == outrightLeagueDataModel.outrightType && Intrinsics.areEqual(this.name, outrightLeagueDataModel.name) && Intrinsics.areEqual(this.translationSlug, outrightLeagueDataModel.translationSlug) && this.sportId == outrightLeagueDataModel.sportId && this.sportCategoryId == outrightLeagueDataModel.sportCategoryId && this.countEvents == outrightLeagueDataModel.countEvents && Intrinsics.areEqual(this.flagCode, outrightLeagueDataModel.flagCode) && this.isTop == outrightLeagueDataModel.isTop && this.topLive == outrightLeagueDataModel.topLive && this.order == outrightLeagueDataModel.order && Intrinsics.areEqual(this.countryName, outrightLeagueDataModel.countryName) && this.countryId == outrightLeagueDataModel.countryId && Intrinsics.areEqual(this.countryCode, outrightLeagueDataModel.countryCode) && Intrinsics.areEqual(this.flag, outrightLeagueDataModel.flag) && Intrinsics.areEqual(this.flagURL, outrightLeagueDataModel.flagURL);
        }
        return false;
    }

    public int hashCode() {
        int m = ((((((((((((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.outrightId)) * 31) + this.outrightType) * 31) + this.name.hashCode()) * 31) + this.translationSlug.hashCode()) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportId)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.sportCategoryId)) * 31) + this.countEvents) * 31;
        String str = this.flagCode;
        int hashCode = (((((((m + (str == null ? 0 : str.hashCode())) * 31) + this.isTop) * 31) + this.topLive) * 31) + this.order) * 31;
        String str2 = this.countryName;
        int hashCode2 = (((hashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.countryId)) * 31;
        String str3 = this.countryCode;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.flag;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.flagURL;
        return hashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        long j = this.id;
        long j2 = this.outrightId;
        int i = this.outrightType;
        String str = this.name;
        String str2 = this.translationSlug;
        long j3 = this.sportId;
        long j4 = this.sportCategoryId;
        int i2 = this.countEvents;
        String str3 = this.flagCode;
        int i3 = this.isTop;
        int i4 = this.topLive;
        int i5 = this.order;
        String str4 = this.countryName;
        long j5 = this.countryId;
        String str5 = this.countryCode;
        String str6 = this.flag;
        String str7 = this.flagURL;
        return "OutrightLeagueDataModel(id=" + j + ", outrightId=" + j2 + ", outrightType=" + i + ", name=" + str + ", translationSlug=" + str2 + ", sportId=" + j3 + ", sportCategoryId=" + j4 + ", countEvents=" + i2 + ", flagCode=" + str3 + ", isTop=" + i3 + ", topLive=" + i4 + ", order=" + i5 + ", countryName=" + str4 + ", countryId=" + j5 + ", countryCode=" + str5 + ", flag=" + str6 + ", flagURL=" + str7 + ")";
    }

    public OutrightLeagueDataModel(long j, long j2, int i, String name, String translationSlug, long j3, long j4, int i2, String str, int i3, int i4, int i5, String str2, long j5, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(translationSlug, "translationSlug");
        this.id = j;
        this.outrightId = j2;
        this.outrightType = i;
        this.name = name;
        this.translationSlug = translationSlug;
        this.sportId = j3;
        this.sportCategoryId = j4;
        this.countEvents = i2;
        this.flagCode = str;
        this.isTop = i3;
        this.topLive = i4;
        this.order = i5;
        this.countryName = str2;
        this.countryId = j5;
        this.countryCode = str3;
        this.flag = str4;
        this.flagURL = str5;
    }

    public /* synthetic */ OutrightLeagueDataModel(long j, long j2, int i, String str, String str2, long j3, long j4, int i2, String str3, int i3, int i4, int i5, String str4, long j5, String str5, String str6, String str7, int i6, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, j2, i, str, str2, j3, j4, i2, str3, i3, i4, i5, str4, j5, (i6 & 16384) != 0 ? null : str5, (32768 & i6) != 0 ? null : str6, (i6 & 65536) != 0 ? null : str7);
    }

    public final long getId() {
        return this.id;
    }

    public final long getOutrightId() {
        return this.outrightId;
    }

    public final int getOutrightType() {
        return this.outrightType;
    }

    public final String getName() {
        return this.name;
    }

    public final String getTranslationSlug() {
        return this.translationSlug;
    }

    public final long getSportId() {
        return this.sportId;
    }

    public final long getSportCategoryId() {
        return this.sportCategoryId;
    }

    public final int getCountEvents() {
        return this.countEvents;
    }

    public final String getFlagCode() {
        return this.flagCode;
    }

    public final int isTop() {
        return this.isTop;
    }

    public final int getTopLive() {
        return this.topLive;
    }

    public final int getOrder() {
        return this.order;
    }

    public final String getCountryName() {
        return this.countryName;
    }

    public final long getCountryId() {
        return this.countryId;
    }

    public final String getCountryCode() {
        return this.countryCode;
    }

    public final String getFlag() {
        return this.flag;
    }

    public final String getFlagURL() {
        return this.flagURL;
    }
}

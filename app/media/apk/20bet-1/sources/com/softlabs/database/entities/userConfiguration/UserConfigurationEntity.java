package com.softlabs.database.entities.userConfiguration;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserConfigurationEntity.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\r\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\u0006\u0010\u0015\u001a\u00020\u0013\u0012.\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u0017j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0018`\u0019¢\u0006\u0002\u0010\u001aJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0005HÆ\u0003J\t\u0010.\u001a\u00020\u0005HÆ\u0003J\t\u0010/\u001a\u00020\rHÆ\u0003J\t\u00100\u001a\u00020\u0013HÆ\u0003J\t\u00101\u001a\u00020\u0013HÆ\u0003J\t\u00102\u001a\u00020\u0013HÆ\u0003J1\u00103\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u0017j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0018`\u0019HÆ\u0003J\t\u00104\u001a\u00020\u0005HÆ\u0003J\t\u00105\u001a\u00020\u0007HÆ\u0003J\t\u00106\u001a\u00020\u0007HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\rHÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003JÑ\u0001\u0010<\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\r2\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u001320\b\u0002\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u0017j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0018`\u0019HÆ\u0001J\u0013\u0010=\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010?\u001a\u00020\rHÖ\u0001J\t\u0010@\u001a\u00020\u0007HÖ\u0001R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR9\u0010\u0016\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u00180\u0017j\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\u0018`\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010#R\u0011\u0010\u000f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010#R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010#R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010#R\u0011\u0010\u0010\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010#R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001cR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b)\u0010#R\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b*\u0010'R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001e¨\u0006A"}, d2 = {"Lcom/softlabs/database/entities/userConfiguration/UserConfigurationEntity;", "", "id", "", "isRacingEnabled", "", "latrobetSessionApiUrl", "", "companyName", "isBetSharingEnabled", "responsibleGamingTools", "isCasinoEnabled", "oddsFormatTypeId", "", "oddsFormatTypeName", "isBroadcastEnabled", "isTaxEnabled", "strategyTypeTax", "winTaxPercent", "", "exciseTaxPercent", "minOddWhenTaxApplied", "fastAmounts", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "(JZLjava/lang/String;Ljava/lang/String;ZZZILjava/lang/String;ZZIFFFLjava/util/HashMap;)V", "getCompanyName", "()Ljava/lang/String;", "getExciseTaxPercent", "()F", "getFastAmounts", "()Ljava/util/HashMap;", "getId", "()J", "()Z", "getLatrobetSessionApiUrl", "getMinOddWhenTaxApplied", "getOddsFormatTypeId", "()I", "getOddsFormatTypeName", "getResponsibleGamingTools", "getStrategyTypeTax", "getWinTaxPercent", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserConfigurationEntity {
    private final String companyName;
    private final float exciseTaxPercent;
    private final HashMap<String, List<Integer>> fastAmounts;
    private final long id;
    private final boolean isBetSharingEnabled;
    private final boolean isBroadcastEnabled;
    private final boolean isCasinoEnabled;
    private final boolean isRacingEnabled;
    private final boolean isTaxEnabled;
    private final String latrobetSessionApiUrl;
    private final float minOddWhenTaxApplied;
    private final int oddsFormatTypeId;
    private final String oddsFormatTypeName;
    private final boolean responsibleGamingTools;
    private final int strategyTypeTax;
    private final float winTaxPercent;

    public final long component1() {
        return this.id;
    }

    public final boolean component10() {
        return this.isBroadcastEnabled;
    }

    public final boolean component11() {
        return this.isTaxEnabled;
    }

    public final int component12() {
        return this.strategyTypeTax;
    }

    public final float component13() {
        return this.winTaxPercent;
    }

    public final float component14() {
        return this.exciseTaxPercent;
    }

    public final float component15() {
        return this.minOddWhenTaxApplied;
    }

    public final HashMap<String, List<Integer>> component16() {
        return this.fastAmounts;
    }

    public final boolean component2() {
        return this.isRacingEnabled;
    }

    public final String component3() {
        return this.latrobetSessionApiUrl;
    }

    public final String component4() {
        return this.companyName;
    }

    public final boolean component5() {
        return this.isBetSharingEnabled;
    }

    public final boolean component6() {
        return this.responsibleGamingTools;
    }

    public final boolean component7() {
        return this.isCasinoEnabled;
    }

    public final int component8() {
        return this.oddsFormatTypeId;
    }

    public final String component9() {
        return this.oddsFormatTypeName;
    }

    public final UserConfigurationEntity copy(long j, boolean z, String latrobetSessionApiUrl, String companyName, boolean z2, boolean z3, boolean z4, int i, String oddsFormatTypeName, boolean z5, boolean z6, int i2, float f, float f2, float f3, HashMap<String, List<Integer>> fastAmounts) {
        Intrinsics.checkNotNullParameter(latrobetSessionApiUrl, "latrobetSessionApiUrl");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(oddsFormatTypeName, "oddsFormatTypeName");
        Intrinsics.checkNotNullParameter(fastAmounts, "fastAmounts");
        return new UserConfigurationEntity(j, z, latrobetSessionApiUrl, companyName, z2, z3, z4, i, oddsFormatTypeName, z5, z6, i2, f, f2, f3, fastAmounts);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UserConfigurationEntity) {
            UserConfigurationEntity userConfigurationEntity = (UserConfigurationEntity) obj;
            return this.id == userConfigurationEntity.id && this.isRacingEnabled == userConfigurationEntity.isRacingEnabled && Intrinsics.areEqual(this.latrobetSessionApiUrl, userConfigurationEntity.latrobetSessionApiUrl) && Intrinsics.areEqual(this.companyName, userConfigurationEntity.companyName) && this.isBetSharingEnabled == userConfigurationEntity.isBetSharingEnabled && this.responsibleGamingTools == userConfigurationEntity.responsibleGamingTools && this.isCasinoEnabled == userConfigurationEntity.isCasinoEnabled && this.oddsFormatTypeId == userConfigurationEntity.oddsFormatTypeId && Intrinsics.areEqual(this.oddsFormatTypeName, userConfigurationEntity.oddsFormatTypeName) && this.isBroadcastEnabled == userConfigurationEntity.isBroadcastEnabled && this.isTaxEnabled == userConfigurationEntity.isTaxEnabled && this.strategyTypeTax == userConfigurationEntity.strategyTypeTax && Float.compare(this.winTaxPercent, userConfigurationEntity.winTaxPercent) == 0 && Float.compare(this.exciseTaxPercent, userConfigurationEntity.exciseTaxPercent) == 0 && Float.compare(this.minOddWhenTaxApplied, userConfigurationEntity.minOddWhenTaxApplied) == 0 && Intrinsics.areEqual(this.fastAmounts, userConfigurationEntity.fastAmounts);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31;
        boolean z = this.isRacingEnabled;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode = (((((m + i) * 31) + this.latrobetSessionApiUrl.hashCode()) * 31) + this.companyName.hashCode()) * 31;
        boolean z2 = this.isBetSharingEnabled;
        int i2 = z2;
        if (z2 != 0) {
            i2 = 1;
        }
        int i3 = (hashCode + i2) * 31;
        boolean z3 = this.responsibleGamingTools;
        int i4 = z3;
        if (z3 != 0) {
            i4 = 1;
        }
        int i5 = (i3 + i4) * 31;
        boolean z4 = this.isCasinoEnabled;
        int i6 = z4;
        if (z4 != 0) {
            i6 = 1;
        }
        int hashCode2 = (((((i5 + i6) * 31) + this.oddsFormatTypeId) * 31) + this.oddsFormatTypeName.hashCode()) * 31;
        boolean z5 = this.isBroadcastEnabled;
        int i7 = z5;
        if (z5 != 0) {
            i7 = 1;
        }
        int i8 = (hashCode2 + i7) * 31;
        boolean z6 = this.isTaxEnabled;
        return ((((((((((i8 + (z6 ? 1 : z6 ? 1 : 0)) * 31) + this.strategyTypeTax) * 31) + Float.floatToIntBits(this.winTaxPercent)) * 31) + Float.floatToIntBits(this.exciseTaxPercent)) * 31) + Float.floatToIntBits(this.minOddWhenTaxApplied)) * 31) + this.fastAmounts.hashCode();
    }

    public String toString() {
        long j = this.id;
        boolean z = this.isRacingEnabled;
        String str = this.latrobetSessionApiUrl;
        String str2 = this.companyName;
        boolean z2 = this.isBetSharingEnabled;
        boolean z3 = this.responsibleGamingTools;
        boolean z4 = this.isCasinoEnabled;
        int i = this.oddsFormatTypeId;
        String str3 = this.oddsFormatTypeName;
        boolean z5 = this.isBroadcastEnabled;
        boolean z6 = this.isTaxEnabled;
        int i2 = this.strategyTypeTax;
        float f = this.winTaxPercent;
        float f2 = this.exciseTaxPercent;
        float f3 = this.minOddWhenTaxApplied;
        HashMap<String, List<Integer>> hashMap = this.fastAmounts;
        return "UserConfigurationEntity(id=" + j + ", isRacingEnabled=" + z + ", latrobetSessionApiUrl=" + str + ", companyName=" + str2 + ", isBetSharingEnabled=" + z2 + ", responsibleGamingTools=" + z3 + ", isCasinoEnabled=" + z4 + ", oddsFormatTypeId=" + i + ", oddsFormatTypeName=" + str3 + ", isBroadcastEnabled=" + z5 + ", isTaxEnabled=" + z6 + ", strategyTypeTax=" + i2 + ", winTaxPercent=" + f + ", exciseTaxPercent=" + f2 + ", minOddWhenTaxApplied=" + f3 + ", fastAmounts=" + hashMap + ")";
    }

    public UserConfigurationEntity(long j, boolean z, String latrobetSessionApiUrl, String companyName, boolean z2, boolean z3, boolean z4, int i, String oddsFormatTypeName, boolean z5, boolean z6, int i2, float f, float f2, float f3, HashMap<String, List<Integer>> fastAmounts) {
        Intrinsics.checkNotNullParameter(latrobetSessionApiUrl, "latrobetSessionApiUrl");
        Intrinsics.checkNotNullParameter(companyName, "companyName");
        Intrinsics.checkNotNullParameter(oddsFormatTypeName, "oddsFormatTypeName");
        Intrinsics.checkNotNullParameter(fastAmounts, "fastAmounts");
        this.id = j;
        this.isRacingEnabled = z;
        this.latrobetSessionApiUrl = latrobetSessionApiUrl;
        this.companyName = companyName;
        this.isBetSharingEnabled = z2;
        this.responsibleGamingTools = z3;
        this.isCasinoEnabled = z4;
        this.oddsFormatTypeId = i;
        this.oddsFormatTypeName = oddsFormatTypeName;
        this.isBroadcastEnabled = z5;
        this.isTaxEnabled = z6;
        this.strategyTypeTax = i2;
        this.winTaxPercent = f;
        this.exciseTaxPercent = f2;
        this.minOddWhenTaxApplied = f3;
        this.fastAmounts = fastAmounts;
    }

    public /* synthetic */ UserConfigurationEntity(long j, boolean z, String str, String str2, boolean z2, boolean z3, boolean z4, int i, String str3, boolean z5, boolean z6, int i2, float f, float f2, float f3, HashMap hashMap, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, z, str, str2, z2, z3, z4, i, str3, z5, z6, i2, f, f2, f3, hashMap);
    }

    public final long getId() {
        return this.id;
    }

    public final boolean isRacingEnabled() {
        return this.isRacingEnabled;
    }

    public final String getLatrobetSessionApiUrl() {
        return this.latrobetSessionApiUrl;
    }

    public final String getCompanyName() {
        return this.companyName;
    }

    public final boolean isBetSharingEnabled() {
        return this.isBetSharingEnabled;
    }

    public final boolean getResponsibleGamingTools() {
        return this.responsibleGamingTools;
    }

    public final boolean isCasinoEnabled() {
        return this.isCasinoEnabled;
    }

    public final int getOddsFormatTypeId() {
        return this.oddsFormatTypeId;
    }

    public final String getOddsFormatTypeName() {
        return this.oddsFormatTypeName;
    }

    public final boolean isBroadcastEnabled() {
        return this.isBroadcastEnabled;
    }

    public final boolean isTaxEnabled() {
        return this.isTaxEnabled;
    }

    public final int getStrategyTypeTax() {
        return this.strategyTypeTax;
    }

    public final float getWinTaxPercent() {
        return this.winTaxPercent;
    }

    public final float getExciseTaxPercent() {
        return this.exciseTaxPercent;
    }

    public final float getMinOddWhenTaxApplied() {
        return this.minOddWhenTaxApplied;
    }

    public final HashMap<String, List<Integer>> getFastAmounts() {
        return this.fastAmounts;
    }
}

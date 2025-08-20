package com.softlabs.bet20.architecture.features.more.vipProgram.data.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VipCasinoWidgetData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J[\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipCasinoWidgetData;", "", "currentLevel", "", "currentComPoint", "minComPoint", "maxComPoint", "currentLevelIcon", "nextLevelIcon", "vipCasinoRewards", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentComPoint", "()Ljava/lang/String;", "getCurrentLevel", "getCurrentLevelIcon", "getMaxComPoint", "getMinComPoint", "getNextLevelIcon", "getVipCasinoRewards", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipCasinoWidgetData {
    public static final int $stable = 0;
    private final String currentComPoint;
    private final String currentLevel;
    private final String currentLevelIcon;
    private final String maxComPoint;
    private final String minComPoint;
    private final String nextLevelIcon;
    private final String vipCasinoRewards;

    public static /* synthetic */ VipCasinoWidgetData copy$default(VipCasinoWidgetData vipCasinoWidgetData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vipCasinoWidgetData.currentLevel;
        }
        if ((i & 2) != 0) {
            str2 = vipCasinoWidgetData.currentComPoint;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = vipCasinoWidgetData.minComPoint;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = vipCasinoWidgetData.maxComPoint;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = vipCasinoWidgetData.currentLevelIcon;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = vipCasinoWidgetData.nextLevelIcon;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = vipCasinoWidgetData.vipCasinoRewards;
        }
        return vipCasinoWidgetData.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.currentLevel;
    }

    public final String component2() {
        return this.currentComPoint;
    }

    public final String component3() {
        return this.minComPoint;
    }

    public final String component4() {
        return this.maxComPoint;
    }

    public final String component5() {
        return this.currentLevelIcon;
    }

    public final String component6() {
        return this.nextLevelIcon;
    }

    public final String component7() {
        return this.vipCasinoRewards;
    }

    public final VipCasinoWidgetData copy(String str, String str2, String str3, String str4, String str5, String str6, String vipCasinoRewards) {
        Intrinsics.checkNotNullParameter(vipCasinoRewards, "vipCasinoRewards");
        return new VipCasinoWidgetData(str, str2, str3, str4, str5, str6, vipCasinoRewards);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VipCasinoWidgetData) {
            VipCasinoWidgetData vipCasinoWidgetData = (VipCasinoWidgetData) obj;
            return Intrinsics.areEqual(this.currentLevel, vipCasinoWidgetData.currentLevel) && Intrinsics.areEqual(this.currentComPoint, vipCasinoWidgetData.currentComPoint) && Intrinsics.areEqual(this.minComPoint, vipCasinoWidgetData.minComPoint) && Intrinsics.areEqual(this.maxComPoint, vipCasinoWidgetData.maxComPoint) && Intrinsics.areEqual(this.currentLevelIcon, vipCasinoWidgetData.currentLevelIcon) && Intrinsics.areEqual(this.nextLevelIcon, vipCasinoWidgetData.nextLevelIcon) && Intrinsics.areEqual(this.vipCasinoRewards, vipCasinoWidgetData.vipCasinoRewards);
        }
        return false;
    }

    public int hashCode() {
        String str = this.currentLevel;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.currentComPoint;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.minComPoint;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.maxComPoint;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.currentLevelIcon;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.nextLevelIcon;
        return ((hashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.vipCasinoRewards.hashCode();
    }

    public String toString() {
        String str = this.currentLevel;
        String str2 = this.currentComPoint;
        String str3 = this.minComPoint;
        String str4 = this.maxComPoint;
        String str5 = this.currentLevelIcon;
        String str6 = this.nextLevelIcon;
        String str7 = this.vipCasinoRewards;
        return "VipCasinoWidgetData(currentLevel=" + str + ", currentComPoint=" + str2 + ", minComPoint=" + str3 + ", maxComPoint=" + str4 + ", currentLevelIcon=" + str5 + ", nextLevelIcon=" + str6 + ", vipCasinoRewards=" + str7 + ")";
    }

    public VipCasinoWidgetData(String str, String str2, String str3, String str4, String str5, String str6, String vipCasinoRewards) {
        Intrinsics.checkNotNullParameter(vipCasinoRewards, "vipCasinoRewards");
        this.currentLevel = str;
        this.currentComPoint = str2;
        this.minComPoint = str3;
        this.maxComPoint = str4;
        this.currentLevelIcon = str5;
        this.nextLevelIcon = str6;
        this.vipCasinoRewards = vipCasinoRewards;
    }

    public final String getCurrentLevel() {
        return this.currentLevel;
    }

    public final String getCurrentComPoint() {
        return this.currentComPoint;
    }

    public final String getMinComPoint() {
        return this.minComPoint;
    }

    public final String getMaxComPoint() {
        return this.maxComPoint;
    }

    public final String getCurrentLevelIcon() {
        return this.currentLevelIcon;
    }

    public final String getNextLevelIcon() {
        return this.nextLevelIcon;
    }

    public final String getVipCasinoRewards() {
        return this.vipCasinoRewards;
    }
}

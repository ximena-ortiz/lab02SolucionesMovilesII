package com.softlabs.bet20.architecture.features.more.vipProgram.data.models;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VipSportWidgetData.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BK\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J]\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipSportWidgetData;", "", "currentLevel", "", "currentComPoint", "minComPoint", "maxComPoint", "vipSportRewards", "currentLevelIcon", "nextLevelIcon", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCurrentComPoint", "()Ljava/lang/String;", "getCurrentLevel", "getCurrentLevelIcon", "getMaxComPoint", "getMinComPoint", "getNextLevelIcon", "getVipSportRewards", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipSportWidgetData {
    public static final int $stable = 0;
    private final String currentComPoint;
    private final String currentLevel;
    private final String currentLevelIcon;
    private final String maxComPoint;
    private final String minComPoint;
    private final String nextLevelIcon;
    private final String vipSportRewards;

    public static /* synthetic */ VipSportWidgetData copy$default(VipSportWidgetData vipSportWidgetData, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vipSportWidgetData.currentLevel;
        }
        if ((i & 2) != 0) {
            str2 = vipSportWidgetData.currentComPoint;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = vipSportWidgetData.minComPoint;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = vipSportWidgetData.maxComPoint;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = vipSportWidgetData.vipSportRewards;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = vipSportWidgetData.currentLevelIcon;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = vipSportWidgetData.nextLevelIcon;
        }
        return vipSportWidgetData.copy(str, str8, str9, str10, str11, str12, str7);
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
        return this.vipSportRewards;
    }

    public final String component6() {
        return this.currentLevelIcon;
    }

    public final String component7() {
        return this.nextLevelIcon;
    }

    public final VipSportWidgetData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new VipSportWidgetData(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VipSportWidgetData) {
            VipSportWidgetData vipSportWidgetData = (VipSportWidgetData) obj;
            return Intrinsics.areEqual(this.currentLevel, vipSportWidgetData.currentLevel) && Intrinsics.areEqual(this.currentComPoint, vipSportWidgetData.currentComPoint) && Intrinsics.areEqual(this.minComPoint, vipSportWidgetData.minComPoint) && Intrinsics.areEqual(this.maxComPoint, vipSportWidgetData.maxComPoint) && Intrinsics.areEqual(this.vipSportRewards, vipSportWidgetData.vipSportRewards) && Intrinsics.areEqual(this.currentLevelIcon, vipSportWidgetData.currentLevelIcon) && Intrinsics.areEqual(this.nextLevelIcon, vipSportWidgetData.nextLevelIcon);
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
        String str5 = this.vipSportRewards;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.currentLevelIcon;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.nextLevelIcon;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public String toString() {
        String str = this.currentLevel;
        String str2 = this.currentComPoint;
        String str3 = this.minComPoint;
        String str4 = this.maxComPoint;
        String str5 = this.vipSportRewards;
        String str6 = this.currentLevelIcon;
        String str7 = this.nextLevelIcon;
        return "VipSportWidgetData(currentLevel=" + str + ", currentComPoint=" + str2 + ", minComPoint=" + str3 + ", maxComPoint=" + str4 + ", vipSportRewards=" + str5 + ", currentLevelIcon=" + str6 + ", nextLevelIcon=" + str7 + ")";
    }

    public VipSportWidgetData(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.currentLevel = str;
        this.currentComPoint = str2;
        this.minComPoint = str3;
        this.maxComPoint = str4;
        this.vipSportRewards = str5;
        this.currentLevelIcon = str6;
        this.nextLevelIcon = str7;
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

    public final String getVipSportRewards() {
        return this.vipSportRewards;
    }

    public final String getCurrentLevelIcon() {
        return this.currentLevelIcon;
    }

    public final String getNextLevelIcon() {
        return this.nextLevelIcon;
    }
}

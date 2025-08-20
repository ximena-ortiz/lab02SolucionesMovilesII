package com.softlabs.network.model.response.vipWidget;

import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VipWidgetResponse.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001By\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0010\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0010\u0010)\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\u0082\u0001\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010+J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010/HÖ\u0003J\t\u00100\u001a\u00020\u0003HÖ\u0001J\t\u00101\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0018\u0010\u0014R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u001c\u0010\u0014R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001bR\u0018\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017¨\u00062"}, d2 = {"Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;", "Ljava/io/Serializable;", "level", "", "min", "max", "icon", "", "userIcon", "reward", "description", "compoints", "freespins", "bonusMoney", "", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)V", "getBonusMoney", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getCompoints", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getDescription", "()Ljava/lang/String;", "getFreespins", "getIcon", "getLevel", "()I", "getMax", "getMin", "getReward", "getUserIcon", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(IILjava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Float;)Lcom/softlabs/network/model/response/vipWidget/CurrentLevel;", "equals", "", "other", "", "hashCode", "toString", "network_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CurrentLevel implements Serializable {
    @SerializedName("bonusMoney")
    private final Float bonusMoney;
    @SerializedName("compoints")
    private final Integer compoints;
    @SerializedName("description")
    private final String description;
    @SerializedName("freespins")
    private final Integer freespins;
    @SerializedName("icon")
    private final String icon;
    @SerializedName("level")
    private final int level;
    @SerializedName("max")
    private final Integer max;
    @SerializedName("min")
    private final int min;
    @SerializedName("reward")
    private final String reward;
    @SerializedName("userIcon")
    private final String userIcon;

    public CurrentLevel() {
        this(0, 0, null, null, null, null, null, null, null, null, AnalyticsListener.EVENT_DRM_KEYS_LOADED, null);
    }

    public final int component1() {
        return this.level;
    }

    public final Float component10() {
        return this.bonusMoney;
    }

    public final int component2() {
        return this.min;
    }

    public final Integer component3() {
        return this.max;
    }

    public final String component4() {
        return this.icon;
    }

    public final String component5() {
        return this.userIcon;
    }

    public final String component6() {
        return this.reward;
    }

    public final String component7() {
        return this.description;
    }

    public final Integer component8() {
        return this.compoints;
    }

    public final Integer component9() {
        return this.freespins;
    }

    public final CurrentLevel copy(int i, int i2, Integer num, String str, String str2, String str3, String str4, Integer num2, Integer num3, Float f) {
        return new CurrentLevel(i, i2, num, str, str2, str3, str4, num2, num3, f);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CurrentLevel) {
            CurrentLevel currentLevel = (CurrentLevel) obj;
            return this.level == currentLevel.level && this.min == currentLevel.min && Intrinsics.areEqual(this.max, currentLevel.max) && Intrinsics.areEqual(this.icon, currentLevel.icon) && Intrinsics.areEqual(this.userIcon, currentLevel.userIcon) && Intrinsics.areEqual(this.reward, currentLevel.reward) && Intrinsics.areEqual(this.description, currentLevel.description) && Intrinsics.areEqual(this.compoints, currentLevel.compoints) && Intrinsics.areEqual(this.freespins, currentLevel.freespins) && Intrinsics.areEqual((Object) this.bonusMoney, (Object) currentLevel.bonusMoney);
        }
        return false;
    }

    public int hashCode() {
        int i = ((this.level * 31) + this.min) * 31;
        Integer num = this.max;
        int hashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.icon;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.userIcon;
        int hashCode3 = (hashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.reward;
        int hashCode4 = (hashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.description;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num2 = this.compoints;
        int hashCode6 = (hashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.freespins;
        int hashCode7 = (hashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f = this.bonusMoney;
        return hashCode7 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        int i = this.level;
        int i2 = this.min;
        Integer num = this.max;
        String str = this.icon;
        String str2 = this.userIcon;
        String str3 = this.reward;
        String str4 = this.description;
        Integer num2 = this.compoints;
        Integer num3 = this.freespins;
        Float f = this.bonusMoney;
        return "CurrentLevel(level=" + i + ", min=" + i2 + ", max=" + num + ", icon=" + str + ", userIcon=" + str2 + ", reward=" + str3 + ", description=" + str4 + ", compoints=" + num2 + ", freespins=" + num3 + ", bonusMoney=" + f + ")";
    }

    public CurrentLevel(int i, int i2, Integer num, String str, String str2, String str3, String str4, Integer num2, Integer num3, Float f) {
        this.level = i;
        this.min = i2;
        this.max = num;
        this.icon = str;
        this.userIcon = str2;
        this.reward = str3;
        this.description = str4;
        this.compoints = num2;
        this.freespins = num3;
        this.bonusMoney = f;
    }

    public /* synthetic */ CurrentLevel(int i, int i2, Integer num, String str, String str2, String str3, String str4, Integer num2, Integer num3, Float f, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) == 0 ? i2 : 0, (i3 & 4) != 0 ? null : num, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? null : str2, (i3 & 32) != 0 ? null : str3, (i3 & 64) != 0 ? null : str4, (i3 & 128) != 0 ? null : num2, (i3 & 256) != 0 ? null : num3, (i3 & 512) == 0 ? f : null);
    }

    public final int getLevel() {
        return this.level;
    }

    public final int getMin() {
        return this.min;
    }

    public final Integer getMax() {
        return this.max;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getUserIcon() {
        return this.userIcon;
    }

    public final String getReward() {
        return this.reward;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Integer getCompoints() {
        return this.compoints;
    }

    public final Integer getFreespins() {
        return this.freespins;
    }

    public final Float getBonusMoney() {
        return this.bonusMoney;
    }
}

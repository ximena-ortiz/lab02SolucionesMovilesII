package com.softlabs.bet20.architecture.features.fullEventActionBar.presentation;

import com.softlabs.bet20.GlobalKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionBarGeneralPresentationModel.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b#\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0007\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0007HÆ\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003J\t\u0010&\u001a\u00020\u000bHÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\u007f\u0010)\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020\u00072\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010,\u001a\u00020\u000bHÖ\u0001J\t\u0010-\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0015R\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\f\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013¨\u0006."}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEventActionBar/presentation/ActionBarPresentationModel;", "", "titleTextView", "", "subtitleTextView", "sportImageView", "isBackImageViewVisible", "", "isTypePreMatch", "tabNames", "", "", "streamEnded", GlobalKt.ARG_LINK_BROADCAST, "isNeedStatsTab", "eventTime", "backgroundUrl", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZLjava/util/List;ILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;)V", "getBackgroundUrl", "()Ljava/lang/String;", "getEventTime", "()Z", "getLinkBroadcast", "getSportImageView", "getStreamEnded", "()I", "getSubtitleTextView", "getTabNames", "()Ljava/util/List;", "getTitleTextView", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ActionBarPresentationModel {
    public static final int $stable = 8;
    private final String backgroundUrl;
    private final String eventTime;
    private final boolean isBackImageViewVisible;
    private final boolean isNeedStatsTab;
    private final boolean isTypePreMatch;
    private final String linkBroadcast;
    private final String sportImageView;
    private final int streamEnded;
    private final String subtitleTextView;
    private final List<Integer> tabNames;
    private final String titleTextView;

    public final String component1() {
        return this.titleTextView;
    }

    public final String component10() {
        return this.eventTime;
    }

    public final String component11() {
        return this.backgroundUrl;
    }

    public final String component2() {
        return this.subtitleTextView;
    }

    public final String component3() {
        return this.sportImageView;
    }

    public final boolean component4() {
        return this.isBackImageViewVisible;
    }

    public final boolean component5() {
        return this.isTypePreMatch;
    }

    public final List<Integer> component6() {
        return this.tabNames;
    }

    public final int component7() {
        return this.streamEnded;
    }

    public final String component8() {
        return this.linkBroadcast;
    }

    public final boolean component9() {
        return this.isNeedStatsTab;
    }

    public final ActionBarPresentationModel copy(String titleTextView, String subtitleTextView, String sportImageView, boolean z, boolean z2, List<Integer> tabNames, int i, String str, boolean z3, String eventTime, String backgroundUrl) {
        Intrinsics.checkNotNullParameter(titleTextView, "titleTextView");
        Intrinsics.checkNotNullParameter(subtitleTextView, "subtitleTextView");
        Intrinsics.checkNotNullParameter(sportImageView, "sportImageView");
        Intrinsics.checkNotNullParameter(tabNames, "tabNames");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(backgroundUrl, "backgroundUrl");
        return new ActionBarPresentationModel(titleTextView, subtitleTextView, sportImageView, z, z2, tabNames, i, str, z3, eventTime, backgroundUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ActionBarPresentationModel) {
            ActionBarPresentationModel actionBarPresentationModel = (ActionBarPresentationModel) obj;
            return Intrinsics.areEqual(this.titleTextView, actionBarPresentationModel.titleTextView) && Intrinsics.areEqual(this.subtitleTextView, actionBarPresentationModel.subtitleTextView) && Intrinsics.areEqual(this.sportImageView, actionBarPresentationModel.sportImageView) && this.isBackImageViewVisible == actionBarPresentationModel.isBackImageViewVisible && this.isTypePreMatch == actionBarPresentationModel.isTypePreMatch && Intrinsics.areEqual(this.tabNames, actionBarPresentationModel.tabNames) && this.streamEnded == actionBarPresentationModel.streamEnded && Intrinsics.areEqual(this.linkBroadcast, actionBarPresentationModel.linkBroadcast) && this.isNeedStatsTab == actionBarPresentationModel.isNeedStatsTab && Intrinsics.areEqual(this.eventTime, actionBarPresentationModel.eventTime) && Intrinsics.areEqual(this.backgroundUrl, actionBarPresentationModel.backgroundUrl);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((((this.titleTextView.hashCode() * 31) + this.subtitleTextView.hashCode()) * 31) + this.sportImageView.hashCode()) * 31;
        boolean z = this.isBackImageViewVisible;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (hashCode + i) * 31;
        boolean z2 = this.isTypePreMatch;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int hashCode2 = (((((i2 + i3) * 31) + this.tabNames.hashCode()) * 31) + this.streamEnded) * 31;
        String str = this.linkBroadcast;
        int hashCode3 = (hashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        boolean z3 = this.isNeedStatsTab;
        return ((((hashCode3 + (z3 ? 1 : z3 ? 1 : 0)) * 31) + this.eventTime.hashCode()) * 31) + this.backgroundUrl.hashCode();
    }

    public String toString() {
        String str = this.titleTextView;
        String str2 = this.subtitleTextView;
        String str3 = this.sportImageView;
        boolean z = this.isBackImageViewVisible;
        boolean z2 = this.isTypePreMatch;
        List<Integer> list = this.tabNames;
        int i = this.streamEnded;
        String str4 = this.linkBroadcast;
        boolean z3 = this.isNeedStatsTab;
        String str5 = this.eventTime;
        String str6 = this.backgroundUrl;
        return "ActionBarPresentationModel(titleTextView=" + str + ", subtitleTextView=" + str2 + ", sportImageView=" + str3 + ", isBackImageViewVisible=" + z + ", isTypePreMatch=" + z2 + ", tabNames=" + list + ", streamEnded=" + i + ", linkBroadcast=" + str4 + ", isNeedStatsTab=" + z3 + ", eventTime=" + str5 + ", backgroundUrl=" + str6 + ")";
    }

    public ActionBarPresentationModel(String titleTextView, String subtitleTextView, String sportImageView, boolean z, boolean z2, List<Integer> tabNames, int i, String str, boolean z3, String eventTime, String backgroundUrl) {
        Intrinsics.checkNotNullParameter(titleTextView, "titleTextView");
        Intrinsics.checkNotNullParameter(subtitleTextView, "subtitleTextView");
        Intrinsics.checkNotNullParameter(sportImageView, "sportImageView");
        Intrinsics.checkNotNullParameter(tabNames, "tabNames");
        Intrinsics.checkNotNullParameter(eventTime, "eventTime");
        Intrinsics.checkNotNullParameter(backgroundUrl, "backgroundUrl");
        this.titleTextView = titleTextView;
        this.subtitleTextView = subtitleTextView;
        this.sportImageView = sportImageView;
        this.isBackImageViewVisible = z;
        this.isTypePreMatch = z2;
        this.tabNames = tabNames;
        this.streamEnded = i;
        this.linkBroadcast = str;
        this.isNeedStatsTab = z3;
        this.eventTime = eventTime;
        this.backgroundUrl = backgroundUrl;
    }

    public /* synthetic */ ActionBarPresentationModel(String str, String str2, String str3, boolean z, boolean z2, List list, int i, String str4, boolean z3, String str5, String str6, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z, z2, list, (i2 & 64) != 0 ? 0 : i, str4, z3, str5, str6);
    }

    public final String getTitleTextView() {
        return this.titleTextView;
    }

    public final String getSubtitleTextView() {
        return this.subtitleTextView;
    }

    public final String getSportImageView() {
        return this.sportImageView;
    }

    public final boolean isBackImageViewVisible() {
        return this.isBackImageViewVisible;
    }

    public final boolean isTypePreMatch() {
        return this.isTypePreMatch;
    }

    public final List<Integer> getTabNames() {
        return this.tabNames;
    }

    public final int getStreamEnded() {
        return this.streamEnded;
    }

    public final String getLinkBroadcast() {
        return this.linkBroadcast;
    }

    public final boolean isNeedStatsTab() {
        return this.isNeedStatsTab;
    }

    public final String getEventTime() {
        return this.eventTime;
    }

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }
}

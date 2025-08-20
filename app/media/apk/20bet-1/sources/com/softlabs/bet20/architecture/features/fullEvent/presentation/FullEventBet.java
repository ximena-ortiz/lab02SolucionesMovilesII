package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b)\b\u0087\b\u0018\u00002\u00020\u0001Bc\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\u0002\u0010\u0016J\t\u0010-\u001a\u00020\u0003HÆ\u0003J\t\u0010.\u001a\u00020\u0013HÆ\u0003J\u0010\u0010/\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0002\u0010\u0018J\t\u00100\u001a\u00020\u0005HÆ\u0003J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\bHÆ\u0003J\t\u00103\u001a\u00020\nHÆ\u0003J\t\u00104\u001a\u00020\fHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\t\u00106\u001a\u00020\u0010HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u0080\u0001\u00108\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0002\u00109J\u0013\u0010:\u001a\u00020\u00052\b\u0010;\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010<\u001a\u00020\u0015HÖ\u0001J\t\u0010=\u001a\u00020\u0003HÖ\u0001R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0004\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u001c\"\u0004\b\u001f\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010#R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,¨\u0006>"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBet;", "", "name", "", "isBet", "", "marketSpecifiers", "rootBackground", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;", "rootTouchListener", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/TouchListenerState;", "lightCoefWithAnimation", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/CoefWithAnimation;", "couponAddRequestData", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "stateClickOnBet", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ClickOnBet;", "isShowLoadingAnimation", "oldId", "", "columnsNeedInOneRow", "", "(Ljava/lang/String;ZLjava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/TouchListenerState;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/CoefWithAnimation;Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ClickOnBet;ZJLjava/lang/Integer;)V", "getColumnsNeedInOneRow", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCouponAddRequestData", "()Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "()Z", "setBet", "(Z)V", "setShowLoadingAnimation", "getLightCoefWithAnimation", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/CoefWithAnimation;", "getMarketSpecifiers", "()Ljava/lang/String;", "getName", "getOldId", "()J", "getRootBackground", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;", "getRootTouchListener", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/TouchListenerState;", "getStateClickOnBet", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ClickOnBet;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;ZLjava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/TouchListenerState;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/CoefWithAnimation;Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/ClickOnBet;ZJLjava/lang/Integer;)Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventBet;", "equals", "other", "hashCode", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FullEventBet {
    public static final int $stable = 8;
    private final Integer columnsNeedInOneRow;
    private final CouponAddRequestData couponAddRequestData;
    private boolean isBet;
    private boolean isShowLoadingAnimation;
    private final CoefWithAnimation lightCoefWithAnimation;
    private final String marketSpecifiers;
    private final String name;
    private final long oldId;
    private final FullEventOutcomeStatus rootBackground;
    private final TouchListenerState rootTouchListener;
    private final ClickOnBet stateClickOnBet;

    public final String component1() {
        return this.name;
    }

    public final long component10() {
        return this.oldId;
    }

    public final Integer component11() {
        return this.columnsNeedInOneRow;
    }

    public final boolean component2() {
        return this.isBet;
    }

    public final String component3() {
        return this.marketSpecifiers;
    }

    public final FullEventOutcomeStatus component4() {
        return this.rootBackground;
    }

    public final TouchListenerState component5() {
        return this.rootTouchListener;
    }

    public final CoefWithAnimation component6() {
        return this.lightCoefWithAnimation;
    }

    public final CouponAddRequestData component7() {
        return this.couponAddRequestData;
    }

    public final ClickOnBet component8() {
        return this.stateClickOnBet;
    }

    public final boolean component9() {
        return this.isShowLoadingAnimation;
    }

    public final FullEventBet copy(String name, boolean z, String marketSpecifiers, FullEventOutcomeStatus rootBackground, TouchListenerState rootTouchListener, CoefWithAnimation lightCoefWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet stateClickOnBet, boolean z2, long j, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(marketSpecifiers, "marketSpecifiers");
        Intrinsics.checkNotNullParameter(rootBackground, "rootBackground");
        Intrinsics.checkNotNullParameter(rootTouchListener, "rootTouchListener");
        Intrinsics.checkNotNullParameter(lightCoefWithAnimation, "lightCoefWithAnimation");
        Intrinsics.checkNotNullParameter(stateClickOnBet, "stateClickOnBet");
        return new FullEventBet(name, z, marketSpecifiers, rootBackground, rootTouchListener, lightCoefWithAnimation, couponAddRequestData, stateClickOnBet, z2, j, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FullEventBet) {
            FullEventBet fullEventBet = (FullEventBet) obj;
            return Intrinsics.areEqual(this.name, fullEventBet.name) && this.isBet == fullEventBet.isBet && Intrinsics.areEqual(this.marketSpecifiers, fullEventBet.marketSpecifiers) && this.rootBackground == fullEventBet.rootBackground && this.rootTouchListener == fullEventBet.rootTouchListener && Intrinsics.areEqual(this.lightCoefWithAnimation, fullEventBet.lightCoefWithAnimation) && Intrinsics.areEqual(this.couponAddRequestData, fullEventBet.couponAddRequestData) && this.stateClickOnBet == fullEventBet.stateClickOnBet && this.isShowLoadingAnimation == fullEventBet.isShowLoadingAnimation && this.oldId == fullEventBet.oldId && Intrinsics.areEqual(this.columnsNeedInOneRow, fullEventBet.columnsNeedInOneRow);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.name.hashCode() * 31;
        boolean z = this.isBet;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int hashCode2 = (((((((((hashCode + i) * 31) + this.marketSpecifiers.hashCode()) * 31) + this.rootBackground.hashCode()) * 31) + this.rootTouchListener.hashCode()) * 31) + this.lightCoefWithAnimation.hashCode()) * 31;
        CouponAddRequestData couponAddRequestData = this.couponAddRequestData;
        int hashCode3 = (((hashCode2 + (couponAddRequestData == null ? 0 : couponAddRequestData.hashCode())) * 31) + this.stateClickOnBet.hashCode()) * 31;
        boolean z2 = this.isShowLoadingAnimation;
        int m = (((hashCode3 + (z2 ? 1 : z2 ? 1 : 0)) * 31) + EventListDomainData$$ExternalSyntheticBackport0.m(this.oldId)) * 31;
        Integer num = this.columnsNeedInOneRow;
        return m + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        String str = this.name;
        boolean z = this.isBet;
        String str2 = this.marketSpecifiers;
        FullEventOutcomeStatus fullEventOutcomeStatus = this.rootBackground;
        TouchListenerState touchListenerState = this.rootTouchListener;
        CoefWithAnimation coefWithAnimation = this.lightCoefWithAnimation;
        CouponAddRequestData couponAddRequestData = this.couponAddRequestData;
        ClickOnBet clickOnBet = this.stateClickOnBet;
        boolean z2 = this.isShowLoadingAnimation;
        long j = this.oldId;
        Integer num = this.columnsNeedInOneRow;
        return "FullEventBet(name=" + str + ", isBet=" + z + ", marketSpecifiers=" + str2 + ", rootBackground=" + fullEventOutcomeStatus + ", rootTouchListener=" + touchListenerState + ", lightCoefWithAnimation=" + coefWithAnimation + ", couponAddRequestData=" + couponAddRequestData + ", stateClickOnBet=" + clickOnBet + ", isShowLoadingAnimation=" + z2 + ", oldId=" + j + ", columnsNeedInOneRow=" + num + ")";
    }

    public FullEventBet(String name, boolean z, String marketSpecifiers, FullEventOutcomeStatus rootBackground, TouchListenerState rootTouchListener, CoefWithAnimation lightCoefWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet stateClickOnBet, boolean z2, long j, Integer num) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(marketSpecifiers, "marketSpecifiers");
        Intrinsics.checkNotNullParameter(rootBackground, "rootBackground");
        Intrinsics.checkNotNullParameter(rootTouchListener, "rootTouchListener");
        Intrinsics.checkNotNullParameter(lightCoefWithAnimation, "lightCoefWithAnimation");
        Intrinsics.checkNotNullParameter(stateClickOnBet, "stateClickOnBet");
        this.name = name;
        this.isBet = z;
        this.marketSpecifiers = marketSpecifiers;
        this.rootBackground = rootBackground;
        this.rootTouchListener = rootTouchListener;
        this.lightCoefWithAnimation = lightCoefWithAnimation;
        this.couponAddRequestData = couponAddRequestData;
        this.stateClickOnBet = stateClickOnBet;
        this.isShowLoadingAnimation = z2;
        this.oldId = j;
        this.columnsNeedInOneRow = num;
    }

    public /* synthetic */ FullEventBet(String str, boolean z, String str2, FullEventOutcomeStatus fullEventOutcomeStatus, TouchListenerState touchListenerState, CoefWithAnimation coefWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet clickOnBet, boolean z2, long j, Integer num, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, str2, fullEventOutcomeStatus, touchListenerState, coefWithAnimation, couponAddRequestData, clickOnBet, z2, j, num);
    }

    public final String getName() {
        return this.name;
    }

    public final boolean isBet() {
        return this.isBet;
    }

    public final void setBet(boolean z) {
        this.isBet = z;
    }

    public final String getMarketSpecifiers() {
        return this.marketSpecifiers;
    }

    public final FullEventOutcomeStatus getRootBackground() {
        return this.rootBackground;
    }

    public final TouchListenerState getRootTouchListener() {
        return this.rootTouchListener;
    }

    public final CoefWithAnimation getLightCoefWithAnimation() {
        return this.lightCoefWithAnimation;
    }

    public final CouponAddRequestData getCouponAddRequestData() {
        return this.couponAddRequestData;
    }

    public final ClickOnBet getStateClickOnBet() {
        return this.stateClickOnBet;
    }

    public final boolean isShowLoadingAnimation() {
        return this.isShowLoadingAnimation;
    }

    public final void setShowLoadingAnimation(boolean z) {
        this.isShowLoadingAnimation = z;
    }

    public final long getOldId() {
        return this.oldId;
    }

    public final Integer getColumnsNeedInOneRow() {
        return this.columnsNeedInOneRow;
    }
}

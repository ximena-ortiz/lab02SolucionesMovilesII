package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import com.softlabs.bet20.architecture.core.common.eventlist.domain.EventListDomainData$$ExternalSyntheticBackport0;
import com.softlabs.bet20.architecture.features.fullEvent.presentation.FullEventOutcomeStatus;
import com.softlabs.core.domain.enums.OutcomeType;
import com.softlabs.network.model.response.coupon.CouponAddRequestData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0002\u0010\u0016J\t\u0010,\u001a\u00020\u0003HÆ\u0003J\t\u0010-\u001a\u00020\u0014HÆ\u0003J\t\u0010.\u001a\u00020\tHÆ\u0003J\t\u0010/\u001a\u00020\u0005HÆ\u0003J\t\u00100\u001a\u00020\u0007HÆ\u0003J\t\u00101\u001a\u00020\tHÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u00103\u001a\u00020\fHÆ\u0003J\t\u00104\u001a\u00020\u000eHÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0012HÆ\u0003J{\u00107\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\tHÆ\u0001J\u0013\u00108\u001a\u00020\t2\b\u00109\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010:\u001a\u00020;HÖ\u0001J\t\u0010<\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0015\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u001b\"\u0004\b\u001e\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0013\u001a\u00020\u0014¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+¨\u0006="}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OutrightBetPresentationModel;", "", "id", "", "name", "", "type", "Lcom/softlabs/core/domain/enums/OutcomeType;", "isBet", "", "marketSpecifiers", "rootBackground", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;", "rootTouchListener", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/TouchListenerState;", "lightOddsWithAnimation", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OddsWithAnimation;", "couponAddRequestData", "Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "stateClickOnBet", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ClickOnBet;", "isShowLoadingAnimation", "(JLjava/lang/String;Lcom/softlabs/core/domain/enums/OutcomeType;ZLjava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/TouchListenerState;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OddsWithAnimation;Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ClickOnBet;Z)V", "getCouponAddRequestData", "()Lcom/softlabs/network/model/response/coupon/CouponAddRequestData;", "getId", "()J", "()Z", "setBet", "(Z)V", "setShowLoadingAnimation", "getLightOddsWithAnimation", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OddsWithAnimation;", "getMarketSpecifiers", "()Ljava/lang/String;", "getName", "getRootBackground", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/FullEventOutcomeStatus;", "getRootTouchListener", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/TouchListenerState;", "getStateClickOnBet", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/ClickOnBet;", "getType", "()Lcom/softlabs/core/domain/enums/OutcomeType;", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OutrightBetPresentationModel {
    public static final int $stable = 8;
    private final CouponAddRequestData couponAddRequestData;
    private final long id;
    private boolean isBet;
    private boolean isShowLoadingAnimation;
    private final OddsWithAnimation lightOddsWithAnimation;
    private final String marketSpecifiers;
    private final String name;
    private final FullEventOutcomeStatus rootBackground;
    private final TouchListenerState rootTouchListener;
    private final ClickOnBet stateClickOnBet;
    private final OutcomeType type;

    public final long component1() {
        return this.id;
    }

    public final ClickOnBet component10() {
        return this.stateClickOnBet;
    }

    public final boolean component11() {
        return this.isShowLoadingAnimation;
    }

    public final String component2() {
        return this.name;
    }

    public final OutcomeType component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.isBet;
    }

    public final String component5() {
        return this.marketSpecifiers;
    }

    public final FullEventOutcomeStatus component6() {
        return this.rootBackground;
    }

    public final TouchListenerState component7() {
        return this.rootTouchListener;
    }

    public final OddsWithAnimation component8() {
        return this.lightOddsWithAnimation;
    }

    public final CouponAddRequestData component9() {
        return this.couponAddRequestData;
    }

    public final OutrightBetPresentationModel copy(long j, String name, OutcomeType type, boolean z, String str, FullEventOutcomeStatus rootBackground, TouchListenerState rootTouchListener, OddsWithAnimation lightOddsWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet stateClickOnBet, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(rootBackground, "rootBackground");
        Intrinsics.checkNotNullParameter(rootTouchListener, "rootTouchListener");
        Intrinsics.checkNotNullParameter(lightOddsWithAnimation, "lightOddsWithAnimation");
        Intrinsics.checkNotNullParameter(stateClickOnBet, "stateClickOnBet");
        return new OutrightBetPresentationModel(j, name, type, z, str, rootBackground, rootTouchListener, lightOddsWithAnimation, couponAddRequestData, stateClickOnBet, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OutrightBetPresentationModel) {
            OutrightBetPresentationModel outrightBetPresentationModel = (OutrightBetPresentationModel) obj;
            return this.id == outrightBetPresentationModel.id && Intrinsics.areEqual(this.name, outrightBetPresentationModel.name) && this.type == outrightBetPresentationModel.type && this.isBet == outrightBetPresentationModel.isBet && Intrinsics.areEqual(this.marketSpecifiers, outrightBetPresentationModel.marketSpecifiers) && this.rootBackground == outrightBetPresentationModel.rootBackground && this.rootTouchListener == outrightBetPresentationModel.rootTouchListener && Intrinsics.areEqual(this.lightOddsWithAnimation, outrightBetPresentationModel.lightOddsWithAnimation) && Intrinsics.areEqual(this.couponAddRequestData, outrightBetPresentationModel.couponAddRequestData) && this.stateClickOnBet == outrightBetPresentationModel.stateClickOnBet && this.isShowLoadingAnimation == outrightBetPresentationModel.isShowLoadingAnimation;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int m = ((((EventListDomainData$$ExternalSyntheticBackport0.m(this.id) * 31) + this.name.hashCode()) * 31) + this.type.hashCode()) * 31;
        boolean z = this.isBet;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (m + i) * 31;
        String str = this.marketSpecifiers;
        int hashCode = (((((((i2 + (str == null ? 0 : str.hashCode())) * 31) + this.rootBackground.hashCode()) * 31) + this.rootTouchListener.hashCode()) * 31) + this.lightOddsWithAnimation.hashCode()) * 31;
        CouponAddRequestData couponAddRequestData = this.couponAddRequestData;
        int hashCode2 = (((hashCode + (couponAddRequestData != null ? couponAddRequestData.hashCode() : 0)) * 31) + this.stateClickOnBet.hashCode()) * 31;
        boolean z2 = this.isShowLoadingAnimation;
        return hashCode2 + (z2 ? 1 : z2 ? 1 : 0);
    }

    public String toString() {
        long j = this.id;
        String str = this.name;
        OutcomeType outcomeType = this.type;
        boolean z = this.isBet;
        String str2 = this.marketSpecifiers;
        FullEventOutcomeStatus fullEventOutcomeStatus = this.rootBackground;
        TouchListenerState touchListenerState = this.rootTouchListener;
        OddsWithAnimation oddsWithAnimation = this.lightOddsWithAnimation;
        CouponAddRequestData couponAddRequestData = this.couponAddRequestData;
        ClickOnBet clickOnBet = this.stateClickOnBet;
        boolean z2 = this.isShowLoadingAnimation;
        return "OutrightBetPresentationModel(id=" + j + ", name=" + str + ", type=" + outcomeType + ", isBet=" + z + ", marketSpecifiers=" + str2 + ", rootBackground=" + fullEventOutcomeStatus + ", rootTouchListener=" + touchListenerState + ", lightOddsWithAnimation=" + oddsWithAnimation + ", couponAddRequestData=" + couponAddRequestData + ", stateClickOnBet=" + clickOnBet + ", isShowLoadingAnimation=" + z2 + ")";
    }

    public OutrightBetPresentationModel(long j, String name, OutcomeType type, boolean z, String str, FullEventOutcomeStatus rootBackground, TouchListenerState rootTouchListener, OddsWithAnimation lightOddsWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet stateClickOnBet, boolean z2) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(rootBackground, "rootBackground");
        Intrinsics.checkNotNullParameter(rootTouchListener, "rootTouchListener");
        Intrinsics.checkNotNullParameter(lightOddsWithAnimation, "lightOddsWithAnimation");
        Intrinsics.checkNotNullParameter(stateClickOnBet, "stateClickOnBet");
        this.id = j;
        this.name = name;
        this.type = type;
        this.isBet = z;
        this.marketSpecifiers = str;
        this.rootBackground = rootBackground;
        this.rootTouchListener = rootTouchListener;
        this.lightOddsWithAnimation = lightOddsWithAnimation;
        this.couponAddRequestData = couponAddRequestData;
        this.stateClickOnBet = stateClickOnBet;
        this.isShowLoadingAnimation = z2;
    }

    public /* synthetic */ OutrightBetPresentationModel(long j, String str, OutcomeType outcomeType, boolean z, String str2, FullEventOutcomeStatus fullEventOutcomeStatus, TouchListenerState touchListenerState, OddsWithAnimation oddsWithAnimation, CouponAddRequestData couponAddRequestData, ClickOnBet clickOnBet, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(j, str, outcomeType, (i & 8) != 0 ? false : z, (i & 16) != 0 ? null : str2, fullEventOutcomeStatus, touchListenerState, oddsWithAnimation, couponAddRequestData, clickOnBet, z2);
    }

    public final long getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final OutcomeType getType() {
        return this.type;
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

    public final OddsWithAnimation getLightOddsWithAnimation() {
        return this.lightOddsWithAnimation;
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
}

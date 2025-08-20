package com.softlabs.bet20.architecture.features.fullLeague.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullLeaguePresentationModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0004HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/OddsWithAnimation;", "", "()V", "coef", "", "animationState", "Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LightAnimationState;", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LightAnimationState;)V", "getAnimationState", "()Lcom/softlabs/bet20/architecture/features/fullLeague/presentation/LightAnimationState;", "getCoef", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OddsWithAnimation {
    public static final int $stable = 0;
    private final LightAnimationState animationState;
    private final String coef;

    public static /* synthetic */ OddsWithAnimation copy$default(OddsWithAnimation oddsWithAnimation, String str, LightAnimationState lightAnimationState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = oddsWithAnimation.coef;
        }
        if ((i & 2) != 0) {
            lightAnimationState = oddsWithAnimation.animationState;
        }
        return oddsWithAnimation.copy(str, lightAnimationState);
    }

    public final String component1() {
        return this.coef;
    }

    public final LightAnimationState component2() {
        return this.animationState;
    }

    public final OddsWithAnimation copy(String coef, LightAnimationState animationState) {
        Intrinsics.checkNotNullParameter(coef, "coef");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        return new OddsWithAnimation(coef, animationState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OddsWithAnimation) {
            OddsWithAnimation oddsWithAnimation = (OddsWithAnimation) obj;
            return Intrinsics.areEqual(this.coef, oddsWithAnimation.coef) && this.animationState == oddsWithAnimation.animationState;
        }
        return false;
    }

    public int hashCode() {
        return (this.coef.hashCode() * 31) + this.animationState.hashCode();
    }

    public String toString() {
        String str = this.coef;
        LightAnimationState lightAnimationState = this.animationState;
        return "OddsWithAnimation(coef=" + str + ", animationState=" + lightAnimationState + ")";
    }

    public OddsWithAnimation(String coef, LightAnimationState animationState) {
        Intrinsics.checkNotNullParameter(coef, "coef");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        this.coef = coef;
        this.animationState = animationState;
    }

    public final String getCoef() {
        return this.coef;
    }

    public final LightAnimationState getAnimationState() {
        return this.animationState;
    }

    public OddsWithAnimation() {
        this("--", LightAnimationState.NULL);
    }
}

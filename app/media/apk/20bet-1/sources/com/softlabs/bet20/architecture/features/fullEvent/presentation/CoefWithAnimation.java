package com.softlabs.bet20.architecture.features.fullEvent.presentation;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: FullEventPresentationModel.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/CoefWithAnimation;", "", "coef", "", "animationState", "Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/LightAnimationState;", "(Ljava/lang/String;Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/LightAnimationState;)V", "getAnimationState", "()Lcom/softlabs/bet20/architecture/features/fullEvent/presentation/LightAnimationState;", "getCoef", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CoefWithAnimation {
    public static final int $stable = 0;
    private final LightAnimationState animationState;
    private final String coef;

    public static /* synthetic */ CoefWithAnimation copy$default(CoefWithAnimation coefWithAnimation, String str, LightAnimationState lightAnimationState, int i, Object obj) {
        if ((i & 1) != 0) {
            str = coefWithAnimation.coef;
        }
        if ((i & 2) != 0) {
            lightAnimationState = coefWithAnimation.animationState;
        }
        return coefWithAnimation.copy(str, lightAnimationState);
    }

    public final String component1() {
        return this.coef;
    }

    public final LightAnimationState component2() {
        return this.animationState;
    }

    public final CoefWithAnimation copy(String coef, LightAnimationState animationState) {
        Intrinsics.checkNotNullParameter(coef, "coef");
        Intrinsics.checkNotNullParameter(animationState, "animationState");
        return new CoefWithAnimation(coef, animationState);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CoefWithAnimation) {
            CoefWithAnimation coefWithAnimation = (CoefWithAnimation) obj;
            return Intrinsics.areEqual(this.coef, coefWithAnimation.coef) && this.animationState == coefWithAnimation.animationState;
        }
        return false;
    }

    public int hashCode() {
        return (this.coef.hashCode() * 31) + this.animationState.hashCode();
    }

    public String toString() {
        String str = this.coef;
        LightAnimationState lightAnimationState = this.animationState;
        return "CoefWithAnimation(coef=" + str + ", animationState=" + lightAnimationState + ")";
    }

    public CoefWithAnimation(String coef, LightAnimationState animationState) {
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
}

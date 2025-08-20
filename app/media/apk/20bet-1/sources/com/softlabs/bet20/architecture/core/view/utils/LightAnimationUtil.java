package com.softlabs.bet20.architecture.core.view.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.widget.ImageView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LightAnimationUtil.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0002\u0003\u0004B\u0005¢\u0006\u0002\u0010\u0002¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/LightAnimationUtil;", "", "()V", "AnimationState", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LightAnimationUtil {
    public static final int $stable = 0;
    public static final Companion Companion = new Companion(null);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: LightAnimationUtil.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/LightAnimationUtil$AnimationState;", "", "(Ljava/lang/String;I)V", "UP", "DOWN", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class AnimationState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AnimationState[] $VALUES;
        public static final AnimationState UP = new AnimationState("UP", 0);
        public static final AnimationState DOWN = new AnimationState("DOWN", 1);

        private static final /* synthetic */ AnimationState[] $values() {
            return new AnimationState[]{UP, DOWN};
        }

        public static EnumEntries<AnimationState> getEntries() {
            return $ENTRIES;
        }

        public static AnimationState valueOf(String str) {
            return (AnimationState) Enum.valueOf(AnimationState.class, str);
        }

        public static AnimationState[] values() {
            return (AnimationState[]) $VALUES.clone();
        }

        private AnimationState(String str, int i) {
        }

        static {
            AnimationState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }

    /* compiled from: LightAnimationUtil.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J&\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\n¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/utils/LightAnimationUtil$Companion;", "", "()V", "animateOdds", "", "view", "Landroid/widget/ImageView;", "animationState", "Lcom/softlabs/bet20/architecture/core/view/utils/LightAnimationUtil$AnimationState;", "onAnimationStart", "Lkotlin/Function0;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void animateOdds$default(Companion companion, ImageView imageView, AnimationState animationState, Function0 function0, int i, Object obj) {
            if ((i & 4) != 0) {
                function0 = new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.utils.LightAnimationUtil$Companion$animateOdds$1
                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }
                };
            }
            companion.animateOdds(imageView, animationState, function0);
        }

        public final void animateOdds(final ImageView view, AnimationState animationState, Function0<Unit> onAnimationStart) {
            ObjectAnimator ofFloat;
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(animationState, "animationState");
            Intrinsics.checkNotNullParameter(onAnimationStart, "onAnimationStart");
            view.setVisibility(0);
            if (animationState == AnimationState.UP) {
                ofFloat = ObjectAnimator.ofFloat(view, "translationY", 0.0f, view.getHeight());
            } else {
                ofFloat = ObjectAnimator.ofFloat(view, "translationY", -view.getHeight(), 0.0f);
            }
            ObjectAnimator ofFloat2 = animationState == AnimationState.UP ? ObjectAnimator.ofFloat(view, "translationY", view.getY() + view.getHeight(), 0.0f) : ObjectAnimator.ofFloat(view, "translationY", 0.0f, -view.getHeight());
            ofFloat.setDuration(500L);
            ofFloat2.setDuration(500L);
            AnimatorSet animatorSet = new AnimatorSet();
            if (animationState == AnimationState.UP) {
                ofFloat.setStartDelay(500L);
                animatorSet.playSequentially(ofFloat2, ofFloat);
            } else {
                ofFloat2.setStartDelay(500L);
                animatorSet.playSequentially(ofFloat, ofFloat2);
            }
            animatorSet.start();
            onAnimationStart.invoke();
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.softlabs.bet20.architecture.core.view.utils.LightAnimationUtil$Companion$animateOdds$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    view.setVisibility(4);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationCancel(animation);
                    view.setVisibility(4);
                }
            });
        }
    }
}

package com.softlabs.bet20.architecture.features.more.bettorTournament.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewPager2ViewHeightAnimator.kt */
@Metadata(d1 = {"\u0000G\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\b\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00122\b\b\u0002\u0010\u0017\u001a\u00020\u0018J\u0014\u0010\u0019\u001a\u00020\u001a*\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u000b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/bettorTournament/utils/ViewPager2ViewHeightAnimator;", "", "()V", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "onPageChangeCallback", "com/softlabs/bet20/architecture/features/more/bettorTournament/utils/ViewPager2ViewHeightAnimator$onPageChangeCallback$1", "Lcom/softlabs/bet20/architecture/features/more/bettorTournament/utils/ViewPager2ViewHeightAnimator$onPageChangeCallback$1;", "value", "Landroidx/viewpager2/widget/ViewPager2;", "viewPager2", "getViewPager2", "()Landroidx/viewpager2/widget/ViewPager2;", "setViewPager2", "(Landroidx/viewpager2/widget/ViewPager2;)V", "getMeasuredViewHeightFor", "", "view", "Landroid/view/View;", "recalculate", GlobalKt.STORY_POSITION, "positionOffset", "", "addDisposableOnGlobalLayoutListener", "", "Landroid/view/ViewTreeObserver;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class ViewPager2ViewHeightAnimator {
    public static final int $stable = 8;
    private final ViewPager2ViewHeightAnimator$onPageChangeCallback$1 onPageChangeCallback = new ViewPager2.OnPageChangeCallback() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.utils.ViewPager2ViewHeightAnimator$onPageChangeCallback$1
        @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
        public void onPageScrolled(int i, float f, int i2) {
            super.onPageScrolled(i, f, i2);
            ViewPager2ViewHeightAnimator.this.recalculate(i, f);
        }
    };
    private ViewPager2 viewPager2;

    public final ViewPager2 getViewPager2() {
        return this.viewPager2;
    }

    public final void setViewPager2(ViewPager2 viewPager2) {
        if (Intrinsics.areEqual(this.viewPager2, viewPager2)) {
            return;
        }
        ViewPager2 viewPager22 = this.viewPager2;
        if (viewPager22 != null) {
            viewPager22.unregisterOnPageChangeCallback(this.onPageChangeCallback);
        }
        this.viewPager2 = viewPager2;
        if (viewPager2 != null) {
            viewPager2.registerOnPageChangeCallback(this.onPageChangeCallback);
        }
    }

    private final LinearLayoutManager getLayoutManager() {
        ViewPager2 viewPager2 = this.viewPager2;
        View childAt = viewPager2 != null ? viewPager2.getChildAt(0) : null;
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
        if (layoutManager instanceof LinearLayoutManager) {
            return (LinearLayoutManager) layoutManager;
        }
        return null;
    }

    public static /* synthetic */ LinearLayoutManager recalculate$default(ViewPager2ViewHeightAnimator viewPager2ViewHeightAnimator, int i, float f, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            f = 0.0f;
        }
        return viewPager2ViewHeightAnimator.recalculate(i, f);
    }

    public final LinearLayoutManager recalculate(int i, final float f) {
        ViewTreeObserver viewTreeObserver;
        LinearLayoutManager layoutManager = getLayoutManager();
        if (layoutManager != null) {
            final View findViewByPosition = layoutManager.findViewByPosition(i);
            if (findViewByPosition == null) {
                return layoutManager;
            }
            Intrinsics.checkNotNull(findViewByPosition);
            final View findViewByPosition2 = layoutManager.findViewByPosition(i + 1);
            final Function0<ViewPager2> function0 = new Function0<ViewPager2>() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.utils.ViewPager2ViewHeightAnimator$recalculate$1$setMeasure$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                public final ViewPager2 invoke() {
                    int measuredViewHeightFor;
                    int measuredViewHeightFor2;
                    ViewPager2 viewPager2 = ViewPager2ViewHeightAnimator.this.getViewPager2();
                    if (viewPager2 != null) {
                        ViewPager2ViewHeightAnimator viewPager2ViewHeightAnimator = ViewPager2ViewHeightAnimator.this;
                        View view = findViewByPosition;
                        View view2 = findViewByPosition2;
                        float f2 = f;
                        measuredViewHeightFor = viewPager2ViewHeightAnimator.getMeasuredViewHeightFor(view);
                        ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
                        if (view2 != null) {
                            measuredViewHeightFor2 = viewPager2ViewHeightAnimator.getMeasuredViewHeightFor(view2);
                            measuredViewHeightFor += (int) ((measuredViewHeightFor2 - measuredViewHeightFor) * f2);
                        }
                        layoutParams.height = measuredViewHeightFor;
                        viewPager2.setLayoutParams(layoutParams);
                        viewPager2.invalidate();
                        return viewPager2;
                    }
                    return null;
                }
            };
            ViewTreeObserver viewTreeObserver2 = findViewByPosition.getViewTreeObserver();
            Intrinsics.checkNotNullExpressionValue(viewTreeObserver2, "getViewTreeObserver(...)");
            addDisposableOnGlobalLayoutListener(viewTreeObserver2, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.utils.ViewPager2ViewHeightAnimator$$ExternalSyntheticLambda0
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewPager2ViewHeightAnimator.recalculate$lambda$2$lambda$0(Function0.this);
                }
            });
            if (findViewByPosition2 != null && (viewTreeObserver = findViewByPosition2.getViewTreeObserver()) != null) {
                Intrinsics.checkNotNull(viewTreeObserver);
                addDisposableOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.utils.ViewPager2ViewHeightAnimator$$ExternalSyntheticLambda1
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        ViewPager2ViewHeightAnimator.recalculate$lambda$2$lambda$1(Function0.this);
                    }
                });
            }
            function0.invoke();
            return layoutManager;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recalculate$lambda$2$lambda$0(Function0 setMeasure) {
        Intrinsics.checkNotNullParameter(setMeasure, "$setMeasure");
        setMeasure.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void recalculate$lambda$2$lambda$1(Function0 setMeasure) {
        Intrinsics.checkNotNullParameter(setMeasure, "$setMeasure");
        setMeasure.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getMeasuredViewHeightFor(View view) {
        view.measure(View.MeasureSpec.makeMeasureSpec(view.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        return view.getMeasuredHeight();
    }

    private final void addDisposableOnGlobalLayoutListener(final ViewTreeObserver viewTreeObserver, final ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.softlabs.bet20.architecture.features.more.bettorTournament.utils.ViewPager2ViewHeightAnimator$addDisposableOnGlobalLayoutListener$1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
                onGlobalLayoutListener.onGlobalLayout();
            }
        });
    }
}

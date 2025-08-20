package com.softlabs.bet20.architecture.core.view.snacks;

import android.view.MotionEvent;
import android.view.View;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: OnlyUpSwipeListener.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u001c\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u000e\u0010\n\u001a\u00020\u000bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/snacks/OnlyUpSwipeListener;", "Landroid/view/View$OnTouchListener;", "actionSwipe", "Lkotlin/Function0;", "", "actionClick", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "getActionClick", "()Lkotlin/jvm/functions/Function0;", "getActionSwipe", "minDistance", "", "y1", "", "y2", "onTouch", "", "p0", "Landroid/view/View;", "p1", "Landroid/view/MotionEvent;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class OnlyUpSwipeListener implements View.OnTouchListener {
    public static final int $stable = 8;
    private final Function0<Unit> actionClick;
    private final Function0<Unit> actionSwipe;
    private final int minDistance;
    private float y1;
    private float y2;

    public OnlyUpSwipeListener(Function0<Unit> actionSwipe, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(actionSwipe, "actionSwipe");
        this.actionSwipe = actionSwipe;
        this.actionClick = function0;
        this.minDistance = 150;
    }

    public /* synthetic */ OnlyUpSwipeListener(Function0 function0, Function0 function02, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function0, (i & 2) != 0 ? null : function02);
    }

    public final Function0<Unit> getActionClick() {
        return this.actionClick;
    }

    public final Function0<Unit> getActionSwipe() {
        return this.actionSwipe;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.y1 = motionEvent.getY();
            return false;
        }
        if (action == 1) {
            float y = motionEvent.getY();
            this.y2 = y;
            float f = y - this.y1;
            if (f < 0.0f && Math.abs(f) > this.minDistance) {
                this.actionSwipe.invoke();
            } else {
                Function0<Unit> function0 = this.actionClick;
                if (function0 != null) {
                    function0.invoke();
                }
                return false;
            }
        }
        return true;
    }
}

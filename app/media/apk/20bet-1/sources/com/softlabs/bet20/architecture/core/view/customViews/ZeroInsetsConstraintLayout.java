package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.WindowInsets;
import androidx.constraintlayout.widget.ConstraintLayout;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ZeroInsetsConstraintLayout.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B#\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0013H\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/ZeroInsetsConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mInsets", "", "getMInsets", "()[I", "computeSystemWindowInsets", "Landroid/view/WindowInsets;", "in", "outLocalInsets", "Landroid/graphics/Rect;", "fitSystemWindows", "", "insets", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ZeroInsetsConstraintLayout extends ConstraintLayout {
    public static final int $stable = 8;
    private final int[] mInsets;

    public final int[] getMInsets() {
        return this.mInsets;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZeroInsetsConstraintLayout(Context context) {
        super(context);
        Intrinsics.checkNotNull(context);
        this.mInsets = new int[4];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZeroInsetsConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNull(context);
        this.mInsets = new int[4];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZeroInsetsConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNull(context);
        this.mInsets = new int[4];
    }

    @Override // android.view.View
    public WindowInsets computeSystemWindowInsets(WindowInsets in, Rect outLocalInsets) {
        Intrinsics.checkNotNullParameter(in, "in");
        Intrinsics.checkNotNullParameter(outLocalInsets, "outLocalInsets");
        outLocalInsets.left = 0;
        outLocalInsets.top = 0;
        outLocalInsets.right = 0;
        WindowInsets computeSystemWindowInsets = super.computeSystemWindowInsets(in, outLocalInsets);
        Intrinsics.checkNotNullExpressionValue(computeSystemWindowInsets, "computeSystemWindowInsets(...)");
        return computeSystemWindowInsets;
    }

    @Override // android.view.View
    protected boolean fitSystemWindows(Rect insets) {
        Intrinsics.checkNotNullParameter(insets, "insets");
        this.mInsets[0] = insets.left;
        this.mInsets[1] = insets.top;
        this.mInsets[2] = insets.right;
        insets.left = 0;
        insets.top = 0;
        insets.right = 0;
        return super.fitSystemWindows(insets);
    }
}

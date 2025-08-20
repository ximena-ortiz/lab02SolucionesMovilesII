package com.softlabs.bet20.architecture.core.common.utlis;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.objectweb.asm.Opcodes;
/* compiled from: MetricsUtils.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u001a\u0012\u0010\u0004\u001a\u00020\u0001*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0003\u001a\n\u0010\u0006\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\u0007\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\b\u001a\u00020\u0005*\u00020\u0005\u001a\n\u0010\b\u001a\u00020\u0001*\u00020\u0001\u001a\n\u0010\t\u001a\u00020\u0005*\u00020\u0005¨\u0006\n"}, d2 = {"dpToPx", "", "context", "Landroid/content/Context;", "spToPx", "", "toDp", "toDpi", "toPix", "toSp", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class MetricsUtilsKt {
    public static final int toDp(int i) {
        return (int) (i / Resources.getSystem().getDisplayMetrics().density);
    }

    public static final int toPix(int i) {
        return (int) (i * Resources.getSystem().getDisplayMetrics().density);
    }

    public static final float toSp(float f) {
        return f * Resources.getSystem().getDisplayMetrics().scaledDensity;
    }

    public static final float toPix(float f) {
        return f * Resources.getSystem().getDisplayMetrics().density;
    }

    public static final float toDp(float f) {
        return f / Resources.getSystem().getDisplayMetrics().density;
    }

    public static final float toDpi(float f) {
        return TypedValue.applyDimension(1, f, Resources.getSystem().getDisplayMetrics());
    }

    public static final int dpToPx(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
        return MathKt.roundToInt(i * (displayMetrics.xdpi / ((float) Opcodes.IF_ICMPNE)));
    }

    public static final int spToPx(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return MathKt.roundToInt(TypedValue.applyDimension(2, f, context.getResources().getDisplayMetrics()));
    }
}

package com.softlabs.bet20.architecture.core.view.snacks;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.skydoves.balloon.Balloon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SnackUtil.kt */
@Metadata(d1 = {"\u0000 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001e\u0010\u0006\u001a\n \u0002*\u0004\u0018\u00010\u00070\u0007*\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0000\u001a\u001e\u0010\b\u001a\n \u0002*\u0004\u0018\u00010\t0\t*\u00020\u00032\b\b\u0001\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\n"}, d2 = {"findView", "Landroid/view/View;", "kotlin.jvm.PlatformType", "Lcom/skydoves/balloon/Balloon;", "id", "", "getImageView", "Landroid/widget/ImageView;", "getTextView", "Landroid/widget/TextView;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SnackUtilKt {
    public static final View findView(Balloon balloon, int i) {
        Intrinsics.checkNotNullParameter(balloon, "<this>");
        return balloon.getContentView().findViewById(i);
    }

    public static final TextView getTextView(Balloon balloon, int i) {
        Intrinsics.checkNotNullParameter(balloon, "<this>");
        return (TextView) balloon.getContentView().findViewById(i);
    }

    public static final ImageView getImageView(Balloon balloon, int i) {
        Intrinsics.checkNotNullParameter(balloon, "<this>");
        return (ImageView) balloon.getContentView().findViewById(i);
    }
}

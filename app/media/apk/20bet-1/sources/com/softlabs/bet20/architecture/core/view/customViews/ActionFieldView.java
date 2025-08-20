package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.LayoutActionFieldBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ActionFieldView.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J5\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u000e\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014J\u000e\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\tR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/ActionFieldView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/LayoutActionFieldBinding;", "grayIndicatorIsVisible", "", "removeArrow", "", "setUp", "imageResource", "detailsText", "", "text", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Landroid/view/View$OnClickListener;", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "updateGrayIndicator", "updateRedIndicator", "count", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ActionFieldView extends LinearLayout {
    public static final int $stable = 8;
    private final LayoutActionFieldBinding binding;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionFieldView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionFieldView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ActionFieldView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutActionFieldBinding inflate = LayoutActionFieldBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public static /* synthetic */ void setUp$default(ActionFieldView actionFieldView, Integer num, String str, String str2, View.OnClickListener onClickListener, int i, Object obj) {
        if ((i & 1) != 0) {
            num = null;
        }
        if ((i & 2) != 0) {
            str = null;
        }
        actionFieldView.setUp(num, str, str2, onClickListener);
    }

    public final void setUp(Integer num, String str, String text, View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (num == null) {
            this.binding.imageHolder.setVisibility(8);
        } else {
            this.binding.image.setImageDrawable(ContextCompat.getDrawable(getContext(), num.intValue()));
        }
        if (str != null) {
            this.binding.detailsText.setText(str);
            removeArrow();
        }
        this.binding.textView.setText(text);
        this.binding.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        this.binding.getRoot().setOnClickListener(listener);
    }

    public final void updateGrayIndicator(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String str = text;
        this.binding.greyCountView.setVisibility(str.length() == 0 ? 8 : 0);
        this.binding.greyCountView.setText(str);
        View spacerBetweenArrowAndGrayCount = this.binding.spacerBetweenArrowAndGrayCount;
        Intrinsics.checkNotNullExpressionValue(spacerBetweenArrowAndGrayCount, "spacerBetweenArrowAndGrayCount");
        TextView redCountView = this.binding.redCountView;
        Intrinsics.checkNotNullExpressionValue(redCountView, "redCountView");
        spacerBetweenArrowAndGrayCount.setVisibility((redCountView.getVisibility() == 0) ^ true ? 0 : 8);
    }

    public final boolean grayIndicatorIsVisible() {
        TextView greyCountView = this.binding.greyCountView;
        Intrinsics.checkNotNullExpressionValue(greyCountView, "greyCountView");
        return greyCountView.getVisibility() == 0;
    }

    public final void updateRedIndicator(int i) {
        View spacerBetweenArrowAndGrayCount = this.binding.spacerBetweenArrowAndGrayCount;
        Intrinsics.checkNotNullExpressionValue(spacerBetweenArrowAndGrayCount, "spacerBetweenArrowAndGrayCount");
        spacerBetweenArrowAndGrayCount.setVisibility(i == 0 ? 0 : 8);
        if (i == 0) {
            this.binding.redCountView.setVisibility(8);
            return;
        }
        this.binding.redCountView.setVisibility(0);
        this.binding.redCountView.setText(String.valueOf(i));
    }

    public final void removeArrow() {
        this.binding.arrow.setVisibility(8);
    }
}

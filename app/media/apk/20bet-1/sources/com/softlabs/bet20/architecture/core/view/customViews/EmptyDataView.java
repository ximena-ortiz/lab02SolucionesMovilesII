package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.google.firebase.messaging.Constants;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ViewEmptyDataBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EmptyDataView.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001:\u0001\u001dB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0013\u001a\u00020\u0014JA\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0018\u001a\u00020\t2\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u001cR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/EmptyDataView;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "actionButtonClickListener", "Lcom/softlabs/bet20/architecture/core/view/customViews/EmptyDataView$ActionButtonClickListener;", "getActionButtonClickListener", "()Lcom/softlabs/bet20/architecture/core/view/customViews/EmptyDataView$ActionButtonClickListener;", "setActionButtonClickListener", "(Lcom/softlabs/bet20/architecture/core/view/customViews/EmptyDataView$ActionButtonClickListener;)V", "binding", "Lcom/softlabs/bet20/databinding/ViewEmptyDataBinding;", "hideActionButton", "", "showError", "animRes", Constants.IPC_BUNDLE_KEY_SEND_ERROR, "errorDescriptionId", "errorDescriptionText", "", "actionText", "(IIILjava/lang/String;Ljava/lang/Integer;)V", "ActionButtonClickListener", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public class EmptyDataView extends FrameLayout {
    public static final int $stable = 8;
    private ActionButtonClickListener actionButtonClickListener;
    private final ViewEmptyDataBinding binding;

    /* compiled from: EmptyDataView.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/EmptyDataView$ActionButtonClickListener;", "", "onClick", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface ActionButtonClickListener {
        void onClick();
    }

    public final ActionButtonClickListener getActionButtonClickListener() {
        return this.actionButtonClickListener;
    }

    public final void setActionButtonClickListener(ActionButtonClickListener actionButtonClickListener) {
        this.actionButtonClickListener = actionButtonClickListener;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmptyDataView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmptyDataView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmptyDataView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewEmptyDataBinding inflate = ViewEmptyDataBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        inflate.actionButton.setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
    }

    public static /* synthetic */ void showError$default(EmptyDataView emptyDataView, int i, int i2, int i3, String str, Integer num, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showError");
        }
        if ((i4 & 1) != 0) {
            i = R.raw.went_wrong_anim;
        }
        if ((i4 & 2) != 0) {
            i2 = R.string.wrongData1;
        }
        int i5 = i2;
        if ((i4 & 4) != 0) {
            i3 = R.string.wrongData2;
        }
        emptyDataView.showError(i, i5, i3, (i4 & 8) != 0 ? null : str, (i4 & 16) != 0 ? null : num);
    }

    public final void showError(int i, int i2, int i3, String str, Integer num) {
        this.binding.errorImage.setAnimation(i);
        this.binding.errorImage.playAnimation();
        this.binding.errorText.setText(i2);
        TextView textView = this.binding.errorDescription;
        String str2 = str;
        if (str2 == null || str2.length() == 0) {
            str2 = getResources().getString(i3);
        }
        textView.setText(str2);
        if (num != null) {
            this.binding.actionButton.setVisibility(0);
            this.binding.actionButton.setText(num.intValue());
            this.binding.actionButton.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.EmptyDataView$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    EmptyDataView.showError$lambda$0(EmptyDataView.this, view);
                }
            });
            return;
        }
        this.binding.actionButton.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showError$lambda$0(EmptyDataView this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActionButtonClickListener actionButtonClickListener = this$0.actionButtonClickListener;
        if (actionButtonClickListener != null) {
            actionButtonClickListener.onClick();
        }
    }

    public final void hideActionButton() {
        this.binding.actionButton.setVisibility(8);
    }
}

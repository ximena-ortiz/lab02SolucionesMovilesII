package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.os.CountDownTimer;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.utils.ListenersUtil;
import com.softlabs.bet20.databinding.ViewTimerButtonBinding;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: TimerButton.kt */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0006\u0010\u0017\u001a\u00020\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0002J\u0006\u0010\u0019\u001a\u00020\u0016J\u001e\u0010\u001a\u001a\u00020\u00162\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\tJ\b\u0010\u001e\u001a\u00020\u0016H\u0002J\u000e\u0010\u001f\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\tJ\u0006\u0010 \u001a\u00020\u0016R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/TimerButton;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewTimerButtonBinding;", "isResend", "", "()Z", "setResend", "(Z)V", "isValidationSuccess", "setValidationSuccess", "timer", "disableSendBtnState", "", "enableSendBtnState", "hideKeyboard", "onFinishBtnState", "setClickListener", "action", "Lkotlin/Function0;", "waitingTimer", "startTimer", "startWaiting", "waitingSendBtnState", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TimerButton extends FrameLayout {
    public static final int $stable = 8;
    private final ViewTimerButtonBinding binding;
    private boolean isResend;
    private boolean isValidationSuccess;
    private int timer;

    public final boolean isResend() {
        return this.isResend;
    }

    public final void setResend(boolean z) {
        this.isResend = z;
    }

    public final boolean isValidationSuccess() {
        return this.isValidationSuccess;
    }

    public final void setValidationSuccess(boolean z) {
        this.isValidationSuccess = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimerButton(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimerButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerButton(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewTimerButtonBinding inflate = ViewTimerButtonBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
    }

    public final void setClickListener(final Function0<Unit> function0, final int i) {
        this.binding.getRoot().setOnTouchListener(ListenersUtil.INSTANCE.onTouch());
        this.binding.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.TimerButton$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TimerButton.setClickListener$lambda$0(TimerButton.this, i, function0, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickListener$lambda$0(TimerButton this$0, int i, Function0 function0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startWaiting(i);
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void startWaiting(int i) {
        hideKeyboard();
        this.timer = i;
        this.isResend = true;
        waitingSendBtnState();
        startTimer();
    }

    private final void hideKeyboard() {
        Object systemService = getContext().getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        ((InputMethodManager) systemService).hideSoftInputFromWindow(getWindowToken(), 0);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [com.softlabs.bet20.architecture.core.view.customViews.TimerButton$startTimer$1] */
    private final void startTimer() {
        final long j = this.timer * 1000;
        new CountDownTimer(j) { // from class: com.softlabs.bet20.architecture.core.view.customViews.TimerButton$startTimer$1
            @Override // android.os.CountDownTimer
            public void onTick(long j2) {
                ViewTimerButtonBinding viewTimerButtonBinding;
                int i;
                ViewTimerButtonBinding viewTimerButtonBinding2;
                int i2;
                viewTimerButtonBinding = TimerButton.this.binding;
                viewTimerButtonBinding.resendButton.setEnabled(false);
                TimerButton timerButton = TimerButton.this;
                i = timerButton.timer;
                timerButton.timer = i - 1;
                viewTimerButtonBinding2 = TimerButton.this.binding;
                TextView textView = viewTimerButtonBinding2.waitingTextView;
                i2 = TimerButton.this.timer;
                textView.setText(":" + i2);
            }

            @Override // android.os.CountDownTimer
            public void onFinish() {
                TimerButton.this.onFinishBtnState();
            }
        }.start();
    }

    public final void onFinishBtnState() {
        ImageView imageViewSend = this.binding.imageViewSend;
        Intrinsics.checkNotNullExpressionValue(imageViewSend, "imageViewSend");
        imageViewSend.setVisibility(0);
        TextView waitingTextView = this.binding.waitingTextView;
        Intrinsics.checkNotNullExpressionValue(waitingTextView, "waitingTextView");
        waitingTextView.setVisibility(8);
        if (this.isValidationSuccess) {
            disableSendBtnState();
        } else {
            enableSendBtnState();
        }
        this.timer = 0;
    }

    public final void disableSendBtnState() {
        this.binding.resendButton.setEnabled(false);
        this.binding.resendButton.setBackgroundResource(R.drawable.bg_button_disabled);
        this.binding.imageViewSend.setImageResource(this.isResend ? R.drawable.ic_resend_email_gray : R.drawable.ic_send_email_gray);
    }

    public final void enableSendBtnState() {
        if (this.timer == 0) {
            this.binding.resendButton.setEnabled(true);
            this.binding.resendButton.setBackgroundResource(R.drawable.bg_green_selector_btn);
            this.binding.imageViewSend.setImageResource(this.isResend ? R.drawable.ic_resend_email : R.drawable.ic_send_email);
        }
    }

    public final void waitingSendBtnState() {
        ImageView imageViewSend = this.binding.imageViewSend;
        Intrinsics.checkNotNullExpressionValue(imageViewSend, "imageViewSend");
        imageViewSend.setVisibility(8);
        TextView waitingTextView = this.binding.waitingTextView;
        Intrinsics.checkNotNullExpressionValue(waitingTextView, "waitingTextView");
        waitingTextView.setVisibility(0);
        this.binding.resendButton.setBackgroundResource(R.drawable.bg_button_disabled);
    }
}

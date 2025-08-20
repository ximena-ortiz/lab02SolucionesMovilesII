package com.softlabs.bet20.architecture.core.view.customViews;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.google.android.material.textfield.TextInputEditText;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DetectKeyboardTextInputEditText.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\r\u001a\u00020\tH\u0002J\u0010\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u001a\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0016\u001a\u00020\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\fH\u0016J\"\u0010\u0018\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/DetectKeyboardTextInputEditText;", "Lcom/google/android/material/textfield/TextInputEditText;", "context", "Landroid/content/Context;", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "actionWhenKeyboardBecomeHide", "Lkotlin/Function0;", "", "actionWhenKeyboardBecomeVisible", "customOnFocusChangeListener", "Landroid/view/View$OnFocusChangeListener;", Session.JsonKeys.INIT, "onEditorAction", "actionCode", "", "onKeyPreIme", "", "keyCode", NotificationCompat.CATEGORY_EVENT, "Landroid/view/KeyEvent;", "setOnFocusChangeListener", "l", "setOnKeyboardVisibilityChangedListener", "actionWhenBecomeVisible", "actionWhenBecomeHide", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DetectKeyboardTextInputEditText extends TextInputEditText {
    public static final int $stable = 8;
    private Function0<Unit> actionWhenKeyboardBecomeHide;
    private Function0<Unit> actionWhenKeyboardBecomeVisible;
    private final View.OnFocusChangeListener customOnFocusChangeListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectKeyboardTextInputEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.customOnFocusChangeListener = new View.OnFocusChangeListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.DetectKeyboardTextInputEditText$$ExternalSyntheticLambda1
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                DetectKeyboardTextInputEditText.customOnFocusChangeListener$lambda$0(DetectKeyboardTextInputEditText.this, view, z);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void customOnFocusChangeListener$lambda$0(DetectKeyboardTextInputEditText this$0, View view, boolean z) {
        Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (!z || (function0 = this$0.actionWhenKeyboardBecomeVisible) == null) {
            return;
        }
        function0.invoke();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        Function0<Unit> function0;
        boolean z = false;
        if (keyEvent != null && keyEvent.getAction() == 0) {
            z = true;
        }
        if (z && i == 4 && (function0 = this.actionWhenKeyboardBecomeHide) != null) {
            function0.invoke();
        }
        return super.onKeyPreIme(i, keyEvent);
    }

    @Override // android.widget.TextView
    public void onEditorAction(int i) {
        Function0<Unit> function0;
        if (i == 6 && (function0 = this.actionWhenKeyboardBecomeHide) != null) {
            function0.invoke();
        }
        super.onEditorAction(i);
    }

    @Override // android.view.View
    public void setOnFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        super.setOnFocusChangeListener(onFocusChangeListener);
    }

    public final void setOnKeyboardVisibilityChangedListener(Function0<Unit> actionWhenBecomeVisible, Function0<Unit> actionWhenBecomeHide) {
        Intrinsics.checkNotNullParameter(actionWhenBecomeVisible, "actionWhenBecomeVisible");
        Intrinsics.checkNotNullParameter(actionWhenBecomeHide, "actionWhenBecomeHide");
        this.actionWhenKeyboardBecomeVisible = actionWhenBecomeVisible;
        this.actionWhenKeyboardBecomeHide = actionWhenBecomeHide;
        init();
    }

    private final void init() {
        setOnFocusChangeListener(this.customOnFocusChangeListener);
        setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.core.view.customViews.DetectKeyboardTextInputEditText$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DetectKeyboardTextInputEditText.init$lambda$1(DetectKeyboardTextInputEditText.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void init$lambda$1(DetectKeyboardTextInputEditText this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Function0<Unit> function0 = this$0.actionWhenKeyboardBecomeVisible;
        if (function0 != null) {
            function0.invoke();
        }
    }
}

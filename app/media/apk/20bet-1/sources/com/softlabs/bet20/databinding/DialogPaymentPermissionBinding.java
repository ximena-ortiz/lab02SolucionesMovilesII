package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
/* loaded from: classes6.dex */
public final class DialogPaymentPermissionBinding implements ViewBinding {
    public final CustomActionBar actionBar;
    public final AppCompatButton btnEdit;
    public final TextView btnNotNow;
    public final TextView descriptionPermission;
    public final LottieAnimationView imagePermission;
    private final ConstraintLayout rootView;
    public final TextView titlePermission;

    private DialogPaymentPermissionBinding(ConstraintLayout rootView, CustomActionBar actionBar, AppCompatButton btnEdit, TextView btnNotNow, TextView descriptionPermission, LottieAnimationView imagePermission, TextView titlePermission) {
        this.rootView = rootView;
        this.actionBar = actionBar;
        this.btnEdit = btnEdit;
        this.btnNotNow = btnNotNow;
        this.descriptionPermission = descriptionPermission;
        this.imagePermission = imagePermission;
        this.titlePermission = titlePermission;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static DialogPaymentPermissionBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogPaymentPermissionBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_payment_permission, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogPaymentPermissionBinding bind(View rootView) {
        int i = R.id.actionBar;
        CustomActionBar customActionBar = (CustomActionBar) ViewBindings.findChildViewById(rootView, R.id.actionBar);
        if (customActionBar != null) {
            i = R.id.btnEdit;
            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.btnEdit);
            if (appCompatButton != null) {
                i = R.id.btnNotNow;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.btnNotNow);
                if (textView != null) {
                    i = R.id.descriptionPermission;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionPermission);
                    if (textView2 != null) {
                        i = R.id.imagePermission;
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.imagePermission);
                        if (lottieAnimationView != null) {
                            i = R.id.titlePermission;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titlePermission);
                            if (textView3 != null) {
                                return new DialogPaymentPermissionBinding((ConstraintLayout) rootView, customActionBar, appCompatButton, textView, textView2, lottieAnimationView, textView3);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

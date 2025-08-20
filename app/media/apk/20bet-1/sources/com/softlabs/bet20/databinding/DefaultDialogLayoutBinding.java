package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class DefaultDialogLayoutBinding implements ViewBinding {
    public final FrameLayout animationHolder;
    public final LottieAnimationView animationImage;
    public final TextView descriptionDialog;
    public final Button noButton;
    private final LinearLayout rootView;
    public final TextView titleDialog;
    public final AppCompatButton yesButton;

    private DefaultDialogLayoutBinding(LinearLayout rootView, FrameLayout animationHolder, LottieAnimationView animationImage, TextView descriptionDialog, Button noButton, TextView titleDialog, AppCompatButton yesButton) {
        this.rootView = rootView;
        this.animationHolder = animationHolder;
        this.animationImage = animationImage;
        this.descriptionDialog = descriptionDialog;
        this.noButton = noButton;
        this.titleDialog = titleDialog;
        this.yesButton = yesButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DefaultDialogLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DefaultDialogLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.default_dialog_layout, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DefaultDialogLayoutBinding bind(View rootView) {
        int i = R.id.animationHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.animationHolder);
        if (frameLayout != null) {
            i = R.id.animationImage;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.animationImage);
            if (lottieAnimationView != null) {
                i = R.id.descriptionDialog;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionDialog);
                if (textView != null) {
                    i = R.id.noButton;
                    Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.noButton);
                    if (button != null) {
                        i = R.id.titleDialog;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleDialog);
                        if (textView2 != null) {
                            i = R.id.yesButton;
                            AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.yesButton);
                            if (appCompatButton != null) {
                                return new DefaultDialogLayoutBinding((LinearLayout) rootView, frameLayout, lottieAnimationView, textView, button, textView2, appCompatButton);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

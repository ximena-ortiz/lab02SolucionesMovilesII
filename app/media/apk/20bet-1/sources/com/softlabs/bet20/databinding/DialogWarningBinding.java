package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.GreenButtonView;
/* loaded from: classes6.dex */
public final class DialogWarningBinding implements ViewBinding {
    public final Button closeButton;
    public final TextView descriptionText;
    public final LottieAnimationView errorImage;
    public final FrameLayout imageHolder;
    public final TextView mainText;
    private final LinearLayout rootView;
    public final GreenButtonView supportButton;

    private DialogWarningBinding(LinearLayout rootView, Button closeButton, TextView descriptionText, LottieAnimationView errorImage, FrameLayout imageHolder, TextView mainText, GreenButtonView supportButton) {
        this.rootView = rootView;
        this.closeButton = closeButton;
        this.descriptionText = descriptionText;
        this.errorImage = errorImage;
        this.imageHolder = imageHolder;
        this.mainText = mainText;
        this.supportButton = supportButton;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static DialogWarningBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static DialogWarningBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.dialog_warning, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static DialogWarningBinding bind(View rootView) {
        int i = R.id.closeButton;
        Button button = (Button) ViewBindings.findChildViewById(rootView, R.id.closeButton);
        if (button != null) {
            i = R.id.descriptionText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionText);
            if (textView != null) {
                i = R.id.errorImage;
                LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.errorImage);
                if (lottieAnimationView != null) {
                    i = R.id.imageHolder;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
                    if (frameLayout != null) {
                        i = R.id.mainText;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.mainText);
                        if (textView2 != null) {
                            i = R.id.supportButton;
                            GreenButtonView greenButtonView = (GreenButtonView) ViewBindings.findChildViewById(rootView, R.id.supportButton);
                            if (greenButtonView != null) {
                                return new DialogWarningBinding((LinearLayout) rootView, button, textView, lottieAnimationView, frameLayout, textView2, greenButtonView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

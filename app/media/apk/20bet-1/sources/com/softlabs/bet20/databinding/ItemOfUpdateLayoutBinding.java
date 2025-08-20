package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemOfUpdateLayoutBinding implements ViewBinding {
    public final LottieAnimationView animationView;
    public final FrameLayout imageViewNeedUpdateIcon;
    private final ConstraintLayout rootView;
    public final TextView textViewAvailableUpdate;
    public final TextView textViewNewVersion;

    private ItemOfUpdateLayoutBinding(ConstraintLayout rootView, LottieAnimationView animationView, FrameLayout imageViewNeedUpdateIcon, TextView textViewAvailableUpdate, TextView textViewNewVersion) {
        this.rootView = rootView;
        this.animationView = animationView;
        this.imageViewNeedUpdateIcon = imageViewNeedUpdateIcon;
        this.textViewAvailableUpdate = textViewAvailableUpdate;
        this.textViewNewVersion = textViewNewVersion;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemOfUpdateLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemOfUpdateLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_of_update_layout, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemOfUpdateLayoutBinding bind(View rootView) {
        int i = R.id.animationView;
        LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.animationView);
        if (lottieAnimationView != null) {
            i = R.id.imageViewNeedUpdateIcon;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageViewNeedUpdateIcon);
            if (frameLayout != null) {
                i = R.id.textViewAvailableUpdate;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewAvailableUpdate);
                if (textView != null) {
                    i = R.id.textViewNewVersion;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textViewNewVersion);
                    if (textView2 != null) {
                        return new ItemOfUpdateLayoutBinding((ConstraintLayout) rootView, lottieAnimationView, frameLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

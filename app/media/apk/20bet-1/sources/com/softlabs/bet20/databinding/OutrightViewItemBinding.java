package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.lottie.LottieAnimationView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class OutrightViewItemBinding implements ViewBinding {
    public final TextView descriptionOutright;
    public final LottieAnimationView errorImage;
    public final Guideline guideline;
    private final ConstraintLayout rootView;
    public final TextView titleOutright;

    private OutrightViewItemBinding(ConstraintLayout rootView, TextView descriptionOutright, LottieAnimationView errorImage, Guideline guideline, TextView titleOutright) {
        this.rootView = rootView;
        this.descriptionOutright = descriptionOutright;
        this.errorImage = errorImage;
        this.guideline = guideline;
        this.titleOutright = titleOutright;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static OutrightViewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static OutrightViewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.outright_view_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static OutrightViewItemBinding bind(View rootView) {
        int i = R.id.descriptionOutright;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionOutright);
        if (textView != null) {
            i = R.id.errorImage;
            LottieAnimationView lottieAnimationView = (LottieAnimationView) ViewBindings.findChildViewById(rootView, R.id.errorImage);
            if (lottieAnimationView != null) {
                i = R.id.guideline;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.guideline);
                if (guideline != null) {
                    i = R.id.titleOutright;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleOutright);
                    if (textView2 != null) {
                        return new OutrightViewItemBinding((ConstraintLayout) rootView, textView, lottieAnimationView, guideline, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

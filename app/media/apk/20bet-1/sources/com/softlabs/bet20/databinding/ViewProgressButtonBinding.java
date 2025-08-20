package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewProgressButtonBinding implements ViewBinding {
    public final View crossBackground;
    public final ImageView crossImage;
    public final View outerCircular;
    public final CircularProgressIndicator progressBar;
    private final ConstraintLayout rootView;

    private ViewProgressButtonBinding(ConstraintLayout rootView, View crossBackground, ImageView crossImage, View outerCircular, CircularProgressIndicator progressBar) {
        this.rootView = rootView;
        this.crossBackground = crossBackground;
        this.crossImage = crossImage;
        this.outerCircular = outerCircular;
        this.progressBar = progressBar;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewProgressButtonBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewProgressButtonBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_progress_button, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewProgressButtonBinding bind(View rootView) {
        int i = R.id.crossBackground;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.crossBackground);
        if (findChildViewById != null) {
            i = R.id.crossImage;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.crossImage);
            if (imageView != null) {
                i = R.id.outerCircular;
                View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.outerCircular);
                if (findChildViewById2 != null) {
                    i = R.id.progressBar;
                    CircularProgressIndicator circularProgressIndicator = (CircularProgressIndicator) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                    if (circularProgressIndicator != null) {
                        return new ViewProgressButtonBinding((ConstraintLayout) rootView, findChildViewById, imageView, findChildViewById2, circularProgressIndicator);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

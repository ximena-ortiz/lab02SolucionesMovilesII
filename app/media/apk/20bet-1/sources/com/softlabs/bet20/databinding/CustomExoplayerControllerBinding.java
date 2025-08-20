package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class CustomExoplayerControllerBinding implements ViewBinding {
    public final ImageView fullScreen;
    public final ImageView play;
    private final ConstraintLayout rootView;
    public final ImageView volumeOn;

    private CustomExoplayerControllerBinding(ConstraintLayout rootView, ImageView fullScreen, ImageView play, ImageView volumeOn) {
        this.rootView = rootView;
        this.fullScreen = fullScreen;
        this.play = play;
        this.volumeOn = volumeOn;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static CustomExoplayerControllerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static CustomExoplayerControllerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.custom_exoplayer_controller, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static CustomExoplayerControllerBinding bind(View rootView) {
        int i = R.id.fullScreen;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.fullScreen);
        if (imageView != null) {
            i = R.id.play;
            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.play);
            if (imageView2 != null) {
                i = R.id.volumeOn;
                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.volumeOn);
                if (imageView3 != null) {
                    return new CustomExoplayerControllerBinding((ConstraintLayout) rootView, imageView, imageView2, imageView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

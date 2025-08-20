package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FullLeagueCustomActionBarBinding implements ViewBinding {
    public final ImageView backImageView;
    public final TextView dateDiapasonTextView;
    public final TextView leagueNameTextView;
    private final ConstraintLayout rootView;
    public final ShapeableImageView sportImage;
    public final FrameLayout sportImageHolder;
    public final ImageView sportImageView;

    private FullLeagueCustomActionBarBinding(ConstraintLayout rootView, ImageView backImageView, TextView dateDiapasonTextView, TextView leagueNameTextView, ShapeableImageView sportImage, FrameLayout sportImageHolder, ImageView sportImageView) {
        this.rootView = rootView;
        this.backImageView = backImageView;
        this.dateDiapasonTextView = dateDiapasonTextView;
        this.leagueNameTextView = leagueNameTextView;
        this.sportImage = sportImage;
        this.sportImageHolder = sportImageHolder;
        this.sportImageView = sportImageView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FullLeagueCustomActionBarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FullLeagueCustomActionBarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.full_league_custom_action_bar, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FullLeagueCustomActionBarBinding bind(View rootView) {
        int i = R.id.backImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backImageView);
        if (imageView != null) {
            i = R.id.dateDiapasonTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.dateDiapasonTextView);
            if (textView != null) {
                i = R.id.leagueNameTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.leagueNameTextView);
                if (textView2 != null) {
                    i = R.id.sportImage;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.sportImage);
                    if (shapeableImageView != null) {
                        i = R.id.sportImageHolder;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.sportImageHolder);
                        if (frameLayout != null) {
                            i = R.id.sportImageView;
                            ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportImageView);
                            if (imageView2 != null) {
                                return new FullLeagueCustomActionBarBinding((ConstraintLayout) rootView, imageView, textView, textView2, shapeableImageView, frameLayout, imageView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

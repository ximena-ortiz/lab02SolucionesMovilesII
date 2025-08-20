package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewEventStatBinding implements ViewBinding {
    public final ImageView noInternetImageView;
    public final CardView noInternetStub;
    private final LinearLayout rootView;
    public final TextView scoreTextView;
    public final ShapeableImageView team1ImageView;
    public final TextView team1TextView;
    public final ShapeableImageView team2ImageView;
    public final TextView team2TextView;
    public final ConstraintLayout webViewLayout;

    private ViewEventStatBinding(LinearLayout rootView, ImageView noInternetImageView, CardView noInternetStub, TextView scoreTextView, ShapeableImageView team1ImageView, TextView team1TextView, ShapeableImageView team2ImageView, TextView team2TextView, ConstraintLayout webViewLayout) {
        this.rootView = rootView;
        this.noInternetImageView = noInternetImageView;
        this.noInternetStub = noInternetStub;
        this.scoreTextView = scoreTextView;
        this.team1ImageView = team1ImageView;
        this.team1TextView = team1TextView;
        this.team2ImageView = team2ImageView;
        this.team2TextView = team2TextView;
        this.webViewLayout = webViewLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewEventStatBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewEventStatBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_event_stat, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewEventStatBinding bind(View rootView) {
        int i = R.id.noInternetImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.noInternetImageView);
        if (imageView != null) {
            i = R.id.noInternetStub;
            CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.noInternetStub);
            if (cardView != null) {
                i = R.id.scoreTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.scoreTextView);
                if (textView != null) {
                    i = R.id.team1ImageView;
                    ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.team1ImageView);
                    if (shapeableImageView != null) {
                        i = R.id.team1TextView;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1TextView);
                        if (textView2 != null) {
                            i = R.id.team2ImageView;
                            ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.team2ImageView);
                            if (shapeableImageView2 != null) {
                                i = R.id.team2TextView;
                                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2TextView);
                                if (textView3 != null) {
                                    i = R.id.webViewLayout;
                                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.webViewLayout);
                                    if (constraintLayout != null) {
                                        return new ViewEventStatBinding((LinearLayout) rootView, imageView, cardView, textView, shapeableImageView, textView2, shapeableImageView2, textView3, constraintLayout);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemCasinoGameSmallBinding implements ViewBinding {
    public final ShapeableImageView image;
    public final ConstraintLayout imageHolder;
    private final FrameLayout rootView;
    public final TextView subTitle;
    public final TextView title;

    private ItemCasinoGameSmallBinding(FrameLayout rootView, ShapeableImageView image, ConstraintLayout imageHolder, TextView subTitle, TextView title) {
        this.rootView = rootView;
        this.image = image;
        this.imageHolder = imageHolder;
        this.subTitle = subTitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemCasinoGameSmallBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemCasinoGameSmallBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_casino_game_small, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemCasinoGameSmallBinding bind(View rootView) {
        int i = R.id.image;
        ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.image);
        if (shapeableImageView != null) {
            i = R.id.imageHolder;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
            if (constraintLayout != null) {
                i = R.id.subTitle;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.subTitle);
                if (textView != null) {
                    i = R.id.title;
                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                    if (textView2 != null) {
                        return new ItemCasinoGameSmallBinding((FrameLayout) rootView, shapeableImageView, constraintLayout, textView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

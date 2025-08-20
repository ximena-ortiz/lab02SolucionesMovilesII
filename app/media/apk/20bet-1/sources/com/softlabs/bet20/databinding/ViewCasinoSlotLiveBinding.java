package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.material.imageview.ShapeableImageView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewCasinoSlotLiveBinding implements ViewBinding {
    public final ConstraintLayout live;
    public final ShapeableImageView liveIcon;
    public final ImageView redDot;
    private final LinearLayout rootView;
    public final ConstraintLayout slots;
    public final ShapeableImageView slotsIcon;

    private ViewCasinoSlotLiveBinding(LinearLayout rootView, ConstraintLayout live, ShapeableImageView liveIcon, ImageView redDot, ConstraintLayout slots, ShapeableImageView slotsIcon) {
        this.rootView = rootView;
        this.live = live;
        this.liveIcon = liveIcon;
        this.redDot = redDot;
        this.slots = slots;
        this.slotsIcon = slotsIcon;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewCasinoSlotLiveBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoSlotLiveBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_slot_live, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoSlotLiveBinding bind(View rootView) {
        int i = R.id.live;
        ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.live);
        if (constraintLayout != null) {
            i = R.id.liveIcon;
            ShapeableImageView shapeableImageView = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.liveIcon);
            if (shapeableImageView != null) {
                i = R.id.redDot;
                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.redDot);
                if (imageView != null) {
                    i = R.id.slots;
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.slots);
                    if (constraintLayout2 != null) {
                        i = R.id.slotsIcon;
                        ShapeableImageView shapeableImageView2 = (ShapeableImageView) ViewBindings.findChildViewById(rootView, R.id.slotsIcon);
                        if (shapeableImageView2 != null) {
                            return new ViewCasinoSlotLiveBinding((LinearLayout) rootView, constraintLayout, shapeableImageView, imageView, constraintLayout2, shapeableImageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

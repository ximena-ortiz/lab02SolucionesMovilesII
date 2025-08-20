package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewCasinoActionBarBinding implements ViewBinding {
    public final ImageView actionBarIconBack;
    public final TextView actionBarTitle;
    public final TextView balanceLabel;
    public final Space balanceLabelExtraSpace;
    public final LinearLayout balanceLabelHolder;
    public final LinearLayout linearLayout;
    public final ImageView producersIcon;
    private final ConstraintLayout rootView;
    public final ImageView searchIcon;
    public final Guideline statusBarLine;

    private ViewCasinoActionBarBinding(ConstraintLayout rootView, ImageView actionBarIconBack, TextView actionBarTitle, TextView balanceLabel, Space balanceLabelExtraSpace, LinearLayout balanceLabelHolder, LinearLayout linearLayout, ImageView producersIcon, ImageView searchIcon, Guideline statusBarLine) {
        this.rootView = rootView;
        this.actionBarIconBack = actionBarIconBack;
        this.actionBarTitle = actionBarTitle;
        this.balanceLabel = balanceLabel;
        this.balanceLabelExtraSpace = balanceLabelExtraSpace;
        this.balanceLabelHolder = balanceLabelHolder;
        this.linearLayout = linearLayout;
        this.producersIcon = producersIcon;
        this.searchIcon = searchIcon;
        this.statusBarLine = statusBarLine;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ViewCasinoActionBarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoActionBarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_action_bar, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoActionBarBinding bind(View rootView) {
        int i = R.id.actionBarIconBack;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.actionBarIconBack);
        if (imageView != null) {
            i = R.id.actionBarTitle;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.actionBarTitle);
            if (textView != null) {
                i = R.id.balanceLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.balanceLabel);
                if (textView2 != null) {
                    i = R.id.balanceLabelExtraSpace;
                    Space space = (Space) ViewBindings.findChildViewById(rootView, R.id.balanceLabelExtraSpace);
                    if (space != null) {
                        i = R.id.balanceLabelHolder;
                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.balanceLabelHolder);
                        if (linearLayout != null) {
                            i = R.id.linearLayout;
                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.linearLayout);
                            if (linearLayout2 != null) {
                                i = R.id.producersIcon;
                                ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.producersIcon);
                                if (imageView2 != null) {
                                    i = R.id.searchIcon;
                                    ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.searchIcon);
                                    if (imageView3 != null) {
                                        i = R.id.statusBarLine;
                                        Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                                        if (guideline != null) {
                                            return new ViewCasinoActionBarBinding((ConstraintLayout) rootView, imageView, textView, textView2, space, linearLayout, linearLayout2, imageView2, imageView3, guideline);
                                        }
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

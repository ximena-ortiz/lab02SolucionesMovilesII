package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ActionbarCustomBinding implements ViewBinding {
    public final View anchorView;
    public final ImageView backImageView;
    public final TextView balanceLabel;
    public final LinearLayout balanceLabelHolder;
    public final ImageView icInfo;
    public final ImageView menuItem;
    public final LinearLayout rightWrapper;
    private final ConstraintLayout rootView;
    public final Guideline statusBarLine;
    public final TextView subtitleTextView;
    public final ConstraintLayout titleAndDescription;
    public final AppCompatTextView titleTextView;

    private ActionbarCustomBinding(ConstraintLayout rootView, View anchorView, ImageView backImageView, TextView balanceLabel, LinearLayout balanceLabelHolder, ImageView icInfo, ImageView menuItem, LinearLayout rightWrapper, Guideline statusBarLine, TextView subtitleTextView, ConstraintLayout titleAndDescription, AppCompatTextView titleTextView) {
        this.rootView = rootView;
        this.anchorView = anchorView;
        this.backImageView = backImageView;
        this.balanceLabel = balanceLabel;
        this.balanceLabelHolder = balanceLabelHolder;
        this.icInfo = icInfo;
        this.menuItem = menuItem;
        this.rightWrapper = rightWrapper;
        this.statusBarLine = statusBarLine;
        this.subtitleTextView = subtitleTextView;
        this.titleAndDescription = titleAndDescription;
        this.titleTextView = titleTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActionbarCustomBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActionbarCustomBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.actionbar_custom, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActionbarCustomBinding bind(View rootView) {
        int i = R.id.anchorView;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.anchorView);
        if (findChildViewById != null) {
            i = R.id.backImageView;
            ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.backImageView);
            if (imageView != null) {
                i = R.id.balanceLabel;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.balanceLabel);
                if (textView != null) {
                    i = R.id.balanceLabelHolder;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.balanceLabelHolder);
                    if (linearLayout != null) {
                        i = R.id.icInfo;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icInfo);
                        if (imageView2 != null) {
                            i = R.id.menuItem;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.menuItem);
                            if (imageView3 != null) {
                                i = R.id.rightWrapper;
                                LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.rightWrapper);
                                if (linearLayout2 != null) {
                                    i = R.id.statusBarLine;
                                    Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.statusBarLine);
                                    if (guideline != null) {
                                        i = R.id.subtitleTextView;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitleTextView);
                                        if (textView2 != null) {
                                            i = R.id.titleAndDescription;
                                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.titleAndDescription);
                                            if (constraintLayout != null) {
                                                i = R.id.titleTextView;
                                                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, R.id.titleTextView);
                                                if (appCompatTextView != null) {
                                                    return new ActionbarCustomBinding((ConstraintLayout) rootView, findChildViewById, imageView, textView, linearLayout, imageView2, imageView3, linearLayout2, guideline, textView2, constraintLayout, appCompatTextView);
                                                }
                                            }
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

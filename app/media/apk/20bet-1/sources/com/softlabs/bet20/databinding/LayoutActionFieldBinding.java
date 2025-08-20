package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class LayoutActionFieldBinding implements ViewBinding {
    public final ImageView arrow;
    public final TextView detailsText;
    public final TextView greyCountView;
    public final ImageView image;
    public final FrameLayout imageHolder;
    public final TextView redCountView;
    private final FrameLayout rootView;
    public final View spacerBetweenArrowAndGrayCount;
    public final TextView textView;

    private LayoutActionFieldBinding(FrameLayout rootView, ImageView arrow, TextView detailsText, TextView greyCountView, ImageView image, FrameLayout imageHolder, TextView redCountView, View spacerBetweenArrowAndGrayCount, TextView textView) {
        this.rootView = rootView;
        this.arrow = arrow;
        this.detailsText = detailsText;
        this.greyCountView = greyCountView;
        this.image = image;
        this.imageHolder = imageHolder;
        this.redCountView = redCountView;
        this.spacerBetweenArrowAndGrayCount = spacerBetweenArrowAndGrayCount;
        this.textView = textView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static LayoutActionFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutActionFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_action_field, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutActionFieldBinding bind(View rootView) {
        int i = R.id.arrow;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.arrow);
        if (imageView != null) {
            i = R.id.detailsText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.detailsText);
            if (textView != null) {
                i = R.id.greyCountView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.greyCountView);
                if (textView2 != null) {
                    i = R.id.image;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image);
                    if (imageView2 != null) {
                        i = R.id.imageHolder;
                        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.imageHolder);
                        if (frameLayout != null) {
                            i = R.id.redCountView;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.redCountView);
                            if (textView3 != null) {
                                i = R.id.spacerBetweenArrowAndGrayCount;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.spacerBetweenArrowAndGrayCount);
                                if (findChildViewById != null) {
                                    i = R.id.textView;
                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.textView);
                                    if (textView4 != null) {
                                        return new LayoutActionFieldBinding((FrameLayout) rootView, imageView, textView, textView2, imageView2, frameLayout, textView3, findChildViewById, textView4);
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

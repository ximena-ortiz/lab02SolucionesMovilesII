package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemStorySmallBinding implements ViewBinding {
    public final CardView cardView2;
    public final CardView cardViewStorySmall;
    public final Guideline guideline2;
    public final ConstraintLayout rootContainer;
    private final FrameLayout rootView;
    public final ImageView smallStoryImage;
    public final TextView smallStoryTitle;
    public final View viewCornerGray;
    public final View viewGradMask;
    public final View viewGradient;
    public final View viewMask;

    private ItemStorySmallBinding(FrameLayout rootView, CardView cardView2, CardView cardViewStorySmall, Guideline guideline2, ConstraintLayout rootContainer, ImageView smallStoryImage, TextView smallStoryTitle, View viewCornerGray, View viewGradMask, View viewGradient, View viewMask) {
        this.rootView = rootView;
        this.cardView2 = cardView2;
        this.cardViewStorySmall = cardViewStorySmall;
        this.guideline2 = guideline2;
        this.rootContainer = rootContainer;
        this.smallStoryImage = smallStoryImage;
        this.smallStoryTitle = smallStoryTitle;
        this.viewCornerGray = viewCornerGray;
        this.viewGradMask = viewGradMask;
        this.viewGradient = viewGradient;
        this.viewMask = viewMask;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemStorySmallBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemStorySmallBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_story_small, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemStorySmallBinding bind(View rootView) {
        int i = R.id.cardView2;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.cardView2);
        if (cardView != null) {
            i = R.id.cardViewStorySmall;
            CardView cardView2 = (CardView) ViewBindings.findChildViewById(rootView, R.id.cardViewStorySmall);
            if (cardView2 != null) {
                i = R.id.guideline2;
                Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.guideline2);
                if (guideline != null) {
                    i = R.id.rootContainer;
                    ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.rootContainer);
                    if (constraintLayout != null) {
                        i = R.id.smallStoryImage;
                        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.smallStoryImage);
                        if (imageView != null) {
                            i = R.id.smallStoryTitle;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.smallStoryTitle);
                            if (textView != null) {
                                i = R.id.viewCornerGray;
                                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.viewCornerGray);
                                if (findChildViewById != null) {
                                    i = R.id.viewGradMask;
                                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.viewGradMask);
                                    if (findChildViewById2 != null) {
                                        i = R.id.viewGradient;
                                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.viewGradient);
                                        if (findChildViewById3 != null) {
                                            i = R.id.viewMask;
                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.viewMask);
                                            if (findChildViewById4 != null) {
                                                return new ItemStorySmallBinding((FrameLayout) rootView, cardView, cardView2, guideline, constraintLayout, imageView, textView, findChildViewById, findChildViewById2, findChildViewById3, findChildViewById4);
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

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemLobbyDefaultBannerBinding implements ViewBinding {
    public final ImageView badgeNewImage;
    public final TextView bannerHeader;
    public final TextView bannerLabel;
    public final LinearLayout bannerTextHolder;
    public final ImageView fullBannerImg;
    public final ConstraintLayout holder;
    public final ImageView rightSideBannerImg;
    private final FrameLayout rootView;

    private ItemLobbyDefaultBannerBinding(FrameLayout rootView, ImageView badgeNewImage, TextView bannerHeader, TextView bannerLabel, LinearLayout bannerTextHolder, ImageView fullBannerImg, ConstraintLayout holder, ImageView rightSideBannerImg) {
        this.rootView = rootView;
        this.badgeNewImage = badgeNewImage;
        this.bannerHeader = bannerHeader;
        this.bannerLabel = bannerLabel;
        this.bannerTextHolder = bannerTextHolder;
        this.fullBannerImg = fullBannerImg;
        this.holder = holder;
        this.rightSideBannerImg = rightSideBannerImg;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemLobbyDefaultBannerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemLobbyDefaultBannerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_lobby_default_banner, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemLobbyDefaultBannerBinding bind(View rootView) {
        int i = R.id.badgeNewImage;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.badgeNewImage);
        if (imageView != null) {
            i = R.id.bannerHeader;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.bannerHeader);
            if (textView != null) {
                i = R.id.bannerLabel;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.bannerLabel);
                if (textView2 != null) {
                    i = R.id.bannerTextHolder;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.bannerTextHolder);
                    if (linearLayout != null) {
                        i = R.id.fullBannerImg;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.fullBannerImg);
                        if (imageView2 != null) {
                            i = R.id.holder;
                            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.holder);
                            if (constraintLayout != null) {
                                i = R.id.rightSideBannerImg;
                                ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.rightSideBannerImg);
                                if (imageView3 != null) {
                                    return new ItemLobbyDefaultBannerBinding((FrameLayout) rootView, imageView, textView, textView2, linearLayout, imageView2, constraintLayout, imageView3);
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

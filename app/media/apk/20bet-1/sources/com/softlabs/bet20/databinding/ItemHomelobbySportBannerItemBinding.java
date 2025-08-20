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
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ItemHomelobbySportBannerItemBinding implements ViewBinding {
    public final FrameLayout banner;
    public final LoaderView loader;
    public final TextView otherSportsCount;
    private final ConstraintLayout rootView;
    public final ImageView sportIcon1;
    public final ImageView sportIcon2;
    public final ImageView sportIcon3;
    public final ImageView sportIcon4;
    public final ImageView sportIcon5;
    public final TextView subtitle;
    public final TextView title;

    private ItemHomelobbySportBannerItemBinding(ConstraintLayout rootView, FrameLayout banner, LoaderView loader, TextView otherSportsCount, ImageView sportIcon1, ImageView sportIcon2, ImageView sportIcon3, ImageView sportIcon4, ImageView sportIcon5, TextView subtitle, TextView title) {
        this.rootView = rootView;
        this.banner = banner;
        this.loader = loader;
        this.otherSportsCount = otherSportsCount;
        this.sportIcon1 = sportIcon1;
        this.sportIcon2 = sportIcon2;
        this.sportIcon3 = sportIcon3;
        this.sportIcon4 = sportIcon4;
        this.sportIcon5 = sportIcon5;
        this.subtitle = subtitle;
        this.title = title;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomelobbySportBannerItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemHomelobbySportBannerItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_homelobby_sport_banner_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemHomelobbySportBannerItemBinding bind(View rootView) {
        int i = R.id.banner;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.banner);
        if (frameLayout != null) {
            i = R.id.loader;
            LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loader);
            if (loaderView != null) {
                i = R.id.otherSportsCount;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.otherSportsCount);
                if (textView != null) {
                    i = R.id.sportIcon1;
                    ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon1);
                    if (imageView != null) {
                        i = R.id.sportIcon2;
                        ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon2);
                        if (imageView2 != null) {
                            i = R.id.sportIcon3;
                            ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon3);
                            if (imageView3 != null) {
                                i = R.id.sportIcon4;
                                ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon4);
                                if (imageView4 != null) {
                                    i = R.id.sportIcon5;
                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon5);
                                    if (imageView5 != null) {
                                        i = R.id.subtitle;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.subtitle);
                                        if (textView2 != null) {
                                            i = R.id.title;
                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.title);
                                            if (textView3 != null) {
                                                return new ItemHomelobbySportBannerItemBinding((ConstraintLayout) rootView, frameLayout, loaderView, textView, imageView, imageView2, imageView3, imageView4, imageView5, textView2, textView3);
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

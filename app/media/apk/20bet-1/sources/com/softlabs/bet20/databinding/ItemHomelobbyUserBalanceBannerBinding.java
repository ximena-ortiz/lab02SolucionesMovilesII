package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
/* loaded from: classes6.dex */
public final class ItemHomelobbyUserBalanceBannerBinding implements ViewBinding {
    public final CardView balanceBanner;
    public final TextView balanceLabel;
    public final TextView balanceTextView;
    public final LinearLayout depositButton;
    public final RelativeLayout holder;
    public final LoaderView loaderView;
    private final FrameLayout rootView;

    private ItemHomelobbyUserBalanceBannerBinding(FrameLayout rootView, CardView balanceBanner, TextView balanceLabel, TextView balanceTextView, LinearLayout depositButton, RelativeLayout holder, LoaderView loaderView) {
        this.rootView = rootView;
        this.balanceBanner = balanceBanner;
        this.balanceLabel = balanceLabel;
        this.balanceTextView = balanceTextView;
        this.depositButton = depositButton;
        this.holder = holder;
        this.loaderView = loaderView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemHomelobbyUserBalanceBannerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemHomelobbyUserBalanceBannerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_homelobby_user_balance_banner, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemHomelobbyUserBalanceBannerBinding bind(View rootView) {
        int i = R.id.balanceBanner;
        CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.balanceBanner);
        if (cardView != null) {
            i = R.id.balanceLabel;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.balanceLabel);
            if (textView != null) {
                i = R.id.balanceTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.balanceTextView);
                if (textView2 != null) {
                    i = R.id.depositButton;
                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.depositButton);
                    if (linearLayout != null) {
                        i = R.id.holder;
                        RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.holder);
                        if (relativeLayout != null) {
                            i = R.id.loaderView;
                            LoaderView loaderView = (LoaderView) ViewBindings.findChildViewById(rootView, R.id.loaderView);
                            if (loaderView != null) {
                                return new ItemHomelobbyUserBalanceBannerBinding((FrameLayout) rootView, cardView, textView, textView2, linearLayout, relativeLayout, loaderView);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

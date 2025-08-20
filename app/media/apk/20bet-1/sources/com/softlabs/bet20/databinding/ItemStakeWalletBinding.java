package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemStakeWalletBinding implements ViewBinding {
    public final ImageView imageView;
    private final LinearLayout rootView;
    public final LinearLayout stakeHolder;
    public final TextView stakeTextView;

    private ItemStakeWalletBinding(LinearLayout rootView, ImageView imageView, LinearLayout stakeHolder, TextView stakeTextView) {
        this.rootView = rootView;
        this.imageView = imageView;
        this.stakeHolder = stakeHolder;
        this.stakeTextView = stakeTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemStakeWalletBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemStakeWalletBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_stake_wallet, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemStakeWalletBinding bind(View rootView) {
        int i = R.id.imageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.imageView);
        if (imageView != null) {
            i = R.id.stakeHolder;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeHolder);
            if (linearLayout != null) {
                i = R.id.stakeTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeTextView);
                if (textView != null) {
                    return new ItemStakeWalletBinding((LinearLayout) rootView, imageView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

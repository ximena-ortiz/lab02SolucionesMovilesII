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
public final class ItemStakeBonusBinding implements ViewBinding {
    public final ImageView bonusTypeImageView;
    private final LinearLayout rootView;
    public final LinearLayout stakeHolder;
    public final TextView stakeTextView;

    private ItemStakeBonusBinding(LinearLayout rootView, ImageView bonusTypeImageView, LinearLayout stakeHolder, TextView stakeTextView) {
        this.rootView = rootView;
        this.bonusTypeImageView = bonusTypeImageView;
        this.stakeHolder = stakeHolder;
        this.stakeTextView = stakeTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ItemStakeBonusBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemStakeBonusBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_stake_bonus, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemStakeBonusBinding bind(View rootView) {
        int i = R.id.bonusTypeImageView;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.bonusTypeImageView);
        if (imageView != null) {
            i = R.id.stakeHolder;
            LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.stakeHolder);
            if (linearLayout != null) {
                i = R.id.stakeTextView;
                TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeTextView);
                if (textView != null) {
                    return new ItemStakeBonusBinding((LinearLayout) rootView, imageView, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

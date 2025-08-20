package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemStakeBinding implements ViewBinding {
    private final FrameLayout rootView;
    public final FrameLayout stakeHolder;
    public final TextView stakeTextView;

    private ItemStakeBinding(FrameLayout rootView, FrameLayout stakeHolder, TextView stakeTextView) {
        this.rootView = rootView;
        this.stakeHolder = stakeHolder;
        this.stakeTextView = stakeTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemStakeBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemStakeBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_stake, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemStakeBinding bind(View rootView) {
        int i = R.id.stakeHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.stakeHolder);
        if (frameLayout != null) {
            i = R.id.stakeTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.stakeTextView);
            if (textView != null) {
                return new ItemStakeBinding((FrameLayout) rootView, frameLayout, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

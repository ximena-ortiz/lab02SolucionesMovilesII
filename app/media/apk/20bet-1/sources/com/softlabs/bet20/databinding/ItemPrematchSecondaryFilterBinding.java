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
public final class ItemPrematchSecondaryFilterBinding implements ViewBinding {
    public final TextView filterNameText;
    public final TextView fireText;
    public final FrameLayout holder;
    private final FrameLayout rootView;

    private ItemPrematchSecondaryFilterBinding(FrameLayout rootView, TextView filterNameText, TextView fireText, FrameLayout holder) {
        this.rootView = rootView;
        this.filterNameText = filterNameText;
        this.fireText = fireText;
        this.holder = holder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ItemPrematchSecondaryFilterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemPrematchSecondaryFilterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_prematch_secondary_filter, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemPrematchSecondaryFilterBinding bind(View rootView) {
        int i = R.id.filterNameText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.filterNameText);
        if (textView != null) {
            i = R.id.fireText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fireText);
            if (textView2 != null) {
                FrameLayout frameLayout = (FrameLayout) rootView;
                return new ItemPrematchSecondaryFilterBinding(frameLayout, textView, textView2, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

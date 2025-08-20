package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemPrematchMainFilterBinding implements ViewBinding {
    public final FrameLayout cupAndFireHolder;
    public final TextView cupText;
    public final TextView filterNameText;
    public final TextView fireText;
    public final ConstraintLayout holder;
    private final ConstraintLayout rootView;

    private ItemPrematchMainFilterBinding(ConstraintLayout rootView, FrameLayout cupAndFireHolder, TextView cupText, TextView filterNameText, TextView fireText, ConstraintLayout holder) {
        this.rootView = rootView;
        this.cupAndFireHolder = cupAndFireHolder;
        this.cupText = cupText;
        this.filterNameText = filterNameText;
        this.fireText = fireText;
        this.holder = holder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemPrematchMainFilterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemPrematchMainFilterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_prematch_main_filter, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemPrematchMainFilterBinding bind(View rootView) {
        int i = R.id.cupAndFireHolder;
        FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.cupAndFireHolder);
        if (frameLayout != null) {
            i = R.id.cupText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.cupText);
            if (textView != null) {
                i = R.id.filterNameText;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.filterNameText);
                if (textView2 != null) {
                    i = R.id.fireText;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.fireText);
                    if (textView3 != null) {
                        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                        return new ItemPrematchMainFilterBinding(constraintLayout, frameLayout, textView, textView2, textView3, constraintLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

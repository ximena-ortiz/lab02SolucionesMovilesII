package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ItemFullEventGroupEpoxyBinding implements ViewBinding {
    public final View isMarketsShown;
    public final ConstraintLayout root;
    private final ConstraintLayout rootView;
    public final TextView tipTextView;
    public final TextView titleTextView;

    private ItemFullEventGroupEpoxyBinding(ConstraintLayout rootView, View isMarketsShown, ConstraintLayout root, TextView tipTextView, TextView titleTextView) {
        this.rootView = rootView;
        this.isMarketsShown = isMarketsShown;
        this.root = root;
        this.tipTextView = tipTextView;
        this.titleTextView = titleTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ItemFullEventGroupEpoxyBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ItemFullEventGroupEpoxyBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.item_full_event_group_epoxy, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ItemFullEventGroupEpoxyBinding bind(View rootView) {
        int i = R.id.isMarketsShown;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.isMarketsShown);
        if (findChildViewById != null) {
            ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
            i = R.id.tipTextView;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.tipTextView);
            if (textView != null) {
                i = R.id.titleTextView;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleTextView);
                if (textView2 != null) {
                    return new ItemFullEventGroupEpoxyBinding(constraintLayout, findChildViewById, constraintLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewPrematchCounterItemBinding implements ViewBinding {
    public final TextView nameTextView;
    private final LinearLayout rootView;
    public final TextView valueTextView;

    private ViewPrematchCounterItemBinding(LinearLayout rootView, TextView nameTextView, TextView valueTextView) {
        this.rootView = rootView;
        this.nameTextView = nameTextView;
        this.valueTextView = valueTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewPrematchCounterItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewPrematchCounterItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_prematch_counter_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewPrematchCounterItemBinding bind(View rootView) {
        int i = R.id.nameTextView;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.nameTextView);
        if (textView != null) {
            i = R.id.valueTextView;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.valueTextView);
            if (textView2 != null) {
                return new ViewPrematchCounterItemBinding((LinearLayout) rootView, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

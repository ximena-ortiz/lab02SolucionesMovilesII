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
public final class LayoutDetailsFieldBinding implements ViewBinding {
    public final TextView label;
    private final LinearLayout rootView;
    public final TextView value;

    private LayoutDetailsFieldBinding(LinearLayout rootView, TextView label, TextView value) {
        this.rootView = rootView;
        this.label = label;
        this.value = value;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static LayoutDetailsFieldBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static LayoutDetailsFieldBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.layout_details_field, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static LayoutDetailsFieldBinding bind(View rootView) {
        int i = R.id.label;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.label);
        if (textView != null) {
            i = R.id.value;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.value);
            if (textView2 != null) {
                return new LayoutDetailsFieldBinding((LinearLayout) rootView, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

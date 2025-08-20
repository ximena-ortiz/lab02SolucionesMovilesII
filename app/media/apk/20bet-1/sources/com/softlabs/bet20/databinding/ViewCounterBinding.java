package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewCounterBinding implements ViewBinding {
    public final ViewPrematchCounterItemBinding dayField;
    public final ViewPrematchCounterItemBinding hourField;
    public final ViewPrematchCounterItemBinding minField;
    public final LinearLayout prematchCounterLayout;
    private final LinearLayout rootView;
    public final ViewPrematchCounterItemBinding secField;

    private ViewCounterBinding(LinearLayout rootView, ViewPrematchCounterItemBinding dayField, ViewPrematchCounterItemBinding hourField, ViewPrematchCounterItemBinding minField, LinearLayout prematchCounterLayout, ViewPrematchCounterItemBinding secField) {
        this.rootView = rootView;
        this.dayField = dayField;
        this.hourField = hourField;
        this.minField = minField;
        this.prematchCounterLayout = prematchCounterLayout;
        this.secField = secField;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewCounterBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCounterBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_counter, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCounterBinding bind(View rootView) {
        int i = R.id.dayField;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.dayField);
        if (findChildViewById != null) {
            ViewPrematchCounterItemBinding bind = ViewPrematchCounterItemBinding.bind(findChildViewById);
            i = R.id.hourField;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.hourField);
            if (findChildViewById2 != null) {
                ViewPrematchCounterItemBinding bind2 = ViewPrematchCounterItemBinding.bind(findChildViewById2);
                i = R.id.minField;
                View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.minField);
                if (findChildViewById3 != null) {
                    ViewPrematchCounterItemBinding bind3 = ViewPrematchCounterItemBinding.bind(findChildViewById3);
                    LinearLayout linearLayout = (LinearLayout) rootView;
                    i = R.id.secField;
                    View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.secField);
                    if (findChildViewById4 != null) {
                        return new ViewCounterBinding(linearLayout, bind, bind2, bind3, linearLayout, ViewPrematchCounterItemBinding.bind(findChildViewById4));
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

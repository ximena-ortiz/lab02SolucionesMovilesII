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
public final class ViewCasinoHeaderBinding implements ViewBinding {
    public final TextView headerText;
    public final FrameLayout holder;
    private final FrameLayout rootView;
    public final TextView viewAllText;

    private ViewCasinoHeaderBinding(FrameLayout rootView, TextView headerText, FrameLayout holder, TextView viewAllText) {
        this.rootView = rootView;
        this.headerText = headerText;
        this.holder = holder;
        this.viewAllText = viewAllText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static ViewCasinoHeaderBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewCasinoHeaderBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_casino_header, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewCasinoHeaderBinding bind(View rootView) {
        int i = R.id.headerText;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.headerText);
        if (textView != null) {
            FrameLayout frameLayout = (FrameLayout) rootView;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.viewAllText);
            if (textView2 != null) {
                return new ViewCasinoHeaderBinding(frameLayout, textView, frameLayout, textView2);
            }
            i = R.id.viewAllText;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

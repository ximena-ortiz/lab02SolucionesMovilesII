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
public final class EventMarketGroupViewItemBinding implements ViewBinding {
    public final TextView pausedTextView;
    private final FrameLayout rootView;

    private EventMarketGroupViewItemBinding(FrameLayout rootView, TextView pausedTextView) {
        this.rootView = rootView;
        this.pausedTextView = pausedTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static EventMarketGroupViewItemBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static EventMarketGroupViewItemBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.event_market_group_view_item, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventMarketGroupViewItemBinding bind(View rootView) {
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.pausedTextView);
        if (textView != null) {
            return new EventMarketGroupViewItemBinding((FrameLayout) rootView, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.pausedTextView)));
    }
}

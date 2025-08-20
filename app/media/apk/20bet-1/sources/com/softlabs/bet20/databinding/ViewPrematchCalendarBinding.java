package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.PrematchCalendarItemView;
/* loaded from: classes6.dex */
public final class ViewPrematchCalendarBinding implements ViewBinding {
    public final PrematchCalendarItemView item0;
    public final PrematchCalendarItemView item1;
    public final PrematchCalendarItemView item2;
    public final PrematchCalendarItemView item3;
    public final PrematchCalendarItemView item4;
    public final PrematchCalendarItemView item5;
    public final PrematchCalendarItemView item6;
    private final LinearLayout rootView;

    private ViewPrematchCalendarBinding(LinearLayout rootView, PrematchCalendarItemView item0, PrematchCalendarItemView item1, PrematchCalendarItemView item2, PrematchCalendarItemView item3, PrematchCalendarItemView item4, PrematchCalendarItemView item5, PrematchCalendarItemView item6) {
        this.rootView = rootView;
        this.item0 = item0;
        this.item1 = item1;
        this.item2 = item2;
        this.item3 = item3;
        this.item4 = item4;
        this.item5 = item5;
        this.item6 = item6;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewPrematchCalendarBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewPrematchCalendarBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_prematch_calendar, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewPrematchCalendarBinding bind(View rootView) {
        int i = R.id.item0;
        PrematchCalendarItemView prematchCalendarItemView = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item0);
        if (prematchCalendarItemView != null) {
            i = R.id.item1;
            PrematchCalendarItemView prematchCalendarItemView2 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item1);
            if (prematchCalendarItemView2 != null) {
                i = R.id.item2;
                PrematchCalendarItemView prematchCalendarItemView3 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item2);
                if (prematchCalendarItemView3 != null) {
                    i = R.id.item3;
                    PrematchCalendarItemView prematchCalendarItemView4 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item3);
                    if (prematchCalendarItemView4 != null) {
                        i = R.id.item4;
                        PrematchCalendarItemView prematchCalendarItemView5 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item4);
                        if (prematchCalendarItemView5 != null) {
                            i = R.id.item5;
                            PrematchCalendarItemView prematchCalendarItemView6 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item5);
                            if (prematchCalendarItemView6 != null) {
                                i = R.id.item6;
                                PrematchCalendarItemView prematchCalendarItemView7 = (PrematchCalendarItemView) ViewBindings.findChildViewById(rootView, R.id.item6);
                                if (prematchCalendarItemView7 != null) {
                                    return new ViewPrematchCalendarBinding((LinearLayout) rootView, prematchCalendarItemView, prematchCalendarItemView2, prematchCalendarItemView3, prematchCalendarItemView4, prematchCalendarItemView5, prematchCalendarItemView6, prematchCalendarItemView7);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

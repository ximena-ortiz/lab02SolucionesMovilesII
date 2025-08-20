package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class EventListCarouselLayoutBinding implements ViewBinding {
    public final LinearLayout indicatorLayout;
    public final TextView marketDescription1;
    public final TextView marketDescription2;
    public final TextView marketDescription3;
    public final TextView marketDescription4;
    public final EpoxyRecyclerView recyclerview;
    private final LinearLayout rootView;
    public final ImageView scrollIndicator1;
    public final ImageView scrollIndicator2;
    public final ImageView scrollIndicator3;
    public final ImageView scrollIndicator4;

    private EventListCarouselLayoutBinding(LinearLayout rootView, LinearLayout indicatorLayout, TextView marketDescription1, TextView marketDescription2, TextView marketDescription3, TextView marketDescription4, EpoxyRecyclerView recyclerview, ImageView scrollIndicator1, ImageView scrollIndicator2, ImageView scrollIndicator3, ImageView scrollIndicator4) {
        this.rootView = rootView;
        this.indicatorLayout = indicatorLayout;
        this.marketDescription1 = marketDescription1;
        this.marketDescription2 = marketDescription2;
        this.marketDescription3 = marketDescription3;
        this.marketDescription4 = marketDescription4;
        this.recyclerview = recyclerview;
        this.scrollIndicator1 = scrollIndicator1;
        this.scrollIndicator2 = scrollIndicator2;
        this.scrollIndicator3 = scrollIndicator3;
        this.scrollIndicator4 = scrollIndicator4;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventListCarouselLayoutBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static EventListCarouselLayoutBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.event_list_carousel_layout, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventListCarouselLayoutBinding bind(View rootView) {
        int i = R.id.indicatorLayout;
        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.indicatorLayout);
        if (linearLayout != null) {
            i = R.id.marketDescription1;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.marketDescription1);
            if (textView != null) {
                i = R.id.marketDescription2;
                TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.marketDescription2);
                if (textView2 != null) {
                    i = R.id.marketDescription3;
                    TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.marketDescription3);
                    if (textView3 != null) {
                        i = R.id.marketDescription4;
                        TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.marketDescription4);
                        if (textView4 != null) {
                            i = R.id.recyclerview;
                            EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerview);
                            if (epoxyRecyclerView != null) {
                                i = R.id.scroll_indicator_1;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.scroll_indicator_1);
                                if (imageView != null) {
                                    i = R.id.scroll_indicator_2;
                                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.scroll_indicator_2);
                                    if (imageView2 != null) {
                                        i = R.id.scroll_indicator_3;
                                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.scroll_indicator_3);
                                        if (imageView3 != null) {
                                            i = R.id.scroll_indicator_4;
                                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.scroll_indicator_4);
                                            if (imageView4 != null) {
                                                return new EventListCarouselLayoutBinding((LinearLayout) rootView, linearLayout, textView, textView2, textView3, textView4, epoxyRecyclerView, imageView, imageView2, imageView3, imageView4);
                                            }
                                        }
                                    }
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

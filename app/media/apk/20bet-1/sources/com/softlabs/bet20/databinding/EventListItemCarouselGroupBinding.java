package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewbinding.ViewBinding;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class EventListItemCarouselGroupBinding implements ViewBinding {
    private final LinearLayout rootView;

    private EventListItemCarouselGroupBinding(LinearLayout rootView) {
        this.rootView = rootView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventListItemCarouselGroupBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static EventListItemCarouselGroupBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.event_list_item_carousel_group, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventListItemCarouselGroupBinding bind(View rootView) {
        if (rootView == null) {
            throw new NullPointerException("rootView");
        }
        return new EventListItemCarouselGroupBinding((LinearLayout) rootView);
    }
}

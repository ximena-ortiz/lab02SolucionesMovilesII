package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentContainerView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewFullStoryContainerBinding implements ViewBinding {
    public final LinearLayout containerFullStory;
    public final FragmentContainerView containerViewFragmentFullStory;
    private final LinearLayout rootView;

    private ViewFullStoryContainerBinding(LinearLayout rootView, LinearLayout containerFullStory, FragmentContainerView containerViewFragmentFullStory) {
        this.rootView = rootView;
        this.containerFullStory = containerFullStory;
        this.containerViewFragmentFullStory = containerViewFragmentFullStory;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewFullStoryContainerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewFullStoryContainerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_full_story_container, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewFullStoryContainerBinding bind(View rootView) {
        LinearLayout linearLayout = (LinearLayout) rootView;
        FragmentContainerView fragmentContainerView = (FragmentContainerView) ViewBindings.findChildViewById(rootView, R.id.containerViewFragmentFullStory);
        if (fragmentContainerView != null) {
            return new ViewFullStoryContainerBinding(linearLayout, linearLayout, fragmentContainerView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(R.id.containerViewFragmentFullStory)));
    }
}

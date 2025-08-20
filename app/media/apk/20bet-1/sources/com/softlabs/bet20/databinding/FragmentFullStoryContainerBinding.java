package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import androidx.viewpager2.widget.ViewPager2;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentFullStoryContainerBinding implements ViewBinding {
    public final ConstraintLayout containerFullStory;
    private final ConstraintLayout rootView;
    public final ViewPager2 viewpagerFullStory;
    public final FrameLayout webViewStory;

    private FragmentFullStoryContainerBinding(ConstraintLayout rootView, ConstraintLayout containerFullStory, ViewPager2 viewpagerFullStory, FrameLayout webViewStory) {
        this.rootView = rootView;
        this.containerFullStory = containerFullStory;
        this.viewpagerFullStory = viewpagerFullStory;
        this.webViewStory = webViewStory;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFullStoryContainerBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFullStoryContainerBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_full_story_container, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentFullStoryContainerBinding bind(View rootView) {
        ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
        int i = R.id.viewpagerFullStory;
        ViewPager2 viewPager2 = (ViewPager2) ViewBindings.findChildViewById(rootView, R.id.viewpagerFullStory);
        if (viewPager2 != null) {
            i = R.id.webViewStory;
            FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.webViewStory);
            if (frameLayout != null) {
                return new FragmentFullStoryContainerBinding(constraintLayout, constraintLayout, viewPager2, frameLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

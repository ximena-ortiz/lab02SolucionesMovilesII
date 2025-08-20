package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.stories.presentation.StoriesProgressView;
/* loaded from: classes6.dex */
public final class FragmentFullStoryBinding implements ViewBinding {
    public final View bgFullStoryLoading;
    public final View bottomSwipeClosedView;
    public final AppCompatButton buttonEventStory;
    public final ConstraintLayout containerFragmentFullStory;
    public final TextView descriptionStory;
    public final ProgressBar fullStoryLoading;
    public final Guideline guideline;
    public final ImageView image;
    public final TextView internetText;
    public final View reverse;
    private final ConstraintLayout rootView;
    public final View skip;
    public final StoriesProgressView stories;
    public final LinearLayout storyContentWrapper;
    public final TextView tagStory;
    public final TextView titleStory;
    public final View viewCloseStory;

    private FragmentFullStoryBinding(ConstraintLayout rootView, View bgFullStoryLoading, View bottomSwipeClosedView, AppCompatButton buttonEventStory, ConstraintLayout containerFragmentFullStory, TextView descriptionStory, ProgressBar fullStoryLoading, Guideline guideline, ImageView image, TextView internetText, View reverse, View skip, StoriesProgressView stories, LinearLayout storyContentWrapper, TextView tagStory, TextView titleStory, View viewCloseStory) {
        this.rootView = rootView;
        this.bgFullStoryLoading = bgFullStoryLoading;
        this.bottomSwipeClosedView = bottomSwipeClosedView;
        this.buttonEventStory = buttonEventStory;
        this.containerFragmentFullStory = containerFragmentFullStory;
        this.descriptionStory = descriptionStory;
        this.fullStoryLoading = fullStoryLoading;
        this.guideline = guideline;
        this.image = image;
        this.internetText = internetText;
        this.reverse = reverse;
        this.skip = skip;
        this.stories = stories;
        this.storyContentWrapper = storyContentWrapper;
        this.tagStory = tagStory;
        this.titleStory = titleStory;
        this.viewCloseStory = viewCloseStory;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static FragmentFullStoryBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentFullStoryBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_full_story, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentFullStoryBinding bind(View rootView) {
        int i = R.id.bgFullStoryLoading;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.bgFullStoryLoading);
        if (findChildViewById != null) {
            i = R.id.bottomSwipeClosedView;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.bottomSwipeClosedView);
            if (findChildViewById2 != null) {
                i = R.id.buttonEventStory;
                AppCompatButton appCompatButton = (AppCompatButton) ViewBindings.findChildViewById(rootView, R.id.buttonEventStory);
                if (appCompatButton != null) {
                    ConstraintLayout constraintLayout = (ConstraintLayout) rootView;
                    i = R.id.descriptionStory;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.descriptionStory);
                    if (textView != null) {
                        i = R.id.fullStoryLoading;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.fullStoryLoading);
                        if (progressBar != null) {
                            i = R.id.guideline;
                            Guideline guideline = (Guideline) ViewBindings.findChildViewById(rootView, R.id.guideline);
                            if (guideline != null) {
                                i = R.id.image;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.image);
                                if (imageView != null) {
                                    i = R.id.internetText;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.internetText);
                                    if (textView2 != null) {
                                        i = R.id.reverse;
                                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.reverse);
                                        if (findChildViewById3 != null) {
                                            i = R.id.skip;
                                            View findChildViewById4 = ViewBindings.findChildViewById(rootView, R.id.skip);
                                            if (findChildViewById4 != null) {
                                                i = R.id.stories;
                                                StoriesProgressView storiesProgressView = (StoriesProgressView) ViewBindings.findChildViewById(rootView, R.id.stories);
                                                if (storiesProgressView != null) {
                                                    i = R.id.storyContentWrapper;
                                                    LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.storyContentWrapper);
                                                    if (linearLayout != null) {
                                                        i = R.id.tagStory;
                                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.tagStory);
                                                        if (textView3 != null) {
                                                            i = R.id.titleStory;
                                                            TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.titleStory);
                                                            if (textView4 != null) {
                                                                i = R.id.viewCloseStory;
                                                                View findChildViewById5 = ViewBindings.findChildViewById(rootView, R.id.viewCloseStory);
                                                                if (findChildViewById5 != null) {
                                                                    return new FragmentFullStoryBinding(constraintLayout, findChildViewById, findChildViewById2, appCompatButton, constraintLayout, textView, progressBar, guideline, imageView, textView2, findChildViewById3, findChildViewById4, storiesProgressView, linearLayout, textView3, textView4, findChildViewById5);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

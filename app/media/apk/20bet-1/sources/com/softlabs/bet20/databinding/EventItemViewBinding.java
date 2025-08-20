package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.events.ScoreFieldsView;
/* loaded from: classes6.dex */
public final class EventItemViewBinding implements ViewBinding {
    public final ImageView eventHotIcon;
    public final ItemLiveIconBinding eventStatusIcon;
    public final AppCompatTextView getAllOutcomesText;
    public final ImageView icAnalytics;
    public final ImageView icMarketsAnalytic;
    public final ImageView icVideo;
    public final AppCompatImageView imgStatus;
    public final TextView redCardsTeam1;
    public final TextView redCardsTeam2;
    private final LinearLayout rootView;
    public final ScoreFieldsView scoreFields;
    public final FrameLayout scoreLayout;
    public final ImageView sportIcon;
    public final LinearLayout statusHolder;
    public final TextView team1TextView;
    public final TextView team2TextView;
    public final AppCompatTextView textStatus;
    public final TextView timeStatus;
    public final TextView timeTextView;

    private EventItemViewBinding(LinearLayout rootView, ImageView eventHotIcon, ItemLiveIconBinding eventStatusIcon, AppCompatTextView getAllOutcomesText, ImageView icAnalytics, ImageView icMarketsAnalytic, ImageView icVideo, AppCompatImageView imgStatus, TextView redCardsTeam1, TextView redCardsTeam2, ScoreFieldsView scoreFields, FrameLayout scoreLayout, ImageView sportIcon, LinearLayout statusHolder, TextView team1TextView, TextView team2TextView, AppCompatTextView textStatus, TextView timeStatus, TextView timeTextView) {
        this.rootView = rootView;
        this.eventHotIcon = eventHotIcon;
        this.eventStatusIcon = eventStatusIcon;
        this.getAllOutcomesText = getAllOutcomesText;
        this.icAnalytics = icAnalytics;
        this.icMarketsAnalytic = icMarketsAnalytic;
        this.icVideo = icVideo;
        this.imgStatus = imgStatus;
        this.redCardsTeam1 = redCardsTeam1;
        this.redCardsTeam2 = redCardsTeam2;
        this.scoreFields = scoreFields;
        this.scoreLayout = scoreLayout;
        this.sportIcon = sportIcon;
        this.statusHolder = statusHolder;
        this.team1TextView = team1TextView;
        this.team2TextView = team2TextView;
        this.textStatus = textStatus;
        this.timeStatus = timeStatus;
        this.timeTextView = timeTextView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static EventItemViewBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static EventItemViewBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.event_item_view, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static EventItemViewBinding bind(View rootView) {
        int i = R.id.eventHotIcon;
        ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.eventHotIcon);
        if (imageView != null) {
            i = R.id.eventStatusIcon;
            View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.eventStatusIcon);
            if (findChildViewById != null) {
                ItemLiveIconBinding bind = ItemLiveIconBinding.bind(findChildViewById);
                i = R.id.getAllOutcomesText;
                AppCompatTextView appCompatTextView = (AppCompatTextView) ViewBindings.findChildViewById(rootView, R.id.getAllOutcomesText);
                if (appCompatTextView != null) {
                    i = R.id.icAnalytics;
                    ImageView imageView2 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icAnalytics);
                    if (imageView2 != null) {
                        i = R.id.icMarketsAnalytic;
                        ImageView imageView3 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icMarketsAnalytic);
                        if (imageView3 != null) {
                            i = R.id.icVideo;
                            ImageView imageView4 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.icVideo);
                            if (imageView4 != null) {
                                i = R.id.imgStatus;
                                AppCompatImageView appCompatImageView = (AppCompatImageView) ViewBindings.findChildViewById(rootView, R.id.imgStatus);
                                if (appCompatImageView != null) {
                                    i = R.id.redCardsTeam1;
                                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.redCardsTeam1);
                                    if (textView != null) {
                                        i = R.id.redCardsTeam2;
                                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.redCardsTeam2);
                                        if (textView2 != null) {
                                            i = R.id.scoreFields;
                                            ScoreFieldsView scoreFieldsView = (ScoreFieldsView) ViewBindings.findChildViewById(rootView, R.id.scoreFields);
                                            if (scoreFieldsView != null) {
                                                i = R.id.scoreLayout;
                                                FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.scoreLayout);
                                                if (frameLayout != null) {
                                                    i = R.id.sportIcon;
                                                    ImageView imageView5 = (ImageView) ViewBindings.findChildViewById(rootView, R.id.sportIcon);
                                                    if (imageView5 != null) {
                                                        i = R.id.statusHolder;
                                                        LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.statusHolder);
                                                        if (linearLayout != null) {
                                                            i = R.id.team1TextView;
                                                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1TextView);
                                                            if (textView3 != null) {
                                                                i = R.id.team2TextView;
                                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2TextView);
                                                                if (textView4 != null) {
                                                                    i = R.id.textStatus;
                                                                    AppCompatTextView appCompatTextView2 = (AppCompatTextView) ViewBindings.findChildViewById(rootView, R.id.textStatus);
                                                                    if (appCompatTextView2 != null) {
                                                                        i = R.id.timeStatus;
                                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.timeStatus);
                                                                        if (textView5 != null) {
                                                                            i = R.id.timeTextView;
                                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.timeTextView);
                                                                            if (textView6 != null) {
                                                                                return new EventItemViewBinding((LinearLayout) rootView, imageView, bind, appCompatTextView, imageView2, imageView3, imageView4, appCompatImageView, textView, textView2, scoreFieldsView, frameLayout, imageView5, linearLayout, textView3, textView4, appCompatTextView2, textView5, textView6);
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
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

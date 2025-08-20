package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.airbnb.epoxy.EpoxyRecyclerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewScoreDefaultBinding implements ViewBinding {
    public final View backgroundTeam1;
    public final View backgroundTeam2;
    public final LinearLayout currentPeriodLayout;
    public final TextView hCurrent;
    public final TextView hTennisTotal;
    public final TextView hs;
    public final ImageView navigationImageView;
    public final EpoxyRecyclerView recyclerViewScoreMain;
    public final EpoxyRecyclerView recyclerViewScoreSub;
    public final LinearLayout rootView;
    private final ConstraintLayout rootView_;
    public final View spaceView;
    public final TextView t1Current;
    public final TextView t1TennisTotal;
    public final TextView t2Current;
    public final TextView t2TennisTotal;
    public final TextView team1TotalScoreView;
    public final TextView team2TotalScoreView;
    public final LinearLayout totalTennisLayout;

    private ViewScoreDefaultBinding(ConstraintLayout rootView_, View backgroundTeam1, View backgroundTeam2, LinearLayout currentPeriodLayout, TextView hCurrent, TextView hTennisTotal, TextView hs, ImageView navigationImageView, EpoxyRecyclerView recyclerViewScoreMain, EpoxyRecyclerView recyclerViewScoreSub, LinearLayout rootView, View spaceView, TextView t1Current, TextView t1TennisTotal, TextView t2Current, TextView t2TennisTotal, TextView team1TotalScoreView, TextView team2TotalScoreView, LinearLayout totalTennisLayout) {
        this.rootView_ = rootView_;
        this.backgroundTeam1 = backgroundTeam1;
        this.backgroundTeam2 = backgroundTeam2;
        this.currentPeriodLayout = currentPeriodLayout;
        this.hCurrent = hCurrent;
        this.hTennisTotal = hTennisTotal;
        this.hs = hs;
        this.navigationImageView = navigationImageView;
        this.recyclerViewScoreMain = recyclerViewScoreMain;
        this.recyclerViewScoreSub = recyclerViewScoreSub;
        this.rootView = rootView;
        this.spaceView = spaceView;
        this.t1Current = t1Current;
        this.t1TennisTotal = t1TennisTotal;
        this.t2Current = t2Current;
        this.t2TennisTotal = t2TennisTotal;
        this.team1TotalScoreView = team1TotalScoreView;
        this.team2TotalScoreView = team2TotalScoreView;
        this.totalTennisLayout = totalTennisLayout;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView_;
    }

    public static ViewScoreDefaultBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewScoreDefaultBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_score_default, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewScoreDefaultBinding bind(View rootView) {
        int i = R.id.backgroundTeam1;
        View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.backgroundTeam1);
        if (findChildViewById != null) {
            i = R.id.backgroundTeam2;
            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.backgroundTeam2);
            if (findChildViewById2 != null) {
                i = R.id.current_period_layout;
                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.current_period_layout);
                if (linearLayout != null) {
                    i = R.id.hCurrent;
                    TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.hCurrent);
                    if (textView != null) {
                        i = R.id.hTennisTotal;
                        TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.hTennisTotal);
                        if (textView2 != null) {
                            i = R.id.hs;
                            TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.hs);
                            if (textView3 != null) {
                                i = R.id.navigationImageView;
                                ImageView imageView = (ImageView) ViewBindings.findChildViewById(rootView, R.id.navigationImageView);
                                if (imageView != null) {
                                    i = R.id.recyclerViewScoreMain;
                                    EpoxyRecyclerView epoxyRecyclerView = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerViewScoreMain);
                                    if (epoxyRecyclerView != null) {
                                        i = R.id.recyclerViewScoreSub;
                                        EpoxyRecyclerView epoxyRecyclerView2 = (EpoxyRecyclerView) ViewBindings.findChildViewById(rootView, R.id.recyclerViewScoreSub);
                                        if (epoxyRecyclerView2 != null) {
                                            i = R.id.rootView;
                                            LinearLayout linearLayout2 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.rootView);
                                            if (linearLayout2 != null) {
                                                i = R.id.spaceView;
                                                View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.spaceView);
                                                if (findChildViewById3 != null) {
                                                    i = R.id.t1Current;
                                                    TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.t1Current);
                                                    if (textView4 != null) {
                                                        i = R.id.t1TennisTotal;
                                                        TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.t1TennisTotal);
                                                        if (textView5 != null) {
                                                            i = R.id.t2Current;
                                                            TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.t2Current);
                                                            if (textView6 != null) {
                                                                i = R.id.t2TennisTotal;
                                                                TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.t2TennisTotal);
                                                                if (textView7 != null) {
                                                                    i = R.id.team1TotalScoreView;
                                                                    TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1TotalScoreView);
                                                                    if (textView8 != null) {
                                                                        i = R.id.team2TotalScoreView;
                                                                        TextView textView9 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2TotalScoreView);
                                                                        if (textView9 != null) {
                                                                            i = R.id.totalTennisLayout;
                                                                            LinearLayout linearLayout3 = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.totalTennisLayout);
                                                                            if (linearLayout3 != null) {
                                                                                return new ViewScoreDefaultBinding((ConstraintLayout) rootView, findChildViewById, findChildViewById2, linearLayout, textView, textView2, textView3, imageView, epoxyRecyclerView, epoxyRecyclerView2, linearLayout2, findChildViewById3, textView4, textView5, textView6, textView7, textView8, textView9, linearLayout3);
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

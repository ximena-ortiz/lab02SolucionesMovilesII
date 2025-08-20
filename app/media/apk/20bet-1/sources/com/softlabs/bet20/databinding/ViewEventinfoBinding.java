package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.features.fullEventActionBar.presentation.DetailScoreView;
/* loaded from: classes6.dex */
public final class ViewEventinfoBinding implements ViewBinding {
    public final DetailScoreView customScoreLayout;
    public final ConstraintLayout dateAndScoreLayout;
    public final View kicker1View;
    public final View kicker2View;
    public final View liveStubView;
    public final TextView periodDetails;
    public final LinearLayout periodLayout;
    public final TextView periodTime;
    public final TextView prematchDateTextView;
    public final RelativeLayout prematchLayout;
    public final TextView prematchTimeTextView;
    public final TextView redCardsTeam1;
    public final TextView redCardsTeam2;
    private final LinearLayout rootView;
    public final TextView team1textView;
    public final TextView team2textView;
    public final RelativeLayout teamsView;

    private ViewEventinfoBinding(LinearLayout rootView, DetailScoreView customScoreLayout, ConstraintLayout dateAndScoreLayout, View kicker1View, View kicker2View, View liveStubView, TextView periodDetails, LinearLayout periodLayout, TextView periodTime, TextView prematchDateTextView, RelativeLayout prematchLayout, TextView prematchTimeTextView, TextView redCardsTeam1, TextView redCardsTeam2, TextView team1textView, TextView team2textView, RelativeLayout teamsView) {
        this.rootView = rootView;
        this.customScoreLayout = customScoreLayout;
        this.dateAndScoreLayout = dateAndScoreLayout;
        this.kicker1View = kicker1View;
        this.kicker2View = kicker2View;
        this.liveStubView = liveStubView;
        this.periodDetails = periodDetails;
        this.periodLayout = periodLayout;
        this.periodTime = periodTime;
        this.prematchDateTextView = prematchDateTextView;
        this.prematchLayout = prematchLayout;
        this.prematchTimeTextView = prematchTimeTextView;
        this.redCardsTeam1 = redCardsTeam1;
        this.redCardsTeam2 = redCardsTeam2;
        this.team1textView = team1textView;
        this.team2textView = team2textView;
        this.teamsView = teamsView;
    }

    @Override // androidx.viewbinding.ViewBinding
    public LinearLayout getRoot() {
        return this.rootView;
    }

    public static ViewEventinfoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewEventinfoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_eventinfo, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewEventinfoBinding bind(View rootView) {
        int i = R.id.customScoreLayout;
        DetailScoreView detailScoreView = (DetailScoreView) ViewBindings.findChildViewById(rootView, R.id.customScoreLayout);
        if (detailScoreView != null) {
            i = R.id.dateAndScoreLayout;
            ConstraintLayout constraintLayout = (ConstraintLayout) ViewBindings.findChildViewById(rootView, R.id.dateAndScoreLayout);
            if (constraintLayout != null) {
                i = R.id.kicker1View;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.kicker1View);
                if (findChildViewById != null) {
                    i = R.id.kicker2View;
                    View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.kicker2View);
                    if (findChildViewById2 != null) {
                        i = R.id.liveStubView;
                        View findChildViewById3 = ViewBindings.findChildViewById(rootView, R.id.liveStubView);
                        if (findChildViewById3 != null) {
                            i = R.id.periodDetails;
                            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.periodDetails);
                            if (textView != null) {
                                i = R.id.periodLayout;
                                LinearLayout linearLayout = (LinearLayout) ViewBindings.findChildViewById(rootView, R.id.periodLayout);
                                if (linearLayout != null) {
                                    i = R.id.period_time;
                                    TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.period_time);
                                    if (textView2 != null) {
                                        i = R.id.prematchDateTextView;
                                        TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.prematchDateTextView);
                                        if (textView3 != null) {
                                            i = R.id.prematchLayout;
                                            RelativeLayout relativeLayout = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.prematchLayout);
                                            if (relativeLayout != null) {
                                                i = R.id.prematchTimeTextView;
                                                TextView textView4 = (TextView) ViewBindings.findChildViewById(rootView, R.id.prematchTimeTextView);
                                                if (textView4 != null) {
                                                    i = R.id.redCardsTeam1;
                                                    TextView textView5 = (TextView) ViewBindings.findChildViewById(rootView, R.id.redCardsTeam1);
                                                    if (textView5 != null) {
                                                        i = R.id.redCardsTeam2;
                                                        TextView textView6 = (TextView) ViewBindings.findChildViewById(rootView, R.id.redCardsTeam2);
                                                        if (textView6 != null) {
                                                            i = R.id.team1textView;
                                                            TextView textView7 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1textView);
                                                            if (textView7 != null) {
                                                                i = R.id.team2textView;
                                                                TextView textView8 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2textView);
                                                                if (textView8 != null) {
                                                                    i = R.id.teamsView;
                                                                    RelativeLayout relativeLayout2 = (RelativeLayout) ViewBindings.findChildViewById(rootView, R.id.teamsView);
                                                                    if (relativeLayout2 != null) {
                                                                        return new ViewEventinfoBinding((LinearLayout) rootView, detailScoreView, constraintLayout, findChildViewById, findChildViewById2, findChildViewById3, textView, linearLayout, textView2, textView3, relativeLayout, textView4, textView5, textView6, textView7, textView8, relativeLayout2);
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

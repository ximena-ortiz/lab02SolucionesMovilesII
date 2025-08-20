package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ViewTeamScoreBinding implements ViewBinding {
    private final RelativeLayout rootView;
    public final TextView separatorColon;
    public final TextView team1ScoreText;
    public final TextView team2ScoreText;

    private ViewTeamScoreBinding(RelativeLayout rootView, TextView separatorColon, TextView team1ScoreText, TextView team2ScoreText) {
        this.rootView = rootView;
        this.separatorColon = separatorColon;
        this.team1ScoreText = team1ScoreText;
        this.team2ScoreText = team2ScoreText;
    }

    @Override // androidx.viewbinding.ViewBinding
    public RelativeLayout getRoot() {
        return this.rootView;
    }

    public static ViewTeamScoreBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ViewTeamScoreBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.view_team_score, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ViewTeamScoreBinding bind(View rootView) {
        int i = R.id.separatorColon;
        TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.separatorColon);
        if (textView != null) {
            i = R.id.team1ScoreText;
            TextView textView2 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team1ScoreText);
            if (textView2 != null) {
                i = R.id.team2ScoreText;
                TextView textView3 = (TextView) ViewBindings.findChildViewById(rootView, R.id.team2ScoreText);
                if (textView3 != null) {
                    return new ViewTeamScoreBinding((RelativeLayout) rootView, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

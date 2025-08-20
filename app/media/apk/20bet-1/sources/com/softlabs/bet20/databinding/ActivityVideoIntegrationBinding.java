package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.VideoView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.exoplayer2.ui.PlayerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class ActivityVideoIntegrationBinding implements ViewBinding {
    public final VideoView noInternetHolder;
    public final PlayerView playerView;
    public final ProgressBar progressBar;
    private final ConstraintLayout rootView;
    public final FrameLayout topSnackHolder;

    private ActivityVideoIntegrationBinding(ConstraintLayout rootView, VideoView noInternetHolder, PlayerView playerView, ProgressBar progressBar, FrameLayout topSnackHolder) {
        this.rootView = rootView;
        this.noInternetHolder = noInternetHolder;
        this.playerView = playerView;
        this.progressBar = progressBar;
        this.topSnackHolder = topSnackHolder;
    }

    @Override // androidx.viewbinding.ViewBinding
    public ConstraintLayout getRoot() {
        return this.rootView;
    }

    public static ActivityVideoIntegrationBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static ActivityVideoIntegrationBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.activity_video_integration, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static ActivityVideoIntegrationBinding bind(View rootView) {
        int i = R.id.noInternetHolder;
        VideoView videoView = (VideoView) ViewBindings.findChildViewById(rootView, R.id.noInternetHolder);
        if (videoView != null) {
            i = R.id.playerView;
            PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, R.id.playerView);
            if (playerView != null) {
                i = R.id.progressBar;
                ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBar);
                if (progressBar != null) {
                    i = R.id.topSnackHolder;
                    FrameLayout frameLayout = (FrameLayout) ViewBindings.findChildViewById(rootView, R.id.topSnackHolder);
                    if (frameLayout != null) {
                        return new ActivityVideoIntegrationBinding((ConstraintLayout) rootView, videoView, playerView, progressBar, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i)));
    }
}

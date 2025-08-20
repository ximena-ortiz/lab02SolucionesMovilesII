package com.softlabs.bet20.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.VideoView;
import androidx.cardview.widget.CardView;
import androidx.viewbinding.ViewBinding;
import androidx.viewbinding.ViewBindings;
import com.google.android.exoplayer2.ui.PlayerView;
import com.softlabs.bet20.R;
/* loaded from: classes6.dex */
public final class FragmentLiveVideoBinding implements ViewBinding {
    public final VideoView noInternetHolder;
    public final TextView noInternetText;
    public final View outlinePlayer;
    public final PlayerView playerView;
    public final ProgressBar progressBarVideo;
    private final FrameLayout rootView;
    public final LayoutSignInUpVideoStreamBinding signInUp;
    public final CardView videoPlayerContainer;

    private FragmentLiveVideoBinding(FrameLayout rootView, VideoView noInternetHolder, TextView noInternetText, View outlinePlayer, PlayerView playerView, ProgressBar progressBarVideo, LayoutSignInUpVideoStreamBinding signInUp, CardView videoPlayerContainer) {
        this.rootView = rootView;
        this.noInternetHolder = noInternetHolder;
        this.noInternetText = noInternetText;
        this.outlinePlayer = outlinePlayer;
        this.playerView = playerView;
        this.progressBarVideo = progressBarVideo;
        this.signInUp = signInUp;
        this.videoPlayerContainer = videoPlayerContainer;
    }

    @Override // androidx.viewbinding.ViewBinding
    public FrameLayout getRoot() {
        return this.rootView;
    }

    public static FragmentLiveVideoBinding inflate(LayoutInflater inflater) {
        return inflate(inflater, null, false);
    }

    public static FragmentLiveVideoBinding inflate(LayoutInflater inflater, ViewGroup parent, boolean attachToParent) {
        View inflate = inflater.inflate(R.layout.fragment_live_video, parent, false);
        if (attachToParent) {
            parent.addView(inflate);
        }
        return bind(inflate);
    }

    public static FragmentLiveVideoBinding bind(View rootView) {
        int i = R.id.noInternetHolder;
        VideoView videoView = (VideoView) ViewBindings.findChildViewById(rootView, R.id.noInternetHolder);
        if (videoView != null) {
            i = R.id.noInternetText;
            TextView textView = (TextView) ViewBindings.findChildViewById(rootView, R.id.noInternetText);
            if (textView != null) {
                i = R.id.outlinePlayer;
                View findChildViewById = ViewBindings.findChildViewById(rootView, R.id.outlinePlayer);
                if (findChildViewById != null) {
                    i = R.id.playerView;
                    PlayerView playerView = (PlayerView) ViewBindings.findChildViewById(rootView, R.id.playerView);
                    if (playerView != null) {
                        i = R.id.progressBarVideo;
                        ProgressBar progressBar = (ProgressBar) ViewBindings.findChildViewById(rootView, R.id.progressBarVideo);
                        if (progressBar != null) {
                            i = R.id.signInUp;
                            View findChildViewById2 = ViewBindings.findChildViewById(rootView, R.id.signInUp);
                            if (findChildViewById2 != null) {
                                LayoutSignInUpVideoStreamBinding bind = LayoutSignInUpVideoStreamBinding.bind(findChildViewById2);
                                i = R.id.videoPlayerContainer;
                                CardView cardView = (CardView) ViewBindings.findChildViewById(rootView, R.id.videoPlayerContainer);
                                if (cardView != null) {
                                    return new FragmentLiveVideoBinding((FrameLayout) rootView, videoView, textView, findChildViewById, playerView, progressBar, bind, cardView);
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

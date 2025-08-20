package com.softlabs.bet20.architecture.features.videoIntegration.presentation;

import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: VideoFragment.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0003\u001a\u00020\u0004*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"CLICK_FULL_SCREEN_KEY", "", "LANDSCAPE_KEY", "startInitMediaItem", "", "Lcom/google/android/exoplayer2/ExoPlayer;", "link", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VideoFragmentKt {
    public static final String CLICK_FULL_SCREEN_KEY = "clickFullScreen";
    public static final String LANDSCAPE_KEY = "landscape";

    public static final void startInitMediaItem(ExoPlayer exoPlayer, String link) {
        Intrinsics.checkNotNullParameter(exoPlayer, "<this>");
        Intrinsics.checkNotNullParameter(link, "link");
        exoPlayer.setMediaItem(MediaItem.fromUri(link));
        exoPlayer.prepare();
        exoPlayer.play();
    }
}

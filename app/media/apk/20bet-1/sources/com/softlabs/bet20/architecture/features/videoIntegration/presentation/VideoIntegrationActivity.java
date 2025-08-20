package com.softlabs.bet20.architecture.features.videoIntegration.presentation;

import android.content.IntentFilter;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.ActionBar;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver;
import com.softlabs.bet20.databinding.ActivityVideoIntegrationBinding;
import com.softlabs.core.extensions.NumberKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
/* compiled from: VideoIntegrationActivity.kt */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n*\u0001\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010\u0016\u001a\u00020\u0015H\u0002J\b\u0010\u0017\u001a\u00020\u0015H\u0002J\b\u0010\u0018\u001a\u00020\u0015H\u0002J\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\b\u0010\u001b\u001a\u00020\u0015H\u0002J\r\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0015H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u0012\u0010\u001f\u001a\u00020\u00152\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010!\u001a\u00020\"H\u0016J\u0012\u0010#\u001a\u00020\u00152\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020\u0015H\u0014J\b\u0010'\u001a\u00020\u0015H\u0014J\b\u0010(\u001a\u00020\u0015H\u0014J\b\u0010)\u001a\u00020\u0015H\u0002J\b\u0010*\u001a\u00020\u0015H\u0002J\b\u0010+\u001a\u00020\u0015H\u0002J\u0010\u0010,\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\tH\u0002J\u0010\u0010.\u001a\u00020\u00152\u0006\u0010-\u001a\u00020\tH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006/"}, d2 = {"Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoIntegrationActivity;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseActivity;", "()V", "binding", "Lcom/softlabs/bet20/databinding/ActivityVideoIntegrationBinding;", "isLoadingChangedListener", "com/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoIntegrationActivity$isLoadingChangedListener$1", "Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoIntegrationActivity$isLoadingChangedListener$1;", "isPlaying", "", GlobalKt.ARG_LINK_BROADCAST, "", "player", "Lcom/google/android/exoplayer2/ExoPlayer;", "viewModel", "Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "checkSound", "", "clearPlayerAndRemoveListener", "hideBar", "initIcon", "initListeners", "initPlayer", "initVideoHolder", "()Lcom/softlabs/bet20/architecture/features/videoIntegration/presentation/VideoIntegrationActivity$isLoadingChangedListener$1;", "muteOnClickListener", "networkChangeListener", "onClickFullScreenExit", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onRestart", "onResume", "playOnClickListener", "removeListener", "setOrientation", "setSoundUi", "isSoundActive", "setSoundVolume", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VideoIntegrationActivity extends BaseActivity {
    public static final int $stable = 8;
    private ActivityVideoIntegrationBinding binding;
    private final VideoIntegrationActivity$isLoadingChangedListener$1 isLoadingChangedListener = isLoadingChangedListener();
    private boolean isPlaying;
    private String linkBroadcast;
    private ExoPlayer player;
    private final Lazy viewModel$delegate;

    public VideoIntegrationActivity() {
        final VideoIntegrationActivity videoIntegrationActivity = this;
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<VideoViewModel>() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final VideoViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier = r2;
                Function0 function0 = r3;
                Function0 function02 = r4;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                CreationExtras creationExtras = defaultViewModelCreationExtras;
                Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(componentActivity);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(VideoViewModel.class);
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                resolveViewModel = GetViewModelKt.resolveViewModel(orCreateKotlinClass, viewModelStore, (r16 & 4) != 0 ? null : null, creationExtras, (r16 & 16) != 0 ? null : qualifier, koinScope, (r16 & 64) != 0 ? null : function02);
                return resolveViewModel;
            }
        });
    }

    private final VideoViewModel getViewModel() {
        return (VideoViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ActivityVideoIntegrationBinding inflate = ActivityVideoIntegrationBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        hideBar();
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding2 = this.binding;
        if (activityVideoIntegrationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoIntegrationBinding = activityVideoIntegrationBinding2;
        }
        setMainSnackHolder(activityVideoIntegrationBinding.topSnackHolder);
        this.linkBroadcast = getIntent().getStringExtra(GlobalKt.ARG_LINK_BROADCAST);
        setOrientation();
        initIcon();
        onClickFullScreenExit(this.player);
        networkChangeListener();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$isLoadingChangedListener$1] */
    private final VideoIntegrationActivity$isLoadingChangedListener$1 isLoadingChangedListener() {
        return new Player.Listener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$isLoadingChangedListener$1
            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
                Player.Listener.CC.$default$onAudioAttributesChanged(this, audioAttributes);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onAudioSessionIdChanged(int i) {
                Player.Listener.CC.$default$onAudioSessionIdChanged(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
                Player.Listener.CC.$default$onAvailableCommandsChanged(this, commands);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onCues(CueGroup cueGroup) {
                Player.Listener.CC.$default$onCues(this, cueGroup);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onCues(List list) {
                Player.Listener.CC.$default$onCues(this, list);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
                Player.Listener.CC.$default$onDeviceInfoChanged(this, deviceInfo);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onDeviceVolumeChanged(int i, boolean z) {
                Player.Listener.CC.$default$onDeviceVolumeChanged(this, i, z);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onEvents(Player player, Player.Events events) {
                Player.Listener.CC.$default$onEvents(this, player, events);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onIsPlayingChanged(boolean z) {
                Player.Listener.CC.$default$onIsPlayingChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onLoadingChanged(boolean z) {
                Player.Listener.CC.$default$onLoadingChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j) {
                Player.Listener.CC.$default$onMaxSeekToPreviousPositionChanged(this, j);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i) {
                Player.Listener.CC.$default$onMediaItemTransition(this, mediaItem, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
                Player.Listener.CC.$default$onMediaMetadataChanged(this, mediaMetadata);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onMetadata(com.google.android.exoplayer2.metadata.Metadata metadata) {
                Player.Listener.CC.$default$onMetadata(this, metadata);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
                Player.Listener.CC.$default$onPlayWhenReadyChanged(this, z, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
                Player.Listener.CC.$default$onPlaybackParametersChanged(this, playbackParameters);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlaybackStateChanged(int i) {
                Player.Listener.CC.$default$onPlaybackStateChanged(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
                Player.Listener.CC.$default$onPlaybackSuppressionReasonChanged(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
                Player.Listener.CC.$default$onPlayerError(this, playbackException);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
                Player.Listener.CC.$default$onPlayerErrorChanged(this, playbackException);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlayerStateChanged(boolean z, int i) {
                Player.Listener.CC.$default$onPlayerStateChanged(this, z, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
                Player.Listener.CC.$default$onPlaylistMetadataChanged(this, mediaMetadata);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPositionDiscontinuity(int i) {
                Player.Listener.CC.$default$onPositionDiscontinuity(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i) {
                Player.Listener.CC.$default$onPositionDiscontinuity(this, positionInfo, positionInfo2, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onRenderedFirstFrame() {
                Player.Listener.CC.$default$onRenderedFirstFrame(this);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onRepeatModeChanged(int i) {
                Player.Listener.CC.$default$onRepeatModeChanged(this, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onSeekBackIncrementChanged(long j) {
                Player.Listener.CC.$default$onSeekBackIncrementChanged(this, j);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onSeekForwardIncrementChanged(long j) {
                Player.Listener.CC.$default$onSeekForwardIncrementChanged(this, j);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onSeekProcessed() {
                Player.Listener.CC.$default$onSeekProcessed(this);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
                Player.Listener.CC.$default$onShuffleModeEnabledChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
                Player.Listener.CC.$default$onSkipSilenceEnabledChanged(this, z);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
                Player.Listener.CC.$default$onSurfaceSizeChanged(this, i, i2);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onTimelineChanged(Timeline timeline, int i) {
                Player.Listener.CC.$default$onTimelineChanged(this, timeline, i);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
                Player.Listener.CC.$default$onTrackSelectionParametersChanged(this, trackSelectionParameters);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onTracksChanged(Tracks tracks) {
                Player.Listener.CC.$default$onTracksChanged(this, tracks);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
                Player.Listener.CC.$default$onVideoSizeChanged(this, videoSize);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public /* synthetic */ void onVolumeChanged(float f) {
                Player.Listener.CC.$default$onVolumeChanged(this, f);
            }

            @Override // com.google.android.exoplayer2.Player.Listener
            public void onIsLoadingChanged(boolean z) {
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding;
                ExoPlayer exoPlayer;
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding2;
                ExoPlayer exoPlayer2;
                Player.Listener.CC.$default$onIsLoadingChanged(this, z);
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding3 = null;
                if (!z) {
                    activityVideoIntegrationBinding2 = VideoIntegrationActivity.this.binding;
                    if (activityVideoIntegrationBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityVideoIntegrationBinding3 = activityVideoIntegrationBinding2;
                    }
                    activityVideoIntegrationBinding3.progressBar.setVisibility(0);
                    exoPlayer2 = VideoIntegrationActivity.this.player;
                    if (exoPlayer2 != null) {
                        exoPlayer2.prepare();
                        return;
                    }
                    return;
                }
                activityVideoIntegrationBinding = VideoIntegrationActivity.this.binding;
                if (activityVideoIntegrationBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityVideoIntegrationBinding3 = activityVideoIntegrationBinding;
                }
                activityVideoIntegrationBinding3.progressBar.setVisibility(8);
                exoPlayer = VideoIntegrationActivity.this.player;
                if (exoPlayer != null) {
                    exoPlayer.prepare();
                }
            }
        };
    }

    private final void setOrientation() {
        if (Intrinsics.areEqual(getIntent().getStringExtra(VideoFragmentKt.CLICK_FULL_SCREEN_KEY), VideoFragmentKt.LANDSCAPE_KEY)) {
            setRequestedOrientation(0);
        }
    }

    private final void initIcon() {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.fullScreen)).setImageResource(R.drawable.ic_fullscreen_exit);
    }

    private final void checkSound() {
        setSoundUi(getViewModel().getIsSoundActive());
        setSoundVolume(getViewModel().getIsSoundActive());
    }

    private final void hideBar() {
        getWindow().setFlags(1024, 1024);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.hide();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void initVideoHolder() {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding2 = null;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        activityVideoIntegrationBinding.noInternetHolder.setVideoURI(Uri.parse(getResources().getString(R.string.uriLocaleVideo) + getPackageName() + "/2131951637"));
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding3 = this.binding;
        if (activityVideoIntegrationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding3 = null;
        }
        activityVideoIntegrationBinding3.noInternetHolder.start();
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding4 = this.binding;
        if (activityVideoIntegrationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoIntegrationBinding2 = activityVideoIntegrationBinding4;
        }
        activityVideoIntegrationBinding2.noInternetHolder.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$$ExternalSyntheticLambda2
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer) {
                VideoIntegrationActivity.initVideoHolder$lambda$0(VideoIntegrationActivity.this, mediaPlayer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initVideoHolder$lambda$0(VideoIntegrationActivity this$0, MediaPlayer mediaPlayer) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this$0.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        activityVideoIntegrationBinding.noInternetHolder.start();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (newConfig.orientation == 1) {
            new VideoFragment().changeOrientation();
            finish();
        }
    }

    private final void networkChangeListener() {
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        NetworkChangeReceiver networkChangeReceiver = new NetworkChangeReceiver(null, 1, null);
        networkChangeReceiver.setListener(new NetworkChangeReceiver.OnNetworkStateChangeListener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$networkChangeListener$1
            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onReloadRequested() {
            }

            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onShowMessage(boolean z) {
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding;
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding2;
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding3;
                ActivityVideoIntegrationBinding activityVideoIntegrationBinding4 = null;
                if (z) {
                    activityVideoIntegrationBinding3 = VideoIntegrationActivity.this.binding;
                    if (activityVideoIntegrationBinding3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityVideoIntegrationBinding4 = activityVideoIntegrationBinding3;
                    }
                    activityVideoIntegrationBinding4.noInternetHolder.setVisibility(0);
                    VideoIntegrationActivity.this.initVideoHolder();
                    return;
                }
                activityVideoIntegrationBinding = VideoIntegrationActivity.this.binding;
                if (activityVideoIntegrationBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityVideoIntegrationBinding = null;
                }
                activityVideoIntegrationBinding.noInternetHolder.stopPlayback();
                activityVideoIntegrationBinding2 = VideoIntegrationActivity.this.binding;
                if (activityVideoIntegrationBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityVideoIntegrationBinding4 = activityVideoIntegrationBinding2;
                }
                activityVideoIntegrationBinding4.noInternetHolder.setVisibility(8);
            }

            @Override // com.softlabs.bet20.architecture.core.network.NetworkChangeReceiver.OnNetworkStateChangeListener
            public void onHideMessage() {
                TextView internetText;
                internetText = VideoIntegrationActivity.this.getInternetText();
                if (internetText == null) {
                    return;
                }
                internetText.setVisibility(8);
            }
        });
        getApplicationContext().registerReceiver(networkChangeReceiver, intentFilter);
    }

    private final void initPlayer() {
        ExoPlayer build = new ExoPlayer.Builder(this).build();
        this.player = build;
        if (build != null) {
            build.setPlayWhenReady(false);
        }
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        activityVideoIntegrationBinding.playerView.setPlayer(this.player);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            VideoFragmentKt.startInitMediaItem(exoPlayer, String.valueOf(this.linkBroadcast));
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.addListener(this.isLoadingChangedListener);
        }
        checkSound();
    }

    private final void playOnClickListener() {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.play)).setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoIntegrationActivity.playOnClickListener$lambda$1(VideoIntegrationActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playOnClickListener$lambda$1(VideoIntegrationActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = null;
        if (this$0.isPlaying) {
            this$0.isPlaying = false;
            ActivityVideoIntegrationBinding activityVideoIntegrationBinding2 = this$0.binding;
            if (activityVideoIntegrationBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityVideoIntegrationBinding = activityVideoIntegrationBinding2;
            }
            ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.play)).setImageResource(R.drawable.ic_pause);
            ExoPlayer exoPlayer = this$0.player;
            if (exoPlayer != null) {
                exoPlayer.play();
                return;
            }
            return;
        }
        this$0.isPlaying = true;
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding3 = this$0.binding;
        if (activityVideoIntegrationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityVideoIntegrationBinding = activityVideoIntegrationBinding3;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.play)).setImageResource(R.drawable.ic_play);
        ExoPlayer exoPlayer2 = this$0.player;
        if (exoPlayer2 != null) {
            exoPlayer2.pause();
        }
    }

    private final void initListeners() {
        playOnClickListener();
        muteOnClickListener();
    }

    private final void muteOnClickListener() {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.volumeOn)).setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoIntegrationActivity.muteOnClickListener$lambda$2(VideoIntegrationActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void muteOnClickListener$lambda$2(VideoIntegrationActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.setSoundUi(!this$0.getViewModel().getIsSoundActive());
        this$0.setSoundVolume(!this$0.getViewModel().getIsSoundActive());
        this$0.getViewModel().setIsSoundActive(!this$0.getViewModel().getIsSoundActive());
    }

    private final void setSoundUi(boolean z) {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.volumeOn)).setImageResource(!z ? R.drawable.ic_volume_off : R.drawable.ic_volume_up);
    }

    private final void setSoundVolume(boolean z) {
        float orZero;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer == null) {
            return;
        }
        if (z) {
            orZero = NumberKt.orZero(exoPlayer != null ? Integer.valueOf(exoPlayer.getDeviceVolume()) : null);
        } else {
            orZero = 0.0f;
        }
        exoPlayer.setVolume(orZero);
    }

    private final void onClickFullScreenExit(final ExoPlayer exoPlayer) {
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        ((ImageView) activityVideoIntegrationBinding.playerView.findViewById(R.id.fullScreen)).setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.videoIntegration.presentation.VideoIntegrationActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                VideoIntegrationActivity.onClickFullScreenExit$lambda$3(ExoPlayer.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClickFullScreenExit$lambda$3(ExoPlayer exoPlayer, VideoIntegrationActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        this$0.finish();
    }

    private final void removeListener() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.removeListener(this.isLoadingChangedListener);
        }
    }

    private final void clearPlayerAndRemoveListener() {
        removeListener();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        this.player = null;
        ActivityVideoIntegrationBinding activityVideoIntegrationBinding = this.binding;
        if (activityVideoIntegrationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityVideoIntegrationBinding = null;
        }
        activityVideoIntegrationBinding.playerView.setPlayer(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        clearPlayerAndRemoveListener();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        initPlayer();
        initListeners();
        checkSound();
    }

    @Override // android.app.Activity
    protected void onRestart() {
        super.onRestart();
        finish();
    }
}

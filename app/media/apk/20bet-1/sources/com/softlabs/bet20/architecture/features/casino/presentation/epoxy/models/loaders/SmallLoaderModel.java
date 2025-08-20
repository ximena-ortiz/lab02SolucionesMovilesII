package com.softlabs.bet20.architecture.features.casino.presentation.epoxy.models.loaders;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import com.softlabs.bet20.architecture.features.preMatch.presentation.epoxy.inner.PreMatchAndLeagueModelKt;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SmallLoaderModel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/epoxy/models/loaders/SmallLoaderModel;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SmallLoaderModel extends FrameLayout {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallLoaderModel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SmallLoaderModel smallLoaderModel = this;
        PreMatchAndLeagueModelKt.inflateSelf(smallLoaderModel, R.layout.view_loader_casino_games);
        for (LoaderView loaderView : SmallLoaderModelKt.getViewsByType(smallLoaderModel, LoaderView.class)) {
            loaderView.playAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmallLoaderModel(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        SmallLoaderModel smallLoaderModel = this;
        PreMatchAndLeagueModelKt.inflateSelf(smallLoaderModel, R.layout.view_loader_casino_games);
        for (LoaderView loaderView : SmallLoaderModelKt.getViewsByType(smallLoaderModel, LoaderView.class)) {
            loaderView.playAnimation();
        }
    }
}

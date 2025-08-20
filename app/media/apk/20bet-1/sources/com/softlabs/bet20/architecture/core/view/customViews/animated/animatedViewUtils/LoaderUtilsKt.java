package com.softlabs.bet20.architecture.core.view.customViews.animated.animatedViewUtils;

import com.softlabs.bet20.architecture.core.view.customViews.animated.LoaderView;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoaderUtils.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a*\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\b¨\u0006\t"}, d2 = {"startLoadingUi", "", "loadersViewList", "", "Lcom/softlabs/bet20/architecture/core/view/customViews/animated/LoaderView;", "alpha", "", "onLoadingStatus", "Lkotlin/Function0;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoaderUtilsKt {
    public static final void startLoadingUi(List<? extends LoaderView> loadersViewList, float f, Function0<Unit> onLoadingStatus) {
        Intrinsics.checkNotNullParameter(loadersViewList, "loadersViewList");
        Intrinsics.checkNotNullParameter(onLoadingStatus, "onLoadingStatus");
        for (LoaderView loaderView : loadersViewList) {
            loaderView.playAnimation();
            loaderView.setAlpha(f);
        }
        onLoadingStatus.invoke();
    }
}

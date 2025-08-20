package com.softlabs.bet20.architecture.core.view.customViews.animated;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import com.softlabs.bet20.architecture.core.view.utils.ViewUtilsKt;
import com.softlabs.bet20.databinding.ViewLoaderForListBinding;
import io.sentry.Session;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoaderForListView.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0016\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\tJ\u0018\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u0019R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/core/view/customViews/animated/LoaderForListView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", Session.JsonKeys.ATTRS, "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "binding", "Lcom/softlabs/bet20/databinding/ViewLoaderForListBinding;", "loaders", "", "Lcom/softlabs/bet20/architecture/core/view/customViews/animated/LoaderView;", "loadersCount", Session.JsonKeys.INIT, "", "count", "itemHeight", "showLoaders", "show", "", "duration", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoaderForListView extends LinearLayout {
    public static final int $stable = 8;
    private final ViewLoaderForListBinding binding;
    private final List<LoaderView> loaders;
    private int loadersCount;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoaderForListView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoaderForListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoaderForListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        ViewLoaderForListBinding inflate = ViewLoaderForListBinding.inflate(LayoutInflater.from(getContext()), this, true);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LoaderView loaderView = inflate.loaderView;
        Intrinsics.checkNotNullExpressionValue(loaderView, "loaderView");
        LoaderView loaderView2 = inflate.loaderView2;
        Intrinsics.checkNotNullExpressionValue(loaderView2, "loaderView2");
        LoaderView loaderView3 = inflate.loaderView3;
        Intrinsics.checkNotNullExpressionValue(loaderView3, "loaderView3");
        LoaderView loaderView4 = inflate.loaderView4;
        Intrinsics.checkNotNullExpressionValue(loaderView4, "loaderView4");
        LoaderView loaderView5 = inflate.loaderView5;
        Intrinsics.checkNotNullExpressionValue(loaderView5, "loaderView5");
        LoaderView loaderView6 = inflate.loaderView6;
        Intrinsics.checkNotNullExpressionValue(loaderView6, "loaderView6");
        LoaderView loaderView7 = inflate.loaderView7;
        Intrinsics.checkNotNullExpressionValue(loaderView7, "loaderView7");
        LoaderView loaderView8 = inflate.loaderView8;
        Intrinsics.checkNotNullExpressionValue(loaderView8, "loaderView8");
        LoaderView loaderView9 = inflate.loaderView9;
        Intrinsics.checkNotNullExpressionValue(loaderView9, "loaderView9");
        LoaderView loaderView10 = inflate.loaderView10;
        Intrinsics.checkNotNullExpressionValue(loaderView10, "loaderView10");
        LoaderView loaderView11 = inflate.loaderView11;
        Intrinsics.checkNotNullExpressionValue(loaderView11, "loaderView11");
        LoaderView loaderView12 = inflate.loaderView12;
        Intrinsics.checkNotNullExpressionValue(loaderView12, "loaderView12");
        LoaderView loaderView13 = inflate.loaderView13;
        Intrinsics.checkNotNullExpressionValue(loaderView13, "loaderView13");
        LoaderView loaderView14 = inflate.loaderView14;
        Intrinsics.checkNotNullExpressionValue(loaderView14, "loaderView14");
        LoaderView loaderView15 = inflate.loaderView15;
        Intrinsics.checkNotNullExpressionValue(loaderView15, "loaderView15");
        this.loaders = CollectionsKt.listOf((Object[]) new LoaderView[]{loaderView, loaderView2, loaderView3, loaderView4, loaderView5, loaderView6, loaderView7, loaderView8, loaderView9, loaderView10, loaderView11, loaderView12, loaderView13, loaderView14, loaderView15});
    }

    public final void init(int i, int i2) {
        if (i > this.loaders.size()) {
            i = this.loaders.size();
        }
        int i3 = i - 1;
        this.loadersCount = i3;
        if (i3 < 0) {
            return;
        }
        int i4 = 0;
        while (true) {
            ViewUtilsKt.fadeInAnimation$default(this.loaders.get(i4), 0L, 0.0f, 0.0f, 0.0f, 30, null);
            this.loaders.get(i4).getLayoutParams().height = i2;
            if (i4 == i3) {
                return;
            }
            i4++;
        }
    }

    public static /* synthetic */ void showLoaders$default(LoaderForListView loaderForListView, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = 500;
        }
        loaderForListView.showLoaders(z, j);
    }

    public final void showLoaders(boolean z, long j) {
        if (z) {
            ViewUtilsKt.fadeInAnimation$default(this, j, 0.0f, 0.0f, 0.0f, 28, null);
        } else {
            ViewUtilsKt.fadeOutAnimation$default(this, j, 0.0f, 0.0f, 12, null);
        }
        int i = this.loadersCount;
        if (i < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            if (z) {
                this.loaders.get(i2).playAnimation();
            } else {
                this.loaders.get(i2).cancelAnimation();
            }
            if (i2 == i) {
                return;
            }
            i2++;
        }
    }
}

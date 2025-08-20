package com.airbnb.epoxy.paging3;

import android.os.Handler;
import androidx.paging.AsyncPagedListDiffer;
import androidx.recyclerview.widget.AsyncDifferConfig;
import com.airbnb.epoxy.EpoxyController;
import io.sentry.android.core.SentryLogcatAdapter;
import java.lang.reflect.Field;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* JADX INFO: Add missing generic type declarations: [T] */
/* compiled from: PagedListModelCache.kt */
@Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/airbnb/epoxy/paging3/PagedListModelCache$asyncDiffer$1", "Landroidx/paging/AsyncPagedListDiffer;", "epoxy-paging3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PagedListModelCache$asyncDiffer$1<T> extends AsyncPagedListDiffer<T> {
    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagedListModelCache$asyncDiffer$1(final PagedListModelCache<T> pagedListModelCache, PagedListModelCache$updateCallback$1 pagedListModelCache$updateCallback$1, AsyncDifferConfig<T> asyncDifferConfig) {
        super(pagedListModelCache$updateCallback$1, asyncDifferConfig);
        Handler handler;
        Intrinsics.checkNotNullExpressionValue(asyncDifferConfig, "build()");
        handler = ((PagedListModelCache) pagedListModelCache).modelBuildingHandler;
        if (Intrinsics.areEqual(handler, EpoxyController.defaultModelBuildingHandler)) {
            return;
        }
        try {
            Field declaredField = AsyncPagedListDiffer.class.getDeclaredField("mainThreadExecutor");
            declaredField.setAccessible(true);
            declaredField.set(this, new Executor() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$asyncDiffer$1$$ExternalSyntheticLambda0
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    PagedListModelCache$asyncDiffer$1._init_$lambda$0(PagedListModelCache.this, runnable);
                }
            });
        } catch (Throwable th) {
            SentryLogcatAdapter.e("PagedListModelCache", "Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread", th);
            throw new IllegalStateException("Failed to hijack update handler in AsyncPagedListDiffer.You can only build models on the main thread", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(PagedListModelCache this$0, Runnable runnable) {
        Handler handler;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        handler = this$0.modelBuildingHandler;
        handler.post(runnable);
    }
}

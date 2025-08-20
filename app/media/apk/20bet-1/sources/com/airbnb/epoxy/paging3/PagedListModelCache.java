package com.airbnb.epoxy.paging3;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.PagedList;
import androidx.recyclerview.widget.AsyncDifferConfig;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListUpdateCallback;
import com.airbnb.epoxy.EpoxyModel;
import com.softlabs.bet20.GlobalKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: PagedListModelCache.kt */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0016 \u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002Bs\u0012<\u0010\u0003\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0004\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0002\u0010\u0014J\b\u0010\"\u001a\u00020\rH\u0002J\u0006\u0010#\u001a\u00020\rJ\b\u0010$\u001a\u00020\rH\u0002J\u0010\u0010%\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0&J\u000e\u0010'\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0005J(\u0010)\u001a\u00020\r2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000&2\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0&H\u0002J\u0016\u0010,\u001a\u00020\r2\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010.J\u0010\u0010/\u001a\u00020\r2\u0006\u0010(\u001a\u00020\u0005H\u0002R\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0002X\u0083\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u001bRD\u0010\u0003\u001a8\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\t\u0012\b\u0012\u0006\u0012\u0002\b\u00030\n0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\u001c\u001a\u001e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n0\u001dj\u000e\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\n`\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!¨\u00060"}, d2 = {"Lcom/airbnb/epoxy/paging3/PagedListModelCache;", ExifInterface.GPS_DIRECTION_TRUE, "", "modelBuilder", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "itemIndex", "item", "Lcom/airbnb/epoxy/EpoxyModel;", "rebuildCallback", "Lkotlin/Function0;", "", "itemDiffCallback", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "diffExecutor", "Ljava/util/concurrent/Executor;", "modelBuildingHandler", "Landroid/os/Handler;", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/recyclerview/widget/DiffUtil$ItemCallback;Ljava/util/concurrent/Executor;Landroid/os/Handler;)V", "asyncDiffer", "com/airbnb/epoxy/paging3/PagedListModelCache$asyncDiffer$1", "Lcom/airbnb/epoxy/paging3/PagedListModelCache$asyncDiffer$1;", "inSubmitList", "", "lastPosition", "Ljava/lang/Integer;", "modelCache", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "updateCallback", "com/airbnb/epoxy/paging3/PagedListModelCache$updateCallback$1", "Lcom/airbnb/epoxy/paging3/PagedListModelCache$updateCallback$1;", "assertUpdateCallbacksAllowed", "clearModels", "clearModelsSynchronized", "getModels", "", "loadAround", GlobalKt.STORY_POSITION, "setCacheValues", "originatingList", "initialModels", "submitList", "pagedList", "Landroidx/paging/PagedList;", "triggerLoadAround", "epoxy-paging3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class PagedListModelCache<T> {
    private final PagedListModelCache$asyncDiffer$1 asyncDiffer;
    private final Executor diffExecutor;
    private boolean inSubmitList;
    private final DiffUtil.ItemCallback<T> itemDiffCallback;
    private Integer lastPosition;
    private final Function2<Integer, T, EpoxyModel<?>> modelBuilder;
    private final Handler modelBuildingHandler;
    private final ArrayList<EpoxyModel<?>> modelCache;
    private final Function0<Unit> rebuildCallback;
    private final PagedListModelCache$updateCallback$1 updateCallback;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1] */
    public PagedListModelCache(Function2<? super Integer, ? super T, ? extends EpoxyModel<?>> modelBuilder, Function0<Unit> rebuildCallback, DiffUtil.ItemCallback<T> itemDiffCallback, Executor executor, Handler modelBuildingHandler) {
        Intrinsics.checkNotNullParameter(modelBuilder, "modelBuilder");
        Intrinsics.checkNotNullParameter(rebuildCallback, "rebuildCallback");
        Intrinsics.checkNotNullParameter(itemDiffCallback, "itemDiffCallback");
        Intrinsics.checkNotNullParameter(modelBuildingHandler, "modelBuildingHandler");
        this.modelBuilder = modelBuilder;
        this.rebuildCallback = rebuildCallback;
        this.itemDiffCallback = itemDiffCallback;
        this.diffExecutor = executor;
        this.modelBuildingHandler = modelBuildingHandler;
        this.modelCache = new ArrayList<>();
        ?? r2 = new ListUpdateCallback(this) { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1
            final /* synthetic */ PagedListModelCache<T> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public void onChanged(final int i, final int i2, Object obj) {
                final PagedListModelCache<T> pagedListModelCache = this.this$0;
                synchronizedWithCache(new Function0<Unit>() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1$onChanged$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function0 function0;
                        ArrayList arrayList;
                        pagedListModelCache.assertUpdateCallbacksAllowed();
                        int i3 = i;
                        PagedListModelCache<T> pagedListModelCache2 = pagedListModelCache;
                        Iterator<Integer> it = RangesKt.until(i3, i2 + i3).iterator();
                        while (it.hasNext()) {
                            int nextInt = ((IntIterator) it).nextInt();
                            arrayList = ((PagedListModelCache) pagedListModelCache2).modelCache;
                            arrayList.set(nextInt, null);
                        }
                        function0 = ((PagedListModelCache) pagedListModelCache).rebuildCallback;
                        function0.invoke();
                    }
                });
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public void onMoved(final int i, final int i2) {
                final PagedListModelCache<T> pagedListModelCache = this.this$0;
                synchronizedWithCache(new Function0<Unit>() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1$onMoved$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ArrayList arrayList;
                        ArrayList arrayList2;
                        Function0 function0;
                        pagedListModelCache.assertUpdateCallbacksAllowed();
                        arrayList = ((PagedListModelCache) pagedListModelCache).modelCache;
                        arrayList2 = ((PagedListModelCache) pagedListModelCache).modelCache;
                        arrayList2.add(i2, (EpoxyModel) arrayList.remove(i));
                        function0 = ((PagedListModelCache) pagedListModelCache).rebuildCallback;
                        function0.invoke();
                    }
                });
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public void onInserted(final int i, final int i2) {
                final PagedListModelCache<T> pagedListModelCache = this.this$0;
                synchronizedWithCache(new Function0<Unit>() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1$onInserted$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function0 function0;
                        ArrayList arrayList;
                        pagedListModelCache.assertUpdateCallbacksAllowed();
                        PagedListModelCache<T> pagedListModelCache2 = pagedListModelCache;
                        int i3 = i;
                        Iterator<Integer> it = RangesKt.until(0, i2).iterator();
                        while (it.hasNext()) {
                            ((IntIterator) it).nextInt();
                            arrayList = ((PagedListModelCache) pagedListModelCache2).modelCache;
                            arrayList.add(i3, null);
                        }
                        function0 = ((PagedListModelCache) pagedListModelCache).rebuildCallback;
                        function0.invoke();
                    }
                });
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public void onRemoved(final int i, final int i2) {
                final PagedListModelCache<T> pagedListModelCache = this.this$0;
                synchronizedWithCache(new Function0<Unit>() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$updateCallback$1$onRemoved$1
                    /* JADX INFO: Access modifiers changed from: package-private */
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke  reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        Function0 function0;
                        ArrayList arrayList;
                        pagedListModelCache.assertUpdateCallbacksAllowed();
                        PagedListModelCache<T> pagedListModelCache2 = pagedListModelCache;
                        int i3 = i;
                        Iterator<Integer> it = RangesKt.until(0, i2).iterator();
                        while (it.hasNext()) {
                            ((IntIterator) it).nextInt();
                            arrayList = ((PagedListModelCache) pagedListModelCache2).modelCache;
                            arrayList.remove(i3);
                        }
                        function0 = ((PagedListModelCache) pagedListModelCache).rebuildCallback;
                        function0.invoke();
                    }
                });
            }

            private final void synchronizedWithCache(Function0<Unit> function0) {
                synchronized (this.this$0) {
                    function0.invoke();
                    Unit unit = Unit.INSTANCE;
                }
            }
        };
        this.updateCallback = r2;
        AsyncDifferConfig.Builder builder = new AsyncDifferConfig.Builder(itemDiffCallback);
        if (executor != null) {
            builder.setBackgroundThreadExecutor(executor);
        }
        builder.setMainThreadExecutor(new Executor() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                PagedListModelCache.asyncDiffer$lambda$2$lambda$1(PagedListModelCache.this, runnable);
            }
        });
        this.asyncDiffer = new PagedListModelCache$asyncDiffer$1(this, r2, builder.build());
    }

    public /* synthetic */ PagedListModelCache(Function2 function2, Function0 function0, DiffUtil.ItemCallback itemCallback, Executor executor, Handler handler, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, function0, itemCallback, (i & 8) != 0 ? null : executor, handler);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void assertUpdateCallbacksAllowed() {
        if (!(this.inSubmitList || Intrinsics.areEqual(Looper.myLooper(), this.modelBuildingHandler.getLooper()))) {
            throw new IllegalArgumentException("The notify executor for your PagedList must use the same thread as the model building handler set in PagedListEpoxyController.modelBuildingHandler".toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void asyncDiffer$lambda$2$lambda$1(PagedListModelCache this$0, Runnable runnable) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this$0.modelBuildingHandler.post(runnable);
    }

    public final synchronized void submitList(PagedList<T> pagedList) {
        this.inSubmitList = true;
        this.asyncDiffer.submitList(pagedList);
        this.inSubmitList = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized List<EpoxyModel<?>> getModels() {
        PagedList<T> currentList = this.asyncDiffer.getCurrentList();
        final PagedList<T> emptyList = currentList != null ? currentList : CollectionsKt.emptyList();
        int i = 0;
        if (!Intrinsics.areEqual(Looper.myLooper(), this.modelBuildingHandler.getLooper())) {
            List list = emptyList;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (T t : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                arrayList.add(this.modelBuilder.invoke(Integer.valueOf(i), t));
                i = i2;
            }
            final ArrayList arrayList2 = arrayList;
            this.modelBuildingHandler.post(new Runnable() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    PagedListModelCache.getModels$lambda$4(PagedListModelCache.this, emptyList, arrayList2);
                }
            });
            return arrayList2;
        }
        Iterator<Integer> it = RangesKt.until(0, this.modelCache.size()).iterator();
        while (it.hasNext()) {
            int nextInt = ((IntIterator) it).nextInt();
            if (this.modelCache.get(nextInt) == null) {
                this.modelCache.set(nextInt, this.modelBuilder.invoke(Integer.valueOf(nextInt), emptyList.get(nextInt)));
            }
        }
        Integer num = this.lastPosition;
        if (num != null) {
            triggerLoadAround(num.intValue());
        }
        ArrayList<EpoxyModel<?>> arrayList3 = this.modelCache;
        Intrinsics.checkNotNull(arrayList3, "null cannot be cast to non-null type kotlin.collections.List<com.airbnb.epoxy.EpoxyModel<*>>");
        return arrayList3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getModels$lambda$4(PagedListModelCache this$0, List currentList, List initialModels) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(currentList, "$currentList");
        Intrinsics.checkNotNullParameter(initialModels, "$initialModels");
        this$0.setCacheValues(currentList, initialModels);
    }

    private final synchronized void setCacheValues(List<? extends T> list, List<? extends EpoxyModel<?>> list2) {
        if (this.asyncDiffer.getCurrentList() == list) {
            this.modelCache.clear();
            this.modelCache.addAll(list2);
        }
    }

    public final void clearModels() {
        this.modelBuildingHandler.post(new Runnable() { // from class: com.airbnb.epoxy.paging3.PagedListModelCache$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                PagedListModelCache.clearModels$lambda$7(PagedListModelCache.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clearModels$lambda$7(PagedListModelCache this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.clearModelsSynchronized();
    }

    private final synchronized void clearModelsSynchronized() {
        Collections.fill(this.modelCache, null);
    }

    public final void loadAround(int i) {
        triggerLoadAround(i);
        this.lastPosition = Integer.valueOf(i);
    }

    private final void triggerLoadAround(int i) {
        PagedList<T> currentList = this.asyncDiffer.getCurrentList();
        if (currentList == null || currentList.size() <= 0) {
            return;
        }
        currentList.loadAround(Math.min(i, currentList.size() - 1));
    }
}

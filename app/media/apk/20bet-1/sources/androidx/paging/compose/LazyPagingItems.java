package androidx.paging.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.exifinterface.media.ExifInterface;
import androidx.paging.CombinedLoadStates;
import androidx.paging.DifferCallback;
import androidx.paging.ItemSnapshotList;
import androidx.paging.LoadState;
import androidx.paging.LoadStates;
import androidx.paging.NullPaddedList;
import androidx.paging.PagingData;
import androidx.paging.PagingDataDiffer;
import com.google.firebase.analytics.FirebaseAnalytics;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
/* compiled from: LazyPagingItems.kt */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f*\u0001 \b\u0007\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B\u001b\b\u0000\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004¢\u0006\u0002\u0010\u0006J\u0013\u0010\"\u001a\u00020#H\u0080@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J\u0013\u0010&\u001a\u00020#H\u0080@ø\u0001\u0000¢\u0006\u0004\b'\u0010%J\u0018\u0010(\u001a\u0004\u0018\u00018\u00002\u0006\u0010)\u001a\u00020\nH\u0086\u0002¢\u0006\u0002\u0010*J\u0015\u0010+\u001a\u0004\u0018\u00018\u00002\u0006\u0010)\u001a\u00020\n¢\u0006\u0002\u0010*J\u0006\u0010,\u001a\u00020#J\u0006\u0010-\u001a\u00020#J\b\u0010.\u001a\u00020#H\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR7\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R+\u0010\u0017\u001a\u00020\u00162\u0006\u0010\r\u001a\u00020\u00168F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000 X\u0082\u0004¢\u0006\u0004\n\u0002\u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006/"}, d2 = {"Landroidx/paging/compose/LazyPagingItems;", ExifInterface.GPS_DIRECTION_TRUE, "", "flow", "Lkotlinx/coroutines/flow/Flow;", "Landroidx/paging/PagingData;", "(Lkotlinx/coroutines/flow/Flow;)V", "differCallback", "Landroidx/paging/DifferCallback;", "itemCount", "", "getItemCount", "()I", "<set-?>", "Landroidx/paging/ItemSnapshotList;", "itemSnapshotList", "getItemSnapshotList", "()Landroidx/paging/ItemSnapshotList;", "setItemSnapshotList", "(Landroidx/paging/ItemSnapshotList;)V", "itemSnapshotList$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/paging/CombinedLoadStates;", "loadState", "getLoadState", "()Landroidx/paging/CombinedLoadStates;", "setLoadState", "(Landroidx/paging/CombinedLoadStates;)V", "loadState$delegate", "mainDispatcher", "Lkotlinx/coroutines/MainCoroutineDispatcher;", "pagingDataDiffer", "androidx/paging/compose/LazyPagingItems$pagingDataDiffer$1", "Landroidx/paging/compose/LazyPagingItems$pagingDataDiffer$1;", "collectLoadState", "", "collectLoadState$paging_compose_release", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectPagingData", "collectPagingData$paging_compose_release", "get", FirebaseAnalytics.Param.INDEX, "(I)Ljava/lang/Object;", "peek", "refresh", "retry", "updateItemSnapshotList", "paging-compose_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class LazyPagingItems<T> {
    public static final int $stable = 8;
    private final DifferCallback differCallback;
    private final Flow<PagingData<T>> flow;
    private final MutableState itemSnapshotList$delegate;
    private final MutableState loadState$delegate;
    private final MainCoroutineDispatcher mainDispatcher;
    private final LazyPagingItems$pagingDataDiffer$1 pagingDataDiffer;

    /* JADX WARN: Type inference failed for: r3v0, types: [androidx.paging.compose.LazyPagingItems$pagingDataDiffer$1] */
    public LazyPagingItems(Flow<PagingData<T>> flow) {
        MutableState mutableStateOf$default;
        LoadStates loadStates;
        LoadStates loadStates2;
        LoadStates loadStates3;
        LoadStates loadStates4;
        MutableState mutableStateOf$default2;
        Intrinsics.checkNotNullParameter(flow, "flow");
        this.flow = flow;
        final MainCoroutineDispatcher main = Dispatchers.getMain();
        this.mainDispatcher = main;
        mutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new ItemSnapshotList(0, 0, CollectionsKt.emptyList()), null, 2, null);
        this.itemSnapshotList$delegate = mutableStateOf$default;
        final DifferCallback differCallback = new DifferCallback(this) { // from class: androidx.paging.compose.LazyPagingItems$differCallback$1
            final /* synthetic */ LazyPagingItems<T> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
            }

            @Override // androidx.paging.DifferCallback
            public void onChanged(int i, int i2) {
                if (i2 > 0) {
                    this.this$0.updateItemSnapshotList();
                }
            }

            @Override // androidx.paging.DifferCallback
            public void onInserted(int i, int i2) {
                if (i2 > 0) {
                    this.this$0.updateItemSnapshotList();
                }
            }

            @Override // androidx.paging.DifferCallback
            public void onRemoved(int i, int i2) {
                if (i2 > 0) {
                    this.this$0.updateItemSnapshotList();
                }
            }
        };
        this.differCallback = differCallback;
        this.pagingDataDiffer = new PagingDataDiffer<T>(this, differCallback, main) { // from class: androidx.paging.compose.LazyPagingItems$pagingDataDiffer$1
            final /* synthetic */ LazyPagingItems<T> this$0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.this$0 = this;
                MainCoroutineDispatcher mainCoroutineDispatcher = main;
            }

            @Override // androidx.paging.PagingDataDiffer
            public Object presentNewList(NullPaddedList<T> nullPaddedList, NullPaddedList<T> nullPaddedList2, int i, Function0<Unit> function0, Continuation<? super Integer> continuation) {
                function0.invoke();
                this.this$0.updateItemSnapshotList();
                return null;
            }
        };
        loadStates = LazyPagingItemsKt.InitialLoadStates;
        LoadState refresh = loadStates.getRefresh();
        loadStates2 = LazyPagingItemsKt.InitialLoadStates;
        LoadState prepend = loadStates2.getPrepend();
        loadStates3 = LazyPagingItemsKt.InitialLoadStates;
        LoadState append = loadStates3.getAppend();
        loadStates4 = LazyPagingItemsKt.InitialLoadStates;
        mutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new CombinedLoadStates(refresh, prepend, append, loadStates4, null, 16, null), null, 2, null);
        this.loadState$delegate = mutableStateOf$default2;
    }

    private final void setItemSnapshotList(ItemSnapshotList<T> itemSnapshotList) {
        this.itemSnapshotList$delegate.setValue(itemSnapshotList);
    }

    public final ItemSnapshotList<T> getItemSnapshotList() {
        return (ItemSnapshotList) this.itemSnapshotList$delegate.getValue();
    }

    public final int getItemCount() {
        return getItemSnapshotList().size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateItemSnapshotList() {
        setItemSnapshotList(snapshot());
    }

    public final T get(int i) {
        get(i);
        return getItemSnapshotList().get(i);
    }

    public final T peek(int i) {
        return getItemSnapshotList().get(i);
    }

    public final void retry() {
        retry();
    }

    public final void refresh() {
        refresh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setLoadState(CombinedLoadStates combinedLoadStates) {
        this.loadState$delegate.setValue(combinedLoadStates);
    }

    public final CombinedLoadStates getLoadState() {
        return (CombinedLoadStates) this.loadState$delegate.getValue();
    }

    public final Object collectLoadState$paging_compose_release(Continuation<? super Unit> continuation) {
        Object collect = getLoadStateFlow().collect(new FlowCollector<CombinedLoadStates>() { // from class: androidx.paging.compose.LazyPagingItems$collectLoadState$$inlined$collect$1
            @Override // kotlinx.coroutines.flow.FlowCollector
            public Object emit(CombinedLoadStates combinedLoadStates, Continuation<? super Unit> continuation2) {
                LazyPagingItems.this.setLoadState(combinedLoadStates);
                return Unit.INSTANCE;
            }
        }, continuation);
        return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
    }

    public final Object collectPagingData$paging_compose_release(Continuation<? super Unit> continuation) {
        Object collectLatest = FlowKt.collectLatest(this.flow, new LazyPagingItems$collectPagingData$2(this, null), continuation);
        return collectLatest == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collectLatest : Unit.INSTANCE;
    }
}

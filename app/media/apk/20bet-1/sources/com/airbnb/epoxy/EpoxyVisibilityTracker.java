package com.airbnb.epoxy;

import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.viewmodeladapter.R;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: EpoxyVisibilityTracker.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 =2\u00020\u0001:\u0003=>?B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004H\u0016J\u0006\u0010%\u001a\u00020#J\u0010\u0010&\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0004H\u0016J\u001a\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020)2\b\b\u0002\u0010*\u001a\u00020\u0010H\u0002J\u001a\u0010+\u001a\u00020#2\b\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010(\u001a\u00020)H\u0002J \u0010.\u001a\u00020#2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J0\u0010.\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u0004H\u0002J\u0010\u00106\u001a\u00020#2\u0006\u00105\u001a\u00020\u0004H\u0002J(\u00107\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00042\u0006\u00108\u001a\u0002092\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J\b\u0010:\u001a\u00020#H\u0002J(\u0010;\u001a\u00020\u00102\u0006\u0010$\u001a\u00020\u00042\u0006\u00108\u001a\u0002032\u0006\u00100\u001a\u00020\u00102\u0006\u00101\u001a\u00020)H\u0002J\u0006\u0010<\u001a\u00020#R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00060\nR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00000\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00060\u000eR\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001b\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker;", "", "()V", "attachedRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "itemAnimatorFinishedListener", "Landroidx/recyclerview/widget/RecyclerView$ItemAnimator$ItemAnimatorFinishedListener;", "lastAdapterSeen", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Listener;", "nestedTrackers", "", "observer", "Lcom/airbnb/epoxy/EpoxyVisibilityTracker$DataObserver;", "onChangedEnabled", "", "getOnChangedEnabled", "()Z", "setOnChangedEnabled", "(Z)V", "partialImpressionThresholdPercentage", "", "getPartialImpressionThresholdPercentage", "()Ljava/lang/Integer;", "setPartialImpressionThresholdPercentage", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "visibilityIdToItemMap", "Landroid/util/SparseArray;", "Lcom/airbnb/epoxy/EpoxyVisibilityItem;", "visibilityIdToItems", "", "visibleDataChanged", "attach", "", "recyclerView", "clearVisibilityStates", "detach", "processChangeEvent", "debug", "", "checkItemAnimator", "processChangeEventWithDetachedView", "detachedView", "Landroid/view/View;", "processChild", "child", "detachEvent", "eventOriginForDebug", "viewHolder", "Lcom/airbnb/epoxy/EpoxyViewHolder;", "processChildRecyclerViewAttached", "childRecyclerView", "processChildRecyclerViewDetached", "processModelGroupChildren", "epoxyHolder", "Lcom/airbnb/epoxy/ModelGroupHolder;", "processNewAdapterIfNecessary", "processVisibilityEvents", "requestVisibilityCheck", "Companion", "DataObserver", "Listener", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public class EpoxyVisibilityTracker {
    public static final boolean DEBUG_LOG = false;
    private static final String TAG = "EpoxyVisibilityTracker";
    private RecyclerView attachedRecyclerView;
    private RecyclerView.Adapter<?> lastAdapterSeen;
    private Integer partialImpressionThresholdPercentage;
    private boolean visibleDataChanged;
    public static final Companion Companion = new Companion(null);
    private static final int TAG_ID = R.id.epoxy_visibility_tracker;
    private final RecyclerView.ItemAnimator.ItemAnimatorFinishedListener itemAnimatorFinishedListener = new RecyclerView.ItemAnimator.ItemAnimatorFinishedListener() { // from class: com.airbnb.epoxy.EpoxyVisibilityTracker$$ExternalSyntheticLambda0
        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorFinishedListener
        public final void onAnimationsFinished() {
            EpoxyVisibilityTracker.itemAnimatorFinishedListener$lambda$0(EpoxyVisibilityTracker.this);
        }
    };
    private final SparseArray<EpoxyVisibilityItem> visibilityIdToItemMap = new SparseArray<>();
    private final List<EpoxyVisibilityItem> visibilityIdToItems = new ArrayList();
    private final Listener listener = new Listener();
    private final DataObserver observer = new DataObserver();
    private final Map<RecyclerView, EpoxyVisibilityTracker> nestedTrackers = new HashMap();
    private boolean onChangedEnabled = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void itemAnimatorFinishedListener$lambda$0(EpoxyVisibilityTracker this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.processChangeEvent("ItemAnimatorFinishedListener.onAnimationsFinished", false);
    }

    public final boolean getOnChangedEnabled() {
        return this.onChangedEnabled;
    }

    public final void setOnChangedEnabled(boolean z) {
        this.onChangedEnabled = z;
    }

    public final Integer getPartialImpressionThresholdPercentage() {
        return this.partialImpressionThresholdPercentage;
    }

    public final void setPartialImpressionThresholdPercentage(Integer num) {
        this.partialImpressionThresholdPercentage = num;
    }

    public void attach(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.attachedRecyclerView = recyclerView;
        recyclerView.addOnScrollListener(this.listener);
        recyclerView.addOnLayoutChangeListener(this.listener);
        recyclerView.addOnChildAttachStateChangeListener(this.listener);
        Companion.setTracker(recyclerView, this);
    }

    public void detach(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        recyclerView.removeOnScrollListener(this.listener);
        recyclerView.removeOnLayoutChangeListener(this.listener);
        recyclerView.removeOnChildAttachStateChangeListener(this.listener);
        Companion.setTracker(recyclerView, null);
        this.attachedRecyclerView = null;
    }

    public final void clearVisibilityStates() {
        this.visibilityIdToItemMap.clear();
        this.visibilityIdToItems.clear();
    }

    public final void requestVisibilityCheck() {
        processChangeEvent$default(this, "requestVisibilityCheck", false, 2, null);
    }

    static /* synthetic */ void processChangeEvent$default(EpoxyVisibilityTracker epoxyVisibilityTracker, String str, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: processChangeEvent");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        epoxyVisibilityTracker.processChangeEvent(str, z);
    }

    private final void processChangeEvent(String str, boolean z) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        if (z && itemAnimator != null) {
            if (itemAnimator.isRunning(this.itemAnimatorFinishedListener)) {
                processChangeEventWithDetachedView(null, str);
                return;
            }
            return;
        }
        processChangeEventWithDetachedView(null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChangeEventWithDetachedView(View view, String str) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null) {
            return;
        }
        processNewAdapterIfNecessary();
        if (view != null) {
            processChild(view, true, str);
        }
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = recyclerView.getChildAt(i);
            if (childAt != null && childAt != view) {
                processChild(childAt, false, str);
            }
        }
    }

    private final void processNewAdapterIfNecessary() {
        RecyclerView.Adapter<?> adapter;
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null || (adapter = recyclerView.getAdapter()) == null || Intrinsics.areEqual(this.lastAdapterSeen, adapter)) {
            return;
        }
        RecyclerView.Adapter<?> adapter2 = this.lastAdapterSeen;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.observer);
        }
        adapter.registerAdapterDataObserver(this.observer);
        this.lastAdapterSeen = adapter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChild(View view, boolean z, String str) {
        RecyclerView recyclerView = this.attachedRecyclerView;
        if (recyclerView == null) {
            return;
        }
        RecyclerView.ViewHolder childViewHolder = view.getParent() == null || view.getParent() == recyclerView ? recyclerView.getChildViewHolder(view) : null;
        if (childViewHolder instanceof EpoxyViewHolder) {
            EpoxyViewHolder epoxyViewHolder = (EpoxyViewHolder) childViewHolder;
            EpoxyHolder holder = epoxyViewHolder.getHolder();
            processChild(recyclerView, view, z, str, epoxyViewHolder);
            if (holder instanceof ModelGroupHolder) {
                processModelGroupChildren(recyclerView, (ModelGroupHolder) holder, z, str);
            }
        }
    }

    private final void processModelGroupChildren(RecyclerView recyclerView, ModelGroupHolder modelGroupHolder, boolean z, String str) {
        Iterator<EpoxyViewHolder> it = modelGroupHolder.getViewHolders().iterator();
        while (it.hasNext()) {
            EpoxyViewHolder groupChildHolder = it.next();
            if (groupChildHolder.itemView instanceof RecyclerView) {
                if (z) {
                    View view = groupChildHolder.itemView;
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    processChildRecyclerViewDetached((RecyclerView) view);
                } else {
                    View view2 = groupChildHolder.itemView;
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                    processChildRecyclerViewAttached((RecyclerView) view2);
                }
            }
            View view3 = groupChildHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(view3, "groupChildHolder.itemView");
            Intrinsics.checkNotNullExpressionValue(groupChildHolder, "groupChildHolder");
            processChild(recyclerView, view3, z, str, groupChildHolder);
        }
    }

    private final void processChild(RecyclerView recyclerView, View view, boolean z, String str, EpoxyViewHolder epoxyViewHolder) {
        EpoxyVisibilityTracker epoxyVisibilityTracker;
        if (processVisibilityEvents(recyclerView, epoxyViewHolder, z, str) && (view instanceof RecyclerView) && (epoxyVisibilityTracker = this.nestedTrackers.get(view)) != null) {
            processChangeEvent$default(epoxyVisibilityTracker, "parent", false, 2, null);
        }
    }

    private final boolean processVisibilityEvents(RecyclerView recyclerView, EpoxyViewHolder epoxyViewHolder, boolean z, String str) {
        View view = epoxyViewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(view, "epoxyHolder.itemView");
        int identityHashCode = System.identityHashCode(view);
        EpoxyVisibilityItem epoxyVisibilityItem = this.visibilityIdToItemMap.get(identityHashCode);
        if (epoxyVisibilityItem == null) {
            epoxyVisibilityItem = new EpoxyVisibilityItem(Integer.valueOf(epoxyViewHolder.getAdapterPosition()));
            this.visibilityIdToItemMap.put(identityHashCode, epoxyVisibilityItem);
            this.visibilityIdToItems.add(epoxyVisibilityItem);
        } else if (epoxyViewHolder.getAdapterPosition() != -1) {
            EpoxyVisibilityItem epoxyVisibilityItem2 = epoxyVisibilityItem;
            if (epoxyVisibilityItem2.getAdapterPosition() != epoxyViewHolder.getAdapterPosition()) {
                epoxyVisibilityItem2.reset(epoxyViewHolder.getAdapterPosition());
            }
        }
        EpoxyVisibilityItem epoxyVisibilityItem3 = epoxyVisibilityItem;
        if (epoxyVisibilityItem3.update(view, recyclerView, z)) {
            epoxyVisibilityItem3.handleVisible(epoxyViewHolder, z);
            Integer num = this.partialImpressionThresholdPercentage;
            if (num != null) {
                epoxyVisibilityItem3.handlePartialImpressionVisible(epoxyViewHolder, z, num.intValue());
            }
            epoxyVisibilityItem3.handleFocus(epoxyViewHolder, z);
            epoxyVisibilityItem3.handleFullImpressionVisible(epoxyViewHolder, z);
            return epoxyVisibilityItem3.handleChanged(epoxyViewHolder, this.onChangedEnabled);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChildRecyclerViewAttached(RecyclerView recyclerView) {
        EpoxyVisibilityTracker tracker = Companion.getTracker(recyclerView);
        if (tracker == null) {
            tracker = new EpoxyVisibilityTracker();
            tracker.partialImpressionThresholdPercentage = this.partialImpressionThresholdPercentage;
            tracker.attach(recyclerView);
        }
        this.nestedTrackers.put(recyclerView, tracker);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processChildRecyclerViewDetached(RecyclerView recyclerView) {
        this.nestedTrackers.remove(recyclerView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016JP\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\rH\u0016J \u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\rH\u0016¨\u0006\u0019"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Listener;", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "Landroid/view/View$OnLayoutChangeListener;", "Landroidx/recyclerview/widget/RecyclerView$OnChildAttachStateChangeListener;", "(Lcom/airbnb/epoxy/EpoxyVisibilityTracker;)V", "onChildViewAttachedToWindow", "", "child", "Landroid/view/View;", "onChildViewDetachedFromWindow", "onLayoutChange", "recyclerView", TtmlNode.LEFT, "", "top", TtmlNode.RIGHT, "bottom", "oldLeft", "oldTop", "oldRight", "oldBottom", "onScrolled", "Landroidx/recyclerview/widget/RecyclerView;", "dx", "dy", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public final class Listener extends RecyclerView.OnScrollListener implements View.OnLayoutChangeListener, RecyclerView.OnChildAttachStateChangeListener {
        public Listener() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View recyclerView, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            EpoxyVisibilityTracker.processChangeEvent$default(EpoxyVisibilityTracker.this, "onLayoutChange", false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            EpoxyVisibilityTracker.processChangeEvent$default(EpoxyVisibilityTracker.this, "onScrolled", false, 2, null);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewAttachedToWindow(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (child instanceof RecyclerView) {
                EpoxyVisibilityTracker.this.processChildRecyclerViewAttached((RecyclerView) child);
            }
            EpoxyVisibilityTracker.this.processChild(child, false, "onChildViewAttachedToWindow");
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
        public void onChildViewDetachedFromWindow(View child) {
            Intrinsics.checkNotNullParameter(child, "child");
            if (child instanceof RecyclerView) {
                EpoxyVisibilityTracker.this.processChildRecyclerViewDetached((RecyclerView) child);
            }
            if (EpoxyVisibilityTracker.this.visibleDataChanged) {
                EpoxyVisibilityTracker.this.processChangeEventWithDetachedView(child, "onChildViewDetachedFromWindow");
                EpoxyVisibilityTracker.this.visibleDataChanged = false;
                return;
            }
            EpoxyVisibilityTracker.this.processChild(child, true, "onChildViewDetachedFromWindow");
        }
    }

    /* compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0018\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J \u0010\u0010\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016J\u0018\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0012"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$DataObserver;", "Landroidx/recyclerview/widget/RecyclerView$AdapterDataObserver;", "(Lcom/airbnb/epoxy/EpoxyVisibilityTracker;)V", "notEpoxyManaged", "", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "onChanged", "", "onItemMoved", "fromPosition", "", "toPosition", "onItemRangeInserted", "positionStart", "itemCount", "onItemRangeMoved", "onItemRangeRemoved", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public final class DataObserver extends RecyclerView.AdapterDataObserver {
        public DataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            EpoxyVisibilityTracker.this.visibilityIdToItemMap.clear();
            EpoxyVisibilityTracker.this.visibilityIdToItems.clear();
            EpoxyVisibilityTracker.this.visibleDataChanged = true;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                if (epoxyVisibilityItem.getAdapterPosition() >= i) {
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                    epoxyVisibilityItem.shiftBy(i2);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                if (epoxyVisibilityItem.getAdapterPosition() >= i) {
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                    epoxyVisibilityItem.shiftBy(-i2);
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (int i4 = 0; i4 < i3; i4++) {
                onItemMoved(i + i4, i2 + i4);
            }
        }

        private final void onItemMoved(int i, int i2) {
            if (notEpoxyManaged(EpoxyVisibilityTracker.this.attachedRecyclerView)) {
                return;
            }
            for (EpoxyVisibilityItem epoxyVisibilityItem : EpoxyVisibilityTracker.this.visibilityIdToItems) {
                int adapterPosition = epoxyVisibilityItem.getAdapterPosition();
                if (adapterPosition == i) {
                    epoxyVisibilityItem.shiftBy(i2 - i);
                    EpoxyVisibilityTracker.this.visibleDataChanged = true;
                } else {
                    boolean z = false;
                    if (i < i2) {
                        if (i + 1 <= adapterPosition && adapterPosition <= i2) {
                            z = true;
                        }
                        if (z) {
                            epoxyVisibilityItem.shiftBy(-1);
                            EpoxyVisibilityTracker.this.visibleDataChanged = true;
                        }
                    } else if (i > i2) {
                        if (i2 <= adapterPosition && adapterPosition < i) {
                            z = true;
                        }
                        if (z) {
                            epoxyVisibilityItem.shiftBy(1);
                            EpoxyVisibilityTracker.this.visibleDataChanged = true;
                        }
                    }
                }
            }
        }

        private final boolean notEpoxyManaged(RecyclerView recyclerView) {
            return recyclerView == null || !(recyclerView.getAdapter() instanceof BaseEpoxyAdapter);
        }
    }

    /* compiled from: EpoxyVisibilityTracker.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u001a\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/airbnb/epoxy/EpoxyVisibilityTracker$Companion;", "", "()V", "DEBUG_LOG", "", "TAG", "", "TAG_ID", "", "getTracker", "Lcom/airbnb/epoxy/EpoxyVisibilityTracker;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "setTracker", "", "tracker", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final EpoxyVisibilityTracker getTracker(RecyclerView recyclerView) {
            return (EpoxyVisibilityTracker) recyclerView.getTag(EpoxyVisibilityTracker.TAG_ID);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void setTracker(RecyclerView recyclerView, EpoxyVisibilityTracker epoxyVisibilityTracker) {
            recyclerView.setTag(EpoxyVisibilityTracker.TAG_ID, epoxyVisibilityTracker);
        }
    }
}

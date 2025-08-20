package com.airbnb.epoxy;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import androidx.recyclerview.widget.RecyclerView;
import com.airbnb.viewmodeladapter.R;
import io.sentry.protocol.Device;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ModelGroupHolder.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u0000 32\u00020\u0001:\u00013B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\"\u0010\u001b\u001a\u00020\u001c2\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001e2\f\u0010\u001f\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u001eH\u0002J\u000e\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006J\u0010\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020%H\u0014J\u001e\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0002J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010'\u001a\u00020\bH\u0002J\u0010\u0010)\u001a\u00020\b2\u0006\u0010*\u001a\u00020\bH\u0002J\u001c\u0010+\u001a\u00020\u00122\u0006\u0010,\u001a\u00020\b2\n\u0010-\u001a\u0006\u0012\u0002\b\u00030\u001eH\u0002J\u0010\u0010.\u001a\u00020!2\u0006\u0010/\u001a\u000200H\u0002J\u0006\u00101\u001a\u00020!J\b\u00102\u001a\u00020\u001cH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u00020\u00168\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u00064"}, d2 = {"Lcom/airbnb/epoxy/ModelGroupHolder;", "Lcom/airbnb/epoxy/EpoxyHolder;", "modelGroupParent", "Landroid/view/ViewParent;", "(Landroid/view/ViewParent;)V", "boundGroup", "Lcom/airbnb/epoxy/EpoxyModelGroup;", "childContainer", "Landroid/view/ViewGroup;", "<set-?>", "rootView", "getRootView", "()Landroid/view/ViewGroup;", "stubs", "", "Lcom/airbnb/epoxy/ViewStubData;", "viewHolders", "Ljava/util/ArrayList;", "Lcom/airbnb/epoxy/EpoxyViewHolder;", "getViewHolders", "()Ljava/util/ArrayList;", "viewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "getViewPool$annotations", "()V", "getViewPool", "()Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "areSameViewType", "", "model1", "Lcom/airbnb/epoxy/EpoxyModel;", "model2", "bindGroupIfNeeded", "", "group", "bindView", "itemView", "Landroid/view/View;", "collectViewStubs", "viewGroup", "createViewStubData", "findChildContainer", "outermostRoot", "getViewHolder", "parent", Device.JsonKeys.MODEL, "removeAndRecycleView", "modelPosition", "", "unbindGroup", "usingStubs", "Companion", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ModelGroupHolder extends EpoxyHolder {
    public static final Companion Companion = new Companion(null);
    private static final HelperAdapter HELPER_ADAPTER = new HelperAdapter();
    private EpoxyModelGroup boundGroup;
    private ViewGroup childContainer;
    private final ViewParent modelGroupParent;
    private ViewGroup rootView;
    private List<ViewStubData> stubs;
    private final ArrayList<EpoxyViewHolder> viewHolders;
    private final RecyclerView.RecycledViewPool viewPool;

    public static /* synthetic */ void getViewPool$annotations() {
    }

    public ModelGroupHolder(ViewParent modelGroupParent) {
        Intrinsics.checkNotNullParameter(modelGroupParent, "modelGroupParent");
        this.modelGroupParent = modelGroupParent;
        this.viewHolders = new ArrayList<>(4);
        this.viewPool = Companion.findViewPool(modelGroupParent);
    }

    public final ArrayList<EpoxyViewHolder> getViewHolders() {
        return this.viewHolders;
    }

    public final RecyclerView.RecycledViewPool getViewPool() {
        return this.viewPool;
    }

    public final ViewGroup getRootView() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    private final boolean usingStubs() {
        List<ViewStubData> list = this.stubs;
        if (list == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stubs");
            list = null;
        }
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.airbnb.epoxy.EpoxyHolder
    public void bindView(View itemView) {
        List<ViewStubData> emptyList;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (!(itemView instanceof ViewGroup)) {
            throw new IllegalStateException("The layout provided to EpoxyModelGroup must be a ViewGroup");
        }
        this.rootView = (ViewGroup) itemView;
        ViewGroup findChildContainer = findChildContainer(getRootView());
        this.childContainer = findChildContainer;
        ViewGroup viewGroup = null;
        if (findChildContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            findChildContainer = null;
        }
        if (findChildContainer.getChildCount() != 0) {
            ViewGroup viewGroup2 = this.childContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            } else {
                viewGroup = viewGroup2;
            }
            emptyList = createViewStubData(viewGroup);
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        this.stubs = emptyList;
    }

    private final ViewGroup findChildContainer(ViewGroup viewGroup) {
        View findViewById = viewGroup.findViewById(R.id.epoxy_model_group_child_container);
        ViewGroup viewGroup2 = findViewById instanceof ViewGroup ? (ViewGroup) findViewById : null;
        return viewGroup2 == null ? viewGroup : viewGroup2;
    }

    private final List<ViewStubData> createViewStubData(ViewGroup viewGroup) {
        ArrayList<ViewStubData> arrayList = new ArrayList<>(4);
        collectViewStubs(viewGroup, arrayList);
        if (!arrayList.isEmpty()) {
            return arrayList;
        }
        throw new IllegalStateException("No view stubs found. If viewgroup is not empty it must contain ViewStubs.");
    }

    private final void collectViewStubs(ViewGroup viewGroup, ArrayList<ViewStubData> arrayList) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                collectViewStubs((ViewGroup) childAt, arrayList);
            } else if (childAt instanceof ViewStub) {
                arrayList.add(new ViewStubData(viewGroup, (ViewStub) childAt, i));
            }
        }
    }

    public final void bindGroupIfNeeded(EpoxyModelGroup group) {
        ViewGroup viewGroup;
        List<EpoxyModel<?>> list;
        int size;
        int i;
        Intrinsics.checkNotNullParameter(group, "group");
        EpoxyModelGroup epoxyModelGroup = this.boundGroup;
        if (epoxyModelGroup == group) {
            return;
        }
        if (epoxyModelGroup != null && epoxyModelGroup.models.size() > group.models.size() && (size = group.models.size()) <= epoxyModelGroup.models.size() - 1) {
            while (true) {
                removeAndRecycleView(i);
                if (i == size) {
                    break;
                }
                i--;
            }
        }
        this.boundGroup = group;
        List<EpoxyModel<?>> list2 = group.models;
        int size2 = list2.size();
        List<ViewStubData> list3 = null;
        if (usingStubs()) {
            List<ViewStubData> list4 = this.stubs;
            if (list4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
                list4 = null;
            }
            if (list4.size() < size2) {
                StringBuilder sb = new StringBuilder("Insufficient view stubs for EpoxyModelGroup. ");
                sb.append(size2);
                sb.append(" models were provided but only ");
                List<ViewStubData> list5 = this.stubs;
                if (list5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("stubs");
                } else {
                    list3 = list5;
                }
                sb.append(list3.size());
                sb.append(" view stubs exist.");
                throw new IllegalStateException(sb.toString());
            }
        }
        this.viewHolders.ensureCapacity(size2);
        for (int i2 = 0; i2 < size2; i2++) {
            EpoxyModel<?> model = list2.get(i2);
            EpoxyModel<?> epoxyModel = (epoxyModelGroup == null || (list = epoxyModelGroup.models) == null) ? null : (EpoxyModel) CollectionsKt.getOrNull(list, i2);
            List<ViewStubData> list6 = this.stubs;
            if (list6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
                list6 = null;
            }
            ViewStubData viewStubData = (ViewStubData) CollectionsKt.getOrNull(list6, i2);
            if ((viewStubData == null || (viewGroup = viewStubData.getViewGroup()) == null) && (viewGroup = this.childContainer) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
                viewGroup = null;
            }
            if (epoxyModel != null) {
                if (!areSameViewType(epoxyModel, model)) {
                    removeAndRecycleView(i2);
                }
            }
            Intrinsics.checkNotNullExpressionValue(model, "model");
            EpoxyViewHolder viewHolder = getViewHolder(viewGroup, model);
            if (viewStubData == null) {
                ViewGroup viewGroup2 = this.childContainer;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("childContainer");
                    viewGroup2 = null;
                }
                viewGroup2.addView(viewHolder.itemView, i2);
            } else {
                View view = viewHolder.itemView;
                Intrinsics.checkNotNullExpressionValue(view, "holder.itemView");
                viewStubData.setView(view, group.useViewStubLayoutParams(model, i2));
            }
            this.viewHolders.add(i2, viewHolder);
        }
    }

    private final boolean areSameViewType(EpoxyModel<?> epoxyModel, EpoxyModel<?> epoxyModel2) {
        return ViewTypeManager.getViewType(epoxyModel) == ViewTypeManager.getViewType(epoxyModel2);
    }

    private final EpoxyViewHolder getViewHolder(ViewGroup viewGroup, EpoxyModel<?> epoxyModel) {
        int viewType = ViewTypeManager.getViewType(epoxyModel);
        RecyclerView.ViewHolder recycledView = this.viewPool.getRecycledView(viewType);
        EpoxyViewHolder epoxyViewHolder = recycledView instanceof EpoxyViewHolder ? (EpoxyViewHolder) recycledView : null;
        return epoxyViewHolder == null ? HELPER_ADAPTER.createViewHolder(this.modelGroupParent, epoxyModel, viewGroup, viewType) : epoxyViewHolder;
    }

    public final void unbindGroup() {
        if (this.boundGroup == null) {
            throw new IllegalStateException("Group is not bound");
        }
        int size = this.viewHolders.size();
        for (int i = 0; i < size; i++) {
            removeAndRecycleView(this.viewHolders.size() - 1);
        }
        this.boundGroup = null;
    }

    private final void removeAndRecycleView(int i) {
        ViewGroup viewGroup = null;
        List<ViewStubData> list = null;
        if (usingStubs()) {
            List<ViewStubData> list2 = this.stubs;
            if (list2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("stubs");
            } else {
                list = list2;
            }
            list.get(i).resetStub();
        } else {
            ViewGroup viewGroup2 = this.childContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("childContainer");
            } else {
                viewGroup = viewGroup2;
            }
            viewGroup.removeViewAt(i);
        }
        EpoxyViewHolder remove = this.viewHolders.remove(i);
        Intrinsics.checkNotNullExpressionValue(remove, "viewHolders.removeAt(modelPosition)");
        EpoxyViewHolder epoxyViewHolder = remove;
        epoxyViewHolder.unbind();
        this.viewPool.putRecycledView(epoxyViewHolder);
    }

    /* compiled from: ModelGroupHolder.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/airbnb/epoxy/ModelGroupHolder$Companion;", "", "()V", "HELPER_ADAPTER", "Lcom/airbnb/epoxy/HelperAdapter;", "findViewPool", "Landroidx/recyclerview/widget/RecyclerView$RecycledViewPool;", "view", "Landroid/view/ViewParent;", "epoxy-adapter_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RecyclerView.RecycledViewPool findViewPool(ViewParent viewParent) {
            LocalGroupRecycledViewPool localGroupRecycledViewPool = null;
            while (localGroupRecycledViewPool == null) {
                if (viewParent instanceof RecyclerView) {
                    localGroupRecycledViewPool = ((RecyclerView) viewParent).getRecycledViewPool();
                } else {
                    ViewParent parent = viewParent.getParent();
                    if (parent != null) {
                        localGroupRecycledViewPool = findViewPool(parent);
                    } else {
                        localGroupRecycledViewPool = new LocalGroupRecycledViewPool();
                    }
                }
            }
            return localGroupRecycledViewPool;
        }
    }
}

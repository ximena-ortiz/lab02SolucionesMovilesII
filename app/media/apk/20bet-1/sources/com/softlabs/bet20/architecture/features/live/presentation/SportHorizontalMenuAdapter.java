package com.softlabs.bet20.architecture.features.live.presentation;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.core.view.utils.ImageViewUtilsKt;
import com.softlabs.bet20.architecture.features.preMatch.data.models.Sport;
import com.softlabs.bet20.databinding.ItemSportMenuBinding;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: SportHorizontalMenuAdapter.kt */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0002#$B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0011H\u0016J\u0018\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0011H\u0016J\u0014\u0010!\u001a\u00020\u001b2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bR\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006%"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$ViewHolder;", "Lorg/koin/core/component/KoinComponent;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$OnItemClickListener;", "(Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$OnItemClickListener;)V", "data", "", "Lcom/softlabs/bet20/architecture/features/preMatch/data/models/Sport;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourceProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourceProvider$delegate", "Lkotlin/Lazy;", "selectedPosition", "", "getSelectedPosition", "()I", "setSelectedPosition", "(I)V", "getItemCount", "getItemId", "", GlobalKt.STORY_POSITION, "onBindViewHolder", "", "vh", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "update", "something", "OnItemClickListener", "ViewHolder", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SportHorizontalMenuAdapter extends RecyclerView.Adapter<ViewHolder> implements KoinComponent {
    public static final int $stable = 8;
    private List<Sport> data;
    private final OnItemClickListener listener;
    private final Lazy resourceProvider$delegate;
    private int selectedPosition;

    /* compiled from: SportHorizontalMenuAdapter.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$OnItemClickListener;", "", "onButtonClick", "", "id", "", GlobalKt.STORY_POSITION, "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public interface OnItemClickListener {
        void onButtonClick(long j, int i);
    }

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public SportHorizontalMenuAdapter(OnItemClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.listener = listener;
        this.data = CollectionsKt.emptyList();
        final SportHorizontalMenuAdapter sportHorizontalMenuAdapter = this;
        this.resourceProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.live.presentation.SportHorizontalMenuAdapter$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v5, types: [com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final ResourceProvider invoke() {
                Scope rootScope;
                KoinComponent koinComponent = KoinComponent.this;
                Qualifier qualifier = r2;
                Function0<? extends ParametersHolder> function0 = r3;
                if (koinComponent instanceof KoinScopeComponent) {
                    rootScope = ((KoinScopeComponent) koinComponent).getScope();
                } else {
                    rootScope = koinComponent.getKoin().getScopeRegistry().getRootScope();
                }
                return rootScope.get(Reflection.getOrCreateKotlinClass(ResourceProvider.class), qualifier, function0);
            }
        });
    }

    private final ResourceProvider getResourceProvider() {
        return (ResourceProvider) this.resourceProvider$delegate.getValue();
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void setSelectedPosition(int i) {
        this.selectedPosition = i;
    }

    public final void update(List<Sport> something) {
        Intrinsics.checkNotNullParameter(something, "something");
        this.data = something;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.data.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        return this.data.get(i).getId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemSportMenuBinding inflate = ItemSportMenuBinding.inflate(LayoutInflater.from(getResourceProvider().getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder vh, final int i) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        final Sport sport = this.data.get(i);
        vh.getBinding().textView.setText(sport.getName());
        ImageView imageView = vh.getBinding().imageView;
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
        long id = sport.getId();
        ImageViewUtilsKt.setAssetsImage(imageView, "sports/" + id + ".webp");
        if (sport.getSelected()) {
            ImageView imageView2 = vh.getBinding().imageView;
            Intrinsics.checkNotNullExpressionValue(imageView2, "imageView");
            ImageViewUtilsKt.setImageColor(imageView2, R.color.dtWhite);
            vh.getBinding().root.setBackgroundResource(R.drawable.bg_item_sportmenu);
            vh.getBinding().textView.setTextColor(getResourceProvider().getColor(R.color.dtWhite));
        } else {
            ImageView imageView3 = vh.getBinding().imageView;
            Intrinsics.checkNotNullExpressionValue(imageView3, "imageView");
            ImageViewUtilsKt.setImageColor(imageView3, R.color.dtGrayFont);
            vh.getBinding().root.setBackgroundResource(R.color.transparent);
            vh.getBinding().textView.setTextColor(getResourceProvider().getColor(R.color.dtGrayFont));
        }
        vh.getBinding().root.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.live.presentation.SportHorizontalMenuAdapter$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SportHorizontalMenuAdapter.onBindViewHolder$lambda$1(Sport.this, this, i, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$1(Sport item, SportHorizontalMenuAdapter this$0, int i, View view) {
        Object obj;
        Intrinsics.checkNotNullParameter(item, "$item");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (item.getSelected()) {
            return;
        }
        Iterator<T> it = this$0.data.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (((Sport) obj).getSelected()) {
                break;
            }
        }
        Sport sport = (Sport) obj;
        if (sport != null) {
            sport.setSelected(false);
        }
        this$0.notifyItemChanged(this$0.selectedPosition);
        item.setSelected(true);
        this$0.selectedPosition = i;
        this$0.notifyItemChanged(i);
        this$0.listener.onButtonClick(item.getId(), i);
    }

    /* compiled from: SportHorizontalMenuAdapter.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/live/presentation/SportHorizontalMenuAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/softlabs/bet20/databinding/ItemSportMenuBinding;", "(Lcom/softlabs/bet20/databinding/ItemSportMenuBinding;)V", "getBinding", "()Lcom/softlabs/bet20/databinding/ItemSportMenuBinding;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ViewHolder extends RecyclerView.ViewHolder {
        public static final int $stable = 8;
        private final ItemSportMenuBinding binding;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(ItemSportMenuBinding binding) {
            super(binding.root);
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.binding = binding;
        }

        public final ItemSportMenuBinding getBinding() {
            return this.binding;
        }
    }
}

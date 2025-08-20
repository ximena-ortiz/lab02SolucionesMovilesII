package com.softlabs.bet20.architecture.features.start.registration.presentation.views;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.start.registration.data.models.RegistrationBonus;
import com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter;
import com.softlabs.bet20.databinding.ItemRegistrationBonusBinding;
import com.softlabs.core_ui.presentation.components.items.RegistrationBonusItemKt;
import com.softlabs.core_ui.presentation.ui.theme.ThemeKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.koin.core.Koin;
import org.koin.core.component.KoinComponent;
import org.koin.core.component.KoinScopeComponent;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
import org.koin.mp.KoinPlatformTools;
/* compiled from: RegistrationBonusAdapter.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u00012\u00020\u0003:\u0001\u001dB\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\u0014\u001a\u00020\u000fH\u0016J\u001c\u0010\u0015\u001a\u00020\u00162\n\u0010\u0017\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u000fH\u0016J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u000fH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/views/RegistrationBonusAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/softlabs/bet20/architecture/features/start/registration/presentation/views/RegistrationBonusAdapter$ViewHolder;", "Lorg/koin/core/component/KoinComponent;", "bonuses", "", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationBonus;", "(Ljava/util/List;)V", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "getResourceProvider", "()Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "resourceProvider$delegate", "Lkotlin/Lazy;", "selectedBonus", "", "getSelectedBonus", "()I", "setSelectedBonus", "(I)V", "getItemCount", "onBindViewHolder", "", "holder", GlobalKt.STORY_POSITION, "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "ViewHolder", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationBonusAdapter extends RecyclerView.Adapter<ViewHolder> implements KoinComponent {
    public static final int $stable = 8;
    private final List<RegistrationBonus> bonuses;
    private final Lazy resourceProvider$delegate;
    private int selectedBonus;

    @Override // org.koin.core.component.KoinComponent
    public Koin getKoin() {
        return KoinComponent.DefaultImpls.getKoin(this);
    }

    public RegistrationBonusAdapter(List<RegistrationBonus> bonuses) {
        Intrinsics.checkNotNullParameter(bonuses, "bonuses");
        this.bonuses = bonuses;
        final RegistrationBonusAdapter registrationBonusAdapter = this;
        this.resourceProvider$delegate = LazyKt.lazy(KoinPlatformTools.INSTANCE.defaultLazyMode(), (Function0) new Function0<ResourceProvider>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter$special$$inlined$inject$default$1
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

    public final int getSelectedBonus() {
        return this.selectedBonus;
    }

    public final void setSelectedBonus(int i) {
        this.selectedBonus = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ResourceProvider getResourceProvider() {
        return (ResourceProvider) this.resourceProvider$delegate.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        ItemRegistrationBonusBinding inflate = ItemRegistrationBonusBinding.inflate(LayoutInflater.from(getResourceProvider().getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.bonuses.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.bonuses.get(i));
    }

    /* compiled from: RegistrationBonusAdapter.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/presentation/views/RegistrationBonusAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/softlabs/bet20/databinding/ItemRegistrationBonusBinding;", "(Lcom/softlabs/bet20/architecture/features/start/registration/presentation/views/RegistrationBonusAdapter;Lcom/softlabs/bet20/databinding/ItemRegistrationBonusBinding;)V", "getBinding", "()Lcom/softlabs/bet20/databinding/ItemRegistrationBonusBinding;", "bind", "", "bonus", "Lcom/softlabs/bet20/architecture/features/start/registration/data/models/RegistrationBonus;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final ItemRegistrationBonusBinding binding;
        final /* synthetic */ RegistrationBonusAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(RegistrationBonusAdapter registrationBonusAdapter, ItemRegistrationBonusBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = registrationBonusAdapter;
            this.binding = binding;
        }

        public final ItemRegistrationBonusBinding getBinding() {
            return this.binding;
        }

        public final void bind(final RegistrationBonus bonus) {
            Intrinsics.checkNotNullParameter(bonus, "bonus");
            ComposeView composeView = this.binding.regBonusView;
            final RegistrationBonusAdapter registrationBonusAdapter = this.this$0;
            composeView.setContent(ComposableLambdaKt.composableLambdaInstance(1257423743, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter$ViewHolder$bind$1
                /* JADX INFO: Access modifiers changed from: package-private */
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer, Integer num) {
                    invoke(composer, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer, int i) {
                    if ((i & 11) != 2 || !composer.getSkipping()) {
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1257423743, i, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter.ViewHolder.bind.<anonymous> (RegistrationBonusAdapter.kt:45)");
                        }
                        final RegistrationBonus registrationBonus = RegistrationBonus.this;
                        final RegistrationBonusAdapter registrationBonusAdapter2 = registrationBonusAdapter;
                        ThemeKt.SoftLabTheme(ComposableLambdaKt.composableLambda(composer, -1427498606, true, new Function2<Composer, Integer, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter$ViewHolder$bind$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                                invoke(composer2, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer2, int i2) {
                                ResourceProvider resourceProvider;
                                if ((i2 & 11) != 2 || !composer2.getSkipping()) {
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1427498606, i2, -1, "com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter.ViewHolder.bind.<anonymous>.<anonymous> (RegistrationBonusAdapter.kt:46)");
                                    }
                                    Integer bonusIcon = RegistrationBonus.this.getBonusIcon();
                                    resourceProvider = registrationBonusAdapter2.getResourceProvider();
                                    RegistrationBonusItemKt.RegistrationBonusItem(bonusIcon, resourceProvider.getString(RegistrationBonus.this.getTitleResource()), RegistrationBonus.this.getDetailsText(), RegistrationBonus.this.getBonusBackground(), RegistrationBonus.this.getId() == registrationBonusAdapter2.getSelectedBonus(), composer2, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                        return;
                                    }
                                    return;
                                }
                                composer2.skipToGroupEnd();
                            }
                        }), composer, 6);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                            return;
                        }
                        return;
                    }
                    composer.skipToGroupEnd();
                }
            }));
            ComposeView root = this.binding.getRoot();
            final RegistrationBonusAdapter registrationBonusAdapter2 = this.this$0;
            root.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.registration.presentation.views.RegistrationBonusAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RegistrationBonusAdapter.ViewHolder.bind$lambda$0(RegistrationBonusAdapter.this, bonus, view);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void bind$lambda$0(RegistrationBonusAdapter this$0, RegistrationBonus bonus, View view) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(bonus, "$bonus");
            this$0.setSelectedBonus(bonus.getId());
            Function0<Unit> onBonusClick = bonus.getOnBonusClick();
            if (onBonusClick != null) {
                onBonusClick.invoke();
            }
            this$0.notifyDataSetChanged();
        }
    }
}

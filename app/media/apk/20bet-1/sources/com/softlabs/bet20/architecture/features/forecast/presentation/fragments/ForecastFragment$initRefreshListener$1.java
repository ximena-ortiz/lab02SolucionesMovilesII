package com.softlabs.bet20.architecture.features.forecast.presentation.fragments;

import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.softlabs.bet20.architecture.core.view.utils.OnlyVerticalSwipeRefreshLayout;
import com.softlabs.bet20.architecture.features.forecast.presentation.ForecastViewModel;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.bet20.databinding.FragmentForecastBinding;
import com.softlabs.core.domain.OperationStatus;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForecastFragment.kt */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u001a\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004 \u0005*\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "it", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "kotlin.jvm.PlatformType", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ForecastFragment$initRefreshListener$1 extends Lambda implements Function1<OperationStatus<? extends ForecastPresentationModel>, Unit> {
    final /* synthetic */ ForecastFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForecastFragment$initRefreshListener$1(ForecastFragment forecastFragment) {
        super(1);
        this.this$0 = forecastFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(OperationStatus<? extends ForecastPresentationModel> operationStatus) {
        invoke2((OperationStatus<ForecastPresentationModel>) operationStatus);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(OperationStatus<ForecastPresentationModel> operationStatus) {
        FragmentForecastBinding binding;
        FragmentForecastBinding binding2;
        FragmentForecastBinding binding3;
        if (operationStatus instanceof OperationStatus.Success) {
            binding2 = this.this$0.getBinding();
            binding2.refreshLayout.setEnabled(true);
            binding3 = this.this$0.getBinding();
            OnlyVerticalSwipeRefreshLayout onlyVerticalSwipeRefreshLayout = binding3.refreshLayout;
            final ForecastFragment forecastFragment = this.this$0;
            onlyVerticalSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.softlabs.bet20.architecture.features.forecast.presentation.fragments.ForecastFragment$initRefreshListener$1$$ExternalSyntheticLambda0
                @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    ForecastFragment$initRefreshListener$1.invoke$lambda$0(ForecastFragment.this);
                }
            });
            return;
        }
        binding = this.this$0.getBinding();
        binding.refreshLayout.setEnabled(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$0(ForecastFragment this$0) {
        FragmentForecastBinding binding;
        ForecastViewModel viewModel;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        binding = this$0.getBinding();
        binding.refreshLayout.setRefreshing(false);
        viewModel = this$0.getViewModel();
        viewModel.refreshData();
    }
}

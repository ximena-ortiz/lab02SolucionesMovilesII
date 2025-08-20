package com.softlabs.bet20.architecture.features.home.presentation;

import com.softlabs.bet20.architecture.features.couponView.presentation.CouponView;
import com.softlabs.bet20.architecture.features.forecast.presentation.models.ForecastPresentationModel;
import com.softlabs.core.domain.OperationStatus;
import com.softlabs.network.model.response.forecast.forecastActive.ForecastActive;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
/* compiled from: HomeViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@"}, d2 = {"Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/forecast/presentation/models/ForecastPresentationModel;", "it", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.home.presentation.HomeViewModel$getForecastScreenCouponState$1", f = "HomeViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
final class HomeViewModel$getForecastScreenCouponState$1 extends SuspendLambda implements Function2<OperationStatus<? extends ForecastPresentationModel>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.IntRef $forecastTabPosition;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeViewModel$getForecastScreenCouponState$1(Ref.IntRef intRef, Continuation<? super HomeViewModel$getForecastScreenCouponState$1> continuation) {
        super(2, continuation);
        this.$forecastTabPosition = intRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        HomeViewModel$getForecastScreenCouponState$1 homeViewModel$getForecastScreenCouponState$1 = new HomeViewModel$getForecastScreenCouponState$1(this.$forecastTabPosition, continuation);
        homeViewModel$getForecastScreenCouponState$1.L$0 = obj;
        return homeViewModel$getForecastScreenCouponState$1;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final Object invoke2(OperationStatus<ForecastPresentationModel> operationStatus, Continuation<? super Unit> continuation) {
        return ((HomeViewModel$getForecastScreenCouponState$1) create(operationStatus, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(OperationStatus<? extends ForecastPresentationModel> operationStatus, Continuation<? super Unit> continuation) {
        return invoke2((OperationStatus<ForecastPresentationModel>) operationStatus, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int position;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        OperationStatus operationStatus = (OperationStatus) this.L$0;
        if (operationStatus instanceof OperationStatus.Success) {
            OperationStatus.Success success = (OperationStatus.Success) operationStatus;
            if (((ForecastPresentationModel) success.getData()).getForecastHistoryDomainModel() == null) {
                Ref.IntRef intRef = this.$forecastTabPosition;
                ForecastActive forecastActive = ((ForecastPresentationModel) success.getData()).getForecastActive();
                if ((forecastActive != null ? forecastActive.getForecastInfo() : null) != null) {
                    position = CouponView.ForecastScreenCouponState.FORECAST_WITH_BTN_COUPON_POS.getPosition();
                } else {
                    position = CouponView.ForecastScreenCouponState.FORECAST_COUPON_DEFAULT_POS.getPosition();
                }
                intRef.element = position;
            }
        }
        return Unit.INSTANCE;
    }
}

package com.softlabs.bet20.architecture.features.forecast.domain;

import com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository;
import com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel;
import com.softlabs.core.domain.OperationStatus;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadForecastHistoryUseCaseImpl.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J%\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastHistoryUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/forecast/domain/LoadForecastHistoryUseCase;", "forecastRepository", "Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;", "(Lcom/softlabs/bet20/architecture/features/forecast/data/ForecastRepository;)V", "execute", "Lcom/softlabs/core/domain/OperationStatus;", "", "Lcom/softlabs/bet20/architecture/features/forecast/domain/models/ForecastHistoryDomainModel;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadForecastHistoryUseCaseImpl implements LoadForecastHistoryUseCase {
    public static final int $stable = 8;
    private final ForecastRepository forecastRepository;

    public LoadForecastHistoryUseCaseImpl(ForecastRepository forecastRepository) {
        Intrinsics.checkNotNullParameter(forecastRepository, "forecastRepository");
        this.forecastRepository = forecastRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super OperationStatus<? extends List<? extends ForecastHistoryDomainModel>>> continuation) {
        return execute2(unit, (Continuation<? super OperationStatus<? extends List<ForecastHistoryDomainModel>>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005a  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(kotlin.Unit r4, kotlin.coroutines.Continuation<? super com.softlabs.core.domain.OperationStatus<? extends java.util.List<com.softlabs.bet20.architecture.features.forecast.domain.models.ForecastHistoryDomainModel>>> r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl$execute$1
            if (r4 == 0) goto L14
            r4 = r5
            com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl$execute$1 r4 = (com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl$execute$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r5 = r4.label
            int r5 = r5 - r1
            r4.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl$execute$1 r4 = new com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl$execute$1
            r4.<init>(r3, r5)
        L19:
            java.lang.Object r5 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.forecast.data.ForecastRepository r5 = r3.forecastRepository
            r4.label = r2
            java.lang.Object r5 = r5.getForecastStory(r4)
            if (r5 != r0) goto L40
            return r0
        L40:
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            boolean r4 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r4 == 0) goto L5a
            com.softlabs.core.domain.OperationStatus$Success r4 = new com.softlabs.core.domain.OperationStatus$Success
            com.softlabs.network.retrofit.ApiResult$Success r5 = (com.softlabs.network.retrofit.ApiResult.Success) r5
            java.lang.Object r5 = r5.getValue()
            com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory r5 = (com.softlabs.network.model.response.forecast.forecastHistory.ForecastHistory) r5
            java.util.List r5 = com.softlabs.bet20.architecture.features.forecast.domain.map.MapForecastHistoryKt.mapToDomain(r5)
            r4.<init>(r5)
            com.softlabs.core.domain.OperationStatus r4 = (com.softlabs.core.domain.OperationStatus) r4
            goto L6b
        L5a:
            boolean r4 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r4 == 0) goto L6c
            com.softlabs.core.domain.OperationStatus$Error r4 = new com.softlabs.core.domain.OperationStatus$Error
            com.softlabs.network.retrofit.ApiResult$Error r5 = (com.softlabs.network.retrofit.ApiResult.Error) r5
            java.lang.String r5 = r5.getMessage()
            r4.<init>(r5)
            com.softlabs.core.domain.OperationStatus r4 = (com.softlabs.core.domain.OperationStatus) r4
        L6b:
            return r4
        L6c:
            kotlin.NoWhenBranchMatchedException r4 = new kotlin.NoWhenBranchMatchedException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.forecast.domain.LoadForecastHistoryUseCaseImpl.execute2(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

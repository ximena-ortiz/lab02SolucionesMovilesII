package com.softlabs.bet20.architecture.features.more.vipProgram.domain.domainLocal;

import com.softlabs.bet20.architecture.core.common.utlis.ResourceProvider;
import com.softlabs.bet20.architecture.features.more.vipProgram.data.models.VipSportWidgetData;
import com.softlabs.bet20.architecture.features.more.vipProgram.presentation.MapVipWidgetDataToPresentationKt;
import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetVipSportUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001b\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipSportUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/domain/domainLocal/GetVipSportUseCase;", "resourceProvider", "Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;", "(Lcom/softlabs/bet20/architecture/core/common/utlis/ResourceProvider;)V", "execute", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/models/VipSportWidgetData;", "input", "Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "(Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetVipSportUseCaseImpl implements GetVipSportUseCase {
    public static final int $stable = 8;
    private final ResourceProvider resourceProvider;

    public GetVipSportUseCaseImpl(ResourceProvider resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.resourceProvider = resourceProvider;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(VipWidgetResponse vipWidgetResponse, Continuation<? super VipSportWidgetData> continuation) {
        return MapVipWidgetDataToPresentationKt.mapVipSportToPresentation(vipWidgetResponse, this.resourceProvider);
    }
}

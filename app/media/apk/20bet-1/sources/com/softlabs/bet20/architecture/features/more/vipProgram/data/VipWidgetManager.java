package com.softlabs.bet20.architecture.features.more.vipProgram.data;

import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: VipWidgetManagerImpl.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0019\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u0019\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u001a\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;", "", "vipCasinoModel", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "getVipCasinoModel", "()Lkotlinx/coroutines/flow/Flow;", "vipSportModel", "getVipSportModel", "emitVipCasinoModel", "", Device.JsonKeys.MODEL, "(Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitVipSportModel", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface VipWidgetManager {
    Object emitVipCasinoModel(VipWidgetResponse vipWidgetResponse, Continuation<? super Unit> continuation);

    Object emitVipSportModel(VipWidgetResponse vipWidgetResponse, Continuation<? super Unit> continuation);

    Flow<VipWidgetResponse> getVipCasinoModel();

    Flow<VipWidgetResponse> getVipSportModel();
}

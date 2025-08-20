package com.softlabs.bet20.architecture.features.more.vipProgram.data;

import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: VipWidgetManagerImpl.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManagerImpl;", "Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetManager;", "()V", "_vipCasinoModel", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "_vipSportModel", "vipCasinoModel", "Lkotlinx/coroutines/flow/Flow;", "getVipCasinoModel", "()Lkotlinx/coroutines/flow/Flow;", "vipSportModel", "getVipSportModel", "emitVipCasinoModel", "", Device.JsonKeys.MODEL, "(Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitVipSportModel", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class VipWidgetManagerImpl implements VipWidgetManager {
    public static final int $stable = 8;
    private final MutableStateFlow<VipWidgetResponse> _vipSportModel = StateFlowKt.MutableStateFlow(null);
    private final MutableStateFlow<VipWidgetResponse> _vipCasinoModel = StateFlowKt.MutableStateFlow(null);

    @Override // com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager
    public Flow<VipWidgetResponse> getVipSportModel() {
        return this._vipSportModel;
    }

    @Override // com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager
    public Flow<VipWidgetResponse> getVipCasinoModel() {
        return this._vipCasinoModel;
    }

    @Override // com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager
    public Object emitVipSportModel(VipWidgetResponse vipWidgetResponse, Continuation<? super Unit> continuation) {
        Object emit = this._vipSportModel.emit(vipWidgetResponse, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.more.vipProgram.data.VipWidgetManager
    public Object emitVipCasinoModel(VipWidgetResponse vipWidgetResponse, Continuation<? super Unit> continuation) {
        Object emit = this._vipCasinoModel.emit(vipWidgetResponse, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }
}

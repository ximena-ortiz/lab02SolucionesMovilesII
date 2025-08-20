package com.softlabs.bet20.architecture.features.start.registration.data;

import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: RegistrationConfigurationCacheImpl.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001b\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fJ\u001d\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000fR\u0016\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0015"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationConfigurationCacheImpl;", "Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationConfigurationCache;", "()V", "_currentRegistrationConfigFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "currentRegistrationConfigFlow", "Lkotlinx/coroutines/flow/Flow;", "getCurrentRegistrationConfigFlow", "()Lkotlinx/coroutines/flow/Flow;", "registrationConfigList", "", "addRegistrationConfigToLocal", "", "registrationConfig", "(Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocalRegistrationConfigContainsProviderId", "providerTypeId", "", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRegistrationConfigWithLocalByProviderId", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class RegistrationConfigurationCacheImpl implements RegistrationConfigurationCache {
    public static final int $stable = 8;
    private final MutableStateFlow<InternalRegistrationConfiguration> _currentRegistrationConfigFlow = StateFlowKt.MutableStateFlow(null);
    private final List<InternalRegistrationConfiguration> registrationConfigList = new ArrayList();

    @Override // com.softlabs.bet20.architecture.features.start.registration.data.RegistrationConfigurationCache
    public Flow<InternalRegistrationConfiguration> getCurrentRegistrationConfigFlow() {
        return FlowKt.filterNotNull(this._currentRegistrationConfigFlow);
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.data.RegistrationConfigurationCache
    public Object addRegistrationConfigToLocal(InternalRegistrationConfiguration internalRegistrationConfiguration, Continuation<? super Unit> continuation) {
        if (internalRegistrationConfiguration != null) {
            this.registrationConfigList.add(internalRegistrationConfiguration);
        }
        return Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.data.RegistrationConfigurationCache
    public Object updateRegistrationConfigWithLocalByProviderId(InternalRegistrationConfiguration internalRegistrationConfiguration, Continuation<? super Unit> continuation) {
        Object emit = this._currentRegistrationConfigFlow.emit(internalRegistrationConfiguration, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    @Override // com.softlabs.bet20.architecture.features.start.registration.data.RegistrationConfigurationCache
    public Object isLocalRegistrationConfigContainsProviderId(Integer num, Continuation<? super InternalRegistrationConfiguration> continuation) {
        for (Object obj : this.registrationConfigList) {
            if (Intrinsics.areEqual(((InternalRegistrationConfiguration) obj).getProviderTypeId(), num)) {
                return obj;
            }
        }
        return null;
    }
}

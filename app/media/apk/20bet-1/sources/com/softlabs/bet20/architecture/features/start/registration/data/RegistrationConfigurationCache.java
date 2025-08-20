package com.softlabs.bet20.architecture.features.start.registration.data;

import com.softlabs.network.model.response.configurations.InternalRegistrationConfiguration;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: RegistrationConfigurationCacheImpl.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001b\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\nJ\u001d\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\rH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/registration/data/RegistrationConfigurationCache;", "", "currentRegistrationConfigFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;", "getCurrentRegistrationConfigFlow", "()Lkotlinx/coroutines/flow/Flow;", "addRegistrationConfigToLocal", "", "registrationConfig", "(Lcom/softlabs/network/model/response/configurations/InternalRegistrationConfiguration;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLocalRegistrationConfigContainsProviderId", "providerTypeId", "", "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateRegistrationConfigWithLocalByProviderId", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface RegistrationConfigurationCache {
    Object addRegistrationConfigToLocal(InternalRegistrationConfiguration internalRegistrationConfiguration, Continuation<? super Unit> continuation);

    Flow<InternalRegistrationConfiguration> getCurrentRegistrationConfigFlow();

    Object isLocalRegistrationConfigContainsProviderId(Integer num, Continuation<? super InternalRegistrationConfiguration> continuation);

    Object updateRegistrationConfigWithLocalByProviderId(InternalRegistrationConfiguration internalRegistrationConfiguration, Continuation<? super Unit> continuation);
}

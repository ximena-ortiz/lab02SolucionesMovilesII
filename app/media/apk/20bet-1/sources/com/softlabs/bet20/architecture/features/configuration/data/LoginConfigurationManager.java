package com.softlabs.bet20.architecture.features.configuration.data;

import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import com.softlabs.core.domain.OperationStatus;
import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
/* compiled from: LoginConfigurationManagerImpl.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u001d\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u001e\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "", "loginConfigurationFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/softlabs/core/domain/OperationStatus;", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "getLoginConfigurationFlow", "()Lkotlinx/coroutines/flow/Flow;", "transformLoginConfiguration", "", Device.JsonKeys.MODEL, "(Lcom/softlabs/core/domain/OperationStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryToLoadLoginConfiguration", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LoginConfigurationManager {
    Flow<OperationStatus<LoginConfigurationModel>> getLoginConfigurationFlow();

    Object transformLoginConfiguration(OperationStatus<LoginConfigurationModel> operationStatus, Continuation<? super Unit> continuation);

    Object tryToLoadLoginConfiguration(Continuation<? super Flow<? extends OperationStatus<LoginConfigurationModel>>> continuation);
}

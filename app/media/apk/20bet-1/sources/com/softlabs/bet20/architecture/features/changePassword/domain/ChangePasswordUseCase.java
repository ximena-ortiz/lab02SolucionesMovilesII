package com.softlabs.bet20.architecture.features.changePassword.domain;

import com.softlabs.core.domain.OperationStatus;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.request.changePassword.ChangePasswordRequest;
import kotlin.Metadata;
import kotlin.Unit;
/* compiled from: ChangePasswordUseCaseImpl.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u0016\u0012\u0004\u0012\u00020\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0001¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/changePassword/domain/ChangePasswordUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/network/model/request/changePassword/ChangePasswordRequest;", "Lcom/softlabs/core/domain/OperationStatus;", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface ChangePasswordUseCase extends UseCase<ChangePasswordRequest, OperationStatus<? extends Unit>> {
}

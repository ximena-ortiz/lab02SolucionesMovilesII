package com.softlabs.bet20.architecture.features.start.login.domain;

import com.softlabs.bet20.architecture.features.start.login.data.CatchAuthErrorsResponse;
import com.softlabs.core.domain.UseCase;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import kotlin.Metadata;
/* compiled from: CatchAuthErrorsUseCase.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0004\u0012\u00020\u00040\u0001¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/login/domain/CatchAuthErrorsUseCase;", "Lcom/softlabs/core/domain/UseCase;", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "Lcom/softlabs/bet20/architecture/features/start/login/data/CatchAuthErrorsResponse;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface CatchAuthErrorsUseCase extends UseCase<BaseApiResponse<AuthResponse>, CatchAuthErrorsResponse> {
}

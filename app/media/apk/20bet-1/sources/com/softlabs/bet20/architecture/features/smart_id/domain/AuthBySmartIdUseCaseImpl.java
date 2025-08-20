package com.softlabs.bet20.architecture.features.smart_id.domain;

import com.softlabs.bet20.architecture.features.smart_id.data.SmartIdRepository;
import com.softlabs.network.model.request.smartId.AuthBySmartIdRequestBody;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.auth.AuthResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AuthBySmartIdUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/smart_id/domain/AuthBySmartIdUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/smart_id/domain/AuthBySmartIdUseCase;", "smartIdRepository", "Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdRepository;", "(Lcom/softlabs/bet20/architecture/features/smart_id/data/SmartIdRepository;)V", "execute", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/auth/AuthResponse;", "input", "Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;", "(Lcom/softlabs/network/model/request/smartId/AuthBySmartIdRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class AuthBySmartIdUseCaseImpl implements AuthBySmartIdUseCase {
    public static final int $stable = 8;
    private final SmartIdRepository smartIdRepository;

    public AuthBySmartIdUseCaseImpl(SmartIdRepository smartIdRepository) {
        Intrinsics.checkNotNullParameter(smartIdRepository, "smartIdRepository");
        this.smartIdRepository = smartIdRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(AuthBySmartIdRequestBody authBySmartIdRequestBody, Continuation<? super BaseApiResponse<AuthResponse>> continuation) {
        return this.smartIdRepository.authBySmartId(authBySmartIdRequestBody, continuation);
    }
}

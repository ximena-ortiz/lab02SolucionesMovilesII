package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.network.model.request.casino.CasinoSessionRequest;
import com.softlabs.network.model.response.BaseApiResponse;
import com.softlabs.network.model.response.casino.CasinoSessionResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CasinoCreateSessionUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/CreateSessionUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/CasinoCreateSessionUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;)V", "execute", "Lcom/softlabs/network/model/response/BaseApiResponse;", "Lcom/softlabs/network/model/response/casino/CasinoSessionResponse;", "input", "Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;", "(Lcom/softlabs/network/model/request/casino/CasinoSessionRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CreateSessionUseCaseImpl implements CasinoCreateSessionUseCase {
    public static final int $stable = 8;
    private final CasinoRepository casinoRepository;

    public CreateSessionUseCaseImpl(CasinoRepository casinoRepository) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        this.casinoRepository = casinoRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(CasinoSessionRequest casinoSessionRequest, Continuation<? super BaseApiResponse<CasinoSessionResponse>> continuation) {
        return this.casinoRepository.createSession(casinoSessionRequest, continuation);
    }
}

package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.network.model.response.casino.CasinoProvider;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetCasinoProducersUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoProducersUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoProducersUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;)V", "execute", "", "Lcom/softlabs/network/model/response/casino/CasinoProvider;", "input", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetCasinoProducersUseCaseImpl implements GetCasinoProducersUseCase {
    public static final int $stable = 8;
    private final CasinoRepository casinoRepository;

    public GetCasinoProducersUseCaseImpl(CasinoRepository casinoRepository) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        this.casinoRepository = casinoRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Integer num, Continuation<? super List<? extends CasinoProvider>> continuation) {
        return execute(num.intValue(), (Continuation<? super List<CasinoProvider>>) continuation);
    }

    public Object execute(int i, Continuation<? super List<CasinoProvider>> continuation) {
        return this.casinoRepository.getProducers(i, Boxing.boxInt(1), continuation);
    }
}

package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.bet20.architecture.features.casino.data.models.GamesByCategoriesData;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetCasinoGamesByCategoriesUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J+\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesByCategoriesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesByCategoriesUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;)V", "execute", "", "", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "input", "Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesByCategoriesData;", "(Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesByCategoriesData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetCasinoGamesByCategoriesUseCaseImpl implements GetCasinoGamesByCategoriesUseCase {
    public static final int $stable = 8;
    private final CasinoRepository casinoRepository;

    public GetCasinoGamesByCategoriesUseCaseImpl(CasinoRepository casinoRepository) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        this.casinoRepository = casinoRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(GamesByCategoriesData gamesByCategoriesData, Continuation<? super Map<String, ? extends List<? extends CasinoGame>>> continuation) {
        return execute2(gamesByCategoriesData, (Continuation<? super Map<String, ? extends List<CasinoGame>>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0091  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(com.softlabs.bet20.architecture.features.casino.data.models.GamesByCategoriesData r21, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.util.List<com.softlabs.network.model.response.casino.CasinoGame>>> r22) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesByCategoriesUseCaseImpl.execute2(com.softlabs.bet20.architecture.features.casino.data.models.GamesByCategoriesData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

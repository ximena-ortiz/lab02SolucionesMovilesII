package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.network.model.response.casino.CasinoGame;
import com.softlabs.network.model.response.casino.CasinoGamesResponse;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetCasinoGamesPaginatedUseCase.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J0\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\u001b\u0010\u000e\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesPaginatedUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoGamesPaginatedUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "provideGamesWithImagesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/ProvideGamesWithImagesUseCase;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;Lcom/softlabs/bet20/architecture/features/casino/domain/ProvideGamesWithImagesUseCase;)V", "combineGameLists", "Lcom/softlabs/network/model/response/casino/CasinoGamesResponse;", "newResponse", "newGames", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "previousGames", "execute", "input", "Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesPaginatedData;", "(Lcom/softlabs/bet20/architecture/features/casino/data/models/GamesPaginatedData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetCasinoGamesPaginatedUseCaseImpl implements GetCasinoGamesPaginatedUseCase {
    public static final int $stable = 8;
    private final CasinoRepository casinoRepository;
    private final ProvideGamesWithImagesUseCase provideGamesWithImagesUseCase;

    public GetCasinoGamesPaginatedUseCaseImpl(CasinoRepository casinoRepository, ProvideGamesWithImagesUseCase provideGamesWithImagesUseCase) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        Intrinsics.checkNotNullParameter(provideGamesWithImagesUseCase, "provideGamesWithImagesUseCase");
        this.casinoRepository = casinoRepository;
        this.provideGamesWithImagesUseCase = provideGamesWithImagesUseCase;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f6 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.casino.data.models.GamesPaginatedData r18, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.casino.CasinoGamesResponse> r19) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.domain.GetCasinoGamesPaginatedUseCaseImpl.execute(com.softlabs.bet20.architecture.features.casino.data.models.GamesPaginatedData, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final CasinoGamesResponse combineGameLists(CasinoGamesResponse casinoGamesResponse, List<CasinoGame> list, List<CasinoGame> list2) {
        List plus = CollectionsKt.plus((Collection) list2, (Iterable) list);
        if (casinoGamesResponse != null) {
            return CasinoGamesResponse.copy$default(casinoGamesResponse, null, plus, false, null, 13, null);
        }
        return null;
    }
}

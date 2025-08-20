package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.network.model.response.casino.CasinoGame;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetCasinoPopularGamesUseCase.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoPopularGamesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoPopularGamesUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "provideGamesWithImagesUseCase", "Lcom/softlabs/bet20/architecture/features/casino/domain/ProvideGamesWithImagesUseCase;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;Lcom/softlabs/bet20/architecture/features/casino/domain/ProvideGamesWithImagesUseCase;)V", "execute", "", "Lcom/softlabs/network/model/response/casino/CasinoGame;", "input", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetCasinoPopularGamesUseCaseImpl implements GetCasinoPopularGamesUseCase {
    public static final int $stable = 8;
    private final CasinoRepository casinoRepository;
    private final ProvideGamesWithImagesUseCase provideGamesWithImagesUseCase;

    public GetCasinoPopularGamesUseCaseImpl(CasinoRepository casinoRepository, ProvideGamesWithImagesUseCase provideGamesWithImagesUseCase) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        Intrinsics.checkNotNullParameter(provideGamesWithImagesUseCase, "provideGamesWithImagesUseCase");
        this.casinoRepository = casinoRepository;
        this.provideGamesWithImagesUseCase = provideGamesWithImagesUseCase;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(String str, Continuation<? super List<? extends CasinoGame>> continuation) {
        return execute2(str, (Continuation<? super List<CasinoGame>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a0 A[PHI: r1 
      PHI: (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:30:0x009d, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(java.lang.String r18, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.casino.CasinoGame>> r19) {
        /*
            r17 = this;
            r0 = r17
            r1 = r19
            boolean r2 = r1 instanceof com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl$execute$1
            if (r2 == 0) goto L18
            r2 = r1
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl$execute$1 r2 = (com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl$execute$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl$execute$1 r2 = new com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl$execute$1
            r2.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r15 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r3 = r2.label
            r14 = 2
            r4 = 1
            if (r3 == 0) goto L45
            if (r3 == r4) goto L3a
            if (r3 != r14) goto L32
            kotlin.ResultKt.throwOnFailure(r1)
            goto La0
        L32:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L3a:
            java.lang.Object r3 = r2.L$0
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl r3 = (com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl) r3
            kotlin.ResultKt.throwOnFailure(r1)
            r4 = r3
            r3 = r1
            r1 = r14
            goto L72
        L45:
            kotlin.ResultKt.throwOnFailure(r1)
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository r3 = r0.casinoRepository
            r1 = 5
            java.lang.Integer r1 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r1)
            r5 = 0
            r7 = 0
            r8 = 0
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            r10 = 0
            java.lang.Integer r11 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r4)
            r13 = 90
            r16 = 0
            r2.L$0 = r0
            r2.label = r4
            r4 = r1
            r6 = r18
            r12 = r2
            r1 = r14
            r14 = r16
            java.lang.Object r3 = com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getGames$default(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            if (r3 != r15) goto L71
            return r15
        L71:
            r4 = r0
        L72:
            com.softlabs.network.model.response.casino.CasinoGamesResponse r3 = (com.softlabs.network.model.response.casino.CasinoGamesResponse) r3
            if (r3 == 0) goto L7c
            java.util.HashMap r5 = r3.getImages()
            if (r5 != 0) goto L81
        L7c:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L81:
            if (r3 == 0) goto L89
            java.util.List r3 = r3.getGames()
            if (r3 != 0) goto L8d
        L89:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
        L8d:
            com.softlabs.bet20.architecture.features.casino.data.models.ImageProviderData r6 = new com.softlabs.bet20.architecture.features.casino.data.models.ImageProviderData
            r6.<init>(r3, r5)
            com.softlabs.bet20.architecture.features.casino.domain.ProvideGamesWithImagesUseCase r3 = r4.provideGamesWithImagesUseCase
            r4 = 0
            r2.L$0 = r4
            r2.label = r1
            java.lang.Object r1 = r3.execute(r6, r2)
            if (r1 != r15) goto La0
            return r15
        La0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.domain.GetCasinoPopularGamesUseCaseImpl.execute2(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

package com.softlabs.domain.promoBlockers;

import com.softlabs.data.UserPromoBlockersLocalRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetPromoBlockersUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/domain/promoBlockers/GetPromoBlockersUseCaseImpl;", "Lcom/softlabs/domain/promoBlockers/GetPromoBlockersUseCase;", "localRepository", "Lcom/softlabs/data/UserPromoBlockersLocalRepository;", "(Lcom/softlabs/data/UserPromoBlockersLocalRepository;)V", "execute", "Lcom/softlabs/database/entities/PromoBlockers;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetPromoBlockersUseCaseImpl implements GetPromoBlockersUseCase {
    private final UserPromoBlockersLocalRepository localRepository;

    public GetPromoBlockersUseCaseImpl(UserPromoBlockersLocalRepository localRepository) {
        Intrinsics.checkNotNullParameter(localRepository, "localRepository");
        this.localRepository = localRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r12, kotlin.coroutines.Continuation<? super com.softlabs.database.entities.PromoBlockers> r13) {
        /*
            r11 = this;
            boolean r12 = r13 instanceof com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl$execute$1
            if (r12 == 0) goto L14
            r12 = r13
            com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl$execute$1 r12 = (com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl$execute$1) r12
            int r0 = r12.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r13 = r12.label
            int r13 = r13 - r1
            r12.label = r13
            goto L19
        L14:
            com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl$execute$1 r12 = new com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl$execute$1
            r12.<init>(r11, r13)
        L19:
            java.lang.Object r13 = r12.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r12.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r13)
            goto L40
        L2a:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L32:
            kotlin.ResultKt.throwOnFailure(r13)
            com.softlabs.data.UserPromoBlockersLocalRepository r13 = r11.localRepository
            r12.label = r2
            java.lang.Object r13 = r13.getPromoBlockers(r12)
            if (r13 != r0) goto L40
            return r0
        L40:
            com.softlabs.database.entities.PromoBlockers r13 = (com.softlabs.database.entities.PromoBlockers) r13
            com.softlabs.database.entities.PromoBlockers r12 = new com.softlabs.database.entities.PromoBlockers
            r4 = 0
            r0 = 0
            if (r13 == 0) goto L52
            boolean r1 = r13.isBlockedCasino()
            if (r1 == 0) goto L50
            goto L52
        L50:
            r6 = r0
            goto L53
        L52:
            r6 = r2
        L53:
            if (r13 == 0) goto L5d
            boolean r1 = r13.isBlockedPromotions()
            if (r1 == 0) goto L5d
            r7 = r2
            goto L5e
        L5d:
            r7 = r0
        L5e:
            if (r13 == 0) goto L68
            boolean r13 = r13.isBlockedVip()
            if (r13 == 0) goto L68
            r8 = r2
            goto L69
        L68:
            r8 = r0
        L69:
            r9 = 1
            r10 = 0
            r3 = r12
            r3.<init>(r4, r6, r7, r8, r9, r10)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.domain.promoBlockers.GetPromoBlockersUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

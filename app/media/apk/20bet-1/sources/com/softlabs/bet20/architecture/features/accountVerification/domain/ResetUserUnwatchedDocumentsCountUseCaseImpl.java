package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ResetUserUnwatchedDocumentsCountUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/ResetUserUnwatchedDocumentsCountUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/ResetUserUnwatchedDocumentsCountUseCase;", "accountVerificationRepository", "Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;)V", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ResetUserUnwatchedDocumentsCountUseCaseImpl implements ResetUserUnwatchedDocumentsCountUseCase {
    public static final int $stable = 8;
    private final AccountVerificationRepository accountVerificationRepository;

    public ResetUserUnwatchedDocumentsCountUseCaseImpl(AccountVerificationRepository accountVerificationRepository) {
        Intrinsics.checkNotNullParameter(accountVerificationRepository, "accountVerificationRepository");
        this.accountVerificationRepository = accountVerificationRepository;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(2:3|(7:5|6|7|(1:(1:10)(2:16|17))(3:18|19|(1:21))|11|12|13))|24|6|7|(0)(0)|11|12|13) */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004b, code lost:
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004c, code lost:
        r5 = kotlin.Result.Companion;
        kotlin.Result.m7703constructorimpl(kotlin.ResultKt.createFailure(r4));
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r4, kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1
            if (r4 == 0) goto L14
            r4 = r5
            com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1 r4 = (com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r5 = r4.label
            int r5 = r5 - r1
            r4.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1 r4 = new com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl$execute$1
            r4.<init>(r3, r5)
        L19:
            java.lang.Object r5 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)     // Catch: java.lang.Throwable -> L4b
            goto L45
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlin.Result$Companion r5 = kotlin.Result.Companion     // Catch: java.lang.Throwable -> L4b
            r5 = r3
            com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl r5 = (com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl) r5     // Catch: java.lang.Throwable -> L4b
            com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository r5 = r3.accountVerificationRepository     // Catch: java.lang.Throwable -> L4b
            r4.label = r2     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = r5.resetUserUnwatchedDocumentsCount(r4)     // Catch: java.lang.Throwable -> L4b
            if (r4 != r0) goto L45
            return r0
        L45:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
            kotlin.Result.m7703constructorimpl(r4)     // Catch: java.lang.Throwable -> L4b
            goto L55
        L4b:
            r4 = move-exception
            kotlin.Result$Companion r5 = kotlin.Result.Companion
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m7703constructorimpl(r4)
        L55:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

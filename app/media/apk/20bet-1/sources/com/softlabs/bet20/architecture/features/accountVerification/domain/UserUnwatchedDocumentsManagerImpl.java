package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.network.model.response.accountVerification.ChangedDocumentCount;
import com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: UserUnwatchedDocumentsManager.kt */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u000e\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010J\u0011\u0010\u0011\u001a\u00020\u000fH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserUnwatchedDocumentsManagerImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/UserUnwatchedDocumentsManager;", "loadUserUnwatchedDocumentsCountUseCase", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserUnwatchedDocumentsCountUseCase;", "resetUserUnwatchedDocumentsCountUseCase", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/ResetUserUnwatchedDocumentsCountUseCase;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserUnwatchedDocumentsCountUseCase;Lcom/softlabs/bet20/architecture/features/accountVerification/domain/ResetUserUnwatchedDocumentsCountUseCase;)V", "_userUnwatchedDocumentsFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/network/model/response/accountVerification/UserUnwatchedDocument;", "userUnwatchedDocumentsFlow", "Lkotlinx/coroutines/flow/Flow;", "getUserUnwatchedDocumentsFlow", "()Lkotlinx/coroutines/flow/Flow;", "loadUserDocumentsCount", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resetUserDocumentsCount", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UserUnwatchedDocumentsManagerImpl implements UserUnwatchedDocumentsManager {
    public static final int $stable = 8;
    private final MutableStateFlow<UserUnwatchedDocument> _userUnwatchedDocumentsFlow;
    private final LoadUserUnwatchedDocumentsCountUseCase loadUserUnwatchedDocumentsCountUseCase;
    private final ResetUserUnwatchedDocumentsCountUseCase resetUserUnwatchedDocumentsCountUseCase;

    public UserUnwatchedDocumentsManagerImpl(LoadUserUnwatchedDocumentsCountUseCase loadUserUnwatchedDocumentsCountUseCase, ResetUserUnwatchedDocumentsCountUseCase resetUserUnwatchedDocumentsCountUseCase) {
        Intrinsics.checkNotNullParameter(loadUserUnwatchedDocumentsCountUseCase, "loadUserUnwatchedDocumentsCountUseCase");
        Intrinsics.checkNotNullParameter(resetUserUnwatchedDocumentsCountUseCase, "resetUserUnwatchedDocumentsCountUseCase");
        this.loadUserUnwatchedDocumentsCountUseCase = loadUserUnwatchedDocumentsCountUseCase;
        this.resetUserUnwatchedDocumentsCountUseCase = resetUserUnwatchedDocumentsCountUseCase;
        this._userUnwatchedDocumentsFlow = StateFlowKt.MutableStateFlow(new UserUnwatchedDocument(new ChangedDocumentCount(0)));
    }

    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManager
    public Flow<UserUnwatchedDocument> getUserUnwatchedDocumentsFlow() {
        return this._userUnwatchedDocumentsFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005e A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object loadUserDocumentsCount(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$loadUserDocumentsCount$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$loadUserDocumentsCount$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$loadUserDocumentsCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$loadUserDocumentsCount$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$loadUserDocumentsCount$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L5f
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.flow.MutableStateFlow r2 = (kotlinx.coroutines.flow.MutableStateFlow) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument> r2 = r6._userUnwatchedDocumentsFlow
            com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserUnwatchedDocumentsCountUseCase r7 = r6.loadUserUnwatchedDocumentsCountUseCase
            com.softlabs.core.domain.UseCase r7 = (com.softlabs.core.domain.UseCase) r7
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            r0.L$0 = r2
            r0.label = r4
            java.lang.Object r7 = r7.execute(r5, r0)
            if (r7 != r1) goto L53
            return r1
        L53:
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r7 = r2.emit(r7, r0)
            if (r7 != r1) goto L5f
            return r1
        L5f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl.loadUserDocumentsCount(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006a A[RETURN] */
    @Override // com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object resetUserDocumentsCount(kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1
            if (r0 == 0) goto L14
            r0 = r7
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r7 = r0.label
            int r7 = r7 - r2
            r0.label = r7
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl$resetUserDocumentsCount$1
            r0.<init>(r6, r7)
        L19:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.throwOnFailure(r7)
            goto L6b
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L35:
            java.lang.Object r2 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl r2 = (com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl) r2
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L3d:
            kotlin.ResultKt.throwOnFailure(r7)
            com.softlabs.bet20.architecture.features.accountVerification.domain.ResetUserUnwatchedDocumentsCountUseCase r7 = r6.resetUserUnwatchedDocumentsCountUseCase
            com.softlabs.core.domain.UseCase r7 = (com.softlabs.core.domain.UseCase) r7
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r7 = r7.execute(r2, r0)
            if (r7 != r1) goto L51
            return r1
        L51:
            r2 = r6
        L52:
            kotlinx.coroutines.flow.MutableStateFlow<com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument> r7 = r2._userUnwatchedDocumentsFlow
            com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument r2 = new com.softlabs.network.model.response.accountVerification.UserUnwatchedDocument
            com.softlabs.network.model.response.accountVerification.ChangedDocumentCount r4 = new com.softlabs.network.model.response.accountVerification.ChangedDocumentCount
            r5 = 0
            r4.<init>(r5)
            r2.<init>(r4)
            r4 = 0
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L6b
            return r1
        L6b:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.UserUnwatchedDocumentsManagerImpl.resetUserDocumentsCount(kotlin.coroutines.Continuation):java.lang.Object");
    }
}

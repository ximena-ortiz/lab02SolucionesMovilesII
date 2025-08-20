package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadUserDocumentsUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserDocumentsUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/LoadUserDocumentsUseCase;", "repository", "Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;)V", "execute", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/OperationStatus;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadUserDocumentsUseCaseImpl implements LoadUserDocumentsUseCase {
    public static final int $stable = 8;
    private final AccountVerificationRepository repository;

    public LoadUserDocumentsUseCaseImpl(AccountVerificationRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c3  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r19, kotlin.coroutines.Continuation<? super com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus> r20) {
        /*
            r18 = this;
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl$execute$1
            if (r2 == 0) goto L18
            r2 = r1
            com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl$execute$1 r2 = (com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl$execute$1) r2
            int r3 = r2.label
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 & r4
            if (r3 == 0) goto L18
            int r1 = r2.label
            int r1 = r1 - r4
            r2.label = r1
            goto L1d
        L18:
            com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl$execute$1 r2 = new com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl$execute$1
            r2.<init>(r0, r1)
        L1d:
            java.lang.Object r1 = r2.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r4 = r2.label
            r5 = 1
            if (r4 == 0) goto L36
            if (r4 != r5) goto L2e
            kotlin.ResultKt.throwOnFailure(r1)
            goto L44
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r1)
            com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository r1 = r0.repository
            r2.label = r5
            java.lang.Object r1 = r1.loadUserDocuments(r2)
            if (r1 != r3) goto L44
            return r3
        L44:
            com.softlabs.network.retrofit.ApiResult r1 = (com.softlabs.network.retrofit.ApiResult) r1
            boolean r2 = r1 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r2 == 0) goto Lc3
            com.softlabs.network.retrofit.ApiResult$Success r1 = (com.softlabs.network.retrofit.ApiResult.Success) r1
            java.lang.Object r1 = r1.getValue()
            com.softlabs.network.model.response.accountVerification.UserDocuments r1 = (com.softlabs.network.model.response.accountVerification.UserDocuments) r1
            java.util.List r1 = r1.getItems()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 10
            int r3 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r3)
            r2.<init>(r3)
            java.util.Collection r2 = (java.util.Collection) r2
            java.util.Iterator r1 = r1.iterator()
        L69:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto Lb9
            java.lang.Object r3 = r1.next()
            com.softlabs.network.model.response.accountVerification.UserDocumentItem r3 = (com.softlabs.network.model.response.accountVerification.UserDocumentItem) r3
            java.lang.Integer r7 = r3.getId()
            java.lang.String r4 = r3.getUploadName()
            if (r4 != 0) goto L81
            java.lang.String r4 = ""
        L81:
            r8 = r4
            int r4 = r3.getStatus()
            if (r4 == 0) goto L9c
            if (r4 == r5) goto L99
            r6 = 2
            if (r4 == r6) goto L96
            r6 = 3
            if (r4 == r6) goto L93
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r4 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.ERROR
            goto L9e
        L93:
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r4 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.PENDING
            goto L9e
        L96:
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r4 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.REJECTED
            goto L9e
        L99:
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r4 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.APPROVED
            goto L9e
        L9c:
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r4 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.PENDING
        L9e:
            r9 = r4
            java.lang.String r10 = r3.getUpdatedAt()
            java.lang.String r12 = r3.getRejectReason()
            com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentDomain r3 = new com.softlabs.bet20.architecture.features.accountVerification.domain.UserDocumentDomain
            r11 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 448(0x1c0, float:6.28E-43)
            r17 = 0
            r6 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r2.add(r3)
            goto L69
        Lb9:
            java.util.List r2 = (java.util.List) r2
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus$Success r1 = new com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus$Success
            r1.<init>(r2)
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus r1 = (com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus) r1
            goto Lcb
        Lc3:
            boolean r1 = r1 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r1 == 0) goto Lcc
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus$Error r1 = com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus.Error.INSTANCE
            com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus r1 = (com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus) r1
        Lcb:
            return r1
        Lcc:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.LoadUserDocumentsUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

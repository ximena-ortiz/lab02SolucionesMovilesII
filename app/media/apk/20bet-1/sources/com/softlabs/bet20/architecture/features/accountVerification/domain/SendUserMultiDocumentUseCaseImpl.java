package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendUserMultiDocumentUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserMultiDocumentUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserMultiDocumentUseCase;", "repository", "Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;)V", "execute", "Lcom/softlabs/network/model/response/accountVerification/UserDocuments;", "input", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/model/SendDocumentsData;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/domain/model/SendDocumentsData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SendUserMultiDocumentUseCaseImpl implements SendUserMultiDocumentUseCase {
    public static final int $stable = 8;
    private final AccountVerificationRepository repository;

    public SendUserMultiDocumentUseCaseImpl(AccountVerificationRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentsData r14, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.accountVerification.UserDocuments> r15) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserMultiDocumentUseCaseImpl.execute(com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentsData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

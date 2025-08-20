package com.softlabs.bet20.architecture.features.accountVerification.domain;

import com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendUserDocumentUseCase.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserDocumentUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/SendUserDocumentUseCase;", "repository", "Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/data/AccountVerificationRepository;)V", "execute", "Lcom/softlabs/network/model/response/accountVerification/UserDocument;", "input", "Lcom/softlabs/bet20/architecture/features/accountVerification/domain/model/SendDocumentData;", "(Lcom/softlabs/bet20/architecture/features/accountVerification/domain/model/SendDocumentData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SendUserDocumentUseCaseImpl implements SendUserDocumentUseCase {
    public static final int $stable = 8;
    private final AccountVerificationRepository repository;

    public SendUserDocumentUseCaseImpl(AccountVerificationRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData r11, kotlin.coroutines.Continuation<? super com.softlabs.network.model.response.accountVerification.UserDocument> r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r12
            com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r12 = r0.label
            int r12 = r12 - r2
            r0.label = r12
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl$execute$1
            r0.<init>(r10, r12)
        L19:
            java.lang.Object r12 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r11 = r0.L$0
            com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData r11 = (com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData) r11
            kotlin.ResultKt.throwOnFailure(r12)
            goto L4a
        L2e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L36:
            kotlin.ResultKt.throwOnFailure(r12)
            com.softlabs.bet20.architecture.features.accountVerification.data.AccountVerificationRepository r12 = r10.repository
            com.softlabs.network.model.request.accountVerification.RequestUserFile r2 = r11.getUserFile()
            r0.L$0 = r11
            r0.label = r3
            java.lang.Object r12 = r12.sendUserDocument(r2, r0)
            if (r12 != r1) goto L4a
            return r1
        L4a:
            com.softlabs.network.retrofit.ApiResult r12 = (com.softlabs.network.retrofit.ApiResult) r12
            boolean r0 = r12 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto L76
            com.softlabs.network.model.response.accountVerification.UserDocument r0 = new com.softlabs.network.model.response.accountVerification.UserDocument
            com.softlabs.network.retrofit.ApiResult$Success r12 = (com.softlabs.network.retrofit.ApiResult.Success) r12
            java.lang.Object r12 = r12.getValue()
            com.softlabs.network.model.response.accountVerification.UserDocument r12 = (com.softlabs.network.model.response.accountVerification.UserDocument) r12
            com.softlabs.network.model.response.accountVerification.UserDocumentItem r1 = r12.getItem()
            if (r1 == 0) goto L71
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            java.lang.String r7 = r11.getLocaleId()
            r8 = 31
            r9 = 0
            com.softlabs.network.model.response.accountVerification.UserDocumentItem r11 = com.softlabs.network.model.response.accountVerification.UserDocumentItem.copy$default(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            goto L72
        L71:
            r11 = 0
        L72:
            r0.<init>(r11)
            goto La6
        L76:
            boolean r12 = r12 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r12 == 0) goto La7
            com.softlabs.network.model.response.accountVerification.UserDocument r0 = new com.softlabs.network.model.response.accountVerification.UserDocument
            com.softlabs.network.model.request.accountVerification.RequestUserFile r12 = r11.getUserFile()
            com.softlabs.network.model.request.accountVerification.UserFile r12 = r12.getFile()
            java.lang.String r3 = r12.getName()
            com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus r12 = com.softlabs.bet20.architecture.features.accountVerification.domain.VerificationStatus.ERROR
            int r4 = r12.getId()
            java.util.Date r12 = new java.util.Date
            r12.<init>()
            java.lang.String r6 = com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragmentKt.getCurrentDate(r12)
            java.lang.String r7 = r11.getLocaleId()
            com.softlabs.network.model.response.accountVerification.UserDocumentItem r11 = new com.softlabs.network.model.response.accountVerification.UserDocumentItem
            r2 = 0
            r5 = 0
            r1 = r11
            r1.<init>(r2, r3, r4, r5, r6, r7)
            r0.<init>(r11)
        La6:
            return r0
        La7:
            kotlin.NoWhenBranchMatchedException r11 = new kotlin.NoWhenBranchMatchedException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.accountVerification.domain.SendUserDocumentUseCaseImpl.execute(com.softlabs.bet20.architecture.features.accountVerification.domain.model.SendDocumentData, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

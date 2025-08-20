package com.softlabs.bet20.architecture.features.start.verification.domain;

import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.features.start.verification.data.SendVerificationRepository;
import com.softlabs.network.model.request.verification.VerificationRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: SendVerificationUseCaseImpl.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\nB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/verification/domain/SendVerificationUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/start/verification/domain/SendVerificationUseCase;", "sendVerificationRepository", "Lcom/softlabs/bet20/architecture/features/start/verification/data/SendVerificationRepository;", "(Lcom/softlabs/bet20/architecture/features/start/verification/data/SendVerificationRepository;)V", "execute", "", "input", "Lcom/softlabs/bet20/architecture/features/start/verification/domain/SendVerificationUseCaseImpl$VerificationModel;", "(Lcom/softlabs/bet20/architecture/features/start/verification/domain/SendVerificationUseCaseImpl$VerificationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "VerificationModel", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SendVerificationUseCaseImpl implements SendVerificationUseCase {
    public static final int $stable = 8;
    private final SendVerificationRepository sendVerificationRepository;

    public SendVerificationUseCaseImpl(SendVerificationRepository sendVerificationRepository) {
        Intrinsics.checkNotNullParameter(sendVerificationRepository, "sendVerificationRepository");
        this.sendVerificationRepository = sendVerificationRepository;
    }

    /* compiled from: SendVerificationUseCaseImpl.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/verification/domain/SendVerificationUseCaseImpl$VerificationModel;", "", GlobalKt.ARG_VERIFICATION_AUTH_TYPE, "", "verificationRequest", "Lcom/softlabs/network/model/request/verification/VerificationRequest;", "(ILcom/softlabs/network/model/request/verification/VerificationRequest;)V", "getVerificationAuthType", "()I", "getVerificationRequest", "()Lcom/softlabs/network/model/request/verification/VerificationRequest;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class VerificationModel {
        public static final int $stable = 8;
        private final int verificationAuthType;
        private final VerificationRequest verificationRequest;

        public static /* synthetic */ VerificationModel copy$default(VerificationModel verificationModel, int i, VerificationRequest verificationRequest, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = verificationModel.verificationAuthType;
            }
            if ((i2 & 2) != 0) {
                verificationRequest = verificationModel.verificationRequest;
            }
            return verificationModel.copy(i, verificationRequest);
        }

        public final int component1() {
            return this.verificationAuthType;
        }

        public final VerificationRequest component2() {
            return this.verificationRequest;
        }

        public final VerificationModel copy(int i, VerificationRequest verificationRequest) {
            Intrinsics.checkNotNullParameter(verificationRequest, "verificationRequest");
            return new VerificationModel(i, verificationRequest);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof VerificationModel) {
                VerificationModel verificationModel = (VerificationModel) obj;
                return this.verificationAuthType == verificationModel.verificationAuthType && Intrinsics.areEqual(this.verificationRequest, verificationModel.verificationRequest);
            }
            return false;
        }

        public int hashCode() {
            return (this.verificationAuthType * 31) + this.verificationRequest.hashCode();
        }

        public String toString() {
            int i = this.verificationAuthType;
            VerificationRequest verificationRequest = this.verificationRequest;
            return "VerificationModel(verificationAuthType=" + i + ", verificationRequest=" + verificationRequest + ")";
        }

        public VerificationModel(int i, VerificationRequest verificationRequest) {
            Intrinsics.checkNotNullParameter(verificationRequest, "verificationRequest");
            this.verificationAuthType = i;
            this.verificationRequest = verificationRequest;
        }

        public final int getVerificationAuthType() {
            return this.verificationAuthType;
        }

        public final VerificationRequest getVerificationRequest() {
            return this.verificationRequest;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl.VerificationModel r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L48
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.start.verification.data.SendVerificationRepository r6 = r4.sendVerificationRepository
            int r2 = r5.getVerificationAuthType()
            com.softlabs.network.model.request.verification.VerificationRequest r5 = r5.getVerificationRequest()
            r0.label = r3
            java.lang.Object r5 = r6.sendVerificationCode(r2, r5, r0)
            if (r5 != r1) goto L48
            return r1
        L48:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl.execute(com.softlabs.bet20.architecture.features.start.verification.domain.SendVerificationUseCaseImpl$VerificationModel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

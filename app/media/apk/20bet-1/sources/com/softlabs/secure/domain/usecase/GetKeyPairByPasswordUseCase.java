package com.softlabs.secure.domain.usecase;

import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import java.security.KeyPair;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: GetKeyPairByPasswordUseCase.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u0012\u0012\b\u0012\u00060\u0002j\u0002`\u0003\u0012\u0004\u0012\u00020\u00040\u0001:\u0001\u0011B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\u001d\u0010\u000e\u001a\u00020\u00042\n\u0010\u000f\u001a\u00060\u0002j\u0002`\u0003H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/secure/domain/storage/SecretPassword;", "Ljava/security/KeyPair;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "decryptDataUseCase", "Lcom/softlabs/secure/domain/usecase/DecryptDataUseCase;", "(Lcom/softlabs/preferences/AppPrefs;Lcom/softlabs/secure/domain/usecase/DecryptDataUseCase;)V", "keyPairNotFoundException", "Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase$GetPrivateKeyByPasswordException;", "getKeyPairNotFoundException", "()Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase$GetPrivateKeyByPasswordException;", "execute", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "GetPrivateKeyByPasswordException", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class GetKeyPairByPasswordUseCase implements UseCase<String, KeyPair> {
    private final AppPrefs appPrefs;
    private final DecryptDataUseCase decryptDataUseCase;

    public GetKeyPairByPasswordUseCase(AppPrefs appPrefs, DecryptDataUseCase decryptDataUseCase) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        Intrinsics.checkNotNullParameter(decryptDataUseCase, "decryptDataUseCase");
        this.appPrefs = appPrefs;
        this.decryptDataUseCase = decryptDataUseCase;
    }

    /* compiled from: GetKeyPairByPasswordUseCase.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/softlabs/secure/domain/usecase/GetKeyPairByPasswordUseCase$GetPrivateKeyByPasswordException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "secure-user_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class GetPrivateKeyByPasswordException extends Exception {
        private final String message;

        public GetPrivateKeyByPasswordException(String str) {
            super(str);
            this.message = str;
        }

        @Override // java.lang.Throwable
        public String getMessage() {
            return this.message;
        }
    }

    private final GetPrivateKeyByPasswordException getKeyPairNotFoundException() {
        return new GetPrivateKeyByPasswordException("Key pair not found");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.lang.String r8, kotlin.coroutines.Continuation<? super java.security.KeyPair> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$execute$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$execute$1 r0 = (com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$execute$1 r0 = new com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$execute$1
            r0.<init>(r7, r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r8 = r0.L$0
            java.lang.String r8 = (java.lang.String) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L86
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.softlabs.preferences.AppPrefs r9 = r7.appPrefs
            com.fredporciuncula.flow.preferences.Preference r9 = r9.getPublicKey()
            java.lang.Object r9 = r9.get()
            java.lang.String r9 = (java.lang.String) r9
            com.softlabs.preferences.AppPrefs r2 = r7.appPrefs
            com.fredporciuncula.flow.preferences.Preference r2 = r2.getPrivateKey()
            java.lang.Object r2 = r2.get()
            java.lang.String r2 = (java.lang.String) r2
            r4 = r9
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            r5 = 0
            if (r4 == 0) goto L60
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 == 0) goto L5e
            goto L60
        L5e:
            r4 = r5
            goto L61
        L60:
            r4 = r3
        L61:
            if (r4 != 0) goto Lb6
            r4 = r2
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4
            if (r4 == 0) goto L6e
            boolean r4 = kotlin.text.StringsKt.isBlank(r4)
            if (r4 == 0) goto L6f
        L6e:
            r5 = r3
        L6f:
            if (r5 != 0) goto Lb6
            com.softlabs.secure.domain.usecase.DecryptDataUseCase r4 = r7.decryptDataUseCase
            com.softlabs.secure.domain.usecase.DecryptDataUseCase$DecryptDataRequest r5 = new com.softlabs.secure.domain.usecase.DecryptDataUseCase$DecryptDataRequest
            r5.<init>(r2, r8)
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r8 = r4.execute(r5, r0)
            if (r8 != r1) goto L83
            return r1
        L83:
            r6 = r9
            r9 = r8
            r8 = r6
        L86:
            java.lang.String r9 = (java.lang.String) r9
            com.softlabs.secure.utils.Base64Utils r0 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            byte[] r9 = r0.decodeFromString(r9)
            com.softlabs.secure.utils.Base64Utils r0 = com.softlabs.secure.utils.Base64Utils.INSTANCE
            byte[] r8 = r0.decodeFromString(r8)
            java.lang.String r0 = "EC"
            java.security.KeyFactory r0 = java.security.KeyFactory.getInstance(r0)
            java.security.spec.PKCS8EncodedKeySpec r1 = new java.security.spec.PKCS8EncodedKeySpec
            r1.<init>(r9)
            java.security.spec.X509EncodedKeySpec r9 = new java.security.spec.X509EncodedKeySpec
            r9.<init>(r8)
            java.security.spec.KeySpec r1 = (java.security.spec.KeySpec) r1
            java.security.PrivateKey r8 = r0.generatePrivate(r1)
            java.security.spec.KeySpec r9 = (java.security.spec.KeySpec) r9
            java.security.PublicKey r9 = r0.generatePublic(r9)
            java.security.KeyPair r0 = new java.security.KeyPair
            r0.<init>(r9, r8)
            return r0
        Lb6:
            com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase$GetPrivateKeyByPasswordException r8 = r7.getKeyPairNotFoundException()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.secure.domain.usecase.GetKeyPairByPasswordUseCase.execute(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

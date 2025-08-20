package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.bet20.architecture.features.language.data.AppTranslationsRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadTranslationsUseCase.kt */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004JA\u0010\u0005\u001a*\u0012\u0004\u0012\u00020\u0007\u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0007\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00060\u00060\u0006j\u0002`\b2\u0006\u0010\t\u001a\u00020\u0007H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppTranslationsUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppTranslationsUseCase;", "translationsRepository", "Lcom/softlabs/bet20/architecture/features/language/data/AppTranslationsRepository;", "(Lcom/softlabs/bet20/architecture/features/language/data/AppTranslationsRepository;)V", "execute", "Ljava/util/HashMap;", "", "Lcom/softlabs/network/model/response/language/AppTranslations;", "input", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadAppTranslationsUseCaseImpl implements LoadAppTranslationsUseCase {
    public static final int $stable = 8;
    private final AppTranslationsRepository translationsRepository;

    public LoadAppTranslationsUseCaseImpl(AppTranslationsRepository translationsRepository) {
        Intrinsics.checkNotNullParameter(translationsRepository, "translationsRepository");
        this.translationsRepository = translationsRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(java.lang.String r5, kotlin.coroutines.Continuation<? super java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.util.HashMap<java.lang.String, java.lang.String>>>> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r6
            com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl$execute$1
            r0.<init>(r4, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            com.softlabs.bet20.architecture.features.language.data.AppTranslationsRepository r6 = r4.translationsRepository
            r0.label = r3
            java.lang.Object r6 = r6.loadAppTranslation(r5, r0)
            if (r6 != r1) goto L40
            return r1
        L40:
            retrofit2.Response r6 = (retrofit2.Response) r6
            boolean r5 = r6.isSuccessful()
            if (r5 == 0) goto L5c
            java.lang.Object r5 = r6.body()
            com.softlabs.network.model.response.language.Translations r5 = (com.softlabs.network.model.response.language.Translations) r5
            if (r5 == 0) goto L56
            java.util.HashMap r5 = r5.getData()
            if (r5 != 0) goto L6f
        L56:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            goto L6f
        L5c:
            java.lang.Object r5 = r6.body()
            com.softlabs.network.model.response.language.Translations r5 = (com.softlabs.network.model.response.language.Translations) r5
            if (r5 == 0) goto L6a
            java.util.HashMap r5 = r5.getData()
            if (r5 != 0) goto L6f
        L6a:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
        L6f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.language.domain.LoadAppTranslationsUseCaseImpl.execute(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

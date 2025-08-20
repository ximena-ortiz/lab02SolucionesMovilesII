package com.softlabs.bet20.architecture.features.language.domain;

import com.softlabs.bet20.architecture.features.language.data.AppSupportLanguagesRepository;
import com.softlabs.network.model.response.language.SupportedLanguage;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadLanguageUseCase.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppLanguageUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/language/domain/LoadAppLanguageUseCase;", "supportLanguagesRepository", "Lcom/softlabs/bet20/architecture/features/language/data/AppSupportLanguagesRepository;", "(Lcom/softlabs/bet20/architecture/features/language/data/AppSupportLanguagesRepository;)V", "execute", "", "Lcom/softlabs/network/model/response/language/SupportedLanguage;", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LoadAppLanguageUseCaseImpl implements LoadAppLanguageUseCase {
    public static final int $stable = 8;
    private final AppSupportLanguagesRepository supportLanguagesRepository;

    public LoadAppLanguageUseCaseImpl(AppSupportLanguagesRepository supportLanguagesRepository) {
        Intrinsics.checkNotNullParameter(supportLanguagesRepository, "supportLanguagesRepository");
        this.supportLanguagesRepository = supportLanguagesRepository;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super List<? extends SupportedLanguage>> continuation) {
        return execute2(unit, (Continuation<? super List<SupportedLanguage>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    /* renamed from: execute  reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute2(kotlin.Unit r4, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.language.SupportedLanguage>> r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl$execute$1
            if (r4 == 0) goto L14
            r4 = r5
            com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl$execute$1 r4 = (com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl$execute$1) r4
            int r0 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r0 & r1
            if (r0 == 0) goto L14
            int r5 = r4.label
            int r5 = r5 - r1
            r4.label = r5
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl$execute$1 r4 = new com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl$execute$1
            r4.<init>(r3, r5)
        L19:
            java.lang.Object r5 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.bet20.architecture.features.language.data.AppSupportLanguagesRepository r5 = r3.supportLanguagesRepository
            r4.label = r2
            java.lang.Object r5 = r5.loadSupportedLanguages(r4)
            if (r5 != r0) goto L40
            return r0
        L40:
            retrofit2.Response r5 = (retrofit2.Response) r5
            boolean r4 = r5.isSuccessful()
            if (r4 == 0) goto L55
            java.lang.Object r4 = r5.body()
            java.util.List r4 = (java.util.List) r4
            if (r4 != 0) goto L59
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
            goto L59
        L55:
            java.util.List r4 = kotlin.collections.CollectionsKt.emptyList()
        L59:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.language.domain.LoadAppLanguageUseCaseImpl.execute2(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

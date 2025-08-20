package com.softlabs.bet20.architecture.features.casino.domain;

import com.softlabs.bet20.architecture.features.casino.data.CasinoRepository;
import com.softlabs.bet20.architecture.features.language.domain.AppTranslationsManager;
import com.softlabs.network.model.response.casino.CasinoCategory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
/* compiled from: GetCasinoCategoriesUseCase.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/casino/domain/GetCasinoCategoriesUseCase;", "casinoRepository", "Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;", "appTranslationsManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;", "(Lcom/softlabs/bet20/architecture/features/casino/data/CasinoRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppTranslationsManager;)V", "execute", "", "Lcom/softlabs/network/model/response/casino/CasinoCategory;", "input", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCategories", "responseCategories", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetCasinoCategoriesUseCaseImpl implements GetCasinoCategoriesUseCase {
    public static final int $stable = 8;
    private final AppTranslationsManager appTranslationsManager;
    private final CasinoRepository casinoRepository;

    public GetCasinoCategoriesUseCaseImpl(CasinoRepository casinoRepository, AppTranslationsManager appTranslationsManager) {
        Intrinsics.checkNotNullParameter(casinoRepository, "casinoRepository");
        Intrinsics.checkNotNullParameter(appTranslationsManager, "appTranslationsManager");
        this.casinoRepository = casinoRepository;
        this.appTranslationsManager = appTranslationsManager;
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Boolean bool, Continuation<? super List<? extends CasinoCategory>> continuation) {
        return execute(bool.booleanValue(), (Continuation<? super List<CasinoCategory>>) continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(boolean r8, kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.casino.CasinoCategory>> r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl$execute$1
            if (r0 == 0) goto L14
            r0 = r9
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl$execute$1 r0 = (com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl$execute$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 - r2
            r0.label = r9
            goto L19
        L14:
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl$execute$1 r0 = new com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl$execute$1
            r0.<init>(r7, r9)
        L19:
            r4 = r0
            java.lang.Object r9 = r4.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L42
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L32
            java.lang.Object r8 = r4.L$0
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl r8 = (com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L75
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            java.lang.Object r8 = r4.L$0
            com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl r8 = (com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L5b
        L42:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r8 == 0) goto L62
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository r8 = r7.casinoRepository
            java.lang.Integer r9 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r3)
            r4.L$0 = r7
            r4.label = r3
            java.lang.String r1 = "mobile"
            java.lang.Object r9 = r8.getCategories(r9, r1, r4)
            if (r9 != r0) goto L5a
            return r0
        L5a:
            r8 = r7
        L5b:
            java.util.List r9 = (java.util.List) r9
            java.util.List r8 = r8.updateCategories(r9)
            goto L7b
        L62:
            com.softlabs.bet20.architecture.features.casino.data.CasinoRepository r1 = r7.casinoRepository
            r8 = 0
            r3 = 0
            r5 = 3
            r6 = 0
            r4.L$0 = r7
            r4.label = r2
            r2 = r8
            java.lang.Object r9 = com.softlabs.bet20.architecture.features.casino.data.CasinoRepository.getCategories$default(r1, r2, r3, r4, r5, r6)
            if (r9 != r0) goto L74
            return r0
        L74:
            r8 = r7
        L75:
            java.util.List r9 = (java.util.List) r9
            java.util.List r8 = r8.updateCategories(r9)
        L7b:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.casino.domain.GetCasinoCategoriesUseCaseImpl.execute(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final List<CasinoCategory> updateCategories(List<CasinoCategory> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            Long gameCount = ((CasinoCategory) next).getGameCount();
            if ((gameCount != null ? gameCount.longValue() : 0L) > 0) {
                arrayList.add(next);
            }
        }
        ArrayList<CasinoCategory> arrayList2 = arrayList;
        ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
        for (CasinoCategory casinoCategory : arrayList2) {
            String lowerCase = AppTranslationsManager.DefaultImpls.translate$default(this.appTranslationsManager, casinoCategory.getName(), false, 2, null).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
            if (lowerCase.length() > 0) {
                StringBuilder sb = new StringBuilder();
                sb.append((Object) CharsKt.titlecase(lowerCase.charAt(0)));
                String substring = lowerCase.substring(1);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                sb.append(substring);
                lowerCase = sb.toString();
            }
            casinoCategory.setName(lowerCase);
            arrayList3.add(casinoCategory);
        }
        return arrayList3;
    }
}

package com.softlabs.userinfo.domain.counries.domain;

import com.softlabs.network.model.response.common.Country;
import com.softlabs.userinfo.domain.common.data.CountriesRemoteRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: LoadCountriesUseCase.kt */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bJ\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/userinfo/domain/counries/domain/LoadCountriesUseCaseImpl;", "Lcom/softlabs/userinfo/domain/counries/domain/LoadCountriesUseCase;", "remoteRepository", "Lcom/softlabs/userinfo/domain/common/data/CountriesRemoteRepository;", "(Lcom/softlabs/userinfo/domain/common/data/CountriesRemoteRepository;)V", "countries", "", "Lcom/softlabs/network/model/response/common/Country;", "execute", "input", "", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loadData", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "userInfo_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadCountriesUseCaseImpl implements LoadCountriesUseCase {
    private final List<Country> countries;
    private final CountriesRemoteRepository remoteRepository;

    public LoadCountriesUseCaseImpl(CountriesRemoteRepository remoteRepository) {
        Intrinsics.checkNotNullParameter(remoteRepository, "remoteRepository");
        this.remoteRepository = remoteRepository;
        this.countries = CollectionsKt.emptyList();
    }

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Unit unit, Continuation<? super List<? extends Country>> continuation) {
        return execute2(unit, (Continuation<? super List<Country>>) continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object loadData(kotlin.coroutines.Continuation<? super java.util.List<com.softlabs.network.model.response.common.Country>> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl$loadData$1
            if (r0 == 0) goto L14
            r0 = r5
            com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl$loadData$1 r0 = (com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl$loadData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r5 = r0.label
            int r5 = r5 - r2
            r0.label = r5
            goto L19
        L14:
            com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl$loadData$1 r0 = new com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl$loadData$1
            r0.<init>(r4, r5)
        L19:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r5)
            goto L40
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r5)
            com.softlabs.userinfo.domain.common.data.CountriesRemoteRepository r5 = r4.remoteRepository
            r0.label = r3
            java.lang.Object r5 = r5.getCountries(r0)
            if (r5 != r1) goto L40
            return r1
        L40:
            com.softlabs.network.retrofit.ApiResult r5 = (com.softlabs.network.retrofit.ApiResult) r5
            boolean r0 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Success
            if (r0 == 0) goto L53
            com.softlabs.network.retrofit.ApiResult$Success r5 = (com.softlabs.network.retrofit.ApiResult.Success) r5
            java.lang.Object r5 = r5.getValue()
            com.softlabs.network.model.response.common.Countries r5 = (com.softlabs.network.model.response.common.Countries) r5
            java.util.List r5 = r5.getCountries()
            goto L5b
        L53:
            boolean r5 = r5 instanceof com.softlabs.network.retrofit.ApiResult.Error
            if (r5 == 0) goto L5c
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        L5b:
            return r5
        L5c:
            kotlin.NoWhenBranchMatchedException r5 = new kotlin.NoWhenBranchMatchedException
            r5.<init>()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.userinfo.domain.counries.domain.LoadCountriesUseCaseImpl.loadData(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: execute  reason: avoid collision after fix types in other method */
    public Object execute2(Unit unit, Continuation<? super List<Country>> continuation) {
        List<Country> list = this.countries;
        if (list.isEmpty()) {
            Object loadData = loadData(continuation);
            return loadData == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? loadData : (List) loadData;
        }
        return list;
    }
}

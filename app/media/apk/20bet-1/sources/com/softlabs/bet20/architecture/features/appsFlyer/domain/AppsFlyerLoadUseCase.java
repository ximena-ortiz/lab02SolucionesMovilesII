package com.softlabs.bet20.architecture.features.appsFlyer.domain;

import com.softlabs.bet20.architecture.features.appsFlyer.data.AppsFlyerRepository;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: AppsFlyerLoadUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J)\u0010\u0005\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/appsFlyer/domain/AppsFlyerLoadUseCase;", "", "repository", "Lcom/softlabs/bet20/architecture/features/appsFlyer/data/AppsFlyerRepository;", "(Lcom/softlabs/bet20/architecture/features/appsFlyer/data/AppsFlyerRepository;)V", "loadBtag", "pid", "", "bid", "lPid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AppsFlyerLoadUseCase {
    public static final int $stable = 8;
    private final AppsFlyerRepository repository;

    public AppsFlyerLoadUseCase(AppsFlyerRepository repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.repository = repository;
    }

    public final Object loadBtag(String str, String str2, String str3, Continuation<Object> continuation) {
        return this.repository.getLocationBtag(str, str2, str3, continuation);
    }
}

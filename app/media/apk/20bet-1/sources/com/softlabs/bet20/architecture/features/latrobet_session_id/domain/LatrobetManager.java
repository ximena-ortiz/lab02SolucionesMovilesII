package com.softlabs.bet20.architecture.features.latrobet_session_id.domain;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: LatrobetManager.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0011\u0010\u0002\u001a\u00020\u0003H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004J\u0011\u0010\u0005\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/features/latrobet_session_id/domain/LatrobetManager;", "", "createLatrobetUrl", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isRacingEnabled", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface LatrobetManager {
    Object createLatrobetUrl(Continuation<? super String> continuation);

    Object isRacingEnabled(Continuation<? super Boolean> continuation);
}

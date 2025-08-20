package com.softlabs.bet20.architecture.features.home.domain.domainLocal;

import com.softlabs.bet20.architecture.features.home.domain.domainLocal.BackgroundTimeState;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: GetBackgroundTimeStateImpl.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0019\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/GetBackgroundTimeStateImpl;", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/GetBackgroundTimeState;", "()V", "execute", "Lcom/softlabs/bet20/architecture/features/home/domain/domainLocal/BackgroundTimeState;", "input", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GetBackgroundTimeStateImpl implements GetBackgroundTimeState {
    public static final int $stable = 0;

    @Override // com.softlabs.core.domain.UseCase
    public /* bridge */ /* synthetic */ Object execute(Long l, Continuation<? super BackgroundTimeState> continuation) {
        return execute(l.longValue(), continuation);
    }

    public Object execute(long j, Continuation<? super BackgroundTimeState> continuation) {
        if (j > 60000) {
            return BackgroundTimeState.OpenPin.INSTANCE;
        }
        return BackgroundTimeState.Continue.INSTANCE;
    }
}

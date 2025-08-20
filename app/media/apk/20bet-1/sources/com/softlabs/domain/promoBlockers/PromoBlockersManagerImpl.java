package com.softlabs.domain.promoBlockers;

import com.softlabs.database.entities.PromoBlockers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PromoBlockersManager.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/domain/promoBlockers/PromoBlockersManagerImpl;", "Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;", "savePromoBlockersUseCase", "Lcom/softlabs/domain/promoBlockers/SavePromoBlockersUseCase;", "getPromoBlockersUseCase", "Lcom/softlabs/domain/promoBlockers/GetPromoBlockersUseCase;", "(Lcom/softlabs/domain/promoBlockers/SavePromoBlockersUseCase;Lcom/softlabs/domain/promoBlockers/GetPromoBlockersUseCase;)V", "getPromoBlockers", "Lcom/softlabs/database/entities/PromoBlockers;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePromoBlockers", "", "promoBlockers", "(Lcom/softlabs/database/entities/PromoBlockers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class PromoBlockersManagerImpl implements PromoBlockersManager {
    private final GetPromoBlockersUseCase getPromoBlockersUseCase;
    private final SavePromoBlockersUseCase savePromoBlockersUseCase;

    public PromoBlockersManagerImpl(SavePromoBlockersUseCase savePromoBlockersUseCase, GetPromoBlockersUseCase getPromoBlockersUseCase) {
        Intrinsics.checkNotNullParameter(savePromoBlockersUseCase, "savePromoBlockersUseCase");
        Intrinsics.checkNotNullParameter(getPromoBlockersUseCase, "getPromoBlockersUseCase");
        this.savePromoBlockersUseCase = savePromoBlockersUseCase;
        this.getPromoBlockersUseCase = getPromoBlockersUseCase;
    }

    @Override // com.softlabs.domain.promoBlockers.PromoBlockersManager
    public Object getPromoBlockers(Continuation<? super PromoBlockers> continuation) {
        return this.getPromoBlockersUseCase.execute(Unit.INSTANCE, continuation);
    }

    @Override // com.softlabs.domain.promoBlockers.PromoBlockersManager
    public Object savePromoBlockers(PromoBlockers promoBlockers, Continuation<? super Unit> continuation) {
        Object execute = this.savePromoBlockersUseCase.execute(promoBlockers, continuation);
        return execute == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? execute : Unit.INSTANCE;
    }
}

package com.softlabs.data;

import com.softlabs.database.AppDataBaseProvider;
import com.softlabs.database.entities.PromoBlockers;
import com.softlabs.database.entities.PromoBlockersDao;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UserPromoBlockersLocalRepository.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\tJ\u0019\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\bH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lcom/softlabs/data/UserPromoBlockersLocalRepository;", "", "dataBase", "Lcom/softlabs/database/AppDataBaseProvider;", "(Lcom/softlabs/database/AppDataBaseProvider;)V", "promoDao", "Lcom/softlabs/database/entities/PromoBlockersDao;", "getPromoBlockers", "Lcom/softlabs/database/entities/PromoBlockers;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "savePromoBlockers", "", "promoBlockers", "(Lcom/softlabs/database/entities/PromoBlockers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserPromoBlockersLocalRepository {
    private final AppDataBaseProvider dataBase;
    private final PromoBlockersDao promoDao;

    public UserPromoBlockersLocalRepository(AppDataBaseProvider dataBase) {
        Intrinsics.checkNotNullParameter(dataBase, "dataBase");
        this.dataBase = dataBase;
        this.promoDao = dataBase.getDb().promoDao();
    }

    public final Object getPromoBlockers(Continuation<? super PromoBlockers> continuation) {
        return PromoBlockersDao.DefaultImpls.getPromo$default(this.promoDao, 0L, continuation, 1, null);
    }

    public final Object savePromoBlockers(PromoBlockers promoBlockers, Continuation<? super Unit> continuation) {
        Object promo = this.promoDao.setPromo(promoBlockers, continuation);
        return promo == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? promo : Unit.INSTANCE;
    }
}

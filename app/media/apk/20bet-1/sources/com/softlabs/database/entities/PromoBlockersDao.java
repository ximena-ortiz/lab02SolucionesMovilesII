package com.softlabs.database.entities;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: PromoBlockersEntity.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H§@ø\u0001\u0000¢\u0006\u0002\u0010\u0006J\u0019\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H§@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/database/entities/PromoBlockersDao;", "", "getPromo", "Lcom/softlabs/database/entities/PromoBlockers;", "id", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setPromo", "preferences", "(Lcom/softlabs/database/entities/PromoBlockers;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "database_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface PromoBlockersDao {
    Object getPromo(long j, Continuation<? super PromoBlockers> continuation);

    Object setPromo(PromoBlockers promoBlockers, Continuation<? super Long> continuation);

    /* compiled from: PromoBlockersEntity.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getPromo$default(PromoBlockersDao promoBlockersDao, long j, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    j = 0;
                }
                return promoBlockersDao.getPromo(j, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPromo");
        }
    }
}

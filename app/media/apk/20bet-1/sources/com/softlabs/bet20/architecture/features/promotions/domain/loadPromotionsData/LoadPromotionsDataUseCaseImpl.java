package com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData;

import com.softlabs.bet20.architecture.features.language.domain.AppLanguageManager;
import com.softlabs.bet20.architecture.features.promotions.data.PromotionsRepository;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionTypeData;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsDomainData;
import com.softlabs.bet20.architecture.features.promotions.domain.models.PromotionsState;
import com.softlabs.core.domain.enums.PromotionsType;
import com.softlabs.domain.promoBlockers.PromoBlockersManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
/* compiled from: LoadPromotionsDataUseCase.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0019\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0016J$\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00112\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J\f\u0010\u001c\u001a\u00020\u001d*\u00020\u001dH\u0002R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"}, d2 = {"Lcom/softlabs/bet20/architecture/features/promotions/domain/loadPromotionsData/LoadPromotionsDataUseCaseImpl;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/loadPromotionsData/LoadPromotionsDataUseCase;", "promotionsRepository", "Lcom/softlabs/bet20/architecture/features/promotions/data/PromotionsRepository;", "appLanguageManager", "Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;", "promoBlockersManager", "Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;", "(Lcom/softlabs/bet20/architecture/features/promotions/data/PromotionsRepository;Lcom/softlabs/bet20/architecture/features/language/domain/AppLanguageManager;Lcom/softlabs/domain/promoBlockers/PromoBlockersManager;)V", "_allPromotionsDataFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsState;", "allPromotionsDataFlow", "Lkotlinx/coroutines/flow/Flow;", "getAllPromotionsDataFlow", "()Lkotlinx/coroutines/flow/Flow;", "probablePromotionsTypesList", "", "Lcom/softlabs/core/domain/enums/PromotionsType;", "execute", "", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentPromotionsTypeList", "promotionsDomainDataList", "Lcom/softlabs/bet20/architecture/features/promotions/domain/models/PromotionsDomainData;", "isBlockedCasino", "", "concatWithWebViewFlag", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class LoadPromotionsDataUseCaseImpl implements LoadPromotionsDataUseCase {
    public static final int $stable = 8;
    private final MutableStateFlow<PromotionsState> _allPromotionsDataFlow;
    private final AppLanguageManager appLanguageManager;
    private final List<PromotionsType> probablePromotionsTypesList;
    private final PromoBlockersManager promoBlockersManager;
    private final PromotionsRepository promotionsRepository;

    public LoadPromotionsDataUseCaseImpl(PromotionsRepository promotionsRepository, AppLanguageManager appLanguageManager, PromoBlockersManager promoBlockersManager) {
        Intrinsics.checkNotNullParameter(promotionsRepository, "promotionsRepository");
        Intrinsics.checkNotNullParameter(appLanguageManager, "appLanguageManager");
        Intrinsics.checkNotNullParameter(promoBlockersManager, "promoBlockersManager");
        this.promotionsRepository = promotionsRepository;
        this.appLanguageManager = appLanguageManager;
        this.promoBlockersManager = promoBlockersManager;
        this._allPromotionsDataFlow = StateFlowKt.MutableStateFlow(PromotionsState.Loading.INSTANCE);
        this.probablePromotionsTypesList = CollectionsKt.listOf((Object[]) new PromotionsType[]{PromotionsType.SPORT, PromotionsType.CASINO, PromotionsType.VIP, PromotionsType.OTHER});
    }

    @Override // com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData.LoadPromotionsDataUseCase
    public Flow<PromotionsState> getAllPromotionsDataFlow() {
        return this._allPromotionsDataFlow;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0163 A[RETURN] */
    @Override // com.softlabs.core.domain.UseCase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object execute(kotlin.Unit r23, kotlin.coroutines.Continuation<? super kotlin.Unit> r24) {
        /*
            Method dump skipped, instructions count: 365
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.promotions.domain.loadPromotionsData.LoadPromotionsDataUseCaseImpl.execute(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final List<PromotionsType> getCurrentPromotionsTypeList(List<PromotionsDomainData> list, boolean z) {
        Object obj;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        for (PromotionsType promotionsType : this.probablePromotionsTypesList) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                PromotionTypeData typeData = ((PromotionsDomainData) obj).getTypeData();
                if ((typeData != null ? typeData.getType() : null) == promotionsType) {
                    z2 = true;
                    continue;
                } else {
                    z2 = false;
                    continue;
                }
                if (z2) {
                    break;
                }
            }
            if (obj == null || (promotionsType == PromotionsType.CASINO && z)) {
                promotionsType = null;
            }
            if (promotionsType != null) {
                arrayList.add(promotionsType);
            }
        }
        return arrayList;
    }

    private final String concatWithWebViewFlag(String str) {
        if (StringsKt.endsWith$default(str, "?webView=true/", false, 2, (Object) null)) {
            return StringsKt.dropLast(str, 1);
        }
        return str + "?webView=true";
    }
}

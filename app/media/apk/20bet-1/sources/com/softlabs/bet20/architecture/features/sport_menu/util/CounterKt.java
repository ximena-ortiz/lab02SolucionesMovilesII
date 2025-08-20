package com.softlabs.bet20.architecture.features.sport_menu.util;

import com.softlabs.network.model.response.common.SportWithCounts;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: Counter.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0000¨\u0006\u0004"}, d2 = {"countOfSports", "Lcom/softlabs/bet20/architecture/features/sport_menu/util/CountOfSports;", "", "Lcom/softlabs/network/model/response/common/SportWithCounts;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class CounterKt {
    public static final CountOfSports countOfSports(List<SportWithCounts> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<SportWithCounts> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
        int i = 0;
        for (SportWithCounts sportWithCounts : list2) {
            i += sportWithCounts.getCountEvents() + sportWithCounts.getCountOutrights();
            arrayList.add(Long.valueOf(sportWithCounts.getId()));
        }
        return new CountOfSports(i, arrayList);
    }
}

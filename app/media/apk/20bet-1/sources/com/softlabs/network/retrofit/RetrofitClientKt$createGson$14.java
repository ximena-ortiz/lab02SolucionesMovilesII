package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.PromotionsType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$14 extends FunctionReferenceImpl implements Function1<Integer, PromotionsType> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$14(Object obj) {
        super(1, obj, PromotionsType.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/PromotionsType;", 0);
    }

    public final PromotionsType invoke(int i) {
        return (PromotionsType) ((PromotionsType.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ PromotionsType invoke(Integer num) {
        return invoke(num.intValue());
    }
}

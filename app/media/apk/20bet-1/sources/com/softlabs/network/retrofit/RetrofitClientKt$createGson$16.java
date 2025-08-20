package com.softlabs.network.retrofit;

import com.softlabs.core.domain.enums.BonusType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
/* compiled from: RetrofitClient.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
/* synthetic */ class RetrofitClientKt$createGson$16 extends FunctionReferenceImpl implements Function1<Integer, BonusType> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public RetrofitClientKt$createGson$16(Object obj) {
        super(1, obj, BonusType.IdMap.class, "get", "get(I)Lcom/softlabs/core/domain/enums/BonusType;", 0);
    }

    public final BonusType invoke(int i) {
        return (BonusType) ((BonusType.IdMap) this.receiver).get((Object) Integer.valueOf(i));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ BonusType invoke(Integer num) {
        return invoke(num.intValue());
    }
}

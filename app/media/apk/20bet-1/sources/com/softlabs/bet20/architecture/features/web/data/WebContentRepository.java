package com.softlabs.bet20.architecture.features.web.data;

import com.softlabs.bet20.architecture.features.web.domain.CashType;
import com.softlabs.network.api.userinfo.PaySessionApi;
import com.softlabs.network.model.error.ForbiddenErrorExtended;
import com.softlabs.network.model.response.userInfo.CashInfo;
import com.softlabs.network.retrofit.ApiResult;
import com.softlabs.network.utils.UtilsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
/* compiled from: WebContentRepository.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\tH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/web/data/WebContentRepository;", "", "paySessionApi", "Lcom/softlabs/network/api/userinfo/PaySessionApi;", "(Lcom/softlabs/network/api/userinfo/PaySessionApi;)V", "getCashInfo", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/userInfo/CashInfo;", "paymentType", "Lcom/softlabs/bet20/architecture/features/web/domain/CashType;", "(Lcom/softlabs/bet20/architecture/features/web/domain/CashType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class WebContentRepository {
    public static final int $stable = 8;
    private final PaySessionApi paySessionApi;

    public WebContentRepository(PaySessionApi paySessionApi) {
        Intrinsics.checkNotNullParameter(paySessionApi, "paySessionApi");
        this.paySessionApi = paySessionApi;
    }

    public final Object getCashInfo(CashType cashType, Continuation<? super ApiResult<CashInfo>> continuation) {
        return UtilsKt.handleRequest$default(false, Reflection.getOrCreateKotlinClass(ForbiddenErrorExtended.class), new WebContentRepository$getCashInfo$2(this, cashType, null), continuation, 1, null);
    }
}

package com.softlabs.bet20.architecture.features.more.vipProgram.data;

import com.softlabs.network.model.response.vipWidget.VipWidgetResponse;
import com.softlabs.network.retrofit.ApiResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
/* compiled from: VipWidgetRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0005\u001a\u00020\u0006H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/more/vipProgram/data/VipWidgetRepository;", "", "getVipWidgetRemote", "Lcom/softlabs/network/retrofit/ApiResult;", "Lcom/softlabs/network/model/response/vipWidget/VipWidgetResponse;", "type", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface VipWidgetRepository {
    Object getVipWidgetRemote(String str, Continuation<? super ApiResult<VipWidgetResponse>> continuation);
}

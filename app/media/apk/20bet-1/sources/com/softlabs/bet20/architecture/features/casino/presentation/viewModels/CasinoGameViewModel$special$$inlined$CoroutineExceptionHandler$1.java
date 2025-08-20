package com.softlabs.bet20.architecture.features.casino.presentation.viewModels;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.network.model.response.casino.CasinoException;
import io.sentry.SentryEvent;
import java.lang.reflect.Type;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import okhttp3.ResponseBody;
import retrofit2.HttpException;
import retrofit2.Response;
/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", SentryEvent.JsonKeys.EXCEPTION, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CasinoGameViewModel$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ CasinoGameViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CasinoGameViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, CasinoGameViewModel casinoGameViewModel) {
        super(key);
        this.this$0 = casinoGameViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        ResponseBody errorBody;
        if (th instanceof HttpException) {
            Gson gson = new Gson();
            Type type = new TypeToken<CasinoException>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel$casinoExceptionHandler$1$type$1
            }.getType();
            Response<?> response = ((HttpException) th).response();
            CasinoException casinoException = (CasinoException) gson.fromJson((response == null || (errorBody = response.errorBody()) == null) ? null : errorBody.string(), type);
            boolean z = false;
            if (casinoException != null && casinoException.getCode() == 403) {
                z = true;
            }
            if (z) {
                this.this$0.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message(String.valueOf(casinoException.getDisabledStatusCode())));
                return;
            } else {
                this.this$0.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message("500"));
                return;
            }
        }
        this.this$0.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message("500"));
    }
}

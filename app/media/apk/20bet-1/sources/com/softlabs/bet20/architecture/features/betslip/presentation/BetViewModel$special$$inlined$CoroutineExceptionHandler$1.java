package com.softlabs.bet20.architecture.features.betslip.presentation;

import com.softlabs.bet20.architecture.core.common.utlis.ErrorMessageResourceType;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.coupon.domain.CouponUseCase;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.network.model.error.ForbiddenError;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineExceptionHandler;
/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", SentryEvent.JsonKeys.EXCEPTION, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BetViewModel$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ BetViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BetViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, BetViewModel betViewModel) {
        super(key);
        this.this$0 = betViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        AmplitudeUtils amplitudeUtils;
        ForbiddenError forbiddenError = (ForbiddenError) this.this$0.getErrorResponse(th, Reflection.getOrCreateKotlinClass(ForbiddenError.class));
        if (forbiddenError != null) {
            Integer code = forbiddenError.getCode();
            if (code != null && code.intValue() == 403) {
                amplitudeUtils = this.this$0.getAmplitudeUtils();
                amplitudeUtils.betFailure(NumberKt.orZero(forbiddenError.getCode()), forbiddenError.getMessage());
                this.this$0.stopAnimationOutcome();
                CouponUseCase.getCoupon$default(this.this$0.couponUseCase, null, 1, null);
                this.this$0.getApiErrorCodeLiveData().postValue(forbiddenError.getApiErrorCode());
                return;
            }
            this.this$0.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message("500"));
            return;
        }
        this.this$0.getErrorMessageFlow().tryEmit(new ErrorMessageResourceType.Message("500"));
    }
}

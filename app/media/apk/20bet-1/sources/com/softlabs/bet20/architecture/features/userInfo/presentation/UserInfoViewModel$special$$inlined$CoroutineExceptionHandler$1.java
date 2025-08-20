package com.softlabs.bet20.architecture.features.userInfo.presentation;

import com.softlabs.bet20.architecture.features.userInfo.data.model.SaveUserInfoError;
import com.softlabs.bet20.architecture.features.userInfo.domain.UserInfoUseCase;
import io.sentry.SentryEvent;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineExceptionHandler;
/* compiled from: CoroutineExceptionHandler.kt */
@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t¸\u0006\u0000"}, d2 = {"kotlinx/coroutines/CoroutineExceptionHandlerKt$CoroutineExceptionHandler$1", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", SentryEvent.JsonKeys.EXCEPTION, "", "kotlinx-coroutines-core"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UserInfoViewModel$special$$inlined$CoroutineExceptionHandler$1 extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    final /* synthetic */ UserInfoViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoViewModel$special$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key key, UserInfoViewModel userInfoViewModel) {
        super(key);
        this.this$0 = userInfoViewModel;
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public void handleException(CoroutineContext coroutineContext, Throwable th) {
        UserInfoUseCase userInfoUseCase;
        SaveUserInfoError saveUserInfoError = (SaveUserInfoError) this.this$0.getErrorResponse(th, Reflection.getOrCreateKotlinClass(SaveUserInfoError.class));
        if (saveUserInfoError != null) {
            userInfoUseCase = this.this$0.userInfoUseCase;
            userInfoUseCase.collectResponseFromSaveUser(saveUserInfoError);
        }
    }
}

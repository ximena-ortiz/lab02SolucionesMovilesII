package com.softlabs.userinfo.domain.user.domain.getInfo.domain;

import io.sentry.protocol.Device;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: LoadUserInfoUseCase.kt */
@Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.softlabs.userinfo.domain.user.domain.getInfo.domain.LoadUserInfoUseCaseImpl", f = "LoadUserInfoUseCase.kt", i = {0, 0, 1, 1, 2, 2, 3, 3, 4, 4, 5, 5, 6, 6, 7, 7, 8, 8, 9, 9}, l = {124, 125, 126, 127, 128, 129, 130, Opcodes.LXOR, Opcodes.IINC, Opcodes.I2L, 134}, m = "mapData", n = {"this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL, "this", Device.JsonKeys.MODEL}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class LoadUserInfoUseCaseImpl$mapData$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ LoadUserInfoUseCaseImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadUserInfoUseCaseImpl$mapData$1(LoadUserInfoUseCaseImpl loadUserInfoUseCaseImpl, Continuation<? super LoadUserInfoUseCaseImpl$mapData$1> continuation) {
        super(continuation);
        this.this$0 = loadUserInfoUseCaseImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object mapData;
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        mapData = this.this$0.mapData(null, null, this);
        return mapData;
    }
}

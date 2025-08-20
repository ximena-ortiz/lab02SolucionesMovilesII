package com.softlabs.bet20.architecture.features.userInfo.presentation;

import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.objectweb.asm.Opcodes;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: UserInfoViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
@DebugMetadata(c = "com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$generateSaveRequestBody$1", f = "UserInfoViewModel.kt", i = {}, l = {Opcodes.RET, Opcodes.TABLESWITCH, Opcodes.LOOKUPSWITCH}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class UserInfoViewModel$generateSaveRequestBody$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $fieldsData;
    final /* synthetic */ LoginConfigurationModel $loginConfigurationModel;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ UserInfoViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserInfoViewModel$generateSaveRequestBody$1(LoginConfigurationModel loginConfigurationModel, Map<String, String> map, UserInfoViewModel userInfoViewModel, Continuation<? super UserInfoViewModel$generateSaveRequestBody$1> continuation) {
        super(2, continuation);
        this.$loginConfigurationModel = loginConfigurationModel;
        this.$fieldsData = map;
        this.this$0 = userInfoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UserInfoViewModel$generateSaveRequestBody$1(this.$loginConfigurationModel, this.$fieldsData, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((UserInfoViewModel$generateSaveRequestBody$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ec  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.features.userInfo.presentation.UserInfoViewModel$generateSaveRequestBody$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

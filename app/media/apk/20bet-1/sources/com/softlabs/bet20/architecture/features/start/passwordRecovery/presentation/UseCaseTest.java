package com.softlabs.bet20.architecture.features.start.passwordRecovery.presentation;

import com.softlabs.bet20.architecture.features.configuration.data.LoginConfigurationManager;
import com.softlabs.bet20.architecture.features.configuration.data.model.LoginConfigurationModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: UseCaseTest.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0019\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/UseCaseTest;", "Lcom/softlabs/bet20/architecture/features/start/passwordRecovery/presentation/Use;", "loginConfigurationManager", "Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;", "(Lcom/softlabs/bet20/architecture/features/configuration/data/LoginConfigurationManager;)V", "execute", "", "input", "Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;", "(Lcom/softlabs/bet20/architecture/features/configuration/data/model/LoginConfigurationModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class UseCaseTest implements Use {
    public static final int $stable = 8;
    private final LoginConfigurationManager loginConfigurationManager;

    public UseCaseTest(LoginConfigurationManager loginConfigurationManager) {
        Intrinsics.checkNotNullParameter(loginConfigurationManager, "loginConfigurationManager");
        this.loginConfigurationManager = loginConfigurationManager;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(LoginConfigurationModel loginConfigurationModel, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }
}

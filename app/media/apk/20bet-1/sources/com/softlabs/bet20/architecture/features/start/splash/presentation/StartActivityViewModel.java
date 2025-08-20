package com.softlabs.bet20.architecture.features.start.splash.presentation;

import android.net.Uri;
import com.softlabs.bet20.architecture.core.common.base.BaseArcViewModel;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyCreatePinUseCase;
import com.softlabs.bet20.architecture.features.deep_links.SavePendingDeepLinkUseCase;
import com.softlabs.bet20.architecture.features.start.splash.domain.SplashUseCase;
import com.softlabs.core.dispatchers.AppDispatchers;
import com.softlabs.network.domain.provider.UserTokenManager;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
/* compiled from: StartActivityViewModel.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ$\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u0014H\u0002J6\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00100\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00100\u0014J\u0014\u0010\u001a\u001a\u00020\u001b2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00100\u001dJ\u000e\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/splash/presentation/StartActivityViewModel;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseArcViewModel;", "splashUseCase", "Lcom/softlabs/bet20/architecture/features/start/splash/domain/SplashUseCase;", "userAlreadyCreatePinUseCase", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyCreatePinUseCase;", "userTokenManager", "Lcom/softlabs/network/domain/provider/UserTokenManager;", "savePendingDeepLinkUseCase", "Lcom/softlabs/bet20/architecture/features/deep_links/SavePendingDeepLinkUseCase;", "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "(Lcom/softlabs/bet20/architecture/features/start/splash/domain/SplashUseCase;Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyCreatePinUseCase;Lcom/softlabs/network/domain/provider/UserTokenManager;Lcom/softlabs/bet20/architecture/features/deep_links/SavePendingDeepLinkUseCase;Lcom/softlabs/core/dispatchers/AppDispatchers;)V", "getDispatchers", "()Lcom/softlabs/core/dispatchers/AppDispatchers;", "confirmToken", "", "token", "", "onEmailConfirmationCode", "Lkotlin/Function1;", "", "handleDeepLink", "deepLink", "Landroid/net/Uri;", "onRecoverConfirmationToken", "handlePinState", "Lkotlinx/coroutines/Job;", "onFinished", "Lkotlin/Function0;", "savePendingDeepLink", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class StartActivityViewModel extends BaseArcViewModel {
    public static final int $stable = 8;
    private final AppDispatchers dispatchers;
    private final SavePendingDeepLinkUseCase savePendingDeepLinkUseCase;
    private SplashUseCase splashUseCase;
    private final UserAlreadyCreatePinUseCase userAlreadyCreatePinUseCase;
    private final UserTokenManager userTokenManager;

    public final AppDispatchers getDispatchers() {
        return this.dispatchers;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StartActivityViewModel(SplashUseCase splashUseCase, UserAlreadyCreatePinUseCase userAlreadyCreatePinUseCase, UserTokenManager userTokenManager, SavePendingDeepLinkUseCase savePendingDeepLinkUseCase, AppDispatchers dispatchers) {
        super(dispatchers);
        Intrinsics.checkNotNullParameter(splashUseCase, "splashUseCase");
        Intrinsics.checkNotNullParameter(userAlreadyCreatePinUseCase, "userAlreadyCreatePinUseCase");
        Intrinsics.checkNotNullParameter(userTokenManager, "userTokenManager");
        Intrinsics.checkNotNullParameter(savePendingDeepLinkUseCase, "savePendingDeepLinkUseCase");
        Intrinsics.checkNotNullParameter(dispatchers, "dispatchers");
        this.splashUseCase = splashUseCase;
        this.userAlreadyCreatePinUseCase = userAlreadyCreatePinUseCase;
        this.userTokenManager = userTokenManager;
        this.savePendingDeepLinkUseCase = savePendingDeepLinkUseCase;
        this.dispatchers = dispatchers;
    }

    public final Job handlePinState(Function0<Unit> onFinished) {
        Intrinsics.checkNotNullParameter(onFinished, "onFinished");
        return io(this, this.dispatchers.getIo(), new StartActivityViewModel$handlePinState$1(this, onFinished, null));
    }

    public final void handleDeepLink(Uri deepLink, Function1<? super Integer, Unit> onEmailConfirmationCode, Function1<? super String, Unit> onRecoverConfirmationToken) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        Intrinsics.checkNotNullParameter(onEmailConfirmationCode, "onEmailConfirmationCode");
        Intrinsics.checkNotNullParameter(onRecoverConfirmationToken, "onRecoverConfirmationToken");
        String uri = deepLink.toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        String str = uri;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) "confirmation", false, 2, (Object) null)) {
            confirmToken(StringsKt.substringBefore$default(StringsKt.substringBefore$default(StringsKt.substringAfter$default(uri, "token=", (String) null, 2, (Object) null), ":", (String) null, 2, (Object) null), "&", (String) null, 2, (Object) null), onEmailConfirmationCode);
        } else if (StringsKt.contains$default((CharSequence) str, (CharSequence) "user/password/edit", false, 2, (Object) null)) {
            onRecoverConfirmationToken.invoke(StringsKt.substringBefore$default(StringsKt.substringAfter$default(uri, "token=", (String) null, 2, (Object) null), ":", (String) null, 2, (Object) null));
        } else {
            savePendingDeepLink(deepLink);
        }
    }

    private final void confirmToken(String str, Function1<? super Integer, Unit> function1) {
        BuildersKt__Builders_commonKt.launch$default(getCoroutineScope(), null, null, new StartActivityViewModel$confirmToken$1(this, str, function1, null), 3, null);
    }

    public final void savePendingDeepLink(Uri deepLink) {
        Intrinsics.checkNotNullParameter(deepLink, "deepLink");
        io(this, this.dispatchers.getIo(), new StartActivityViewModel$savePendingDeepLink$1(this, deepLink, null));
    }
}

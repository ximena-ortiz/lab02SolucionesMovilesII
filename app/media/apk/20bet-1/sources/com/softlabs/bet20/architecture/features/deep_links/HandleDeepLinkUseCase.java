package com.softlabs.bet20.architecture.features.deep_links;

import android.net.Uri;
import com.softlabs.bet20.architecture.features.deep_links.DeepLinkAction;
import com.softlabs.core.domain.UseCase;
import com.softlabs.preferences.AppPrefs;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: HandleDeepLinkUseCase.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\r\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/softlabs/bet20/architecture/features/deep_links/HandleDeepLinkUseCase;", "Lcom/softlabs/core/domain/UseCase;", "", "Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction;", "appPrefs", "Lcom/softlabs/preferences/AppPrefs;", "(Lcom/softlabs/preferences/AppPrefs;)V", "getAppPrefs", "()Lcom/softlabs/preferences/AppPrefs;", "execute", "input", "(Lkotlin/Unit;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class HandleDeepLinkUseCase implements UseCase<Unit, DeepLinkAction> {
    public static final int $stable = 8;
    private final AppPrefs appPrefs;

    public HandleDeepLinkUseCase(AppPrefs appPrefs) {
        Intrinsics.checkNotNullParameter(appPrefs, "appPrefs");
        this.appPrefs = appPrefs;
    }

    public final AppPrefs getAppPrefs() {
        return this.appPrefs;
    }

    @Override // com.softlabs.core.domain.UseCase
    public Object execute(Unit unit, Continuation<? super DeepLinkAction> continuation) {
        String str = this.appPrefs.getPendingDeepLink().get();
        if (str != null) {
            this.appPrefs.getPendingDeepLink().set(null);
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            List<String> pathSegments = parse.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
            if (Intrinsics.areEqual((String) CollectionsKt.firstOrNull((List<? extends Object>) pathSegments), DeepLinkPath.SharedCoupon.getPathPrefix())) {
                String queryParameter = parse.getQueryParameter("code");
                if (queryParameter != null) {
                    return new DeepLinkAction.ReplaceCoupon(queryParameter);
                }
                return DeepLinkAction.Nothing.INSTANCE;
            }
            return DeepLinkAction.Nothing.INSTANCE;
        }
        return DeepLinkAction.Nothing.INSTANCE;
    }
}

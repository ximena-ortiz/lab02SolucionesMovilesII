package com.softlabs.bet20.architecture.core.common.coroutines;

import androidx.exifinterface.media.ExifInterface;
import com.softlabs.core.dispatchers.AppDispatchers;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: CoroutinesScope.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001aN\u0010\u0000\u001a\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001*\u0002H\u00022\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042#\b\b\u0010\u0005\u001a\u001d\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0006H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\f\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\r"}, d2 = {"RootCoroutineScope", "Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", ExifInterface.GPS_DIRECTION_TRUE, "dispatchers", "Lcom/softlabs/core/dispatchers/AppDispatchers;", "handler", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "throwable", "", "(Ljava/lang/Object;Lcom/softlabs/core/dispatchers/AppDispatchers;Lkotlin/jvm/functions/Function1;)Lcom/softlabs/bet20/architecture/core/common/coroutines/RootCoroutineScope;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CoroutinesScopeKt {
    public static /* synthetic */ RootCoroutineScope RootCoroutineScope$default(Object obj, AppDispatchers appDispatchers, Function1 handler, int i, Object obj2) {
        if ((i & 1) != 0) {
            appDispatchers = null;
        }
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new RootCoroutineScope(simpleName, appDispatchers, handler);
    }

    public static final /* synthetic */ <T> RootCoroutineScope RootCoroutineScope(T t, AppDispatchers appDispatchers, Function1<? super Throwable, Unit> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.reifiedOperationMarker(4, ExifInterface.GPS_DIRECTION_TRUE);
        String simpleName = Object.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return new RootCoroutineScope(simpleName, appDispatchers, handler);
    }
}

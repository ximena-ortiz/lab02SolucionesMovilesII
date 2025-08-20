package io.sentry.android.navigation;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ITransaction;
import io.sentry.IntegrationName;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.TypeCheckHint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
/* compiled from: SentryNavigationListener.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000  2\u00020\u00012\u00020\u0002:\u0001 B1\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ&\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00132\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002J\"\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00132\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0016J.\u0010\u001d\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0016\u001a\u00020\u00132\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0002J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u001c\u0010\u001f\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018*\u0004\u0018\u00010\u0010H\u0002R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lio/sentry/android/navigation/SentryNavigationListener;", "Landroidx/navigation/NavController$OnDestinationChangedListener;", "Lio/sentry/IntegrationName;", "hub", "Lio/sentry/IHub;", "enableNavigationBreadcrumbs", "", "enableNavigationTracing", "traceOriginAppendix", "", "(Lio/sentry/IHub;ZZLjava/lang/String;)V", "activeTransaction", "Lio/sentry/ITransaction;", "isPerformanceEnabled", "()Z", "previousArgs", "Landroid/os/Bundle;", "previousDestinationRef", "Ljava/lang/ref/WeakReference;", "Landroidx/navigation/NavDestination;", "addBreadcrumb", "", "destination", "arguments", "", "", "onDestinationChanged", "controller", "Landroidx/navigation/NavController;", "startTracing", "stopTracing", "refined", "Companion", "sentry-android-navigation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class SentryNavigationListener implements NavController.OnDestinationChangedListener, IntegrationName {
    public static final Companion Companion = new Companion(null);
    public static final String NAVIGATION_OP = "navigation";
    private ITransaction activeTransaction;
    private final boolean enableNavigationBreadcrumbs;
    private final boolean enableNavigationTracing;
    private final IHub hub;
    private Bundle previousArgs;
    private WeakReference<NavDestination> previousDestinationRef;
    private final String traceOriginAppendix;

    public SentryNavigationListener() {
        this(null, false, false, null, 15, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SentryNavigationListener(IHub hub) {
        this(hub, false, false, null, 14, null);
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SentryNavigationListener(IHub hub, boolean z) {
        this(hub, z, false, null, 12, null);
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SentryNavigationListener(IHub hub, boolean z, boolean z2) {
        this(hub, z, z2, null, 8, null);
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    @Override // io.sentry.IntegrationName
    public /* synthetic */ void addIntegrationToSdkVersion() {
        SentryIntegrationPackageStorage.getInstance().addIntegration(getIntegrationName());
    }

    @Override // io.sentry.IntegrationName
    public /* synthetic */ String getIntegrationName() {
        String replace;
        replace = getClass().getSimpleName().replace("Sentry", "").replace("Integration", "").replace("Interceptor", "").replace("EventProcessor", "");
        return replace;
    }

    public SentryNavigationListener(IHub hub, boolean z, boolean z2, String str) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.hub = hub;
        this.enableNavigationBreadcrumbs = z;
        this.enableNavigationTracing = z2;
        this.traceOriginAppendix = str;
        addIntegrationToSdkVersion();
        SentryIntegrationPackageStorage.getInstance().addPackage("maven:io.sentry:sentry-android-navigation", "6.27.0");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ SentryNavigationListener(io.sentry.IHub r2, boolean r3, boolean r4, java.lang.String r5, int r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
        /*
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto Lf
            io.sentry.HubAdapter r2 = io.sentry.HubAdapter.getInstance()
            java.lang.String r7 = "getInstance()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7)
            io.sentry.IHub r2 = (io.sentry.IHub) r2
        Lf:
            r7 = r6 & 2
            r0 = 1
            if (r7 == 0) goto L15
            r3 = r0
        L15:
            r7 = r6 & 4
            if (r7 == 0) goto L1a
            r4 = r0
        L1a:
            r6 = r6 & 8
            if (r6 == 0) goto L1f
            r5 = 0
        L1f:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.navigation.SentryNavigationListener.<init>(io.sentry.IHub, boolean, boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    private final boolean isPerformanceEnabled() {
        return this.hub.getOptions().isTracingEnabled() && this.enableNavigationTracing;
    }

    @Override // androidx.navigation.NavController.OnDestinationChangedListener
    public void onDestinationChanged(NavController controller, NavDestination destination, Bundle bundle) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Map<String, Object> refined = refined(bundle);
        addBreadcrumb(destination, refined);
        startTracing(controller, destination, refined);
        this.previousDestinationRef = new WeakReference<>(destination);
        this.previousArgs = bundle;
    }

    private final void addBreadcrumb(NavDestination navDestination, Map<String, ? extends Object> map) {
        NavDestination navDestination2;
        if (this.enableNavigationBreadcrumbs) {
            Breadcrumb breadcrumb = new Breadcrumb();
            breadcrumb.setType("navigation");
            breadcrumb.setCategory("navigation");
            WeakReference<NavDestination> weakReference = this.previousDestinationRef;
            String route = (weakReference == null || (navDestination2 = weakReference.get()) == null) ? null : navDestination2.getRoute();
            if (route != null) {
                Map<String, Object> data = breadcrumb.getData();
                Intrinsics.checkNotNullExpressionValue(data, "data");
                data.put("from", "/" + route);
            }
            Map<String, Object> refined = refined(this.previousArgs);
            if (!refined.isEmpty()) {
                Map<String, Object> data2 = breadcrumb.getData();
                Intrinsics.checkNotNullExpressionValue(data2, "data");
                data2.put("from_arguments", refined);
            }
            String route2 = navDestination.getRoute();
            if (route2 != null) {
                Map<String, Object> data3 = breadcrumb.getData();
                Intrinsics.checkNotNullExpressionValue(data3, "data");
                data3.put(TypedValues.TransitionType.S_TO, "/" + route2);
            }
            if (!map.isEmpty()) {
                Map<String, Object> data4 = breadcrumb.getData();
                Intrinsics.checkNotNullExpressionValue(data4, "data");
                data4.put("to_arguments", map);
            }
            breadcrumb.setLevel(SentryLevel.INFO);
            Hint hint = new Hint();
            hint.set(TypeCheckHint.ANDROID_NAV_DESTINATION, navDestination);
            this.hub.addBreadcrumb(breadcrumb, hint);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bf, code lost:
        if (r1 == null) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void startTracing(androidx.navigation.NavController r6, androidx.navigation.NavDestination r7, java.util.Map<java.lang.String, ? extends java.lang.Object> r8) {
        /*
            r5 = this;
            boolean r0 = r5.isPerformanceEnabled()
            if (r0 != 0) goto Lc
            io.sentry.IHub r6 = r5.hub
            io.sentry.util.TracingUtils.startNewTrace(r6)
            return
        Lc:
            io.sentry.ITransaction r0 = r5.activeTransaction
            if (r0 == 0) goto L13
            r5.stopTracing()
        L13:
            java.lang.String r0 = r7.getNavigatorName()
            java.lang.String r1 = "activity"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r1 = 0
            if (r0 == 0) goto L34
            io.sentry.IHub r6 = r5.hub
            io.sentry.SentryOptions r6 = r6.getOptions()
            io.sentry.ILogger r6 = r6.getLogger()
            io.sentry.SentryLevel r7 = io.sentry.SentryLevel.DEBUG
            java.lang.String r8 = "Navigating to activity destination, no transaction captured."
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r6.log(r7, r8, r0)
            return
        L34:
            java.lang.String r0 = r7.getRoute()
            if (r0 != 0) goto L5f
            android.content.Context r6 = r6.getContext()     // Catch: android.content.res.Resources.NotFoundException -> L4b
            android.content.res.Resources r6 = r6.getResources()     // Catch: android.content.res.Resources.NotFoundException -> L4b
            int r7 = r7.getId()     // Catch: android.content.res.Resources.NotFoundException -> L4b
            java.lang.String r0 = r6.getResourceEntryName(r7)     // Catch: android.content.res.Resources.NotFoundException -> L4b
            goto L5f
        L4b:
            io.sentry.IHub r6 = r5.hub
            io.sentry.SentryOptions r6 = r6.getOptions()
            io.sentry.ILogger r6 = r6.getLogger()
            io.sentry.SentryLevel r7 = io.sentry.SentryLevel.DEBUG
            java.lang.String r8 = "Destination id cannot be retrieved from Resources, no transaction captured."
            java.lang.Object[] r0 = new java.lang.Object[r1]
            r6.log(r7, r8, r0)
            return
        L5f:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "/"
            r6.<init>(r7)
            java.lang.String r7 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r7)
            r7 = 47
            r1 = 2
            r2 = 0
            java.lang.String r7 = kotlin.text.StringsKt.substringBefore$default(r0, r7, r2, r1, r2)
            r6.append(r7)
            java.lang.String r6 = r6.toString()
            io.sentry.TransactionOptions r7 = new io.sentry.TransactionOptions
            r7.<init>()
            r0 = 1
            r7.setWaitForChildren(r0)
            io.sentry.IHub r1 = r5.hub
            io.sentry.SentryOptions r1 = r1.getOptions()
            java.lang.Long r1 = r1.getIdleTimeout()
            r7.setIdleTimeout(r1)
            r7.setTrimEnd(r0)
            io.sentry.IHub r1 = r5.hub
            io.sentry.TransactionContext r2 = new io.sentry.TransactionContext
            io.sentry.protocol.TransactionNameSource r3 = io.sentry.protocol.TransactionNameSource.ROUTE
            java.lang.String r4 = "navigation"
            r2.<init>(r6, r3, r4)
            io.sentry.ITransaction r6 = r1.startTransaction(r2, r7)
            java.lang.String r7 = "hub.startTransaction(\n  …ansactonOptions\n        )"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r7)
            io.sentry.SpanContext r7 = r6.getSpanContext()
            java.lang.String r1 = r5.traceOriginAppendix
            if (r1 == 0) goto Lc1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "auto.navigation."
            r1.<init>(r2)
            java.lang.String r2 = r5.traceOriginAppendix
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            if (r1 != 0) goto Lc3
        Lc1:
            java.lang.String r1 = "auto.navigation"
        Lc3:
            r7.setOrigin(r1)
            boolean r7 = r8.isEmpty()
            r7 = r7 ^ r0
            if (r7 == 0) goto Ld2
            java.lang.String r7 = "arguments"
            r6.setData(r7, r8)
        Ld2:
            io.sentry.IHub r7 = r5.hub
            io.sentry.android.navigation.SentryNavigationListener$$ExternalSyntheticLambda0 r8 = new io.sentry.android.navigation.SentryNavigationListener$$ExternalSyntheticLambda0
            r8.<init>()
            r7.configureScope(r8)
            r5.activeTransaction = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.navigation.SentryNavigationListener.startTracing(androidx.navigation.NavController, androidx.navigation.NavDestination, java.util.Map):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTracing$lambda$6(final ITransaction transaction, final Scope scope) {
        Intrinsics.checkNotNullParameter(transaction, "$transaction");
        Intrinsics.checkNotNullParameter(scope, "scope");
        scope.withTransaction(new Scope.IWithTransaction() { // from class: io.sentry.android.navigation.SentryNavigationListener$$ExternalSyntheticLambda2
            @Override // io.sentry.Scope.IWithTransaction
            public final void accept(ITransaction iTransaction) {
                SentryNavigationListener.startTracing$lambda$6$lambda$5(Scope.this, transaction, iTransaction);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startTracing$lambda$6$lambda$5(Scope scope, ITransaction transaction, ITransaction iTransaction) {
        Intrinsics.checkNotNullParameter(scope, "$scope");
        Intrinsics.checkNotNullParameter(transaction, "$transaction");
        if (iTransaction == null) {
            scope.setTransaction(transaction);
        }
    }

    private final void stopTracing() {
        SpanStatus spanStatus;
        ITransaction iTransaction = this.activeTransaction;
        if (iTransaction == null || (spanStatus = iTransaction.getStatus()) == null) {
            spanStatus = SpanStatus.OK;
        }
        Intrinsics.checkNotNullExpressionValue(spanStatus, "activeTransaction?.status ?: SpanStatus.OK");
        ITransaction iTransaction2 = this.activeTransaction;
        if (iTransaction2 != null) {
            iTransaction2.finish(spanStatus);
        }
        this.hub.configureScope(new ScopeCallback() { // from class: io.sentry.android.navigation.SentryNavigationListener$$ExternalSyntheticLambda1
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                SentryNavigationListener.stopTracing$lambda$8(SentryNavigationListener.this, scope);
            }
        });
        this.activeTransaction = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopTracing$lambda$8(final SentryNavigationListener this$0, final Scope scope) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(scope, "scope");
        scope.withTransaction(new Scope.IWithTransaction() { // from class: io.sentry.android.navigation.SentryNavigationListener$$ExternalSyntheticLambda3
            @Override // io.sentry.Scope.IWithTransaction
            public final void accept(ITransaction iTransaction) {
                SentryNavigationListener.stopTracing$lambda$8$lambda$7(SentryNavigationListener.this, scope, iTransaction);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopTracing$lambda$8$lambda$7(SentryNavigationListener this$0, Scope scope, ITransaction iTransaction) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(scope, "$scope");
        if (Intrinsics.areEqual(iTransaction, this$0.activeTransaction)) {
            scope.clearTransaction();
        }
    }

    private final Map<String, Object> refined(Bundle bundle) {
        if (bundle != null) {
            Set<String> keySet = bundle.keySet();
            Intrinsics.checkNotNullExpressionValue(keySet, "args.keySet()");
            ArrayList arrayList = new ArrayList();
            for (Object obj : keySet) {
                if (!Intrinsics.areEqual((String) obj, NavController.KEY_DEEP_LINK_INTENT)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList2, 10)), 16));
            for (Object obj2 : arrayList2) {
                linkedHashMap.put(obj2, bundle.get((String) obj2));
            }
            return linkedHashMap;
        }
        return MapsKt.emptyMap();
    }

    /* compiled from: SentryNavigationListener.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lio/sentry/android/navigation/SentryNavigationListener$Companion;", "", "()V", "NAVIGATION_OP", "", "sentry-android-navigation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

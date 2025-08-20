package com.softlabs.bet20.architecture.features.casino.presentation.fragments;

import android.content.ComponentCallbacks;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.architecture.core.common.base.BaseActivity;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils;
import com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtilsKt;
import com.softlabs.bet20.architecture.features.casino.data.CasinoConstantsKt;
import com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel;
import com.softlabs.bet20.databinding.ActivityGameBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import io.sentry.SentryBaseEvent;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.qualifier.Qualifier;
import org.koin.core.scope.Scope;
/* compiled from: GameActivity.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u0016H\u0002J\u0010\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0012\u0010\u001f\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\b\u0010\"\u001a\u00020\u0016H\u0014J\b\u0010#\u001a\u00020\u0016H\u0014J\b\u0010$\u001a\u00020\u0016H\u0002J\b\u0010%\u001a\u00020\u0016H\u0003R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\b\u001a\u0004\b\u0012\u0010\u0013¨\u0006&"}, d2 = {"Lcom/softlabs/bet20/architecture/features/casino/presentation/fragments/GameActivity;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseActivity;", "()V", "amplitudeUtils", "Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "getAmplitudeUtils", "()Lcom/softlabs/bet20/architecture/features/amplitude/AmplitudeUtils;", "amplitudeUtils$delegate", "Lkotlin/Lazy;", "binding", "Lcom/softlabs/bet20/databinding/ActivityGameBinding;", "casinoMode", "", "gameCategory", "gameName", "savedUrl", "viewModel", "Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoGameViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/casino/presentation/viewModels/CasinoGameViewModel;", "viewModel$delegate", "doFullScreen", "", "doTransition", "", SentryBaseEvent.JsonKeys.REQUEST, "Landroid/webkit/WebResourceRequest;", "logAmplitudeEvent", "observe", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "overrideUrlLoading", "setWebViewSettings", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GameActivity extends BaseActivity {
    public static final int $stable = 8;
    private final Lazy amplitudeUtils$delegate;
    private ActivityGameBinding binding;
    private final Lazy viewModel$delegate;
    private String gameCategory = "";
    private String casinoMode = "";
    private String gameName = "";
    private String savedUrl = "";

    public GameActivity() {
        final GameActivity gameActivity = this;
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<CasinoGameViewModel>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$special$$inlined$viewModel$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.casino.presentation.viewModels.CasinoGameViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final CasinoGameViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ComponentActivity componentActivity = ComponentActivity.this;
                Qualifier qualifier = r2;
                Function0 function0 = r3;
                Function0 function02 = r4;
                ViewModelStore viewModelStore = componentActivity.getViewModelStore();
                if (function0 == null || (defaultViewModelCreationExtras = (CreationExtras) function0.invoke()) == null) {
                    defaultViewModelCreationExtras = componentActivity.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                CreationExtras creationExtras = defaultViewModelCreationExtras;
                Scope koinScope = AndroidKoinScopeExtKt.getKoinScope(componentActivity);
                KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(CasinoGameViewModel.class);
                Intrinsics.checkNotNullExpressionValue(viewModelStore, "viewModelStore");
                return GetViewModelKt.resolveViewModel$default(orCreateKotlinClass, viewModelStore, null, creationExtras, qualifier, koinScope, function02, 4, null);
            }
        });
        final GameActivity gameActivity2 = this;
        this.amplitudeUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<AmplitudeUtils>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.features.amplitude.AmplitudeUtils, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final AmplitudeUtils invoke() {
                ComponentCallbacks componentCallbacks = gameActivity2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(AmplitudeUtils.class), r2, r3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CasinoGameViewModel getViewModel() {
        return (CasinoGameViewModel) this.viewModel$delegate.getValue();
    }

    private final AmplitudeUtils getAmplitudeUtils() {
        return (AmplitudeUtils) this.amplitudeUtils$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        observe(this);
        ActivityGameBinding inflate = ActivityGameBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        setWebViewSettings();
        String valueOf = String.valueOf(getIntent().getStringExtra("identifier"));
        this.gameCategory = String.valueOf(getIntent().getStringExtra(CasinoConstantsKt.ARG_CATEGORY_NAME));
        this.gameName = String.valueOf(getIntent().getStringExtra(CasinoConstantsKt.ARG_GAME_NAME));
        this.casinoMode = getIntent().getBooleanExtra(CasinoConstantsKt.ARG_HAS_LIVE, false) ? "live" : AmplitudeUtilsKt.NOT_LIVE_CASINO_AMPLITUDE_PARAMETER;
        getViewModel().startGameSession(valueOf);
    }

    private final void doFullScreen() {
        WindowInsetsController insetsController;
        int systemBars;
        if (Build.VERSION.SDK_INT >= 30) {
            insetsController = getWindow().getInsetsController();
            if (insetsController != null) {
                systemBars = WindowInsets.Type.systemBars();
                insetsController.hide(systemBars);
                return;
            }
            return;
        }
        View decorView = getWindow().getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 1 | 4 | 2 | 2048 | 4096);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logAmplitudeEvent() {
        getAmplitudeUtils().casinoGameStart(this.gameName, this.gameCategory, this.casinoMode);
    }

    private final void observe(LifecycleOwner lifecycleOwner) {
        getViewModel().getGameUrlMobile().observe(lifecycleOwner, new GameActivity$sam$androidx_lifecycle_Observer$0(new Function1<String, Unit>() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$observe$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(String str) {
                ActivityGameBinding activityGameBinding;
                ActivityGameBinding activityGameBinding2;
                ActivityGameBinding activityGameBinding3;
                GameActivity.this.logAmplitudeEvent();
                activityGameBinding = GameActivity.this.binding;
                ActivityGameBinding activityGameBinding4 = null;
                if (activityGameBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGameBinding = null;
                }
                activityGameBinding.progressBar.setVisibility(8);
                activityGameBinding2 = GameActivity.this.binding;
                if (activityGameBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityGameBinding2 = null;
                }
                activityGameBinding2.webView.setVisibility(0);
                activityGameBinding3 = GameActivity.this.binding;
                if (activityGameBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityGameBinding4 = activityGameBinding3;
                }
                activityGameBinding4.webView.loadUrl(str);
                GameActivity gameActivity = GameActivity.this;
                Intrinsics.checkNotNull(str);
                gameActivity.savedUrl = str;
                GameActivity.this.overrideUrlLoading();
            }
        }));
        FlowExtentionsKt.repeatOnLifecycle(FlowKt.onEach(getViewModel().getErrorMessageFlow(), new GameActivity$observe$2(this, null)), this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        ActivityGameBinding activityGameBinding = this.binding;
        if (activityGameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameBinding = null;
        }
        activityGameBinding.webView.loadUrl("about:blank");
        super.onPause();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.softlabs.bet20.architecture.core.common.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        doFullScreen();
        if (this.savedUrl.length() > 0) {
            ActivityGameBinding activityGameBinding = this.binding;
            if (activityGameBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityGameBinding = null;
            }
            activityGameBinding.webView.loadUrl(this.savedUrl);
        }
        super.onResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void overrideUrlLoading() {
        ActivityGameBinding activityGameBinding = this.binding;
        if (activityGameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameBinding = null;
        }
        activityGameBinding.webView.setWebViewClient(new WebViewClient() { // from class: com.softlabs.bet20.architecture.features.casino.presentation.fragments.GameActivity$overrideUrlLoading$1
            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                boolean doTransition;
                doTransition = GameActivity.this.doTransition(webResourceRequest);
                return doTransition;
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                GameActivity.this.doTransition(webResourceRequest);
                super.onReceivedError(webView, webResourceRequest, webResourceError);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean doTransition(WebResourceRequest webResourceRequest) {
        String substringBefore$default = StringsKt.substringBefore$default(String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null), "&", (String) null, 2, (Object) null);
        if (StringsKt.endsWith$default(substringBefore$default, GlobalKt.getDEPOSIT_DEEP_LINK_CASINO(), false, 2, (Object) null) || StringsKt.endsWith$default(substringBefore$default, GlobalKt.getDEPOSIT_DEEP_LINK(), false, 2, (Object) null)) {
            setResult(GlobalKt.RESULT_OPEN_DEPOSIT);
            finish();
            return true;
        } else if (StringsKt.endsWith$default(substringBefore$default, GlobalKt.getCASINO_DEEP_LINK(), false, 2, (Object) null)) {
            finish();
            return true;
        } else {
            return false;
        }
    }

    private final void setWebViewSettings() {
        ActivityGameBinding activityGameBinding = this.binding;
        if (activityGameBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGameBinding = null;
        }
        WebSettings settings = activityGameBinding.webView.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
    }
}

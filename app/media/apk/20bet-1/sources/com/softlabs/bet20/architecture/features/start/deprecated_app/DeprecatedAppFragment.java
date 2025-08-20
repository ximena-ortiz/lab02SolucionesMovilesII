package com.softlabs.bet20.architecture.features.start.deprecated_app;

import android.content.ComponentCallbacks;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.widget.AppCompatButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.start.splash.data.UpdateAppPackage;
import com.softlabs.bet20.architecture.features.start.updateapp.presentation.NeedUpdateViewModel;
import com.softlabs.bet20.databinding.FragmentDeprecatedAppBinding;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: DeprecatedAppFragment.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020#H\u0002J\u0010\u0010$\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\b\u0010%\u001a\u00020\u001fH\u0002J\u0010\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020#H\u0002J\u0010\u0010(\u001a\u00020\u001f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J$\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00101\u001a\u00020\u001fH\u0016J\u001a\u00102\u001a\u00020\u001f2\u0006\u00103\u001a\u00020*2\b\u0010/\u001a\u0004\u0018\u000100H\u0016J\b\u00104\u001a\u00020\u001fH\u0002J\b\u00105\u001a\u00020\u001fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\n\u001a\u0004\b\u001b\u0010\u001c¨\u00066"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/deprecated_app/DeprecatedAppFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentDeprecatedAppBinding;", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "needUpdateViewModel", "Lcom/softlabs/bet20/architecture/features/start/updateapp/presentation/NeedUpdateViewModel;", "getNeedUpdateViewModel", "()Lcom/softlabs/bet20/architecture/features/start/updateapp/presentation/NeedUpdateViewModel;", "needUpdateViewModel$delegate", "requestPermission", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", GlobalKt.ARG_UPDATE_APP_PACKAGE_TYPE, "Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;", "getUpdateAppPackage", "()Lcom/softlabs/bet20/architecture/features/start/splash/data/UpdateAppPackage;", "updateAppPackage$delegate", "userAlreadyLoggedInManager", "Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "getUserAlreadyLoggedInManager", "()Lcom/softlabs/bet20/architecture/core/common/managers/UserAlreadyLoggedInManager;", "userAlreadyLoggedInManager$delegate", "alreadyInstalledNewAppState", "", "packageInfo", "Landroid/content/pm/ApplicationInfo;", "canRequestPackageInstalls", "", "checkInstalledNewAppState", "downloadUpdate", "getPermission", "isGranted", "initUI", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", TtmlNode.RUBY_CONTAINER, "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onViewCreated", "view", "openRequestPackageInstallsSetting", "subscribeToastErrorLoading", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class DeprecatedAppFragment extends BaseFragment {
    public static final int $stable = 8;
    private FragmentDeprecatedAppBinding binding;
    private final Lazy navigationUtil$delegate;
    private final Lazy needUpdateViewModel$delegate;
    private final ActivityResultLauncher<String> requestPermission;
    private final Lazy updateAppPackage$delegate;
    private final Lazy userAlreadyLoggedInManager$delegate;

    public DeprecatedAppFragment() {
        super(R.layout.fragment_update_app);
        final DeprecatedAppFragment deprecatedAppFragment = this;
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.needUpdateViewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<NeedUpdateViewModel>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.start.updateapp.presentation.NeedUpdateViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final NeedUpdateViewModel invoke() {
                CreationExtras defaultViewModelCreationExtras;
                ?? resolveViewModel;
                Fragment fragment = Fragment.this;
                Qualifier qualifier = r2;
                Function0 function02 = function0;
                Function0 function03 = r4;
                Function0 function04 = r5;
                ViewModelStore viewModelStore = ((ViewModelStoreOwner) function02.invoke()).getViewModelStore();
                if (function03 == null || (defaultViewModelCreationExtras = (CreationExtras) function03.invoke()) == null) {
                    defaultViewModelCreationExtras = fragment.getDefaultViewModelCreationExtras();
                    Intrinsics.checkNotNullExpressionValue(defaultViewModelCreationExtras, "this.defaultViewModelCreationExtras");
                }
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(NeedUpdateViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final DeprecatedAppFragment deprecatedAppFragment2 = this;
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(DeprecatedAppFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = deprecatedAppFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
        this.userAlreadyLoggedInManager$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<UserAlreadyLoggedInManager>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$special$$inlined$inject$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [com.softlabs.bet20.architecture.core.common.managers.UserAlreadyLoggedInManager, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function0
            public final UserAlreadyLoggedInManager invoke() {
                ComponentCallbacks componentCallbacks = deprecatedAppFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(UserAlreadyLoggedInManager.class), r2, r3);
            }
        });
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback<Boolean>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$requestPermission$1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Boolean bool) {
                DeprecatedAppFragment deprecatedAppFragment3 = DeprecatedAppFragment.this;
                Intrinsics.checkNotNull(bool);
                deprecatedAppFragment3.getPermission(bool.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermission = registerForActivityResult;
        this.updateAppPackage$delegate = LazyKt.lazy(new Function0<UpdateAppPackage>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$updateAppPackage$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final UpdateAppPackage invoke() {
                Object obj;
                Object serializable;
                Bundle arguments = DeprecatedAppFragment.this.getArguments();
                if (arguments != null) {
                    if (Build.VERSION.SDK_INT >= 33) {
                        serializable = arguments.getSerializable(GlobalKt.ARG_UPDATE_APP_PACKAGE_TYPE, UpdateAppPackage.class);
                        obj = serializable;
                    } else {
                        Object serializable2 = arguments.getSerializable(GlobalKt.ARG_UPDATE_APP_PACKAGE_TYPE);
                        obj = (Serializable) ((UpdateAppPackage) (serializable2 instanceof UpdateAppPackage ? serializable2 : null));
                    }
                    return (UpdateAppPackage) obj;
                }
                return null;
            }
        });
    }

    private final NeedUpdateViewModel getNeedUpdateViewModel() {
        return (NeedUpdateViewModel) this.needUpdateViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UserAlreadyLoggedInManager getUserAlreadyLoggedInManager() {
        return (UserAlreadyLoggedInManager) this.userAlreadyLoggedInManager$delegate.getValue();
    }

    private final UpdateAppPackage getUpdateAppPackage() {
        return (UpdateAppPackage) this.updateAppPackage$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentDeprecatedAppBinding inflate = FragmentDeprecatedAppBinding.inflate(inflater, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        subscribeToastErrorLoading();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        UpdateAppPackage updateAppPackage = getUpdateAppPackage();
        if (updateAppPackage != null) {
            initUI(updateAppPackage);
        }
    }

    private final void initUI(final UpdateAppPackage updateAppPackage) {
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding = this.binding;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding2 = null;
        if (fragmentDeprecatedAppBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding = null;
        }
        fragmentDeprecatedAppBinding.topOfLayout.textViewAvailableUpdate.setText(R.string.app_not_supported);
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding3 = this.binding;
        if (fragmentDeprecatedAppBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeprecatedAppBinding2 = fragmentDeprecatedAppBinding3;
        }
        fragmentDeprecatedAppBinding2.buttonToUpdateApp.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeprecatedAppFragment.initUI$lambda$2(DeprecatedAppFragment.this, updateAppPackage, view);
            }
        });
        checkInstalledNewAppState(updateAppPackage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initUI$lambda$2(DeprecatedAppFragment this$0, UpdateAppPackage updateAppPackage, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(updateAppPackage, "$updateAppPackage");
        if (this$0.getNeedUpdateViewModel().checkAlreadyDownloaded()) {
            NeedUpdateViewModel needUpdateViewModel = this$0.getNeedUpdateViewModel();
            FragmentActivity requireActivity = this$0.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            needUpdateViewModel.tryInstallUpdate(requireActivity);
        } else if (updateAppPackage.getUrl() != null) {
            if (this$0.canRequestPackageInstalls()) {
                if (Build.VERSION.SDK_INT < 30) {
                    this$0.requestPermission.launch("android.permission.WRITE_EXTERNAL_STORAGE");
                    return;
                } else {
                    this$0.downloadUpdate();
                    return;
                }
            }
            this$0.openRequestPackageInstallsSetting();
        }
    }

    private final void checkInstalledNewAppState(UpdateAppPackage updateAppPackage) {
        List<ApplicationInfo> installedApplications = requireContext().getPackageManager().getInstalledApplications(128);
        Intrinsics.checkNotNullExpressionValue(installedApplications, "getInstalledApplications(...)");
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding = this.binding;
        if (fragmentDeprecatedAppBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding = null;
        }
        fragmentDeprecatedAppBinding.buttonToUpdateApp.setText(R.string.update);
        for (ApplicationInfo applicationInfo : installedApplications) {
            String str = applicationInfo.packageName;
            String packageName = updateAppPackage.getPackageName();
            if (packageName == null) {
                packageName = "";
            }
            if (str.equals(packageName)) {
                Intrinsics.checkNotNull(applicationInfo);
                alreadyInstalledNewAppState(applicationInfo);
                return;
            }
        }
    }

    private final void alreadyInstalledNewAppState(final ApplicationInfo applicationInfo) {
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding = this.binding;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding2 = null;
        if (fragmentDeprecatedAppBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding = null;
        }
        fragmentDeprecatedAppBinding.buttonToUpdateApp.setText(R.string.open);
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding3 = this.binding;
        if (fragmentDeprecatedAppBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding3 = null;
        }
        fragmentDeprecatedAppBinding3.topOfLayout.animationView.setAnimation(R.raw.delete_account_anim);
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding4 = this.binding;
        if (fragmentDeprecatedAppBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding4 = null;
        }
        fragmentDeprecatedAppBinding4.topOfLayout.textViewNewVersion.setText(R.string.continue_via_new_version);
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding5 = this.binding;
        if (fragmentDeprecatedAppBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeprecatedAppBinding2 = fragmentDeprecatedAppBinding5;
        }
        fragmentDeprecatedAppBinding2.buttonToUpdateApp.setOnClickListener(new View.OnClickListener() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                DeprecatedAppFragment.alreadyInstalledNewAppState$lambda$4(DeprecatedAppFragment.this, applicationInfo, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void alreadyInstalledNewAppState$lambda$4(DeprecatedAppFragment this$0, ApplicationInfo packageInfo, View view) {
        PackageManager packageManager;
        Intent launchIntentForPackage;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(packageInfo, "$packageInfo");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null || (packageManager = activity.getPackageManager()) == null || (launchIntentForPackage = packageManager.getLaunchIntentForPackage(packageInfo.packageName)) == null) {
            return;
        }
        this$0.startActivity(launchIntentForPackage);
    }

    private final boolean canRequestPackageInstalls() {
        boolean canRequestPackageInstalls;
        PackageManager packageManager = requireContext().getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        if (Build.VERSION.SDK_INT < 26) {
            return Settings.Secure.getInt(requireContext().getContentResolver(), "install_non_market_apps", 0) == 1;
        }
        canRequestPackageInstalls = packageManager.canRequestPackageInstalls();
        return canRequestPackageInstalls;
    }

    private final void openRequestPackageInstallsSetting() {
        if (Build.VERSION.SDK_INT >= 26) {
            Intent intent = new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES");
            String packageName = requireContext().getPackageName();
            intent.setData(Uri.parse("package:" + packageName));
            startActivity(intent);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.settings.SECURITY_SETTINGS");
        startActivity(intent2);
    }

    private final void subscribeToastErrorLoading() {
        getNeedUpdateViewModel().getUpdateFailed().observe(getViewLifecycleOwner(), new DeprecatedAppFragment$sam$androidx_lifecycle_Observer$0(new Function1<Boolean, Unit>() { // from class: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$subscribeToastErrorLoading$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            /* compiled from: DeprecatedAppFragment.kt */
            @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 9, 0})
            @DebugMetadata(c = "com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$subscribeToastErrorLoading$1$1", f = "DeprecatedAppFragment.kt", i = {}, l = {150}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.softlabs.bet20.architecture.features.start.deprecated_app.DeprecatedAppFragment$subscribeToastErrorLoading$1$1  reason: invalid class name */
            /* loaded from: classes6.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ DeprecatedAppFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                AnonymousClass1(DeprecatedAppFragment deprecatedAppFragment, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = deprecatedAppFragment;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding;
                    UserAlreadyLoggedInManager userAlreadyLoggedInManager;
                    NavigationUtil navigationUtil;
                    NavigationUtil navigationUtil2;
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        fragmentDeprecatedAppBinding = this.this$0.binding;
                        if (fragmentDeprecatedAppBinding == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("binding");
                            fragmentDeprecatedAppBinding = null;
                        }
                        fragmentDeprecatedAppBinding.progressBarUpdating.setProgress(100);
                        this.label = 1;
                        if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    } else {
                        ResultKt.throwOnFailure(obj);
                    }
                    new Bundle().putBoolean(GlobalKt.ARG_UPDATE_FAILED, true);
                    userAlreadyLoggedInManager = this.this$0.getUserAlreadyLoggedInManager();
                    if (userAlreadyLoggedInManager.isAuth()) {
                        navigationUtil2 = this.this$0.getNavigationUtil();
                        NavigationUtil.navigateToPin$default(navigationUtil2, null, Boxing.boxBoolean(true), null, null, null, 29, null);
                    } else {
                        navigationUtil = this.this$0.getNavigationUtil();
                        NavigationUtil.navigateToLogin$default(navigationUtil, null, null, null, Boxing.boxBoolean(true), null, null, 55, null);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass1(DeprecatedAppFragment.this, null), 3, null);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPermission(boolean z) {
        if (z) {
            downloadUpdate();
        } else {
            BaseFragment.showErrorBalloonSnack$default(this, (int) R.string.permission_settings, (BalloonSnack.LengthOfBalloonSnack) null, (BalloonSnack.BalloonIcon) null, 6, (Object) null);
        }
    }

    private final void downloadUpdate() {
        String url;
        UpdateAppPackage updateAppPackage = getUpdateAppPackage();
        if (updateAppPackage == null || (url = updateAppPackage.getUrl()) == null) {
            return;
        }
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding = this.binding;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding2 = null;
        if (fragmentDeprecatedAppBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding = null;
        }
        AppCompatButton buttonToUpdateApp = fragmentDeprecatedAppBinding.buttonToUpdateApp;
        Intrinsics.checkNotNullExpressionValue(buttonToUpdateApp, "buttonToUpdateApp");
        buttonToUpdateApp.setVisibility(4);
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding3 = this.binding;
        if (fragmentDeprecatedAppBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentDeprecatedAppBinding3 = null;
        }
        ProgressBar progressBarUpdating = fragmentDeprecatedAppBinding3.progressBarUpdating;
        Intrinsics.checkNotNullExpressionValue(progressBarUpdating, "progressBarUpdating");
        progressBarUpdating.setVisibility(0);
        NeedUpdateViewModel needUpdateViewModel = getNeedUpdateViewModel();
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        FragmentActivity fragmentActivity = requireActivity;
        FragmentDeprecatedAppBinding fragmentDeprecatedAppBinding4 = this.binding;
        if (fragmentDeprecatedAppBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentDeprecatedAppBinding2 = fragmentDeprecatedAppBinding4;
        }
        ProgressBar progressBarUpdating2 = fragmentDeprecatedAppBinding2.progressBarUpdating;
        Intrinsics.checkNotNullExpressionValue(progressBarUpdating2, "progressBarUpdating");
        needUpdateViewModel.downloadUpdateApp(url, fragmentActivity, progressBarUpdating2, new DeprecatedAppFragment$downloadUpdate$1$1(this));
    }
}

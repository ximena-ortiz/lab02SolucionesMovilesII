package com.softlabs.bet20.architecture.features.accountVerification.presentation;

import android.content.ComponentCallbacks;
import android.content.ContentResolver;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.documentfile.provider.DocumentFile;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStore;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.softlabs.bet20.R;
import com.softlabs.bet20.architecture.core.common.base.BaseFragment;
import com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil;
import com.softlabs.bet20.architecture.core.view.customViews.CustomActionBar;
import com.softlabs.bet20.architecture.core.view.dialogs.NoPermissionsDialog;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.ButtonParameters;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DefaultDialogModel;
import com.softlabs.bet20.architecture.core.view.dialogs.dialogModels.DescriptionText;
import com.softlabs.bet20.architecture.core.view.snacks.BalloonSnack;
import com.softlabs.bet20.architecture.features.accountVerification.domain.OperationStatus;
import com.softlabs.bet20.architecture.features.accountVerification.presentation.epoxy.AccountVerificationController;
import com.softlabs.bet20.databinding.FragmentAccountVerificationBinding;
import com.softlabs.core.extensions.FlowExtentionsKt;
import com.softlabs.core.extensions.NumberKt;
import com.softlabs.network.model.request.accountVerification.RequestUserFile;
import com.softlabs.network.model.request.accountVerification.RequestUserFiles;
import com.softlabs.network.model.request.accountVerification.UserFile;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.koin.android.ext.android.AndroidKoinScopeExtKt;
import org.koin.androidx.viewmodel.GetViewModelKt;
import org.koin.core.parameter.ParametersHolder;
import org.koin.core.parameter.ParametersHolderKt;
import org.koin.core.qualifier.Qualifier;
/* compiled from: AccountVerificationFragment.kt */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0002J0\u0010$\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020!2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00152\u0006\u0010%\u001a\u00020\u00152\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0'H\u0002J\u0016\u0010)\u001a\u00020\u001e2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0002J\u0010\u0010-\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020\fH\u0002J\b\u0010/\u001a\u00020\u001eH\u0002J\b\u00100\u001a\u00020\u001eH\u0002J\b\u00101\u001a\u00020\u001eH\u0002J\u0012\u00102\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u00103\u001a\u00020\f2\u0006\u00104\u001a\u00020,H\u0002J\b\u00105\u001a\u00020\u001eH\u0016J\u001a\u00106\u001a\u00020\u001e2\u0006\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\b\u0010;\u001a\u00020\u001eH\u0002J\b\u0010<\u001a\u00020\u001eH\u0002J\u0016\u0010=\u001a\u00020\u001e2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020(0+H\u0002J\u0010\u0010>\u001a\u00020\u001e2\u0006\u0010?\u001a\u00020@H\u0002R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00150\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001a\u0010\u001b¨\u0006B"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/AccountVerificationFragment;", "Lcom/softlabs/bet20/architecture/core/common/base/BaseFragment;", "()V", "binding", "Lcom/softlabs/bet20/databinding/FragmentAccountVerificationBinding;", "getBinding", "()Lcom/softlabs/bet20/databinding/FragmentAccountVerificationBinding;", "binding$delegate", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "epoxy", "Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/epoxy/AccountVerificationController;", "isChooseFilesClicked", "", "navigationUtil", "Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "getNavigationUtil", "()Lcom/softlabs/bet20/architecture/core/common/utlis/NavigationUtil;", "navigationUtil$delegate", "Lkotlin/Lazy;", "pickImage", "Landroidx/activity/result/ActivityResultLauncher;", "", "requestPermission", "kotlin.jvm.PlatformType", "viewModel", "Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/AccountVerificationViewModel;", "getViewModel", "()Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/AccountVerificationViewModel;", "viewModel$delegate", "bitmapCompress", "", "extensionImage", "bitmap", "Landroid/graphics/Bitmap;", "stream", "Ljava/io/ByteArrayOutputStream;", "encodeImage", "imageName", "userFileList", "", "Lcom/softlabs/network/model/request/accountVerification/UserFile;", "encodeImages", "contentUri", "", "Landroid/net/Uri;", "getPermission", "isGranted", "initObservers", "initRecyclerView", "initializeActionBar", "isValidFileFormat", "isValidFileSize", "uri", "onResume", "onViewCreated", "view", "Landroid/view/View;", "savedInstanceState", "Landroid/os/Bundle;", "openNoPermissionsDialog", "refreshDataFragment", "sendImages", "showErrorSnackBar", "messageId", "", "Companion", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AccountVerificationFragment extends BaseFragment {
    private static final String JPEG_FORMAT = "jpeg";
    private static final String JPG_FORMAT = "jpg";
    private static final int MAX_IMAGE_SIZE = 5250000;
    private static final String MIMETYPE_IMAGES = "image/*";
    private static final int MIN_IMAGE_SIZE = 0;
    private static final String PNG_FORMAT = "png";
    private final ViewBindingProperty binding$delegate;
    private AccountVerificationController epoxy;
    private boolean isChooseFilesClicked;
    private final Lazy navigationUtil$delegate;
    private final ActivityResultLauncher<String> pickImage;
    private final ActivityResultLauncher<String> requestPermission;
    private final Lazy viewModel$delegate;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.property1(new PropertyReference1Impl(AccountVerificationFragment.class, "binding", "getBinding()Lcom/softlabs/bet20/databinding/FragmentAccountVerificationBinding;", 0))};
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    public AccountVerificationFragment() {
        super(R.layout.fragment_account_verification);
        final AccountVerificationFragment accountVerificationFragment = this;
        this.binding$delegate = FragmentViewBindings.viewBindingFragmentWithCallbacks(accountVerificationFragment, new Function1<AccountVerificationFragment, FragmentAccountVerificationBinding>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            public final FragmentAccountVerificationBinding invoke(AccountVerificationFragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return FragmentAccountVerificationBinding.bind(fragment.requireView());
            }
        }, UtilsKt.emptyVbCallback());
        final Function0<Fragment> function0 = new Function0<Fragment>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$special$$inlined$viewModel$default$1
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.viewModel$delegate = LazyKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new Function0<AccountVerificationViewModel>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$special$$inlined$viewModel$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r0v4, types: [androidx.lifecycle.ViewModel, com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationViewModel] */
            @Override // kotlin.jvm.functions.Function0
            public final AccountVerificationViewModel invoke() {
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
                resolveViewModel = GetViewModelKt.resolveViewModel(Reflection.getOrCreateKotlinClass(AccountVerificationViewModel.class), viewModelStore, (r16 & 4) != 0 ? null : null, defaultViewModelCreationExtras, (r16 & 16) != 0 ? null : qualifier, AndroidKoinScopeExtKt.getKoinScope(fragment), (r16 & 64) != 0 ? null : function04);
                return resolveViewModel;
            }
        });
        final AccountVerificationFragment accountVerificationFragment2 = this;
        final Function0<ParametersHolder> function02 = new Function0<ParametersHolder>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$navigationUtil$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ParametersHolder invoke() {
                return ParametersHolderKt.parametersOf(AccountVerificationFragment.this.requireParentFragment());
            }
        };
        this.navigationUtil$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new Function0<NavigationUtil>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$special$$inlined$inject$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, com.softlabs.bet20.architecture.core.common.utlis.NavigationUtil] */
            @Override // kotlin.jvm.functions.Function0
            public final NavigationUtil invoke() {
                ComponentCallbacks componentCallbacks = accountVerificationFragment2;
                return AndroidKoinScopeExtKt.getKoinScope(componentCallbacks).get(Reflection.getOrCreateKotlinClass(NavigationUtil.class), r2, function02);
            }
        });
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.GetMultipleContents(), new ActivityResultCallback<List<Uri>>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$pickImage$1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(List<Uri> list) {
                AccountVerificationFragment accountVerificationFragment3 = AccountVerificationFragment.this;
                Intrinsics.checkNotNull(list);
                accountVerificationFragment3.encodeImages(list);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.pickImage = registerForActivityResult;
        ActivityResultLauncher<String> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback<Boolean>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$requestPermission$1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Boolean bool) {
                AccountVerificationFragment accountVerificationFragment3 = AccountVerificationFragment.this;
                Intrinsics.checkNotNull(bool);
                accountVerificationFragment3.getPermission(bool.booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.requestPermission = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FragmentAccountVerificationBinding getBinding() {
        return (FragmentAccountVerificationBinding) this.binding$delegate.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AccountVerificationViewModel getViewModel() {
        return (AccountVerificationViewModel) this.viewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final NavigationUtil getNavigationUtil() {
        return (NavigationUtil) this.navigationUtil$delegate.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initializeActionBar();
        initRecyclerView();
        initObservers();
        refreshDataFragment();
    }

    @Override // com.softlabs.bet20.architecture.core.common.base.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (!this.isChooseFilesClicked) {
            getViewModel().getUserDocuments();
        } else {
            this.isChooseFilesClicked = false;
        }
    }

    private final void initObservers() {
        getViewModel().getUserDocumentsLiveData().observe(getViewLifecycleOwner(), new AccountVerificationFragmentKt$sam$androidx_lifecycle_Observer$0(new Function1<OperationStatus, Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initObservers$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(OperationStatus operationStatus) {
                invoke2(operationStatus);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(OperationStatus operationStatus) {
                AccountVerificationController accountVerificationController;
                FragmentAccountVerificationBinding binding;
                accountVerificationController = AccountVerificationFragment.this.epoxy;
                if (accountVerificationController != null) {
                    accountVerificationController.setData(operationStatus);
                }
                binding = AccountVerificationFragment.this.getBinding();
                binding.refreshLayout.setRefreshing(false);
            }
        }));
        Flow onEach = FlowKt.onEach(getViewModel().getErrorMessageFlow(), new AccountVerificationFragment$initObservers$2(this, null));
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        FlowExtentionsKt.repeatOnLifecycle(onEach, viewLifecycleOwner);
    }

    private final void refreshDataFragment() {
        getBinding().refreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$$ExternalSyntheticLambda2
            @Override // androidx.swiperefreshlayout.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                AccountVerificationFragment.refreshDataFragment$lambda$0(AccountVerificationFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshDataFragment$lambda$0(AccountVerificationFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getViewModel().getUserDocuments();
        this$0.getBinding().refreshLayout.setRefreshing(false);
    }

    private final void initializeActionBar() {
        CustomActionBar customActionBar = getBinding().actionBar;
        String obj = getResources().getText(R.string.accountVerification).toString();
        int statusBarHeight = getStatusBarHeight();
        Intrinsics.checkNotNull(customActionBar);
        customActionBar.init((r17 & 1) != 0 ? false : false, obj, (r17 & 4) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initializeActionBar$1
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationUtil navigationUtil;
                navigationUtil = AccountVerificationFragment.this.getNavigationUtil();
                navigationUtil.popBackStack();
            }
        }, (r17 & 8) != 0 ? null : null, (r17 & 16) != 0 ? null : new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initializeActionBar$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavigationUtil navigationUtil;
                AccountVerificationViewModel viewModel;
                navigationUtil = AccountVerificationFragment.this.getNavigationUtil();
                viewModel = AccountVerificationFragment.this.getViewModel();
                navigationUtil.navigateToInfoFragment(viewModel.getLanguageLocale());
            }
        }, (r17 & 32) != 0 ? null : null, statusBarHeight);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPermission(boolean z) {
        if (z) {
            this.pickImage.launch(MIMETYPE_IMAGES);
        } else {
            openNoPermissionsDialog();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void encodeImages(List<? extends Uri> list) {
        String str;
        ImageDecoder.Source createSource;
        Bitmap decodeBitmap;
        String substringAfterLast$default;
        ArrayList arrayList = new ArrayList();
        for (Uri uri : list) {
            if (arrayList.size() < 10) {
                try {
                    DocumentFile fromSingleUri = DocumentFile.fromSingleUri(requireContext(), uri);
                    String name = fromSingleUri != null ? fromSingleUri.getName() : null;
                    if (name == null || (substringAfterLast$default = StringsKt.substringAfterLast$default(name, '.', (String) null, 2, (Object) null)) == null) {
                        str = null;
                    } else {
                        str = substringAfterLast$default.toLowerCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(str, "this as java.lang.String).toLowerCase(Locale.ROOT)");
                    }
                    if (Build.VERSION.SDK_INT < 28) {
                        FragmentActivity activity = getActivity();
                        decodeBitmap = MediaStore.Images.Media.getBitmap(activity != null ? activity.getContentResolver() : null, uri);
                    } else {
                        FragmentActivity activity2 = getActivity();
                        ContentResolver contentResolver = activity2 != null ? activity2.getContentResolver() : null;
                        Intrinsics.checkNotNull(contentResolver);
                        createSource = ImageDecoder.createSource(contentResolver, uri);
                        Intrinsics.checkNotNullExpressionValue(createSource, "createSource(...)");
                        decodeBitmap = ImageDecoder.decodeBitmap(createSource);
                    }
                    if (isValidFileFormat(str)) {
                        if (isValidFileSize(uri)) {
                            Intrinsics.checkNotNull(decodeBitmap);
                            encodeImage(decodeBitmap, str, String.valueOf(name), arrayList);
                        } else {
                            showErrorSnackBar(R.string.snackErrorSizeExceeded);
                        }
                    } else {
                        showErrorSnackBar(R.string.snackErrorWrongFormat);
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
        sendImages(arrayList);
    }

    private final void encodeImage(Bitmap bitmap, String str, String str2, List<UserFile> list) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCompress(str, bitmap, byteArrayOutputStream);
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
        Intrinsics.checkNotNull(encodeToString);
        String replace$default = StringsKt.replace$default(encodeToString, "\n", "", false, 4, (Object) null);
        list.add(new UserFile(str2, "data:image/" + str + ";base64," + replace$default));
    }

    private final void bitmapCompress(String str, Bitmap bitmap, ByteArrayOutputStream byteArrayOutputStream) {
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 105441) {
                if (hashCode == 111145) {
                    if (str.equals(PNG_FORMAT)) {
                        bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        return;
                    }
                    return;
                } else if (hashCode != 3268712 || !str.equals(JPEG_FORMAT)) {
                    return;
                }
            } else if (!str.equals(JPG_FORMAT)) {
                return;
            }
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
        }
    }

    private final void sendImages(List<UserFile> list) {
        if (!list.isEmpty()) {
            if (list.size() > 1) {
                getViewModel().sendUserMultiDocuments(new RequestUserFiles(list));
                return;
            }
            getViewModel().sendUserDocument(new RequestUserFile((UserFile) CollectionsKt.first((List<? extends Object>) list)));
        }
    }

    private final void initRecyclerView() {
        AccountVerificationController accountVerificationController = new AccountVerificationController(new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initRecyclerView$1
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initRecyclerView$2
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ActivityResultLauncher activityResultLauncher;
                AccountVerificationFragment.this.isChooseFilesClicked = true;
                activityResultLauncher = AccountVerificationFragment.this.requestPermission;
                activityResultLauncher.launch("android.permission.READ_EXTERNAL_STORAGE");
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initRecyclerView$3
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AccountVerificationViewModel viewModel;
                viewModel = AccountVerificationFragment.this.getViewModel();
                viewModel.cancelUploading();
            }
        }, new Function2<Integer, String, Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initRecyclerView$4
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                invoke2(num, str);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(Integer num, String str) {
                AccountVerificationViewModel viewModel;
                AccountVerificationViewModel viewModel2;
                if (num != null) {
                    viewModel2 = AccountVerificationFragment.this.getViewModel();
                    viewModel2.deleteDocumentById(num.intValue());
                    return;
                }
                viewModel = AccountVerificationFragment.this.getViewModel();
                viewModel.deleteDocumentByLocalId(str);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$initRecyclerView$5
            /* JADX INFO: Access modifiers changed from: package-private */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AccountVerificationViewModel viewModel;
                viewModel = AccountVerificationFragment.this.getViewModel();
                viewModel.refreshSendDocument();
            }
        });
        this.epoxy = accountVerificationController;
        getBinding().epoxyRecyclerView.setController(accountVerificationController);
    }

    private final void showErrorSnackBar(int i) {
        BaseFragment.showErrorBalloonSnack$default(this, i, (BalloonSnack.LengthOfBalloonSnack) null, BalloonSnack.BalloonIcon.ALERT_TRIANGLE, 2, (Object) null);
    }

    private final boolean isValidFileFormat(String str) {
        return Intrinsics.areEqual(str, JPEG_FORMAT) || Intrinsics.areEqual(str, JPG_FORMAT) || Intrinsics.areEqual(str, PNG_FORMAT);
    }

    private final boolean isValidFileSize(Uri uri) {
        ContentResolver contentResolver;
        FragmentActivity activity = getActivity();
        AssetFileDescriptor openAssetFileDescriptor = (activity == null || (contentResolver = activity.getContentResolver()) == null) ? null : contentResolver.openAssetFileDescriptor(uri, "r");
        long orZero = NumberKt.orZero(openAssetFileDescriptor != null ? Long.valueOf(openAssetFileDescriptor.getLength()) : null);
        if (openAssetFileDescriptor != null) {
            openAssetFileDescriptor.close();
        }
        int i = (int) orZero;
        return 1 <= i && i < 5250001;
    }

    private final void openNoPermissionsDialog() {
        if (isClickAllowed()) {
            new NoPermissionsDialog(new DefaultDialogModel(R.string.noPermissions, new DescriptionText.DescriptionTextResource(R.string.noPermissionsDescription), Integer.valueOf((int) R.raw.no_permissions_anim), new ButtonParameters(R.string.close, null, false, 6, null), new ButtonParameters(R.string.settings, new AccountVerificationFragment$openNoPermissionsDialog$1(this), false, 4, null))).show(requireActivity().getSupportFragmentManager(), new PropertyReference1Impl() { // from class: com.softlabs.bet20.architecture.features.accountVerification.presentation.AccountVerificationFragment$openNoPermissionsDialog$2
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return obj.getClass();
                }
            }.getClass().getSimpleName());
        }
    }

    /* compiled from: AccountVerificationFragment.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/accountVerification/presentation/AccountVerificationFragment$Companion;", "", "()V", "JPEG_FORMAT", "", "JPG_FORMAT", "MAX_IMAGE_SIZE", "", "MIMETYPE_IMAGES", "MIN_IMAGE_SIZE", "PNG_FORMAT", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}

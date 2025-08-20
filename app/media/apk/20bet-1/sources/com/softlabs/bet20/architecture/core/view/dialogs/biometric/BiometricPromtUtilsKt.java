package com.softlabs.bet20.architecture.core.view.dialogs.biometric;

import android.content.Context;
import androidx.biometric.BiometricPrompt;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.softlabs.bet20.GlobalKt;
import com.softlabs.bet20.R;
import com.softlabs.secure.utils.EncrypterBiometric;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: BiometricPromtUtils.kt */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aN\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0002\u001aH\u0010\u000f\u001a\u00020\u0007*\u00020\u00102\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0002\u001ab\u0010\u0018\u001a\u00020\u0001*\u00020\u00102\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00010\u00122\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t\u001a\u0092\u0001\u0010\u001a\u001a\u00020\u0001*\u00020\u00102\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001b\u001a\u00020\u00192\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00010\u00122\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00010\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00010\t28\u0010\u001c\u001a4\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u001d\u0012\b\b\u001e\u0012\u0004\b\b(\u0004\u0012\u0004\u0012\u00020\u00010\u0015¨\u0006 "}, d2 = {"showAuthWithBiometricsOrConfirm", "", "bytes", "", "cipher", "Ljavax/crypto/Cipher;", "biometricPrompt", "Landroidx/biometric/BiometricPrompt;", "onBiometricChangedError", "Lkotlin/Function0;", GlobalKt.ARG_TITLE, "", "subtitle", "context", "Landroid/content/Context;", "createBiometricsPrompt", "Landroidx/fragment/app/Fragment;", "onAuthenticationSucceeded", "Lkotlin/Function1;", "Landroidx/biometric/BiometricPrompt$AuthenticationResult;", "onAuthenticationError", "Lkotlin/Function2;", "", "onAuthenticationFailed", "showAuthWithBiometrics", "", "showUseBiometricPrompt", "isFromBiometricError", "onBiometricEnable", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.SUCCESS, "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class BiometricPromtUtilsKt {
    private static final BiometricPrompt createBiometricsPrompt(Fragment fragment, final Function1<? super BiometricPrompt.AuthenticationResult, Unit> function1, final Function2<? super Integer, ? super CharSequence, Unit> function2, final Function0<Unit> function0) {
        return new BiometricPrompt(fragment, ContextCompat.getMainExecutor(fragment.requireContext()), new BiometricPrompt.AuthenticationCallback() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$createBiometricsPrompt$1
            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationError(int i, CharSequence errString) {
                Intrinsics.checkNotNullParameter(errString, "errString");
                super.onAuthenticationError(i, errString);
                function2.invoke(Integer.valueOf(i), errString);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationSucceeded(BiometricPrompt.AuthenticationResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                super.onAuthenticationSucceeded(result);
                function1.invoke(result);
            }

            @Override // androidx.biometric.BiometricPrompt.AuthenticationCallback
            public void onAuthenticationFailed() {
                super.onAuthenticationFailed();
                function0.invoke();
            }
        });
    }

    private static final void showAuthWithBiometricsOrConfirm(byte[] bArr, Cipher cipher, BiometricPrompt biometricPrompt, Function0<Unit> function0, int i, int i2, Context context) {
        BiometricPrompt.PromptInfo build;
        if (bArr != null) {
            cipher = EncrypterBiometric.INSTANCE.getInitializedCipherForDecryption(bArr, function0);
        }
        if (bArr != null) {
            build = new BiometricPrompt.PromptInfo.Builder().setTitle(context.getString(i)).setSubtitle(context.getString(i2)).setNegativeButtonText(context.getString(R.string.cancel)).setConfirmationRequired(false).setAllowedAuthenticators(15).build();
        } else {
            build = new BiometricPrompt.PromptInfo.Builder().setTitle(context.getString(i)).setSubtitle(context.getString(i2)).setNegativeButtonText(context.getString(R.string.cancel)).build();
        }
        Intrinsics.checkNotNull(build);
        if (cipher != null) {
            biometricPrompt.authenticate(build, new BiometricPrompt.CryptoObject(cipher));
        }
    }

    public static final void showAuthWithBiometrics(Fragment fragment, byte[] bytes, final Function1<? super Boolean, Unit> onBiometricChangedError, final Function1<? super BiometricPrompt.AuthenticationResult, Unit> onAuthenticationSucceeded, final Function2<? super Integer, ? super CharSequence, Unit> onAuthenticationError, final Function0<Unit> onAuthenticationFailed) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Intrinsics.checkNotNullParameter(onBiometricChangedError, "onBiometricChangedError");
        Intrinsics.checkNotNullParameter(onAuthenticationSucceeded, "onAuthenticationSucceeded");
        Intrinsics.checkNotNullParameter(onAuthenticationError, "onAuthenticationError");
        Intrinsics.checkNotNullParameter(onAuthenticationFailed, "onAuthenticationFailed");
        Context requireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        showAuthWithBiometricsOrConfirm(bytes, null, createBiometricsPrompt(fragment, new Function1<BiometricPrompt.AuthenticationResult, Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showAuthWithBiometrics$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                invoke2(authenticationResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BiometricPrompt.AuthenticationResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                onAuthenticationSucceeded.invoke(it);
            }
        }, new Function2<Integer, CharSequence, Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showAuthWithBiometrics$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, CharSequence charSequence) {
                invoke(num.intValue(), charSequence);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, CharSequence errorString) {
                Intrinsics.checkNotNullParameter(errorString, "errorString");
                onAuthenticationError.invoke(Integer.valueOf(i), errorString);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showAuthWithBiometrics$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                onAuthenticationFailed.invoke();
            }
        }), new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showAuthWithBiometrics$4
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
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
                onBiometricChangedError.invoke(true);
            }
        }, R.string.verifyIdentity, R.string.unlockWithBiometrics, requireContext);
    }

    public static final void showUseBiometricPrompt(Fragment fragment, final Cipher cipher, boolean z, final Function1<? super BiometricPrompt.AuthenticationResult, Unit> onAuthenticationSucceeded, final Function2<? super Integer, ? super CharSequence, Unit> onAuthenticationError, final Function0<Unit> onAuthenticationFailed, final Function2<? super Boolean, ? super Cipher, Unit> onBiometricEnable) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(onAuthenticationSucceeded, "onAuthenticationSucceeded");
        Intrinsics.checkNotNullParameter(onAuthenticationError, "onAuthenticationError");
        Intrinsics.checkNotNullParameter(onAuthenticationFailed, "onAuthenticationFailed");
        Intrinsics.checkNotNullParameter(onBiometricEnable, "onBiometricEnable");
        BiometricPrompt createBiometricsPrompt = createBiometricsPrompt(fragment, new Function1<BiometricPrompt.AuthenticationResult, Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showUseBiometricPrompt$1
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BiometricPrompt.AuthenticationResult authenticationResult) {
                invoke2(authenticationResult);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2(BiometricPrompt.AuthenticationResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                onAuthenticationSucceeded.invoke(it);
                onBiometricEnable.invoke(true, cipher);
            }
        }, new Function2<Integer, CharSequence, Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showUseBiometricPrompt$2
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, CharSequence charSequence) {
                invoke(num.intValue(), charSequence);
                return Unit.INSTANCE;
            }

            public final void invoke(int i, CharSequence errorString) {
                Intrinsics.checkNotNullParameter(errorString, "errorString");
                onAuthenticationError.invoke(Integer.valueOf(i), errorString);
                onBiometricEnable.invoke(false, null);
            }
        }, new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showUseBiometricPrompt$3
            /* JADX INFO: Access modifiers changed from: package-private */
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                onAuthenticationFailed.invoke();
            }
        });
        BiometricPromtUtilsKt$showUseBiometricPrompt$4 biometricPromtUtilsKt$showUseBiometricPrompt$4 = new Function0<Unit>() { // from class: com.softlabs.bet20.architecture.core.view.dialogs.biometric.BiometricPromtUtilsKt$showUseBiometricPrompt$4
            /* renamed from: invoke  reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }
        };
        int i = z ? R.string.place_finger_biometrics_title : R.string.confirm_finger_print_title;
        int i2 = z ? R.string.system_biometrics_changed_sub : R.string.create_biometrics_login_sub;
        Context requireContext = fragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        showAuthWithBiometricsOrConfirm(null, cipher, createBiometricsPrompt, biometricPromtUtilsKt$showUseBiometricPrompt$4, i, i2, requireContext);
    }
}

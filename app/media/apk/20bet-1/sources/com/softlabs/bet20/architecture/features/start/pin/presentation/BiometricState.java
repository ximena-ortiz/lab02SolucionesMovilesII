package com.softlabs.bet20.architecture.features.start.pin.presentation;

import com.google.firebase.analytics.FirebaseAnalytics;
import javax.crypto.Cipher;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: PinViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004¢\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/presentation/BiometricState;", "", "()V", "OnBiometricEnable", "Lcom/softlabs/bet20/architecture/features/start/pin/presentation/BiometricState$OnBiometricEnable;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class BiometricState {
    public static final int $stable = 0;

    public /* synthetic */ BiometricState(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private BiometricState() {
    }

    /* compiled from: PinViewModel.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BI\u00128\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ;\u0010\u0010\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\bHÆ\u0003JQ\u0010\u0012\u001a\u00020\u00002:\b\u0002\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0013\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rRC\u0010\u0002\u001a4\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\b¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/softlabs/bet20/architecture/features/start/pin/presentation/BiometricState$OnBiometricEnable;", "Lcom/softlabs/bet20/architecture/features/start/pin/presentation/BiometricState;", "onBiometricEnable", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", FirebaseAnalytics.Param.SUCCESS, "Ljavax/crypto/Cipher;", "cipher", "", "(Lkotlin/jvm/functions/Function2;Ljavax/crypto/Cipher;)V", "getCipher", "()Ljavax/crypto/Cipher;", "getOnBiometricEnable", "()Lkotlin/jvm/functions/Function2;", "component1", "component2", "copy", "equals", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class OnBiometricEnable extends BiometricState {
        public static final int $stable = 8;
        private final Cipher cipher;
        private final Function2<Boolean, Cipher, Unit> onBiometricEnable;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ OnBiometricEnable copy$default(OnBiometricEnable onBiometricEnable, Function2 function2, Cipher cipher, int i, Object obj) {
            if ((i & 1) != 0) {
                function2 = onBiometricEnable.onBiometricEnable;
            }
            if ((i & 2) != 0) {
                cipher = onBiometricEnable.cipher;
            }
            return onBiometricEnable.copy(function2, cipher);
        }

        public final Function2<Boolean, Cipher, Unit> component1() {
            return this.onBiometricEnable;
        }

        public final Cipher component2() {
            return this.cipher;
        }

        public final OnBiometricEnable copy(Function2<? super Boolean, ? super Cipher, Unit> onBiometricEnable, Cipher cipher) {
            Intrinsics.checkNotNullParameter(onBiometricEnable, "onBiometricEnable");
            return new OnBiometricEnable(onBiometricEnable, cipher);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof OnBiometricEnable) {
                OnBiometricEnable onBiometricEnable = (OnBiometricEnable) obj;
                return Intrinsics.areEqual(this.onBiometricEnable, onBiometricEnable.onBiometricEnable) && Intrinsics.areEqual(this.cipher, onBiometricEnable.cipher);
            }
            return false;
        }

        public int hashCode() {
            int hashCode = this.onBiometricEnable.hashCode() * 31;
            Cipher cipher = this.cipher;
            return hashCode + (cipher == null ? 0 : cipher.hashCode());
        }

        public String toString() {
            Function2<Boolean, Cipher, Unit> function2 = this.onBiometricEnable;
            Cipher cipher = this.cipher;
            return "OnBiometricEnable(onBiometricEnable=" + function2 + ", cipher=" + cipher + ")";
        }

        public final Function2<Boolean, Cipher, Unit> getOnBiometricEnable() {
            return this.onBiometricEnable;
        }

        public final Cipher getCipher() {
            return this.cipher;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public OnBiometricEnable(Function2<? super Boolean, ? super Cipher, Unit> onBiometricEnable, Cipher cipher) {
            super(null);
            Intrinsics.checkNotNullParameter(onBiometricEnable, "onBiometricEnable");
            this.onBiometricEnable = onBiometricEnable;
            this.cipher = cipher;
        }
    }
}

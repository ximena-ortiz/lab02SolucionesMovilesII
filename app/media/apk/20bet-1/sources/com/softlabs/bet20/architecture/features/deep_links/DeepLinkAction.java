package com.softlabs.bet20.architecture.features.deep_links;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DeepLinkAction.kt */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, d2 = {"Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction;", "", "Nothing", "ReplaceCoupon", "Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction$Nothing;", "Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction$ReplaceCoupon;", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface DeepLinkAction {

    /* compiled from: DeepLinkAction.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction$ReplaceCoupon;", "Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction;", "code", "", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class ReplaceCoupon implements DeepLinkAction {
        public static final int $stable = 0;
        private final String code;

        public static /* synthetic */ ReplaceCoupon copy$default(ReplaceCoupon replaceCoupon, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = replaceCoupon.code;
            }
            return replaceCoupon.copy(str);
        }

        public final String component1() {
            return this.code;
        }

        public final ReplaceCoupon copy(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            return new ReplaceCoupon(code);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ReplaceCoupon) && Intrinsics.areEqual(this.code, ((ReplaceCoupon) obj).code);
        }

        public int hashCode() {
            return this.code.hashCode();
        }

        public String toString() {
            String str = this.code;
            return "ReplaceCoupon(code=" + str + ")";
        }

        public ReplaceCoupon(String code) {
            Intrinsics.checkNotNullParameter(code, "code");
            this.code = code;
        }

        public final String getCode() {
            return this.code;
        }
    }

    /* compiled from: DeepLinkAction.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0013\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÖ\u0003J\t\u0010\u0007\u001a\u00020\bHÖ\u0001J\t\u0010\t\u001a\u00020\nHÖ\u0001¨\u0006\u000b"}, d2 = {"Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction$Nothing;", "Lcom/softlabs/bet20/architecture/features/deep_links/DeepLinkAction;", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Nothing implements DeepLinkAction {
        public static final int $stable = 0;
        public static final Nothing INSTANCE = new Nothing();

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Nothing) {
                Nothing nothing = (Nothing) obj;
                return true;
            }
            return false;
        }

        public int hashCode() {
            return 518738941;
        }

        public String toString() {
            return "Nothing";
        }

        private Nothing() {
        }
    }
}

package com.softlabs.bet20.architecture.core.view.utils;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.MutableLiveData;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: ViewModelUtils.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u0001H\u0086\b\u001a2\u0010\u0000\u001a\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0004*\u0004\u0018\u0001H\u0003H\u00030\u00020\u0001\"\u0006\b\u0000\u0010\u0003\u0018\u00012\u0006\u0010\u0005\u001a\u0002H\u0003H\u0086\b¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"lazyLiveData", "Lkotlin/Lazy;", "Landroidx/lifecycle/MutableLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "kotlin.jvm.PlatformType", "defaultValue", "(Ljava/lang/Object;)Lkotlin/Lazy;", "app_bet20com_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ViewModelUtilsKt {
    public static final /* synthetic */ <T> Lazy<MutableLiveData<T>> lazyLiveData() {
        Intrinsics.needClassReification();
        return LazyKt.lazy(ViewModelUtilsKt$lazyLiveData$1.INSTANCE);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: MarkMethodsForInline
        java.lang.IndexOutOfBoundsException: Index: 0
        	at java.base/java.util.Collections$EmptyList.get(Collections.java:4587)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:104)
        	at jadx.core.dex.visitors.MarkMethodsForInline.isSyntheticAccessPattern(MarkMethodsForInline.java:117)
        	at jadx.core.dex.visitors.MarkMethodsForInline.inlineMth(MarkMethodsForInline.java:86)
        	at jadx.core.dex.visitors.MarkMethodsForInline.process(MarkMethodsForInline.java:53)
        	at jadx.core.dex.visitors.MarkMethodsForInline.visit(MarkMethodsForInline.java:37)
        */
    public static final /* synthetic */ <T> kotlin.Lazy<androidx.lifecycle.MutableLiveData<T>> lazyLiveData(final T r1) {
        /*
            kotlin.jvm.internal.Intrinsics.needClassReification()
            com.softlabs.bet20.architecture.core.view.utils.ViewModelUtilsKt$lazyLiveData$2 r0 = new com.softlabs.bet20.architecture.core.view.utils.ViewModelUtilsKt$lazyLiveData$2
            r0.<init>()
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.Lazy r1 = kotlin.LazyKt.lazy(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.softlabs.bet20.architecture.core.view.utils.ViewModelUtilsKt.lazyLiveData(java.lang.Object):kotlin.Lazy");
    }
}

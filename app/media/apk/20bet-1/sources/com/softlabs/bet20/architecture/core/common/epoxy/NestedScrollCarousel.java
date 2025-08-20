package com.softlabs.bet20.architecture.core.common.epoxy;

import android.content.Context;
import com.airbnb.epoxy.Carousel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: NestedScrollCarousel.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0007"}, d2 = {"Lcom/softlabs/bet20/architecture/core/common/epoxy/NestedScrollCarousel;", "Lcom/airbnb/epoxy/Carousel;", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "getSnapHelperFactory", "", "app_bet20com_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class NestedScrollCarousel extends Carousel {
    public static final int $stable = 0;

    /* renamed from: getSnapHelperFactory  reason: collision with other method in class */
    protected Void m6608getSnapHelperFactory() {
        return null;
    }

    @Override // com.airbnb.epoxy.Carousel
    public /* bridge */ /* synthetic */ Carousel.SnapHelperFactory getSnapHelperFactory() {
        return (Carousel.SnapHelperFactory) m6608getSnapHelperFactory();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NestedScrollCarousel(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setNestedScrollingEnabled(true);
    }
}

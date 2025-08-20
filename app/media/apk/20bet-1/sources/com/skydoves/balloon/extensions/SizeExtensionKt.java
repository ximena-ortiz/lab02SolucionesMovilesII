package com.skydoves.balloon.extensions;

import android.content.res.Resources;
import android.graphics.Point;
import kotlin.Metadata;
/* compiled from: SizeExtension.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\"\u0015\u0010\u0000\u001a\u00020\u00018À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u0019\u0010\u0004\u001a\u00020\u0005*\u00020\u00058À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\"\u0019\u0010\u0004\u001a\u00020\b*\u00020\b8À\u0002X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\t¨\u0006\n"}, d2 = {"displaySize", "Landroid/graphics/Point;", "getDisplaySize", "()Landroid/graphics/Point;", "dp", "", "getDp", "(F)F", "", "(I)I", "balloon_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SizeExtensionKt {
    public static final /* synthetic */ Point getDisplaySize() {
        return new Point(Resources.getSystem().getDisplayMetrics().widthPixels, Resources.getSystem().getDisplayMetrics().heightPixels);
    }
}

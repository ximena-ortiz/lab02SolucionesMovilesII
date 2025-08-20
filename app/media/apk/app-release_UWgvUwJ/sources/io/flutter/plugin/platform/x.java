package io.flutter.plugin.platform;

import W1.C0157i;
import android.app.Activity;
import android.hardware.display.VirtualDisplay;
import w0.C0821f;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: i  reason: collision with root package name */
    public static final u f5120i = new VirtualDisplay.Callback();

    /* renamed from: a  reason: collision with root package name */
    public SingleViewPresentation f5121a;

    /* renamed from: b  reason: collision with root package name */
    public final Activity f5122b;

    /* renamed from: c  reason: collision with root package name */
    public final a f5123c;
    public final int d;

    /* renamed from: e  reason: collision with root package name */
    public final int f5124e;

    /* renamed from: f  reason: collision with root package name */
    public final h f5125f;

    /* renamed from: g  reason: collision with root package name */
    public final k f5126g;

    /* renamed from: h  reason: collision with root package name */
    public VirtualDisplay f5127h;

    public x(Activity activity, a aVar, VirtualDisplay virtualDisplay, C0157i c0157i, h hVar, k kVar, int i3) {
        this.f5122b = activity;
        this.f5123c = aVar;
        this.f5125f = hVar;
        this.f5126g = kVar;
        this.f5124e = i3;
        this.f5127h = virtualDisplay;
        this.d = activity.getResources().getDisplayMetrics().densityDpi;
        SingleViewPresentation singleViewPresentation = new SingleViewPresentation(activity, this.f5127h.getDisplay(), c0157i, aVar, i3, kVar);
        this.f5121a = singleViewPresentation;
        singleViewPresentation.show();
    }

    public final C0821f a() {
        SingleViewPresentation singleViewPresentation = this.f5121a;
        if (singleViewPresentation == null) {
            return null;
        }
        return ((C0157i) singleViewPresentation.getView()).f2060g;
    }
}

package io.flutter.plugin.platform;

import Y0.RunnableC0184k;
import android.view.View;
/* loaded from: classes.dex */
public final class e implements View.OnSystemUiVisibilityChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ View f5062a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f5063b;

    public e(f fVar, View view) {
        this.f5063b = fVar;
        this.f5062a = view;
    }

    @Override // android.view.View.OnSystemUiVisibilityChangeListener
    public final void onSystemUiVisibilityChange(int i3) {
        this.f5062a.post(new RunnableC0184k(this, i3, 1));
    }
}

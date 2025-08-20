package o0;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.View;
/* renamed from: o0.d  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class View$OnClickListenerC0692d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f5535a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f5536b;

    public View$OnClickListenerC0692d(Context context, Intent intent) {
        this.f5535a = context;
        this.f5536b = intent;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            this.f5535a.startActivity(this.f5536b);
        } catch (ActivityNotFoundException e3) {
            Log.e("DeferredLifecycleHelper", "Failed to start resolution intent", e3);
        }
    }
}

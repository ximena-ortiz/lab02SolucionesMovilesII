package com.google.android.gms.common.internal;

import android.content.ActivityNotFoundException;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.InterfaceC0426m;
/* loaded from: classes.dex */
public final class y implements DialogInterface.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f4165a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f4166b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Object f4167c;

    public /* synthetic */ y(Intent intent, Object obj, int i3) {
        this.f4165a = i3;
        this.f4166b = intent;
        this.f4167c = obj;
    }

    public final void a() {
        switch (this.f4165a) {
            case 0:
                Intent intent = this.f4166b;
                if (intent != null) {
                    ((GoogleApiActivity) this.f4167c).startActivityForResult(intent, 2);
                    return;
                }
                return;
            default:
                Intent intent2 = this.f4166b;
                if (intent2 != null) {
                    ((InterfaceC0426m) this.f4167c).f(2, intent2);
                    return;
                }
                return;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i3) {
        try {
            a();
        } catch (ActivityNotFoundException e3) {
            String str = "Failed to start resolution intent.";
            if (true == Build.FINGERPRINT.contains("generic")) {
                str = "Failed to start resolution intent. This may occur when resolving Google Play services connection issues on emulators with Google APIs but not Google Play Store.";
            }
            Log.e("DialogRedirect", str, e3);
        } finally {
            dialogInterface.dismiss();
        }
    }
}

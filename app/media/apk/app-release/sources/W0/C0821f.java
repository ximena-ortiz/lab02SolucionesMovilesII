package w0;

import android.content.Context;
import android.os.Bundle;
import android.os.StrictMode;
import android.widget.FrameLayout;
import com.google.android.gms.maps.GoogleMapOptions;
import o0.C0691c;
/* renamed from: w0.f  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0821f extends FrameLayout {

    /* renamed from: a  reason: collision with root package name */
    public final C0825j f5915a;

    public C0821f(Context context, GoogleMapOptions googleMapOptions) {
        super(context);
        this.f5915a = new C0825j(this, context, googleMapOptions);
        setClickable(true);
    }

    public final void a(Bundle bundle) {
        C0825j c0825j = this.f5915a;
        StrictMode.ThreadPolicy threadPolicy = StrictMode.getThreadPolicy();
        StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(threadPolicy).permitAll().build());
        try {
            c0825j.getClass();
            c0825j.b(bundle, new C0691c(c0825j, bundle));
            if (c0825j.f5928a == null) {
                C0825j.a(this);
            }
        } finally {
            StrictMode.setThreadPolicy(threadPolicy);
        }
    }
}

package d0;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import c0.C0375b;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.internal.SignInConfiguration;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.AbstractC0450l;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.internal.p001authapi.zba;
import com.google.android.gms.internal.p001authapi.zbbj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes.dex */
public final class f extends AbstractC0450l {

    /* renamed from: a  reason: collision with root package name */
    public final GoogleSignInOptions f4620a;

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, c0.b] */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, c0.b] */
    public f(Context context, Looper looper, C0447i c0447i, GoogleSignInOptions googleSignInOptions, com.google.android.gms.common.api.m mVar, n nVar) {
        super(context, looper, 91, c0447i, mVar, nVar);
        C0375b c0375b;
        if (googleSignInOptions != null) {
            ?? obj = new Object();
            obj.f3670a = new HashSet();
            obj.f3676h = new HashMap();
            obj.f3670a = new HashSet(googleSignInOptions.f3904b);
            obj.f3671b = googleSignInOptions.f3906e;
            obj.f3672c = googleSignInOptions.f3907f;
            obj.d = googleSignInOptions.d;
            obj.f3673e = googleSignInOptions.f3908i;
            obj.f3674f = googleSignInOptions.f3905c;
            obj.f3675g = googleSignInOptions.f3909j;
            obj.f3676h = GoogleSignInOptions.i(googleSignInOptions.f3910k);
            obj.f3677i = googleSignInOptions.f3911l;
            c0375b = obj;
        } else {
            ?? obj2 = new Object();
            obj2.f3670a = new HashSet();
            obj2.f3676h = new HashMap();
            c0375b = obj2;
        }
        c0375b.f3677i = zbbj.zba();
        Set<Scope> set = c0447i.f4113b;
        if (!set.isEmpty()) {
            for (Scope scope : set) {
                HashSet hashSet = c0375b.f3670a;
                hashSet.add(scope);
                hashSet.addAll(Arrays.asList(new Scope[0]));
            }
        }
        Scope scope2 = GoogleSignInOptions.f3901p;
        HashSet hashSet2 = c0375b.f3670a;
        if (hashSet2.contains(scope2)) {
            Scope scope3 = GoogleSignInOptions.f3900o;
            if (hashSet2.contains(scope3)) {
                hashSet2.remove(scope3);
            }
        }
        if (c0375b.d && (c0375b.f3674f == null || !hashSet2.isEmpty())) {
            c0375b.f3670a.add(GoogleSignInOptions.f3899n);
        }
        this.f4620a = new GoogleSignInOptions(3, new ArrayList(hashSet2), c0375b.f3674f, c0375b.d, c0375b.f3671b, c0375b.f3672c, c0375b.f3673e, c0375b.f3675g, c0375b.f3676h, c0375b.f3677i);
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.auth.api.signin.internal.ISignInService");
        if (queryLocalInterface instanceof l) {
            return (l) queryLocalInterface;
        }
        return new zba(iBinder, "com.google.android.gms.auth.api.signin.internal.ISignInService");
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f, com.google.android.gms.common.api.g
    public final int getMinApkVersion() {
        return 12451000;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getServiceDescriptor() {
        return "com.google.android.gms.auth.api.signin.internal.ISignInService";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final Intent getSignInIntent() {
        Context context = getContext();
        i.f4624a.a("getSignInIntent()", new Object[0]);
        SignInConfiguration signInConfiguration = new SignInConfiguration(context.getPackageName(), this.f4620a);
        Intent intent = new Intent("com.google.android.gms.auth.GOOGLE_SIGN_IN");
        intent.setPackage(context.getPackageName());
        intent.setClass(context, SignInHubActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("config", signInConfiguration);
        intent.putExtra("config", bundle);
        return intent;
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final String getStartServiceAction() {
        return "com.google.android.gms.auth.api.signin.service.START";
    }

    @Override // com.google.android.gms.common.internal.AbstractC0444f
    public final boolean providesSignIn() {
        return true;
    }
}

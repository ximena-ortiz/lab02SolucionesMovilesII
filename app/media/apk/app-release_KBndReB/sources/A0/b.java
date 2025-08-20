package A0;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.d;
import com.google.android.gms.common.api.g;
import com.google.android.gms.common.api.internal.InterfaceC0421h;
import com.google.android.gms.common.api.internal.r;
import com.google.android.gms.common.api.m;
import com.google.android.gms.common.api.n;
import com.google.android.gms.common.internal.C0447i;
import com.google.android.gms.common.internal.w;
import com.google.android.gms.internal.auth.zzam;
import com.google.android.gms.internal.auth.zzbe;
import com.google.android.gms.internal.p000authapiphone.zzw;
import com.google.android.gms.internal.p001authapi.zbo;
import d0.f;
import g0.C0567c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes.dex */
public final class b extends com.google.android.gms.common.api.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3a;

    @Override // com.google.android.gms.common.api.a
    public g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, m mVar, n nVar) {
        switch (this.f3a) {
            case 0:
                a aVar = (a) obj;
                c0447i.getClass();
                Integer num = c0447i.f4117g;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new B0.a(context, looper, c0447i, bundle, mVar, nVar);
            case 1:
                obj.getClass();
                throw new ClassCastException();
            case 2:
                d dVar = (d) obj;
                return new zzam(context, looper, c0447i, mVar, nVar);
            case 3:
                return new zbo(context, looper, c0447i, (W.a) obj, mVar, nVar);
            case 4:
                return new f(context, looper, c0447i, (GoogleSignInOptions) obj, mVar, nVar);
            default:
                return super.buildClient(context, looper, c0447i, obj, mVar, nVar);
        }
    }

    @Override // com.google.android.gms.common.api.f
    public List getImpliedScopes(Object obj) {
        switch (this.f3a) {
            case 4:
                GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
                if (googleSignInOptions == null) {
                    return Collections.emptyList();
                }
                return new ArrayList(googleSignInOptions.f3904b);
            default:
                return super.getImpliedScopes(obj);
        }
    }

    @Override // com.google.android.gms.common.api.a
    public /* synthetic */ g buildClient(Context context, Looper looper, C0447i c0447i, Object obj, InterfaceC0421h interfaceC0421h, r rVar) {
        switch (this.f3a) {
            case 5:
                return new zzbe(context, looper, c0447i, (W.d) obj, interfaceC0421h, rVar);
            case 6:
                d dVar = (d) obj;
                return new zzw(context, looper, c0447i, interfaceC0421h, rVar);
            case 7:
                return new C0567c(context, looper, c0447i, (w) obj, interfaceC0421h, rVar);
            default:
                return super.buildClient(context, looper, c0447i, obj, interfaceC0421h, rVar);
        }
    }
}

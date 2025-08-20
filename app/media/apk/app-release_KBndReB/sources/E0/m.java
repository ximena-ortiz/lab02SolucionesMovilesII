package e0;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.D;
import com.google.android.gms.common.internal.F;
import com.google.android.gms.internal.common.zzb;
import com.google.android.gms.internal.common.zzc;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import o0.BinderC0690b;
/* loaded from: classes.dex */
public abstract class m extends zzb implements D {

    /* renamed from: a  reason: collision with root package name */
    public final int f4767a;

    public m(byte[] bArr) {
        super("com.google.android.gms.common.internal.ICertData");
        boolean z3;
        if (bArr.length == 25) {
            z3 = true;
        } else {
            z3 = false;
        }
        F.c(z3);
        this.f4767a = Arrays.hashCode(bArr);
    }

    public static byte[] a(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e3) {
            throw new AssertionError(e3);
        }
    }

    public abstract byte[] b();

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof D)) {
            try {
                D d = (D) obj;
                if (((m) d).f4767a != this.f4767a) {
                    return false;
                }
                return Arrays.equals(b(), (byte[]) BinderC0690b.b(new BinderC0690b(((m) d).b())));
            } catch (RemoteException e3) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e3);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4767a;
    }

    @Override // com.google.android.gms.internal.common.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        if (i3 != 1) {
            if (i3 != 2) {
                return false;
            }
            parcel2.writeNoException();
            parcel2.writeInt(this.f4767a);
        } else {
            BinderC0690b binderC0690b = new BinderC0690b(b());
            parcel2.writeNoException();
            zzc.zze(parcel2, binderC0690b);
        }
        return true;
    }
}

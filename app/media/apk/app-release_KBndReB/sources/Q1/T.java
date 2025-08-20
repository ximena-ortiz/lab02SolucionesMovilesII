package Q1;

import C1.AbstractActivityC0042e;
import N0.C0077i;
import android.app.Activity;
import com.google.firebase.auth.FirebaseAuth;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
/* loaded from: classes.dex */
public final class T implements M1.h {

    /* renamed from: k  reason: collision with root package name */
    public static final HashMap f1391k = new HashMap();

    /* renamed from: a  reason: collision with root package name */
    public final AtomicReference f1392a;

    /* renamed from: b  reason: collision with root package name */
    public final FirebaseAuth f1393b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1394c;
    public final M0.z d;

    /* renamed from: e  reason: collision with root package name */
    public final int f1395e;

    /* renamed from: f  reason: collision with root package name */
    public final J0.i f1396f;

    /* renamed from: g  reason: collision with root package name */
    public final C0077i f1397g;

    /* renamed from: h  reason: collision with root package name */
    public final String f1398h;

    /* renamed from: i  reason: collision with root package name */
    public final Integer f1399i;

    /* renamed from: j  reason: collision with root package name */
    public M1.g f1400j;

    public T(AbstractActivityC0042e abstractActivityC0042e, C0096m c0096m, P p3, C0077i c0077i, M0.z zVar, J0.i iVar) {
        AtomicReference atomicReference = new AtomicReference(null);
        this.f1392a = atomicReference;
        atomicReference.set(abstractActivityC0042e);
        this.f1397g = c0077i;
        this.d = zVar;
        this.f1393b = C0087d.a(c0096m);
        this.f1394c = p3.f1382a;
        long longValue = p3.f1383b.longValue();
        int i3 = (int) longValue;
        if (longValue == i3) {
            this.f1395e = i3;
            String str = p3.d;
            if (str != null) {
                this.f1398h = str;
            }
            Long l3 = p3.f1384c;
            if (l3 != null) {
                long longValue2 = l3.longValue();
                int i4 = (int) longValue2;
                if (longValue2 == i4) {
                    this.f1399i = Integer.valueOf(i4);
                } else {
                    throw new ArithmeticException();
                }
            }
            this.f1396f = iVar;
            return;
        }
        throw new ArithmeticException();
    }

    @Override // M1.h
    public final void a(M1.g gVar) {
        String str;
        C0077i c0077i;
        M0.z zVar;
        M0.w wVar;
        boolean z3;
        M0.w wVar2;
        this.f1400j = gVar;
        S s2 = new S(this);
        String str2 = this.f1398h;
        String str3 = this.f1394c;
        FirebaseAuth firebaseAuth = this.f1393b;
        if (str2 != null) {
            F.e eVar = firebaseAuth.f4358g;
            eVar.f555c = str3;
            eVar.d = str2;
        }
        com.google.android.gms.common.internal.F.h(firebaseAuth);
        Activity activity = (Activity) this.f1392a.get();
        if (str3 != null) {
            str = str3;
        } else {
            str = null;
        }
        C0077i c0077i2 = this.f1397g;
        if (c0077i2 != null) {
            c0077i = c0077i2;
        } else {
            c0077i = null;
        }
        M0.z zVar2 = this.d;
        if (zVar2 != null) {
            zVar = zVar2;
        } else {
            zVar = null;
        }
        long convert = TimeUnit.SECONDS.convert(this.f1395e, TimeUnit.MILLISECONDS);
        Long valueOf = Long.valueOf(convert);
        Integer num = this.f1399i;
        if (num != null && (wVar2 = (M0.w) f1391k.get(num)) != null) {
            wVar = wVar2;
        } else {
            wVar = null;
        }
        if (convert >= 0 && convert <= 120) {
            boolean z4 = false;
            if (c0077i == null) {
                com.google.android.gms.common.internal.F.f(str, "The given phoneNumber is empty. Please set a non-empty phone number with #setPhoneNumber()");
                if (zVar == null) {
                    z4 = true;
                }
                com.google.android.gms.common.internal.F.a("A phoneMultiFactorInfo must be set for second factor sign-in.", z4);
            } else if (c0077i.f1162a != null) {
                com.google.android.gms.common.internal.F.e(str);
                if (zVar == null) {
                    z4 = true;
                }
                com.google.android.gms.common.internal.F.a("Invalid MultiFactorSession - use the getSession method in MultiFactorResolver to get a valid sign-in session.", z4);
            } else {
                if (zVar != null) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                com.google.android.gms.common.internal.F.a("A phoneMultiFactorInfo must be set for second factor sign-in.", z3);
                if (str == null) {
                    z4 = true;
                }
                com.google.android.gms.common.internal.F.a("A phone number must not be set for MFA sign-in. A PhoneMultiFactorInfo should be set instead.", z4);
            }
            FirebaseAuth.k(new M0.v(firebaseAuth, valueOf, s2, firebaseAuth.f4351A, str, activity, wVar, c0077i, zVar));
            return;
        }
        throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
    }

    @Override // M1.h
    public final void b() {
        this.f1400j = null;
        this.f1392a.set(null);
    }
}

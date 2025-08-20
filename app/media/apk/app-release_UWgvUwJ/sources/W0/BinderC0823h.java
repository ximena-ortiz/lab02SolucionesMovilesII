package w0;

import W1.r;
import android.graphics.Bitmap;
import android.os.Parcel;
import com.google.android.gms.internal.maps.zzac;
import com.google.android.gms.internal.maps.zzad;
import com.google.android.gms.internal.maps.zzb;
import com.google.android.gms.internal.maps.zzc;
import o0.BinderC0690b;
import o0.InterfaceC0689a;
import s1.C0739a;
import y0.C0881n;
/* renamed from: w0.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class BinderC0823h extends zzb {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f5924a = 5;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f5925b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(R1.d dVar) {
        super("com.google.android.gms.maps.internal.ISnapshotReadyCallback");
        this.f5925b = dVar;
    }

    @Override // com.google.android.gms.internal.maps.zzb
    public final boolean zza(int i3, Parcel parcel, Parcel parcel2, int i4) {
        switch (this.f5924a) {
            case 0:
                if (i3 == 1) {
                    zzad zzb = zzac.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    boolean B3 = ((InterfaceC0819d) this.f5925b).B(new C0881n(zzb));
                    parcel2.writeNoException();
                    parcel2.writeInt(B3 ? 1 : 0);
                    return true;
                }
                return false;
            case 1:
                InterfaceC0820e interfaceC0820e = (InterfaceC0820e) this.f5925b;
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            return false;
                        }
                        zzad zzb2 = zzac.zzb(parcel.readStrongBinder());
                        zzc.zzc(parcel);
                        interfaceC0820e.w(new C0881n(zzb2));
                    } else {
                        zzad zzb3 = zzac.zzb(parcel.readStrongBinder());
                        zzc.zzc(parcel);
                        interfaceC0820e.E(new C0881n(zzb3));
                    }
                } else {
                    zzad zzb4 = zzac.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    interfaceC0820e.v(new C0881n(zzb4));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                if (i3 == 1) {
                    zzad zzb5 = zzac.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    ((InterfaceC0817b) this.f5925b).b(new C0881n(zzb5));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 3:
                if (i3 == 1) {
                    zzad zzb6 = zzac.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    ((InterfaceC0818c) this.f5925b).a(new C0881n(zzb6));
                    parcel2.writeNoException();
                    return true;
                }
                return false;
            case 4:
                r rVar = (r) this.f5925b;
                if (i3 != 1) {
                    if (i3 != 2) {
                        return false;
                    }
                    zzad zzb7 = zzac.zzb(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    C0739a c0739a = (C0739a) rVar.f2155b.get(new C0881n(zzb7));
                    BinderC0690b binderC0690b = new BinderC0690b(null);
                    parcel2.writeNoException();
                    zzc.zze(parcel2, binderC0690b);
                    return true;
                }
                zzad zzb8 = zzac.zzb(parcel.readStrongBinder());
                zzc.zzc(parcel);
                C0739a c0739a2 = (C0739a) rVar.f2155b.get(new C0881n(zzb8));
                BinderC0690b binderC0690b2 = new BinderC0690b(null);
                parcel2.writeNoException();
                zzc.zze(parcel2, binderC0690b2);
                return true;
            default:
                R1.d dVar = (R1.d) this.f5925b;
                if (i3 != 1) {
                    if (i3 != 2) {
                        return false;
                    }
                    InterfaceC0689a a3 = BinderC0690b.a(parcel.readStrongBinder());
                    zzc.zzc(parcel);
                    dVar.f((Bitmap) BinderC0690b.b(a3));
                } else {
                    zzc.zzc(parcel);
                    dVar.f((Bitmap) zzc.zza(parcel, Bitmap.CREATOR));
                }
                parcel2.writeNoException();
                return true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(r rVar) {
        super("com.google.android.gms.maps.internal.IInfoWindowAdapter");
        this.f5925b = rVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(InterfaceC0817b interfaceC0817b) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowClickListener");
        this.f5925b = interfaceC0817b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(InterfaceC0818c interfaceC0818c) {
        super("com.google.android.gms.maps.internal.IOnInfoWindowLongClickListener");
        this.f5925b = interfaceC0818c;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(InterfaceC0819d interfaceC0819d) {
        super("com.google.android.gms.maps.internal.IOnMarkerClickListener");
        this.f5925b = interfaceC0819d;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0823h(InterfaceC0820e interfaceC0820e) {
        super("com.google.android.gms.maps.internal.IOnMarkerDragListener");
        this.f5925b = interfaceC0820e;
    }
}

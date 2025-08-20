package l;

import android.app.Notification;
import android.os.Parcel;
import b.C0339a;
import b.InterfaceC0341c;
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a  reason: collision with root package name */
    public final String f5389a;

    /* renamed from: b  reason: collision with root package name */
    public final Notification f5390b;

    public x(String str, Notification notification) {
        this.f5389a = str;
        this.f5390b = notification;
    }

    public final void a(InterfaceC0341c interfaceC0341c) {
        String str = this.f5389a;
        C0339a c0339a = (C0339a) interfaceC0341c;
        c0339a.getClass();
        Parcel obtain = Parcel.obtain();
        try {
            obtain.writeInterfaceToken(InterfaceC0341c.f3439g);
            obtain.writeString(str);
            obtain.writeInt(75418);
            obtain.writeString(null);
            Notification notification = this.f5390b;
            obtain.writeInt(1);
            notification.writeToParcel(obtain, 0);
            c0339a.f3437a.transact(1, obtain, null, 1);
        } finally {
            obtain.recycle();
        }
    }

    public final String toString() {
        return W0.z.h(new StringBuilder("NotifyTask[packageName:"), this.f5389a, ", id:75418, tag:null]");
    }
}

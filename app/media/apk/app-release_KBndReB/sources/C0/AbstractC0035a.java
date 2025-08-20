package C0;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* renamed from: C0.a  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0035a implements IInterface {

    /* renamed from: a  reason: collision with root package name */
    public final IBinder f204a;

    /* renamed from: b  reason: collision with root package name */
    public final String f205b;

    public AbstractC0035a(IBinder iBinder, String str) {
        this.f204a = iBinder;
        this.f205b = str;
    }

    public final void a(int i3, Parcel parcel) {
        try {
            this.f204a.transact(i3, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f204a;
    }
}

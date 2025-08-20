package e;

import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.i;
/* renamed from: e.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0536e implements Parcelable {
    public static final Parcelable.Creator<C0536e> CREATOR = new d0.c(3);

    /* renamed from: a  reason: collision with root package name */
    public final IntentSender f4736a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f4737b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4738c;
    public final int d;

    public C0536e(IntentSender intentSender, Intent intent, int i3, int i4) {
        this.f4736a = intentSender;
        this.f4737b = intent;
        this.f4738c = i3;
        this.d = i4;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i3) {
        i.e(dest, "dest");
        dest.writeParcelable(this.f4736a, i3);
        dest.writeParcelable(this.f4737b, i3);
        dest.writeInt(this.f4738c);
        dest.writeInt(this.d);
    }
}

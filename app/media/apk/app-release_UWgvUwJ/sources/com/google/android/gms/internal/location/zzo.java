package com.google.android.gms.internal.location;

import android.app.PendingIntent;
import android.location.Location;
import android.os.IInterface;
import com.google.android.gms.common.api.internal.InterfaceC0424k;
import com.google.android.gms.common.internal.InterfaceC0454p;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationRequest;
import v0.C0807c;
import v0.C0808d;
import v0.C0811g;
import v0.C0812h;
import v0.l;
import v0.p;
import v0.s;
/* loaded from: classes.dex */
public interface zzo extends IInterface {
    @Deprecated
    Location zzd();

    @Deprecated
    InterfaceC0454p zze(C0808d c0808d, zzq zzqVar);

    @Deprecated
    LocationAvailability zzf(String str);

    void zzg(C0811g c0811g, PendingIntent pendingIntent, zzm zzmVar);

    void zzh(l lVar, zzs zzsVar, String str);

    void zzi(zzk zzkVar);

    @Deprecated
    void zzj(C0812h c0812h, zzq zzqVar);

    void zzk(zzdb zzdbVar, LocationRequest locationRequest, InterfaceC0424k interfaceC0424k);

    void zzl(PendingIntent pendingIntent, InterfaceC0424k interfaceC0424k);

    void zzm(PendingIntent pendingIntent);

    void zzn(PendingIntent pendingIntent, zzm zzmVar, String str);

    void zzo(String[] strArr, zzm zzmVar, String str);

    void zzp(PendingIntent pendingIntent, InterfaceC0424k interfaceC0424k);

    void zzq(C0807c c0807c, PendingIntent pendingIntent, InterfaceC0424k interfaceC0424k);

    void zzr(long j3, boolean z3, PendingIntent pendingIntent);

    void zzs(s sVar, PendingIntent pendingIntent, InterfaceC0424k interfaceC0424k);

    void zzt(PendingIntent pendingIntent, p pVar, InterfaceC0424k interfaceC0424k);

    @Deprecated
    void zzu(Location location);

    void zzv(Location location, InterfaceC0424k interfaceC0424k);

    @Deprecated
    void zzw(boolean z3);

    void zzx(boolean z3, InterfaceC0424k interfaceC0424k);

    void zzy(zzdb zzdbVar, InterfaceC0424k interfaceC0424k);

    @Deprecated
    void zzz(zzdf zzdfVar);
}

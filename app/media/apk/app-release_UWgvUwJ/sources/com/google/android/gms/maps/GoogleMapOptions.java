package com.google.android.gms.maps;

import W1.C0173z;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLngBounds;
import f0.AbstractC0557a;
import p0.AbstractC0708h;
import u0.i;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public final class GoogleMapOptions extends AbstractC0557a implements ReflectedParcelable {
    public static final Parcelable.Creator<GoogleMapOptions> CREATOR = new i(17);

    /* renamed from: a  reason: collision with root package name */
    public Boolean f4205a;

    /* renamed from: b  reason: collision with root package name */
    public Boolean f4206b;
    public CameraPosition d;

    /* renamed from: e  reason: collision with root package name */
    public Boolean f4208e;

    /* renamed from: f  reason: collision with root package name */
    public Boolean f4209f;

    /* renamed from: i  reason: collision with root package name */
    public Boolean f4210i;

    /* renamed from: j  reason: collision with root package name */
    public Boolean f4211j;

    /* renamed from: k  reason: collision with root package name */
    public Boolean f4212k;

    /* renamed from: l  reason: collision with root package name */
    public Boolean f4213l;

    /* renamed from: m  reason: collision with root package name */
    public Boolean f4214m;

    /* renamed from: n  reason: collision with root package name */
    public Boolean f4215n;

    /* renamed from: o  reason: collision with root package name */
    public Boolean f4216o;

    /* renamed from: s  reason: collision with root package name */
    public Boolean f4220s;

    /* renamed from: c  reason: collision with root package name */
    public int f4207c = -1;

    /* renamed from: p  reason: collision with root package name */
    public Float f4217p = null;

    /* renamed from: q  reason: collision with root package name */
    public Float f4218q = null;

    /* renamed from: r  reason: collision with root package name */
    public LatLngBounds f4219r = null;

    /* renamed from: t  reason: collision with root package name */
    public Integer f4221t = null;
    public String u = null;

    static {
        Color.argb(255, 236, 233, 225);
    }

    public final String toString() {
        C0173z c0173z = new C0173z(this);
        c0173z.g(Integer.valueOf(this.f4207c), "MapType");
        c0173z.g(this.f4214m, "LiteMode");
        c0173z.g(this.d, "Camera");
        c0173z.g(this.f4209f, "CompassEnabled");
        c0173z.g(this.f4208e, "ZoomControlsEnabled");
        c0173z.g(this.f4210i, "ScrollGesturesEnabled");
        c0173z.g(this.f4211j, "ZoomGesturesEnabled");
        c0173z.g(this.f4212k, "TiltGesturesEnabled");
        c0173z.g(this.f4213l, "RotateGesturesEnabled");
        c0173z.g(this.f4220s, "ScrollGesturesEnabledDuringRotateOrZoom");
        c0173z.g(this.f4215n, "MapToolbarEnabled");
        c0173z.g(this.f4216o, "AmbientEnabled");
        c0173z.g(this.f4217p, "MinZoomPreference");
        c0173z.g(this.f4218q, "MaxZoomPreference");
        c0173z.g(this.f4221t, "BackgroundColor");
        c0173z.g(this.f4219r, "LatLngBoundsForCameraTarget");
        c0173z.g(this.f4205a, "ZOrderOnTop");
        c0173z.g(this.f4206b, "UseViewLifecycleInFragment");
        return c0173z.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        byte g02 = AbstractC0708h.g0(this.f4205a);
        AbstractC0822g.N(parcel, 2, 4);
        parcel.writeInt(g02);
        byte g03 = AbstractC0708h.g0(this.f4206b);
        AbstractC0822g.N(parcel, 3, 4);
        parcel.writeInt(g03);
        int i4 = this.f4207c;
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(i4);
        AbstractC0822g.B(parcel, 5, this.d, i3, false);
        byte g04 = AbstractC0708h.g0(this.f4208e);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(g04);
        byte g05 = AbstractC0708h.g0(this.f4209f);
        AbstractC0822g.N(parcel, 7, 4);
        parcel.writeInt(g05);
        byte g06 = AbstractC0708h.g0(this.f4210i);
        AbstractC0822g.N(parcel, 8, 4);
        parcel.writeInt(g06);
        byte g07 = AbstractC0708h.g0(this.f4211j);
        AbstractC0822g.N(parcel, 9, 4);
        parcel.writeInt(g07);
        byte g08 = AbstractC0708h.g0(this.f4212k);
        AbstractC0822g.N(parcel, 10, 4);
        parcel.writeInt(g08);
        byte g09 = AbstractC0708h.g0(this.f4213l);
        AbstractC0822g.N(parcel, 11, 4);
        parcel.writeInt(g09);
        byte g010 = AbstractC0708h.g0(this.f4214m);
        AbstractC0822g.N(parcel, 12, 4);
        parcel.writeInt(g010);
        byte g011 = AbstractC0708h.g0(this.f4215n);
        AbstractC0822g.N(parcel, 14, 4);
        parcel.writeInt(g011);
        byte g012 = AbstractC0708h.g0(this.f4216o);
        AbstractC0822g.N(parcel, 15, 4);
        parcel.writeInt(g012);
        AbstractC0822g.v(parcel, 16, this.f4217p);
        AbstractC0822g.v(parcel, 17, this.f4218q);
        AbstractC0822g.B(parcel, 18, this.f4219r, i3, false);
        byte g013 = AbstractC0708h.g0(this.f4220s);
        AbstractC0822g.N(parcel, 19, 4);
        parcel.writeInt(g013);
        AbstractC0822g.z(parcel, 20, this.f4221t);
        AbstractC0822g.C(parcel, 21, this.u, false);
        AbstractC0822g.L(H2, parcel);
    }
}

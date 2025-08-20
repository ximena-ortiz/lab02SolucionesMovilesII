package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import c0.C0376c;
import c0.C0377d;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.e;
import com.google.android.gms.common.internal.ReflectedParcelable;
import d0.a;
import f0.AbstractC0557a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import w0.AbstractC0822g;
/* loaded from: classes.dex */
public class GoogleSignInOptions extends AbstractC0557a implements e, ReflectedParcelable {
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: m  reason: collision with root package name */
    public static final GoogleSignInOptions f3898m;

    /* renamed from: n  reason: collision with root package name */
    public static final Scope f3899n;

    /* renamed from: o  reason: collision with root package name */
    public static final Scope f3900o;

    /* renamed from: p  reason: collision with root package name */
    public static final Scope f3901p;

    /* renamed from: q  reason: collision with root package name */
    public static final C0376c f3902q;

    /* renamed from: a  reason: collision with root package name */
    public final int f3903a;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f3904b;

    /* renamed from: c  reason: collision with root package name */
    public final Account f3905c;
    public final boolean d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3906e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f3907f;

    /* renamed from: i  reason: collision with root package name */
    public final String f3908i;

    /* renamed from: j  reason: collision with root package name */
    public final String f3909j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f3910k;

    /* renamed from: l  reason: collision with root package name */
    public final String f3911l;

    static {
        Scope scope = new Scope(1, "profile");
        new Scope(1, "email");
        Scope scope2 = new Scope(1, "openid");
        f3899n = scope2;
        Scope scope3 = new Scope(1, "https://www.googleapis.com/auth/games_lite");
        f3900o = scope3;
        f3901p = new Scope(1, "https://www.googleapis.com/auth/games");
        HashSet hashSet = new HashSet();
        HashMap hashMap = new HashMap();
        hashSet.add(scope2);
        hashSet.add(scope);
        if (hashSet.contains(f3901p)) {
            Scope scope4 = f3900o;
            if (hashSet.contains(scope4)) {
                hashSet.remove(scope4);
            }
        }
        f3898m = new GoogleSignInOptions(3, new ArrayList(hashSet), null, false, false, false, null, null, hashMap, null);
        HashSet hashSet2 = new HashSet();
        HashMap hashMap2 = new HashMap();
        hashSet2.add(scope3);
        hashSet2.addAll(Arrays.asList(new Scope[0]));
        if (hashSet2.contains(f3901p)) {
            Scope scope5 = f3900o;
            if (hashSet2.contains(scope5)) {
                hashSet2.remove(scope5);
            }
        }
        new GoogleSignInOptions(3, new ArrayList(hashSet2), null, false, false, false, null, null, hashMap2, null);
        CREATOR = new C0377d(1);
        f3902q = new C0376c(1);
    }

    public GoogleSignInOptions(int i3, ArrayList arrayList, Account account, boolean z3, boolean z4, boolean z5, String str, String str2, HashMap hashMap, String str3) {
        this.f3903a = i3;
        this.f3904b = arrayList;
        this.f3905c = account;
        this.d = z3;
        this.f3906e = z4;
        this.f3907f = z5;
        this.f3908i = str;
        this.f3909j = str2;
        this.f3910k = new ArrayList(hashMap.values());
        this.f3911l = str3;
    }

    public static GoogleSignInOptions h(String str) {
        String str2;
        Account account;
        String str3;
        String str4 = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i3 = 0; i3 < length; i3++) {
            hashSet.add(new Scope(1, jSONArray.getString(i3)));
        }
        if (jSONObject.has("accountName")) {
            str2 = jSONObject.optString("accountName");
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            account = new Account(str2, "com.google");
        } else {
            account = null;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        boolean z3 = jSONObject.getBoolean("idTokenRequested");
        boolean z4 = jSONObject.getBoolean("serverAuthRequested");
        boolean z5 = jSONObject.getBoolean("forceCodeForRefreshToken");
        if (jSONObject.has("serverClientId")) {
            str3 = jSONObject.optString("serverClientId");
        } else {
            str3 = null;
        }
        if (jSONObject.has("hostedDomain")) {
            str4 = jSONObject.optString("hostedDomain");
        }
        return new GoogleSignInOptions(3, arrayList, account, z3, z4, z5, str3, str4, new HashMap(), null);
    }

    public static HashMap i(ArrayList arrayList) {
        HashMap hashMap = new HashMap();
        if (arrayList == null) {
            return hashMap;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            hashMap.put(Integer.valueOf(aVar.f4602b), aVar);
        }
        return hashMap;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0047, code lost:
        if (r1.equals(r5) != false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.String r0 = r8.f3908i
            java.util.ArrayList r1 = r8.f3904b
            r2 = 0
            if (r9 != 0) goto L8
            return r2
        L8:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r9 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r9     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r3 = r9.f3904b     // Catch: java.lang.ClassCastException -> L7b
            java.lang.String r4 = r9.f3908i     // Catch: java.lang.ClassCastException -> L7b
            android.accounts.Account r5 = r9.f3905c     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r6 = r8.f3910k     // Catch: java.lang.ClassCastException -> L7b
            int r6 = r6.size()     // Catch: java.lang.ClassCastException -> L7b
            if (r6 > 0) goto L7b
            java.util.ArrayList r6 = r9.f3910k     // Catch: java.lang.ClassCastException -> L7b
            int r6 = r6.size()     // Catch: java.lang.ClassCastException -> L7b
            if (r6 <= 0) goto L21
            goto L7b
        L21:
            int r6 = r1.size()     // Catch: java.lang.ClassCastException -> L7b
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.ClassCastException -> L7b
            r7.<init>(r3)     // Catch: java.lang.ClassCastException -> L7b
            int r7 = r7.size()     // Catch: java.lang.ClassCastException -> L7b
            if (r6 != r7) goto L7b
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch: java.lang.ClassCastException -> L7b
            r6.<init>(r3)     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r1.containsAll(r6)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 != 0) goto L3c
            goto L7b
        L3c:
            android.accounts.Account r1 = r8.f3905c     // Catch: java.lang.ClassCastException -> L7b
            if (r1 != 0) goto L43
            if (r5 != 0) goto L7b
            goto L49
        L43:
            boolean r1 = r1.equals(r5)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 == 0) goto L7b
        L49:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.ClassCastException -> L7b
            if (r1 == 0) goto L56
            boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.ClassCastException -> L7b
            if (r0 == 0) goto L7b
            goto L5d
        L56:
            boolean r0 = r0.equals(r4)     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != 0) goto L5d
            goto L7b
        L5d:
            boolean r0 = r8.f3907f     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r9.f3907f     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            boolean r0 = r8.d     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r9.d     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            boolean r0 = r8.f3906e     // Catch: java.lang.ClassCastException -> L7b
            boolean r1 = r9.f3906e     // Catch: java.lang.ClassCastException -> L7b
            if (r0 != r1) goto L7b
            java.lang.String r0 = r8.f3911l     // Catch: java.lang.ClassCastException -> L7b
            java.lang.String r9 = r9.f3911l     // Catch: java.lang.ClassCastException -> L7b
            boolean r9 = android.text.TextUtils.equals(r0, r9)     // Catch: java.lang.ClassCastException -> L7b
            if (r9 == 0) goto L7b
            r9 = 1
            return r9
        L7b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f3904b;
        int size = arrayList2.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            arrayList.add(((Scope) arrayList2.get(i4)).f3926b);
        }
        Collections.sort(arrayList);
        Account account = this.f3905c;
        int hashCode3 = (arrayList.hashCode() + (31 * 1)) * 31;
        if (account == null) {
            hashCode = 0;
        } else {
            hashCode = account.hashCode();
        }
        int i5 = hashCode3 + hashCode;
        String str = this.f3908i;
        int i6 = i5 * 31;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i7 = ((((((i6 + hashCode2) * 31) + (this.f3907f ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.f3906e ? 1 : 0);
        String str2 = this.f3911l;
        int i8 = 31 * i7;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i8 + i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int H2 = AbstractC0822g.H(20293, parcel);
        AbstractC0822g.N(parcel, 1, 4);
        parcel.writeInt(this.f3903a);
        AbstractC0822g.G(parcel, 2, new ArrayList(this.f3904b), false);
        AbstractC0822g.B(parcel, 3, this.f3905c, i3, false);
        AbstractC0822g.N(parcel, 4, 4);
        parcel.writeInt(this.d ? 1 : 0);
        AbstractC0822g.N(parcel, 5, 4);
        parcel.writeInt(this.f3906e ? 1 : 0);
        AbstractC0822g.N(parcel, 6, 4);
        parcel.writeInt(this.f3907f ? 1 : 0);
        AbstractC0822g.C(parcel, 7, this.f3908i, false);
        AbstractC0822g.C(parcel, 8, this.f3909j, false);
        AbstractC0822g.G(parcel, 9, this.f3910k, false);
        AbstractC0822g.C(parcel, 10, this.f3911l, false);
        AbstractC0822g.L(H2, parcel);
    }
}

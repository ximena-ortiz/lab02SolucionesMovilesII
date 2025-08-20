package D;

import B.d;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
/* loaded from: classes.dex */
public final class c {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f345f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static c f346g;

    /* renamed from: a  reason: collision with root package name */
    public final Context f347a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f348b = new HashMap();

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f349c = new HashMap();
    public final ArrayList d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public final a f350e;

    public c(Context context) {
        this.f347a = context;
        this.f350e = new a(this, context.getMainLooper());
    }

    public static c a(Context context) {
        c cVar;
        synchronized (f345f) {
            try {
                if (f346g == null) {
                    f346g = new c(context.getApplicationContext());
                }
                cVar = f346g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return cVar;
    }

    public final boolean b(Intent intent) {
        Object[] objArr;
        ArrayList arrayList;
        int i3;
        String str;
        boolean z3;
        String str2;
        synchronized (this.f348b) {
            try {
                String action = intent.getAction();
                String resolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f347a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z4 = true;
                boolean z5 = false;
                if ((intent.getFlags() & 8) != 0) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                if (objArr != null) {
                    Log.v("LocalBroadcastManager", "Resolving type " + resolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList2 = (ArrayList) this.f349c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (objArr != null) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i4 = 0;
                    while (i4 < arrayList2.size()) {
                        b bVar = (b) arrayList2.get(i4);
                        if (objArr != null) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + bVar.f342a);
                        }
                        if (bVar.f344c) {
                            if (objArr != null) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList2;
                            i3 = i4;
                            str = action;
                            z3 = z4;
                        } else {
                            String str3 = action;
                            arrayList = arrayList2;
                            i3 = i4;
                            str = action;
                            z3 = z4;
                            int match = bVar.f342a.match(str3, resolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (match >= 0) {
                                if (objArr != null) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(match));
                                }
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(bVar);
                                bVar.f344c = z3;
                            } else if (objArr != null) {
                                if (match != -4) {
                                    if (match != -3) {
                                        if (match != -2) {
                                            if (match != -1) {
                                                str2 = "unknown reason";
                                            } else {
                                                str2 = "type";
                                            }
                                        } else {
                                            str2 = "data";
                                        }
                                    } else {
                                        str2 = "action";
                                    }
                                } else {
                                    str2 = "category";
                                }
                                Log.v("LocalBroadcastManager", "  Filter did not match: " + str2);
                            }
                        }
                        i4 = i3 + 1;
                        z4 = z3;
                        arrayList2 = arrayList;
                        action = str;
                        z5 = false;
                    }
                    boolean z6 = z4;
                    if (arrayList3 != null) {
                        for (int i5 = 0; i5 < arrayList3.size(); i5++) {
                            ((b) arrayList3.get(i5)).f344c = false;
                        }
                        this.d.add(new d(4, intent, arrayList3));
                        if (!this.f350e.hasMessages(z6 ? 1 : 0)) {
                            this.f350e.sendEmptyMessage(z6 ? 1 : 0);
                        }
                        return z6;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

package l;

import W1.C0173z;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import i.C0577c;
import java.util.ArrayList;
import java.util.Iterator;
import p.AbstractC0697a;
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final Context f5370a;

    /* renamed from: e  reason: collision with root package name */
    public CharSequence f5373e;

    /* renamed from: f  reason: collision with root package name */
    public CharSequence f5374f;

    /* renamed from: g  reason: collision with root package name */
    public PendingIntent f5375g;

    /* renamed from: h  reason: collision with root package name */
    public int f5376h;

    /* renamed from: j  reason: collision with root package name */
    public C0173z f5378j;

    /* renamed from: k  reason: collision with root package name */
    public CharSequence f5379k;

    /* renamed from: m  reason: collision with root package name */
    public boolean f5381m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f5382n;

    /* renamed from: o  reason: collision with root package name */
    public Bundle f5383o;

    /* renamed from: q  reason: collision with root package name */
    public String f5385q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f5386r;

    /* renamed from: s  reason: collision with root package name */
    public final Notification f5387s;

    /* renamed from: t  reason: collision with root package name */
    public final ArrayList f5388t;

    /* renamed from: b  reason: collision with root package name */
    public final ArrayList f5371b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f5372c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* renamed from: i  reason: collision with root package name */
    public final boolean f5377i = true;

    /* renamed from: l  reason: collision with root package name */
    public boolean f5380l = false;

    /* renamed from: p  reason: collision with root package name */
    public int f5384p = 0;

    public m(Context context, String str) {
        Notification notification = new Notification();
        this.f5387s = notification;
        this.f5370a = context;
        this.f5385q = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f5376h = 0;
        this.f5388t = new ArrayList();
        this.f5386r = true;
    }

    public static CharSequence b(CharSequence charSequence) {
        if (charSequence == null) {
            return charSequence;
        }
        if (charSequence.length() > 5120) {
            return charSequence.subSequence(0, 5120);
        }
        return charSequence;
    }

    public final Notification a() {
        Notification.Builder builder;
        boolean z3;
        boolean z4;
        boolean z5;
        String str;
        CharSequence charSequence;
        Notification build;
        Bundle bundle;
        int i3;
        Bundle bundle2;
        int i4;
        ArrayList arrayList;
        Icon icon;
        Bundle bundle3;
        int i5;
        new ArrayList();
        Bundle bundle4 = new Bundle();
        Context context = this.f5370a;
        if (Build.VERSION.SDK_INT >= 26) {
            builder = r.a(context, this.f5385q);
        } else {
            builder = new Notification.Builder(this.f5370a);
        }
        Notification notification = this.f5387s;
        Notification.Builder lights = builder.setWhen(notification.when).setSmallIcon(notification.icon, notification.iconLevel).setContent(notification.contentView).setTicker(notification.tickerText, null).setVibrate(notification.vibrate).setLights(notification.ledARGB, notification.ledOnMS, notification.ledOffMS);
        boolean z6 = true;
        if ((notification.flags & 2) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        Notification.Builder ongoing = lights.setOngoing(z3);
        if ((notification.flags & 8) != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        Notification.Builder onlyAlertOnce = ongoing.setOnlyAlertOnce(z4);
        if ((notification.flags & 16) != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        Notification.Builder deleteIntent = onlyAlertOnce.setAutoCancel(z5).setDefaults(notification.defaults).setContentTitle(this.f5373e).setContentText(this.f5374f).setContentInfo(null).setContentIntent(this.f5375g).setDeleteIntent(notification.deleteIntent);
        if ((notification.flags & 128) == 0) {
            z6 = false;
        }
        deleteIntent.setFullScreenIntent(null, z6).setNumber(0).setProgress(0, 0, false);
        p.b(builder, null);
        builder.setSubText(this.f5379k).setUsesChronometer(false).setPriority(this.f5376h);
        Iterator it = this.f5371b.iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            if (lVar.f5365b == null && (i5 = lVar.f5367e) != 0) {
                lVar.f5365b = IconCompat.b(i5);
            }
            IconCompat iconCompat = lVar.f5365b;
            if (iconCompat != null) {
                icon = AbstractC0697a.c(iconCompat, null);
            } else {
                icon = null;
            }
            Notification.Action.Builder a3 = p.a(icon, lVar.f5368f, lVar.f5369g);
            Bundle bundle5 = lVar.f5364a;
            if (bundle5 != null) {
                bundle3 = new Bundle(bundle5);
            } else {
                bundle3 = new Bundle();
            }
            boolean z7 = lVar.f5366c;
            bundle3.putBoolean("android.support.allowGeneratedReplies", z7);
            int i6 = Build.VERSION.SDK_INT;
            if (i6 >= 24) {
                q.a(a3, z7);
            }
            bundle3.putInt("android.support.action.semanticAction", 0);
            if (i6 >= 28) {
                s.b(a3, 0);
            }
            if (i6 >= 29) {
                t.c(a3, false);
            }
            if (i6 >= 31) {
                u.a(a3, false);
            }
            bundle3.putBoolean("android.support.action.showsUserInterface", lVar.d);
            n.b(a3, bundle3);
            n.a(builder, n.d(a3));
        }
        Bundle bundle6 = this.f5383o;
        if (bundle6 != null) {
            bundle4.putAll(bundle6);
        }
        int i7 = Build.VERSION.SDK_INT;
        builder.setShowWhen(this.f5377i);
        n.i(builder, this.f5380l);
        n.g(builder, null);
        n.j(builder, null);
        n.h(builder, false);
        o.b(builder, null);
        o.c(builder, this.f5384p);
        o.f(builder, 0);
        o.d(builder, null);
        o.e(builder, notification.sound, notification.audioAttributes);
        ArrayList<String> arrayList2 = this.f5388t;
        ArrayList arrayList3 = this.f5372c;
        if (i7 < 28) {
            if (arrayList3 == null) {
                arrayList = null;
            } else {
                arrayList = new ArrayList(arrayList3.size());
                Iterator it2 = arrayList3.iterator();
                if (it2.hasNext()) {
                    it2.next().getClass();
                    throw new ClassCastException();
                }
            }
            if (arrayList != null) {
                if (arrayList2 == null) {
                    arrayList2 = arrayList;
                } else {
                    C0577c c0577c = new C0577c(arrayList2.size() + arrayList.size());
                    c0577c.addAll(arrayList);
                    c0577c.addAll(arrayList2);
                    arrayList2 = new ArrayList(c0577c);
                }
            }
        }
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            for (String str2 : arrayList2) {
                o.a(builder, str2);
            }
        }
        ArrayList arrayList4 = this.d;
        if (arrayList4.size() > 0) {
            if (this.f5383o == null) {
                this.f5383o = new Bundle();
            }
            Bundle bundle7 = this.f5383o.getBundle("android.car.EXTENSIONS");
            if (bundle7 == null) {
                bundle7 = new Bundle();
            }
            Bundle bundle8 = new Bundle(bundle7);
            Bundle bundle9 = new Bundle();
            for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                String num = Integer.toString(i8);
                l lVar2 = (l) arrayList4.get(i8);
                Bundle bundle10 = new Bundle();
                if (lVar2.f5365b == null && (i4 = lVar2.f5367e) != 0) {
                    lVar2.f5365b = IconCompat.b(i4);
                }
                IconCompat iconCompat2 = lVar2.f5365b;
                if (iconCompat2 != null) {
                    i3 = iconCompat2.c();
                } else {
                    i3 = 0;
                }
                bundle10.putInt("icon", i3);
                bundle10.putCharSequence("title", lVar2.f5368f);
                bundle10.putParcelable("actionIntent", lVar2.f5369g);
                Bundle bundle11 = lVar2.f5364a;
                if (bundle11 != null) {
                    bundle2 = new Bundle(bundle11);
                } else {
                    bundle2 = new Bundle();
                }
                bundle2.putBoolean("android.support.allowGeneratedReplies", lVar2.f5366c);
                bundle10.putBundle("extras", bundle2);
                bundle10.putParcelableArray("remoteInputs", null);
                bundle10.putBoolean("showsUserInterface", lVar2.d);
                bundle10.putInt("semanticAction", 0);
                bundle9.putBundle(num, bundle10);
            }
            bundle7.putBundle("invisible_actions", bundle9);
            bundle8.putBundle("invisible_actions", bundle9);
            if (this.f5383o == null) {
                this.f5383o = new Bundle();
            }
            this.f5383o.putBundle("android.car.EXTENSIONS", bundle7);
            bundle4.putBundle("android.car.EXTENSIONS", bundle8);
        }
        int i9 = Build.VERSION.SDK_INT;
        if (i9 >= 24) {
            builder.setExtras(this.f5383o);
            str = null;
            q.e(builder, null);
        } else {
            str = null;
        }
        if (i9 >= 26) {
            r.b(builder, 0);
            r.e(builder, str);
            r.f(builder, str);
            r.g(builder, 0L);
            r.d(builder, 0);
            if (this.f5382n) {
                r.c(builder, this.f5381m);
            }
            if (!TextUtils.isEmpty(this.f5385q)) {
                builder.setSound(null).setDefaults(0).setLights(0, 0, 0).setVibrate(null);
            }
        }
        if (i9 >= 28) {
            Iterator it3 = arrayList3.iterator();
            if (it3.hasNext()) {
                it3.next().getClass();
                throw new ClassCastException();
            }
        }
        if (i9 >= 29) {
            t.a(builder, this.f5386r);
            charSequence = null;
            t.b(builder, null);
        } else {
            charSequence = null;
        }
        C0173z c0173z = this.f5378j;
        if (c0173z != null) {
            new Notification.BigTextStyle(builder).setBigContentTitle(charSequence).bigText((CharSequence) c0173z.f2208c);
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 26) {
            build = builder.build();
        } else if (i10 >= 24) {
            build = builder.build();
        } else {
            builder.setExtras(bundle4);
            build = builder.build();
        }
        if (c0173z != null) {
            this.f5378j.getClass();
        }
        if (c0173z != null && (bundle = build.extras) != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", "androidx.core.app.NotificationCompat$BigTextStyle");
        }
        return build;
    }

    public final void c(C0173z c0173z) {
        if (this.f5378j != c0173z) {
            this.f5378j = c0173z;
            if (((m) c0173z.f2207b) != this) {
                c0173z.f2207b = this;
                c(c0173z);
            }
        }
    }
}

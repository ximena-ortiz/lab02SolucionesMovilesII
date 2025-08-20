package e1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
/* renamed from: e1.h  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0554h {

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f4781a;

    public C0554h(Context context, String str) {
        this.f4781a = context.getSharedPreferences("FirebaseHeartBeat" + str, 0);
    }

    public final synchronized void a() {
        try {
            long j3 = this.f4781a.getLong("fire-count", 0L);
            String str = "";
            String str2 = null;
            for (Map.Entry<String, ?> entry : this.f4781a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    for (String str3 : (Set) entry.getValue()) {
                        if (str2 != null && str2.compareTo(str3) <= 0) {
                        }
                        str = entry.getKey();
                        str2 = str3;
                    }
                }
            }
            HashSet hashSet = new HashSet(this.f4781a.getStringSet(str, new HashSet()));
            hashSet.remove(str2);
            this.f4781a.edit().putStringSet(str, hashSet).putLong("fire-count", j3 - 1).commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void b() {
        try {
            SharedPreferences.Editor edit = this.f4781a.edit();
            int i3 = 0;
            for (Map.Entry<String, ?> entry : this.f4781a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    String d = d(System.currentTimeMillis());
                    String key = entry.getKey();
                    if (((Set) entry.getValue()).contains(d)) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(d);
                        i3++;
                        edit.putStringSet(key, hashSet);
                    } else {
                        edit.remove(key);
                    }
                }
            }
            if (i3 == 0) {
                edit.remove("fire-count");
            } else {
                edit.putLong("fire-count", i3);
            }
            edit.commit();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized ArrayList c() {
        ArrayList arrayList;
        try {
            arrayList = new ArrayList();
            for (Map.Entry<String, ?> entry : this.f4781a.getAll().entrySet()) {
                if (entry.getValue() instanceof Set) {
                    HashSet hashSet = new HashSet((Set) entry.getValue());
                    hashSet.remove(d(System.currentTimeMillis()));
                    if (!hashSet.isEmpty()) {
                        arrayList.add(new C0547a(entry.getKey(), new ArrayList(hashSet)));
                    }
                }
            }
            l(System.currentTimeMillis());
        } catch (Throwable th) {
            throw th;
        }
        return arrayList;
    }

    public final synchronized String d(long j3) {
        Instant instant;
        ZoneOffset zoneOffset;
        OffsetDateTime atOffset;
        LocalDateTime localDateTime;
        DateTimeFormatter dateTimeFormatter;
        String format;
        if (Build.VERSION.SDK_INT >= 26) {
            instant = new Date(j3).toInstant();
            zoneOffset = ZoneOffset.UTC;
            atOffset = instant.atOffset(zoneOffset);
            localDateTime = atOffset.toLocalDateTime();
            dateTimeFormatter = DateTimeFormatter.ISO_LOCAL_DATE;
            format = localDateTime.format(dateTimeFormatter);
            return format;
        }
        return new SimpleDateFormat("yyyy-MM-dd", Locale.UK).format(new Date(j3));
    }

    public final synchronized String e(String str) {
        for (Map.Entry<String, ?> entry : this.f4781a.getAll().entrySet()) {
            if (entry.getValue() instanceof Set) {
                for (String str2 : (Set) entry.getValue()) {
                    if (str.equals(str2)) {
                        return entry.getKey();
                    }
                }
                continue;
            }
        }
        return null;
    }

    public final synchronized boolean f(long j3, long j4) {
        return d(j3).equals(d(j4));
    }

    public final synchronized void g() {
        String d = d(System.currentTimeMillis());
        this.f4781a.edit().putString("last-used-date", d).commit();
        h(d);
    }

    public final synchronized void h(String str) {
        try {
            String e3 = e(str);
            if (e3 == null) {
                return;
            }
            HashSet hashSet = new HashSet(this.f4781a.getStringSet(e3, new HashSet()));
            hashSet.remove(str);
            if (hashSet.isEmpty()) {
                this.f4781a.edit().remove(e3).commit();
            } else {
                this.f4781a.edit().putStringSet(e3, hashSet).commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized boolean i(long j3) {
        return j(j3);
    }

    public final synchronized boolean j(long j3) {
        if (this.f4781a.contains("fire-global")) {
            if (!f(this.f4781a.getLong("fire-global", -1L), j3)) {
                this.f4781a.edit().putLong("fire-global", j3).commit();
                return true;
            }
            return false;
        }
        this.f4781a.edit().putLong("fire-global", j3).commit();
        return true;
    }

    public final synchronized void k(String str, long j3) {
        String d = d(j3);
        if (this.f4781a.getString("last-used-date", "").equals(d)) {
            String e3 = e(d);
            if (e3 == null) {
                return;
            }
            if (e3.equals(str)) {
                return;
            }
            m(str, d);
            return;
        }
        long j4 = this.f4781a.getLong("fire-count", 0L);
        if (j4 + 1 == 30) {
            a();
            j4 = this.f4781a.getLong("fire-count", 0L);
        }
        HashSet hashSet = new HashSet(this.f4781a.getStringSet(str, new HashSet()));
        hashSet.add(d);
        this.f4781a.edit().putStringSet(str, hashSet).putLong("fire-count", j4 + 1).putString("last-used-date", d).commit();
    }

    public final synchronized void l(long j3) {
        this.f4781a.edit().putLong("fire-global", j3).commit();
    }

    public final synchronized void m(String str, String str2) {
        h(str2);
        HashSet hashSet = new HashSet(this.f4781a.getStringSet(str, new HashSet()));
        hashSet.add(str2);
        this.f4781a.edit().putStringSet(str, hashSet).commit();
    }
}

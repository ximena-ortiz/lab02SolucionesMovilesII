package A1;
/* loaded from: classes.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    public final String f38a;

    /* renamed from: b  reason: collision with root package name */
    public final String f39b;

    /* renamed from: c  reason: collision with root package name */
    public final String f40c;
    public final String d;

    /* renamed from: e  reason: collision with root package name */
    public final String f41e;

    /* renamed from: f  reason: collision with root package name */
    public final Integer f42f;

    /* renamed from: g  reason: collision with root package name */
    public final boolean f43g;

    public o(String channelName, String title, String iconName, String str, String str2, Integer num, boolean z3) {
        kotlin.jvm.internal.i.e(channelName, "channelName");
        kotlin.jvm.internal.i.e(title, "title");
        kotlin.jvm.internal.i.e(iconName, "iconName");
        this.f38a = channelName;
        this.f39b = title;
        this.f40c = iconName;
        this.d = str;
        this.f41e = str2;
        this.f42f = num;
        this.f43g = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (kotlin.jvm.internal.i.a(this.f38a, oVar.f38a) && kotlin.jvm.internal.i.a(this.f39b, oVar.f39b) && kotlin.jvm.internal.i.a(this.f40c, oVar.f40c) && kotlin.jvm.internal.i.a(this.d, oVar.d) && kotlin.jvm.internal.i.a(this.f41e, oVar.f41e) && kotlin.jvm.internal.i.a(this.f42f, oVar.f42f) && this.f43g == oVar.f43g) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f40c.hashCode() + ((this.f39b.hashCode() + (this.f38a.hashCode() * 31)) * 31)) * 31;
        int i3 = 0;
        String str = this.d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i4 = (hashCode3 + hashCode) * 31;
        String str2 = this.f41e;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i5 = (i4 + hashCode2) * 31;
        Integer num = this.f42f;
        if (num != null) {
            i3 = num.hashCode();
        }
        int i6 = (i5 + i3) * 31;
        boolean z3 = this.f43g;
        int i7 = z3;
        if (z3 != 0) {
            i7 = 1;
        }
        return i6 + i7;
    }

    public final String toString() {
        return "NotificationOptions(channelName=" + this.f38a + ", title=" + this.f39b + ", iconName=" + this.f40c + ", subtitle=" + this.d + ", description=" + this.f41e + ", color=" + this.f42f + ", onTapBringToFront=" + this.f43g + ')';
    }
}

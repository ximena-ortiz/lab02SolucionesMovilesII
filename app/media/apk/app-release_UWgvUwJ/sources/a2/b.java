package A2;

import java.io.Serializable;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public final class b implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public final Pattern f48a;

    public b() {
        Pattern compile = Pattern.compile("^[a-zA-Z0-9/_]{0,100}$");
        kotlin.jvm.internal.i.d(compile, "compile(...)");
        this.f48a = compile;
    }

    public final String toString() {
        String pattern = this.f48a.toString();
        kotlin.jvm.internal.i.d(pattern, "toString(...)");
        return pattern;
    }
}

package androidx.compose.compiler.plugins.kotlin.lower;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
/* compiled from: DurableKeyVisitor.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J&\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0012j\u0002`\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u0003J\b\u0010\u0016\u001a\u00020\u0003H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0000X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo;", "", "key", "", "(Ljava/lang/String;)V", "getKey", "()Ljava/lang/String;", "parent", "getParent", "()Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo;", "setParent", "(Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo;)V", "prev", "getPrev", "setPrev", "print", "", "builder", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "pathSeparator", "siblingSeparator", "toString", "Companion", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final class PathPartInfo {
    public static final Companion Companion = new Companion(null);
    private static final PathPartInfo ROOT = new PathPartInfo("ROOT");
    private final String key;
    private PathPartInfo parent;
    private PathPartInfo prev;

    public PathPartInfo(String str) {
        this.key = str;
    }

    public final String getKey() {
        return this.key;
    }

    public final PathPartInfo getParent() {
        return this.parent;
    }

    public final void setParent(PathPartInfo pathPartInfo) {
        this.parent = pathPartInfo;
    }

    public final PathPartInfo getPrev() {
        return this.prev;
    }

    public final void setPrev(PathPartInfo pathPartInfo) {
        this.prev = pathPartInfo;
    }

    public static /* synthetic */ void print$default(PathPartInfo pathPartInfo, StringBuilder sb, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = "/";
        }
        if ((i & 4) != 0) {
            str2 = ":";
        }
        pathPartInfo.print(sb, str, str2);
    }

    public final void print(StringBuilder sb, String str, String str2) {
        if (Intrinsics.areEqual(this, ROOT)) {
            sb.append("<ROOT>");
            return;
        }
        PathPartInfo pathPartInfo = this;
        while (!Intrinsics.areEqual(pathPartInfo, ROOT)) {
            sb.append(str);
            sb.append(pathPartInfo.key);
            String str3 = pathPartInfo.key;
            int i = 0;
            while (true) {
                PathPartInfo pathPartInfo2 = pathPartInfo.prev;
                if (pathPartInfo2 == null) {
                    break;
                }
                if (Intrinsics.areEqual(pathPartInfo2 != null ? pathPartInfo2.key : null, str3)) {
                    i++;
                }
                pathPartInfo = pathPartInfo.prev;
                Intrinsics.checkNotNull(pathPartInfo);
            }
            if (i > 0) {
                sb.append(str2);
                sb.append(i);
            }
            pathPartInfo = pathPartInfo.parent;
            if (pathPartInfo == null) {
                pathPartInfo = ROOT;
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        print$default(this, sb, null, null, 6, null);
        return sb.toString();
    }

    /* compiled from: DurableKeyVisitor.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo$Companion;", "", "()V", "ROOT", "Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo;", "getROOT", "()Landroidx/compose/compiler/plugins/kotlin/lower/PathPartInfo;", "compiler-hosted"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final PathPartInfo getROOT() {
            return PathPartInfo.ROOT;
        }
    }
}

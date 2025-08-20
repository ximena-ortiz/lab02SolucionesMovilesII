package d1;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: d1.e  reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0513e {

    /* renamed from: a  reason: collision with root package name */
    public static final EnumC0513e f4637a;

    /* renamed from: b  reason: collision with root package name */
    public static final EnumC0513e f4638b;

    /* renamed from: c  reason: collision with root package name */
    public static final EnumC0513e f4639c;
    public static final EnumC0513e d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0513e f4640e;

    /* renamed from: f  reason: collision with root package name */
    public static final EnumC0513e f4641f;

    /* renamed from: i  reason: collision with root package name */
    public static final EnumC0513e f4642i;

    /* renamed from: j  reason: collision with root package name */
    public static final EnumC0513e f4643j;

    /* renamed from: k  reason: collision with root package name */
    public static final EnumC0513e f4644k;

    /* renamed from: l  reason: collision with root package name */
    public static final EnumC0513e f4645l;

    /* renamed from: m  reason: collision with root package name */
    public static final /* synthetic */ EnumC0513e[] f4646m;
    /* JADX INFO: Fake field, exist only in values array */
    EnumC0513e EF11;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Enum, d1.e] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.Enum, d1.e] */
    static {
        Enum r11 = new Enum("ALL", 0);
        ?? r12 = new Enum("LISTEN_STREAM_IDLE", 1);
        f4637a = r12;
        ?? r13 = new Enum("LISTEN_STREAM_CONNECTION_BACKOFF", 2);
        f4638b = r13;
        ?? r14 = new Enum("WRITE_STREAM_IDLE", 3);
        f4639c = r14;
        ?? r15 = new Enum("WRITE_STREAM_CONNECTION_BACKOFF", 4);
        d = r15;
        ?? r7 = new Enum("HEALTH_CHECK_TIMEOUT", 5);
        f4640e = r7;
        ?? r6 = new Enum("ONLINE_STATE_TIMEOUT", 6);
        f4641f = r6;
        ?? r5 = new Enum("GARBAGE_COLLECTION", 7);
        f4642i = r5;
        ?? r4 = new Enum("RETRY_TRANSACTION", 8);
        f4643j = r4;
        ?? r3 = new Enum("CONNECTIVITY_ATTEMPT_TIMER", 9);
        f4644k = r3;
        ?? r22 = new Enum("INDEX_BACKFILL", 10);
        f4645l = r22;
        f4646m = new EnumC0513e[]{r11, r12, r13, r14, r15, r7, r6, r5, r4, r3, r22};
    }

    public static EnumC0513e valueOf(String str) {
        return (EnumC0513e) Enum.valueOf(EnumC0513e.class, str);
    }

    public static EnumC0513e[] values() {
        return (EnumC0513e[]) f4646m.clone();
    }
}

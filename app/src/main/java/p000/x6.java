package p000;

/* loaded from: classes.dex */
public interface x6 {

    /* renamed from: a */
    public static final C0698a f3435a = new C0698a(EnumC0699b.DO_NOT_DROP, null);

    /* renamed from: b */
    public static final C0698a f3436b = new C0698a(EnumC0699b.DROP_EVENTS_UNIQUE_NAME_EXCEEDED, null);

    /* renamed from: c */
    public static final C0698a f3437c = new C0698a(EnumC0699b.DROP_EVENTS_NAME_INVALID, null);

    /* renamed from: d */
    public static final C0698a f3438d = new C0698a(EnumC0699b.DROP_EVENTS_COUNT_EXCEEDED, null);

    /* renamed from: e */
    public static final C0698a f3439e = new C0698a(EnumC0699b.DROP_TIMED_EVENTS_START_NOT_FOUND, null);

    /* renamed from: f */
    public static final C0698a f3440f;

    /* renamed from: x6$a */
    public static class C0698a {

        /* renamed from: a */
        public EnumC0699b f3441a;

        /* renamed from: b */
        public ka f3442b;

        public C0698a(EnumC0699b enumC0699b, ka kaVar) {
            this.f3441a = enumC0699b;
            this.f3442b = kaVar;
        }
    }

    /* renamed from: x6$b */
    public enum EnumC0699b {
        DO_NOT_DROP("DoNotDrop"),
        DROP_EVENTS_UNIQUE_NAME_EXCEEDED("Unique Event Name exceeded"),
        DROP_EVENTS_NAME_INVALID("Invalid Event Name"),
        DROP_EVENTS_COUNT_EXCEEDED("Events count exceeded"),
        DROP_TIMED_EVENTS_START_NOT_FOUND("End Timed Event but Start not found"),
        DROP_EVENTS_REASON_UNKNOWN("reason unknown"),
        DROP_ERROR_COUNT_EXCEEDED("Error count exceeded");

        EnumC0699b(String str) {
        }
    }

    static {
        EnumC0699b enumC0699b = EnumC0699b.DROP_EVENTS_REASON_UNKNOWN;
        f3440f = new C0698a(EnumC0699b.DROP_ERROR_COUNT_EXCEEDED, null);
    }

    /* renamed from: a */
    void mo3304a();

    /* renamed from: b */
    C0698a mo3305b(ka kaVar);
}

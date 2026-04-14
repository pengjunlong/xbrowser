package p000;

/* loaded from: classes.dex */
public class uc {

    /* renamed from: a */
    public String f3172a;

    /* renamed from: b */
    public StringBuffer f3173b;

    /* renamed from: c */
    public int f3174c;

    /* renamed from: d */
    public char f3175d;

    /* renamed from: e */
    public char f3176e;

    /* renamed from: f */
    public boolean f3177f;

    /* renamed from: g */
    public boolean f3178g = true;

    public uc(String str) {
        char c;
        this.f3172a = str;
        this.f3173b = new StringBuffer(str.length());
        while (true) {
            m3184d();
            while (!this.f3177f) {
                if (Character.isJavaIdentifierStart(this.f3175d)) {
                    m3185e();
                } else if (this.f3175d == ' ' || m3183c()) {
                    m3190j();
                } else {
                    c = this.f3175d;
                    if (c == '\"' || c == '\'' || c == '`') {
                        m3187g();
                    } else if (c == '/') {
                        m3184d();
                        char c2 = this.f3175d;
                        if (c2 == '/') {
                            m3184d();
                            m3189i();
                        } else if (c2 == '*') {
                            m3184d();
                            m3188h();
                        } else {
                            m3182a('/');
                        }
                    }
                }
            }
            return;
            m3182a(c);
        }
    }

    /* renamed from: b */
    public static String m3181b(String str) {
        return new uc(str).f3173b.toString();
    }

    /* renamed from: a */
    public final void m3182a(char c) {
        this.f3176e = c;
        this.f3173b.append(c);
        this.f3178g = true;
    }

    /* renamed from: c */
    public final boolean m3183c() {
        char c = this.f3175d;
        return c == '\r' || c == ' ' || c == '\t' || c == '\n';
    }

    /* renamed from: d */
    public final void m3184d() {
        char c;
        if (this.f3177f) {
            return;
        }
        if (this.f3174c < this.f3172a.length()) {
            String str = this.f3172a;
            int i = this.f3174c;
            this.f3174c = i + 1;
            c = str.charAt(i);
        } else {
            this.f3177f = true;
            c = 0;
        }
        this.f3175d = c;
    }

    /* renamed from: e */
    public final void m3185e() {
        if (!this.f3178g) {
            m3182a(' ');
        }
        do {
            m3182a(this.f3175d);
            m3184d();
        } while (Character.isJavaIdentifierPart(this.f3175d));
        this.f3178g = false;
    }

    /* renamed from: f */
    public final void m3186f() {
        char c = this.f3176e;
        if (c == '\n' || c == '\r') {
            return;
        }
        m3182a('\n');
    }

    /* renamed from: g */
    public final void m3187g() {
        char c;
        char c2 = this.f3175d;
        m3182a(c2);
        while (true) {
            m3184d();
            do {
                char c3 = this.f3175d;
                if (c3 == '\n' || c3 == '\r' || this.f3177f) {
                    return;
                }
                m3182a(c3);
                if (c3 == '\\') {
                    m3184d();
                    char c4 = this.f3175d;
                    if (c4 == '\n' || c4 == '\r' || this.f3177f) {
                        return;
                    } else {
                        m3182a(c4);
                    }
                } else {
                    c = this.f3175d;
                    m3184d();
                }
            } while (c != c2);
            return;
        }
    }

    /* renamed from: h */
    public final void m3188h() {
        while (!this.f3177f) {
            char c = this.f3175d;
            m3184d();
            if (c == '*' && this.f3175d == '/') {
                m3184d();
                return;
            }
        }
    }

    /* renamed from: i */
    public final void m3189i() {
        while (true) {
            char c = this.f3175d;
            if (c == '\r' || c == '\n' || this.f3177f) {
                return;
            } else {
                m3184d();
            }
        }
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0029 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000f A[EDGE_INSN: B:21:0x000f->B:22:0x000f BREAK  A[LOOP:0: B:6:0x0012->B:20:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x000f -> B:5:0x0012). Please report as a decompilation issue!!! */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3190j() {
        /*
            r4 = this;
            char r0 = r4.f3175d
            r1 = 13
            r2 = 10
            if (r0 == r2) goto Lf
            if (r0 != r1) goto Lb
            goto Lf
        Lb:
            r4.m3182a(r0)
            goto L12
        Lf:
            r4.m3186f()
        L12:
            r4.m3184d()
            char r0 = r4.f3175d
            if (r0 == r2) goto L25
            if (r0 == r1) goto L25
            r3 = 32
            if (r0 == r3) goto L25
            r3 = 9
            if (r0 != r3) goto L24
            goto L25
        L24:
            return
        L25:
            char r0 = r4.f3175d
            if (r0 == r2) goto Lf
            if (r0 != r1) goto L12
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.uc.m3190j():void");
    }
}

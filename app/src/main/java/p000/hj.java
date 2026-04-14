package p000;

import java.nio.ByteBuffer;

/* loaded from: classes.dex */
public class hj {

    /* renamed from: e */
    public static final byte[] f1624e = {5, 0};

    /* renamed from: f */
    public static final byte[] f1625f = {5, 0, 0, 1, 0, 0, 0, 0, 0, 0};

    /* renamed from: g */
    public static final byte[] f1626g = {5, 3, 0, 1, 0, 0, 0, 0, 0, 0};

    /* renamed from: h */
    public static hj f1627h = null;

    /* renamed from: a */
    public byte f1628a = 1;

    /* renamed from: b */
    public byte[] f1629b = new byte[32];

    /* renamed from: c */
    public int f1630c = 0;

    /* renamed from: d */
    public int f1631d = 0;

    /* renamed from: c */
    public static final hj m1511c() {
        if (f1627h == null) {
            f1627h = new hj();
        }
        return f1627h;
    }

    /* renamed from: a */
    public byte[] m1512a(byte b) {
        ByteBuffer allocate;
        if (b == 5) {
            return f1624e;
        }
        if (b == 6) {
            return f1625f;
        }
        if (b == 3) {
            return f1626g;
        }
        byte b2 = 7;
        if (b != 7) {
            b2 = 8;
            if (b != 8) {
                b2 = 9;
                if (b != 9) {
                    b2 = 10;
                    if (b != 10) {
                        if (b == 11) {
                            allocate = ByteBuffer.allocate(46);
                            allocate.put((byte) 11);
                            allocate.putLong(System.currentTimeMillis());
                            allocate.putInt(this.f1630c);
                            allocate.put(this.f1629b);
                            allocate.put((byte) 0);
                            return allocate.array();
                        }
                        if (b != 12) {
                            return f1626g;
                        }
                        allocate = ByteBuffer.allocate(12);
                        allocate.put((byte) 12);
                        allocate.putLong(1, System.currentTimeMillis());
                        b2 = this.f1628a;
                        allocate.put(b2);
                        allocate.put((byte) 0);
                        return allocate.array();
                    }
                }
            }
        }
        allocate = ByteBuffer.allocate(2);
        allocate.put(b2);
        allocate.put((byte) 0);
        return allocate.array();
    }

    /* renamed from: b */
    public int m1513b() {
        return this.f1631d;
    }

    /* renamed from: d */
    public byte m1514d() {
        return this.f1628a;
    }

    /* renamed from: e */
    public void m1515e(String str) {
        for (int i = 0; i < str.length(); i++) {
            this.f1629b[i] = (byte) str.charAt(i);
        }
    }

    /* renamed from: f */
    public void m1516f(int i) {
        this.f1630c = i;
    }
}

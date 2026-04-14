package p000;

/* loaded from: classes.dex */
public class ij extends Thread {

    /* renamed from: a */
    public String f1801a = null;

    /* renamed from: b */
    public int f1802b = 0;

    /* renamed from: a */
    public static void m1695a(byte[] bArr, int i, int i2) {
        byte m1514d = hj.m1511c().m1514d();
        if (m1514d >= 0) {
            for (int i3 = i; i3 < i + i2; i3++) {
                bArr[i3] = (byte) (bArr[i3] ^ m1514d);
            }
        }
    }

    /* renamed from: b */
    public static void m1696b(byte[] bArr, int i, int i2) {
        byte m1514d = hj.m1511c().m1514d();
        if (m1514d >= 0) {
            for (int i3 = i; i3 < i + i2; i3++) {
                bArr[i3] = (byte) (bArr[i3] ^ m1514d);
            }
        }
    }

    /* renamed from: c */
    public int m1697c() {
        return this.f1802b;
    }

    /* renamed from: d */
    public void m1698d(int i) {
        this.f1802b = i;
    }

    /* renamed from: e */
    public void m1699e(String str) {
        this.f1801a = str;
    }
}

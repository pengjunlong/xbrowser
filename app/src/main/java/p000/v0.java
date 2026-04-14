package p000;

/* loaded from: classes.dex */
public class v0 {

    /* renamed from: a */
    public static final int[] f3237a = new int[0];

    /* renamed from: b */
    public static final Object[] f3238b = new Object[0];

    /* renamed from: a */
    public static int m3268a(int[] iArr, int i, int i2) {
        int i3 = i - 1;
        int i4 = 0;
        while (i4 <= i3) {
            int i5 = (i4 + i3) >>> 1;
            int i6 = iArr[i5];
            if (i6 < i2) {
                i4 = i5 + 1;
            } else {
                if (i6 <= i2) {
                    return i5;
                }
                i3 = i5 - 1;
            }
        }
        return i4 ^ (-1);
    }

    /* renamed from: b */
    public static boolean m3269b(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: c */
    public static int m3270c(int i) {
        for (int i2 = 4; i2 < 32; i2++) {
            int i3 = (1 << i2) - 12;
            if (i <= i3) {
                return i3;
            }
        }
        return i;
    }

    /* renamed from: d */
    public static int m3271d(int i) {
        return m3270c(i * 4) / 4;
    }
}

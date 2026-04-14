package p000;

import java.io.UnsupportedEncodingException;
import p000.ej;
import p000.gj;

/* loaded from: classes.dex */
public abstract class jj extends Thread {

    /* renamed from: jj$a */
    public interface InterfaceC0406a extends gj.InterfaceC0342a, ej.InterfaceC0295a {
        /* renamed from: f */
        void mo72f(Exception exc);
    }

    /* renamed from: jj$b */
    public class C0407b {

        /* renamed from: a */
        public String f1910a = null;

        /* renamed from: b */
        public int f1911b = 80;

        public C0407b(jj jjVar) {
        }

        public String toString() {
            return this.f1910a + ":" + this.f1911b;
        }
    }

    /* renamed from: a */
    public static final String m1818a(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        while (i < i2) {
            String hexString = Integer.toHexString(bArr[i] & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toUpperCase());
            stringBuffer.append(" ");
            i++;
        }
        return stringBuffer.toString();
    }

    /* renamed from: b */
    public static final void m1819b(String str, byte[] bArr, boolean z) {
        String str2 = !z ? "<- " : "-> ";
        int length = bArr.length;
        if (length >= 64) {
            length = 64;
        }
        m1822f(str2 + str + ": " + m1818a(bArr, 0, length));
    }

    /* renamed from: c */
    public static String m1820c(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer();
        while (i <= i2) {
            stringBuffer.append(Integer.toString(bArr[i] & 255));
            stringBuffer.append(".");
            i++;
        }
        stringBuffer.deleteCharAt(stringBuffer.length() - 1);
        return stringBuffer.toString();
    }

    /* renamed from: d */
    public static int m1821d(byte[] bArr, int i, int i2) {
        int i3 = 0;
        while (i <= i2) {
            i3 = (i3 << 8) | (bArr[i] & 255);
            i++;
        }
        return i3;
    }

    /* renamed from: f */
    public static final void m1822f(String str) {
        System.out.println(str);
    }

    /* renamed from: e */
    public abstract void mo1182e();

    /* renamed from: g */
    public C0407b m1823g(byte[] bArr) {
        C0407b c0407b = new C0407b(this);
        int i = bArr[3];
        if (i == 1) {
            c0407b.f1910a = m1820c(bArr, 4, 7);
            c0407b.f1911b = m1821d(bArr, 8, 9);
        } else {
            if (i != 3) {
                System.out.println("not support address type:" + i);
                return null;
            }
            int i2 = bArr[4];
            byte[] bArr2 = new byte[i2];
            System.arraycopy(bArr, 5, bArr2, 0, i2);
            try {
                c0407b.f1910a = new String(bArr2, "ISO8859-1");
                int i3 = i2 + 5;
                c0407b.f1911b = m1821d(bArr, i3, i3 + 1);
            } catch (UnsupportedEncodingException e) {
                e.printStackTrace();
            }
        }
        return c0407b;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            mo1182e();
        } catch (Exception unused) {
        }
    }
}

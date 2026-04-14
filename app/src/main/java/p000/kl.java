package p000;

import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import p000.dl;
import p000.jl;

/* loaded from: classes.dex */
public final class kl implements rl {

    /* renamed from: a */
    public static final Logger f2055a = Logger.getLogger(C0431b.class.getName());

    /* renamed from: b */
    public static final xm f2056b = xm.m3566d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: kl$a */
    public static final class C0430a implements kn {

        /* renamed from: a */
        public final wm f2057a;

        /* renamed from: b */
        public int f2058b;

        /* renamed from: c */
        public byte f2059c;

        /* renamed from: d */
        public int f2060d;

        /* renamed from: e */
        public int f2061e;

        /* renamed from: f */
        public short f2062f;

        public C0430a(wm wmVar) {
            this.f2057a = wmVar;
        }

        /* renamed from: K */
        public final void m1960K() {
            int i = this.f2060d;
            int m1956m = kl.m1956m(this.f2057a);
            this.f2061e = m1956m;
            this.f2058b = m1956m;
            byte readByte = (byte) (this.f2057a.readByte() & 255);
            this.f2059c = (byte) (this.f2057a.readByte() & 255);
            if (kl.f2055a.isLoggable(Level.FINE)) {
                kl.f2055a.fine(C0431b.m1962b(true, this.f2060d, this.f2058b, readByte, this.f2059c));
            }
            int readInt = this.f2057a.readInt() & Integer.MAX_VALUE;
            this.f2060d = readInt;
            if (readByte != 9) {
                kl.m1948e("%s != TYPE_CONTINUATION", new Object[]{Byte.valueOf(readByte)});
                throw null;
            }
            if (readInt == i) {
                return;
            }
            kl.m1948e("TYPE_CONTINUATION streamId changed", new Object[0]);
            throw null;
        }

        @Override // p000.kn, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // p000.kn
        /* renamed from: e */
        public ln mo370e() {
            return this.f2057a.mo370e();
        }

        @Override // p000.kn
        /* renamed from: v */
        public long mo371v(um umVar, long j) {
            while (true) {
                int i = this.f2061e;
                if (i != 0) {
                    long mo371v = this.f2057a.mo371v(umVar, Math.min(j, i));
                    if (mo371v == -1) {
                        return -1L;
                    }
                    this.f2061e = (int) (this.f2061e - mo371v);
                    return mo371v;
                }
                this.f2057a.mo1223A(this.f2062f);
                this.f2062f = (short) 0;
                if ((this.f2059c & 4) != 0) {
                    return -1L;
                }
                m1960K();
            }
        }
    }

    /* renamed from: kl$b */
    public static final class C0431b {

        /* renamed from: a */
        public static final String[] f2063a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

        /* renamed from: b */
        public static final String[] f2064b = new String[64];

        /* renamed from: c */
        public static final String[] f2065c = new String[256];

        static {
            int i = 0;
            int i2 = 0;
            while (true) {
                String[] strArr = f2065c;
                if (i2 >= strArr.length) {
                    break;
                }
                strArr[i2] = String.format("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
                i2++;
            }
            String[] strArr2 = f2064b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            int[] iArr = {1};
            strArr2[8] = "PADDED";
            for (int i3 = 0; i3 < 1; i3++) {
                int i4 = iArr[i3];
                f2064b[i4 | 8] = f2064b[i4] + "|PADDED";
            }
            String[] strArr3 = f2064b;
            strArr3[4] = "END_HEADERS";
            strArr3[32] = "PRIORITY";
            strArr3[36] = "END_HEADERS|PRIORITY";
            int[] iArr2 = {4, 32, 36};
            for (int i5 = 0; i5 < 3; i5++) {
                int i6 = iArr2[i5];
                for (int i7 = 0; i7 < 1; i7++) {
                    int i8 = iArr[i7];
                    int i9 = i8 | i6;
                    f2064b[i9] = f2064b[i8] + '|' + f2064b[i6];
                    f2064b[i9 | 8] = f2064b[i8] + '|' + f2064b[i6] + "|PADDED";
                }
            }
            while (true) {
                String[] strArr4 = f2064b;
                if (i >= strArr4.length) {
                    return;
                }
                if (strArr4[i] == null) {
                    strArr4[i] = f2065c[i];
                }
                i++;
            }
        }

        /* renamed from: a */
        public static String m1961a(byte b, byte b2) {
            if (b2 == 0) {
                return "";
            }
            if (b != 2 && b != 3) {
                if (b == 4 || b == 6) {
                    return b2 == 1 ? "ACK" : f2065c[b2];
                }
                if (b != 7 && b != 8) {
                    String[] strArr = f2064b;
                    String str = b2 < strArr.length ? strArr[b2] : f2065c[b2];
                    return (b != 5 || (b2 & 4) == 0) ? (b != 0 || (b2 & 32) == 0) ? str : str.replace("PRIORITY", "COMPRESSED") : str.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            return f2065c[b2];
        }

        /* renamed from: b */
        public static String m1962b(boolean z, int i, int i2, byte b, byte b2) {
            String[] strArr = f2063a;
            String format = b < strArr.length ? strArr[b] : String.format("0x%02x", Byte.valueOf(b));
            String m1961a = m1961a(b, b2);
            Object[] objArr = new Object[5];
            objArr[0] = z ? "<<" : ">>";
            objArr[1] = Integer.valueOf(i);
            objArr[2] = Integer.valueOf(i2);
            objArr[3] = format;
            objArr[4] = m1961a;
            return String.format("%s 0x%08x %5d %-13s %s", objArr);
        }
    }

    /* renamed from: kl$c */
    public static final class C0432c implements dl {

        /* renamed from: a */
        public final wm f2066a;

        /* renamed from: b */
        public final C0430a f2067b;

        /* renamed from: c */
        public final boolean f2068c;

        /* renamed from: d */
        public final jl.C0408a f2069d;

        public C0432c(wm wmVar, int i, boolean z) {
            this.f2066a = wmVar;
            this.f2068c = z;
            C0430a c0430a = new C0430a(wmVar);
            this.f2067b = c0430a;
            this.f2069d = new jl.C0408a(i, c0430a);
        }

        @Override // p000.dl
        /* renamed from: J */
        public void mo988J() {
            if (this.f2068c) {
                return;
            }
            xm mo1236w = this.f2066a.mo1236w(kl.f2056b.mo1723j());
            if (kl.f2055a.isLoggable(Level.FINE)) {
                kl.f2055a.fine(String.format("<< CONNECTION %s", mo1236w.mo1720f()));
            }
            if (kl.f2056b.equals(mo1236w)) {
                return;
            }
            kl.m1948e("Expected a connection header but was %s", new Object[]{mo1236w.mo1726m()});
            throw null;
        }

        /* renamed from: K */
        public final void m1963K(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            boolean z = (b & 1) != 0;
            if ((b & 32) != 0) {
                kl.m1948e("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
                throw null;
            }
            short readByte = (b & 8) != 0 ? (short) (this.f2066a.readByte() & 255) : (short) 0;
            interfaceC0274a.mo994g(z, i2, this.f2066a, kl.m1955l(i, b, readByte));
            this.f2066a.mo1223A(readByte);
        }

        /* renamed from: L */
        public final void m1964L(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i < 8) {
                kl.m1948e("TYPE_GOAWAY length < 8: %s", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            if (i2 != 0) {
                kl.m1948e("TYPE_GOAWAY streamId != 0", new Object[0]);
                throw null;
            }
            int readInt = this.f2066a.readInt();
            int readInt2 = this.f2066a.readInt();
            int i3 = i - 8;
            cl m539a = cl.m539a(readInt2);
            if (m539a == null) {
                kl.m1948e("TYPE_GOAWAY unexpected error code: %d", new Object[]{Integer.valueOf(readInt2)});
                throw null;
            }
            xm xmVar = xm.f3619e;
            if (i3 > 0) {
                xmVar = this.f2066a.mo1236w(i3);
            }
            interfaceC0274a.mo995h(readInt, m539a, xmVar);
        }

        /* renamed from: M */
        public final List<hl> m1965M(int i, short s, byte b, int i2) {
            C0430a c0430a = this.f2067b;
            c0430a.f2061e = i;
            c0430a.f2058b = i;
            c0430a.f2062f = s;
            c0430a.f2059c = b;
            c0430a.f2060d = i2;
            this.f2069d.m1844l();
            return this.f2069d.m1837e();
        }

        /* renamed from: N */
        public final void m1966N(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i2 == 0) {
                kl.m1948e("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
                throw null;
            }
            boolean z = (b & 1) != 0;
            short readByte = (b & 8) != 0 ? (short) (this.f2066a.readByte() & 255) : (short) 0;
            if ((b & 32) != 0) {
                m1968P(interfaceC0274a, i2);
                i -= 5;
            }
            interfaceC0274a.mo997j(false, z, i2, -1, m1965M(kl.m1955l(i, b, readByte), readByte, b, i2), il.HTTP_20_HEADERS);
        }

        /* renamed from: O */
        public final void m1967O(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i != 8) {
                kl.m1948e("TYPE_PING length != 8: %s", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            if (i2 != 0) {
                kl.m1948e("TYPE_PING streamId != 0", new Object[0]);
                throw null;
            }
            interfaceC0274a.mo991b((b & 1) != 0, this.f2066a.readInt(), this.f2066a.readInt());
        }

        /* renamed from: P */
        public final void m1968P(dl.InterfaceC0274a interfaceC0274a, int i) {
            int readInt = this.f2066a.readInt();
            interfaceC0274a.mo996i(i, readInt & Integer.MAX_VALUE, (this.f2066a.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
        }

        /* renamed from: Q */
        public final void m1969Q(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i != 5) {
                kl.m1948e("TYPE_PRIORITY length: %d != 5", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            if (i2 != 0) {
                m1968P(interfaceC0274a, i2);
            } else {
                kl.m1948e("TYPE_PRIORITY streamId == 0", new Object[0]);
                throw null;
            }
        }

        /* renamed from: R */
        public final void m1970R(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i2 == 0) {
                kl.m1948e("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
                throw null;
            }
            short readByte = (b & 8) != 0 ? (short) (this.f2066a.readByte() & 255) : (short) 0;
            interfaceC0274a.mo990a(i2, this.f2066a.readInt() & Integer.MAX_VALUE, m1965M(kl.m1955l(i - 4, b, readByte), readByte, b, i2));
        }

        /* renamed from: S */
        public final void m1971S(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i != 4) {
                kl.m1948e("TYPE_RST_STREAM length: %d != 4", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            if (i2 == 0) {
                kl.m1948e("TYPE_RST_STREAM streamId == 0", new Object[0]);
                throw null;
            }
            int readInt = this.f2066a.readInt();
            cl m539a = cl.m539a(readInt);
            if (m539a != null) {
                interfaceC0274a.mo992d(i2, m539a);
            } else {
                kl.m1948e("TYPE_RST_STREAM unexpected error code: %d", new Object[]{Integer.valueOf(readInt)});
                throw null;
            }
        }

        /* renamed from: T */
        public final void m1972T(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i2 != 0) {
                kl.m1948e("TYPE_SETTINGS streamId != 0", new Object[0]);
                throw null;
            }
            if ((b & 1) != 0) {
                if (i == 0) {
                    interfaceC0274a.mo998k();
                    return;
                } else {
                    kl.m1948e("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
                    throw null;
                }
            }
            if (i % 6 != 0) {
                kl.m1948e("TYPE_SETTINGS length %% 6 != 0: %s", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            pl plVar = new pl();
            for (int i3 = 0; i3 < i; i3 += 6) {
                short readShort = this.f2066a.readShort();
                int readInt = this.f2066a.readInt();
                switch (readShort) {
                    case 1:
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        break;
                    case 2:
                        if (readInt != 0 && readInt != 1) {
                            kl.m1948e("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                            throw null;
                        }
                        break;
                    case 3:
                        readShort = 4;
                        break;
                    case 4:
                        readShort = 7;
                        if (readInt < 0) {
                            kl.m1948e("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                            throw null;
                        }
                        break;
                    case 5:
                        if (readInt < 16384 || readInt > 16777215) {
                            kl.m1948e("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", new Object[]{Integer.valueOf(readInt)});
                            throw null;
                        }
                        break;
                        break;
                    default:
                        kl.m1948e("PROTOCOL_ERROR invalid settings id: %s", new Object[]{Short.valueOf(readShort)});
                        throw null;
                }
                plVar.m2749l(readShort, 0, readInt);
            }
            interfaceC0274a.mo999l(false, plVar);
            if (plVar.m2741d() >= 0) {
                this.f2069d.m1839g(plVar.m2741d());
            }
        }

        /* renamed from: U */
        public final void m1973U(dl.InterfaceC0274a interfaceC0274a, int i, byte b, int i2) {
            if (i != 4) {
                kl.m1948e("TYPE_WINDOW_UPDATE length !=4: %s", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            long readInt = this.f2066a.readInt() & 2147483647L;
            if (readInt != 0) {
                interfaceC0274a.mo993f(i2, readInt);
            } else {
                kl.m1948e("windowSizeIncrement was 0", new Object[]{Long.valueOf(readInt)});
                throw null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f2066a.close();
        }

        @Override // p000.dl
        /* renamed from: n */
        public boolean mo989n(dl.InterfaceC0274a interfaceC0274a) {
            try {
                this.f2066a.mo1235u(9L);
                int m1956m = kl.m1956m(this.f2066a);
                if (m1956m < 0 || m1956m > 16384) {
                    kl.m1948e("FRAME_SIZE_ERROR: %s", new Object[]{Integer.valueOf(m1956m)});
                    throw null;
                }
                byte readByte = (byte) (this.f2066a.readByte() & 255);
                byte readByte2 = (byte) (this.f2066a.readByte() & 255);
                int readInt = this.f2066a.readInt() & Integer.MAX_VALUE;
                if (kl.f2055a.isLoggable(Level.FINE)) {
                    kl.f2055a.fine(C0431b.m1962b(true, readInt, m1956m, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        m1963K(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 1:
                        m1966N(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 2:
                        m1969Q(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 3:
                        m1971S(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 4:
                        m1972T(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 5:
                        m1970R(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        m1967O(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 7:
                        m1964L(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    case 8:
                        m1973U(interfaceC0274a, m1956m, readByte2, readInt);
                        return true;
                    default:
                        this.f2066a.mo1223A(m1956m);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* renamed from: kl$d */
    public static final class C0433d implements el {

        /* renamed from: a */
        public final vm f2070a;

        /* renamed from: b */
        public final boolean f2071b;

        /* renamed from: c */
        public final um f2072c;

        /* renamed from: d */
        public final jl.C0409b f2073d;

        /* renamed from: e */
        public int f2074e;

        /* renamed from: f */
        public boolean f2075f;

        public C0433d(vm vmVar, boolean z) {
            this.f2070a = vmVar;
            this.f2071b = z;
            um umVar = new um();
            this.f2072c = umVar;
            this.f2073d = new jl.C0409b(umVar);
            this.f2074e = 16384;
        }

        @Override // p000.el
        /* renamed from: C */
        public synchronized void mo1090C(pl plVar) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            int i = 0;
            m1975L(0, plVar.m2750m() * 6, (byte) 4, (byte) 0);
            while (i < 10) {
                if (plVar.m2746i(i)) {
                    this.f2070a.writeShort(i == 4 ? 3 : i == 7 ? 4 : i);
                    this.f2070a.writeInt(plVar.m2740c(i));
                }
                i++;
            }
            this.f2070a.flush();
        }

        @Override // p000.el
        /* renamed from: D */
        public synchronized void mo1091D() {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            if (this.f2071b) {
                if (kl.f2055a.isLoggable(Level.FINE)) {
                    kl.f2055a.fine(String.format(">> CONNECTION %s", kl.f2056b.mo1720f()));
                }
                this.f2070a.write(kl.f2056b.mo1725l());
                this.f2070a.flush();
            }
        }

        /* renamed from: K */
        public void m1974K(int i, byte b, um umVar, int i2) {
            m1975L(i, i2, (byte) 0, b);
            if (i2 > 0) {
                this.f2070a.mo1014h(umVar, i2);
            }
        }

        /* renamed from: L */
        public void m1975L(int i, int i2, byte b, byte b2) {
            if (kl.f2055a.isLoggable(Level.FINE)) {
                kl.f2055a.fine(C0431b.m1962b(false, i, i2, b, b2));
            }
            int i3 = this.f2074e;
            if (i2 > i3) {
                kl.m1951h("FRAME_SIZE_ERROR length > %d: %d", new Object[]{Integer.valueOf(i3), Integer.valueOf(i2)});
                throw null;
            }
            if ((Integer.MIN_VALUE & i) != 0) {
                kl.m1951h("reserved bit set: %s", new Object[]{Integer.valueOf(i)});
                throw null;
            }
            kl.m1957n(this.f2070a, i2);
            this.f2070a.writeByte(b & 255);
            this.f2070a.writeByte(b2 & 255);
            this.f2070a.writeInt(i & Integer.MAX_VALUE);
        }

        /* renamed from: M */
        public void m1976M(boolean z, int i, List<hl> list) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            this.f2073d.m1852b(list);
            long m3247Y = this.f2072c.m3247Y();
            int min = (int) Math.min(this.f2074e, m3247Y);
            long j = min;
            byte b = m3247Y == j ? (byte) 4 : (byte) 0;
            if (z) {
                b = (byte) (b | 1);
            }
            m1975L(i, min, (byte) 1, b);
            this.f2070a.mo1014h(this.f2072c, j);
            if (m3247Y > j) {
                m1977N(i, m3247Y - j);
            }
        }

        /* renamed from: N */
        public final void m1977N(int i, long j) {
            while (j > 0) {
                int min = (int) Math.min(this.f2074e, j);
                long j2 = min;
                j -= j2;
                m1975L(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.f2070a.mo1014h(this.f2072c, j2);
            }
        }

        @Override // p000.el
        /* renamed from: a */
        public synchronized void mo1092a(int i, int i2, List<hl> list) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            this.f2073d.m1852b(list);
            long m3247Y = this.f2072c.m3247Y();
            int min = (int) Math.min(this.f2074e - 4, m3247Y);
            long j = min;
            m1975L(i, min + 4, (byte) 5, m3247Y == j ? (byte) 4 : (byte) 0);
            this.f2070a.writeInt(i2 & Integer.MAX_VALUE);
            this.f2070a.mo1014h(this.f2072c, j);
            if (m3247Y > j) {
                m1977N(i, m3247Y - j);
            }
        }

        @Override // p000.el
        /* renamed from: b */
        public synchronized void mo1093b(boolean z, int i, int i2) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            m1975L(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
            this.f2070a.writeInt(i);
            this.f2070a.writeInt(i2);
            this.f2070a.flush();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            this.f2075f = true;
            this.f2070a.close();
        }

        @Override // p000.el
        /* renamed from: d */
        public synchronized void mo1094d(int i, cl clVar) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            if (clVar.f415a == -1) {
                throw new IllegalArgumentException();
            }
            m1975L(i, 4, (byte) 3, (byte) 0);
            this.f2070a.writeInt(clVar.f415a);
            this.f2070a.flush();
        }

        @Override // p000.el
        /* renamed from: f */
        public synchronized void mo1095f(int i, long j) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                kl.m1951h("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", new Object[]{Long.valueOf(j)});
                throw null;
            }
            m1975L(i, 4, (byte) 8, (byte) 0);
            this.f2070a.writeInt((int) j);
            this.f2070a.flush();
        }

        @Override // p000.el
        public synchronized void flush() {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            this.f2070a.flush();
        }

        @Override // p000.el
        /* renamed from: g */
        public synchronized void mo1096g(int i, cl clVar, byte[] bArr) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            if (clVar.f415a == -1) {
                kl.m1951h("errorCode.httpCode == -1", new Object[0]);
                throw null;
            }
            m1975L(0, bArr.length + 8, (byte) 7, (byte) 0);
            this.f2070a.writeInt(i);
            this.f2070a.writeInt(clVar.f415a);
            if (bArr.length > 0) {
                this.f2070a.write(bArr);
            }
            this.f2070a.flush();
        }

        @Override // p000.el
        /* renamed from: i */
        public synchronized void mo1097i(boolean z, int i, um umVar, int i2) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            m1974K(i, z ? (byte) 1 : (byte) 0, umVar, i2);
        }

        @Override // p000.el
        /* renamed from: j */
        public synchronized void mo1098j(pl plVar) {
            if (this.f2075f) {
                throw new IOException("closed");
            }
            this.f2074e = plVar.m2744g(this.f2074e);
            m1975L(0, 0, (byte) 4, (byte) 1);
            this.f2070a.flush();
        }

        @Override // p000.el
        /* renamed from: m */
        public int mo1099m() {
            return this.f2074e;
        }

        @Override // p000.el
        /* renamed from: s */
        public synchronized void mo1100s(boolean z, boolean z2, int i, int i2, List<hl> list) {
            try {
                if (z2) {
                    throw new UnsupportedOperationException();
                }
                if (this.f2075f) {
                    throw new IOException("closed");
                }
                m1976M(z, i, list);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: e */
    public static /* synthetic */ IOException m1948e(String str, Object[] objArr) {
        m1954k(str, objArr);
        throw null;
    }

    /* renamed from: h */
    public static /* synthetic */ IllegalArgumentException m1951h(String str, Object[] objArr) {
        m1953j(str, objArr);
        throw null;
    }

    /* renamed from: j */
    public static IllegalArgumentException m1953j(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* renamed from: k */
    public static IOException m1954k(String str, Object... objArr) {
        throw new IOException(String.format(str, objArr));
    }

    /* renamed from: l */
    public static int m1955l(int i, byte b, short s) {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        m1954k("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
        throw null;
    }

    /* renamed from: m */
    public static int m1956m(wm wmVar) {
        return (wmVar.readByte() & 255) | ((wmVar.readByte() & 255) << 16) | ((wmVar.readByte() & 255) << 8);
    }

    /* renamed from: n */
    public static void m1957n(vm vmVar, int i) {
        vmVar.writeByte((i >>> 16) & 255);
        vmVar.writeByte((i >>> 8) & 255);
        vmVar.writeByte(i & 255);
    }

    @Override // p000.rl
    /* renamed from: a */
    public dl mo1958a(wm wmVar, boolean z) {
        return new C0432c(wmVar, 4096, z);
    }

    @Override // p000.rl
    /* renamed from: b */
    public el mo1959b(vm vmVar, boolean z) {
        return new C0433d(vmVar, z);
    }
}

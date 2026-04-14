package p000;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import p000.dl;

/* loaded from: classes.dex */
public final class ql implements rl {

    /* renamed from: a */
    public static final byte[] f2761a;

    /* renamed from: ql$a */
    public static final class C0558a implements dl {

        /* renamed from: a */
        public final wm f2762a;

        /* renamed from: b */
        public final boolean f2763b;

        /* renamed from: c */
        public final ml f2764c;

        public C0558a(wm wmVar, boolean z) {
            this.f2762a = wmVar;
            this.f2764c = new ml(wmVar);
            this.f2763b = z;
        }

        /* renamed from: K */
        public static IOException m2828K(String str, Object... objArr) {
            throw new IOException(String.format(str, objArr));
        }

        @Override // p000.dl
        /* renamed from: J */
        public void mo988J() {
        }

        /* renamed from: L */
        public final void m2829L(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            if (i2 != 8) {
                m2828K("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i2));
                throw null;
            }
            int readInt = this.f2762a.readInt() & Integer.MAX_VALUE;
            int readInt2 = this.f2762a.readInt();
            cl m541c = cl.m541c(readInt2);
            if (m541c != null) {
                interfaceC0274a.mo995h(readInt, m541c, xm.f3619e);
            } else {
                m2828K("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
                throw null;
            }
        }

        /* renamed from: M */
        public final void m2830M(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            interfaceC0274a.mo997j(false, false, this.f2762a.readInt() & Integer.MAX_VALUE, -1, this.f2764c.m2266f(i2 - 4), il.SPDY_HEADERS);
        }

        /* renamed from: N */
        public final void m2831N(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            if (i2 != 4) {
                m2828K("TYPE_PING length: %d != 4", Integer.valueOf(i2));
                throw null;
            }
            int readInt = this.f2762a.readInt();
            interfaceC0274a.mo991b(this.f2763b == ((readInt & 1) == 1), readInt, 0);
        }

        /* renamed from: O */
        public final void m2832O(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            if (i2 != 8) {
                m2828K("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i2));
                throw null;
            }
            int readInt = this.f2762a.readInt() & Integer.MAX_VALUE;
            int readInt2 = this.f2762a.readInt();
            cl m540b = cl.m540b(readInt2);
            if (m540b != null) {
                interfaceC0274a.mo992d(readInt, m540b);
            } else {
                m2828K("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt2));
                throw null;
            }
        }

        /* renamed from: P */
        public final void m2833P(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            int readInt = this.f2762a.readInt();
            if (i2 != (readInt * 8) + 4) {
                m2828K("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i2), Integer.valueOf(readInt));
                throw null;
            }
            pl plVar = new pl();
            for (int i3 = 0; i3 < readInt; i3++) {
                int readInt2 = this.f2762a.readInt();
                plVar.m2749l(readInt2 & 16777215, ((-16777216) & readInt2) >>> 24, this.f2762a.readInt());
            }
            interfaceC0274a.mo999l((i & 1) != 0, plVar);
        }

        /* renamed from: Q */
        public final void m2834Q(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            interfaceC0274a.mo997j(false, (i & 1) != 0, this.f2762a.readInt() & Integer.MAX_VALUE, -1, this.f2764c.m2266f(i2 - 4), il.SPDY_REPLY);
        }

        /* renamed from: R */
        public final void m2835R(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            int readInt = this.f2762a.readInt() & Integer.MAX_VALUE;
            int readInt2 = this.f2762a.readInt() & Integer.MAX_VALUE;
            this.f2762a.readShort();
            interfaceC0274a.mo997j((i & 2) != 0, (i & 1) != 0, readInt, readInt2, this.f2764c.m2266f(i2 - 10), il.SPDY_SYN_STREAM);
        }

        /* renamed from: S */
        public final void m2836S(dl.InterfaceC0274a interfaceC0274a, int i, int i2) {
            if (i2 != 8) {
                m2828K("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i2));
                throw null;
            }
            int readInt = this.f2762a.readInt() & Integer.MAX_VALUE;
            long readInt2 = this.f2762a.readInt() & Integer.MAX_VALUE;
            if (readInt2 != 0) {
                interfaceC0274a.mo993f(readInt, readInt2);
            } else {
                m2828K("windowSizeIncrement was 0", Long.valueOf(readInt2));
                throw null;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f2764c.m2263c();
        }

        @Override // p000.dl
        /* renamed from: n */
        public boolean mo989n(dl.InterfaceC0274a interfaceC0274a) {
            try {
                int readInt = this.f2762a.readInt();
                int readInt2 = this.f2762a.readInt();
                int i = ((-16777216) & readInt2) >>> 24;
                int i2 = readInt2 & 16777215;
                if (!((Integer.MIN_VALUE & readInt) != 0)) {
                    interfaceC0274a.mo994g((i & 1) != 0, readInt & Integer.MAX_VALUE, this.f2762a, i2);
                    return true;
                }
                int i3 = (2147418112 & readInt) >>> 16;
                int i4 = readInt & 65535;
                if (i3 != 3) {
                    throw new ProtocolException("version != 3: " + i3);
                }
                switch (i4) {
                    case 1:
                        m2835R(interfaceC0274a, i, i2);
                        return true;
                    case 2:
                        m2834Q(interfaceC0274a, i, i2);
                        return true;
                    case 3:
                        m2832O(interfaceC0274a, i, i2);
                        return true;
                    case 4:
                        m2833P(interfaceC0274a, i, i2);
                        return true;
                    case 5:
                    default:
                        this.f2762a.mo1223A(i2);
                        return true;
                    case de.LinePageIndicator_unselectedColor /* 6 */:
                        m2831N(interfaceC0274a, i, i2);
                        return true;
                    case 7:
                        m2829L(interfaceC0274a, i, i2);
                        return true;
                    case 8:
                        m2830M(interfaceC0274a, i, i2);
                        return true;
                    case 9:
                        m2836S(interfaceC0274a, i, i2);
                        return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }
    }

    /* renamed from: ql$b */
    public static final class C0559b implements el {

        /* renamed from: a */
        public final vm f2765a;

        /* renamed from: b */
        public final um f2766b;

        /* renamed from: c */
        public final vm f2767c;

        /* renamed from: d */
        public final boolean f2768d;

        /* renamed from: e */
        public boolean f2769e;

        public C0559b(vm vmVar, boolean z) {
            this.f2765a = vmVar;
            this.f2768d = z;
            Deflater deflater = new Deflater();
            deflater.setDictionary(ql.f2761a);
            um umVar = new um();
            this.f2766b = umVar;
            this.f2767c = dn.m1004b(new ym((jn) umVar, deflater));
        }

        @Override // p000.el
        /* renamed from: C */
        public synchronized void mo1090C(pl plVar) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            int m2750m = plVar.m2750m();
            this.f2765a.writeInt(-2147287036);
            this.f2765a.writeInt((((m2750m * 8) + 4) & 16777215) | 0);
            this.f2765a.writeInt(m2750m);
            for (int i = 0; i <= 10; i++) {
                if (plVar.m2746i(i)) {
                    this.f2765a.writeInt(((plVar.m2739b(i) & 255) << 24) | (i & 16777215));
                    this.f2765a.writeInt(plVar.m2740c(i));
                }
            }
            this.f2765a.flush();
        }

        @Override // p000.el
        /* renamed from: D */
        public synchronized void mo1091D() {
        }

        /* renamed from: K */
        public void m2837K(int i, int i2, um umVar, int i3) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            long j = i3;
            if (j > 16777215) {
                throw new IllegalArgumentException("FRAME_TOO_LARGE max size is 16Mib: " + i3);
            }
            this.f2765a.writeInt(i & Integer.MAX_VALUE);
            this.f2765a.writeInt(((i2 & 255) << 24) | (16777215 & i3));
            if (i3 > 0) {
                this.f2765a.mo1014h(umVar, j);
            }
        }

        /* renamed from: L */
        public final void m2838L(List<hl> list) {
            this.f2767c.writeInt(list.size());
            int size = list.size();
            for (int i = 0; i < size; i++) {
                xm xmVar = list.get(i).f1662a;
                this.f2767c.writeInt(xmVar.mo1723j());
                this.f2767c.mo1104k(xmVar);
                xm xmVar2 = list.get(i).f1663b;
                this.f2767c.writeInt(xmVar2.mo1723j());
                this.f2767c.mo1104k(xmVar2);
            }
            this.f2767c.flush();
        }

        @Override // p000.el
        /* renamed from: a */
        public void mo1092a(int i, int i2, List<hl> list) {
        }

        @Override // p000.el
        /* renamed from: b */
        public synchronized void mo1093b(boolean z, int i, int i2) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            if (z != (this.f2768d != ((i & 1) == 1))) {
                throw new IllegalArgumentException("payload != reply");
            }
            this.f2765a.writeInt(-2147287034);
            this.f2765a.writeInt(4);
            this.f2765a.writeInt(i);
            this.f2765a.flush();
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() {
            this.f2769e = true;
            al.m123b(this.f2765a, this.f2767c);
        }

        @Override // p000.el
        /* renamed from: d */
        public synchronized void mo1094d(int i, cl clVar) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            if (clVar.f416b == -1) {
                throw new IllegalArgumentException();
            }
            this.f2765a.writeInt(-2147287037);
            this.f2765a.writeInt(8);
            this.f2765a.writeInt(i & Integer.MAX_VALUE);
            this.f2765a.writeInt(clVar.f416b);
            this.f2765a.flush();
        }

        @Override // p000.el
        /* renamed from: f */
        public synchronized void mo1095f(int i, long j) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j);
            }
            this.f2765a.writeInt(-2147287031);
            this.f2765a.writeInt(8);
            this.f2765a.writeInt(i);
            this.f2765a.writeInt((int) j);
            this.f2765a.flush();
        }

        @Override // p000.el
        public synchronized void flush() {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            this.f2765a.flush();
        }

        @Override // p000.el
        /* renamed from: g */
        public synchronized void mo1096g(int i, cl clVar, byte[] bArr) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            if (clVar.f417c == -1) {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
            this.f2765a.writeInt(-2147287033);
            this.f2765a.writeInt(8);
            this.f2765a.writeInt(i);
            this.f2765a.writeInt(clVar.f417c);
            this.f2765a.flush();
        }

        @Override // p000.el
        /* renamed from: i */
        public synchronized void mo1097i(boolean z, int i, um umVar, int i2) {
            m2837K(i, z ? 1 : 0, umVar, i2);
        }

        @Override // p000.el
        /* renamed from: j */
        public void mo1098j(pl plVar) {
        }

        @Override // p000.el
        /* renamed from: m */
        public int mo1099m() {
            return 16383;
        }

        @Override // p000.el
        /* renamed from: s */
        public synchronized void mo1100s(boolean z, boolean z2, int i, int i2, List<hl> list) {
            if (this.f2769e) {
                throw new IOException("closed");
            }
            m2838L(list);
            int m3247Y = (int) (this.f2766b.m3247Y() + 10);
            int i3 = (z ? 1 : 0) | (z2 ? 2 : 0);
            this.f2765a.writeInt(-2147287039);
            this.f2765a.writeInt(((i3 & 255) << 24) | (m3247Y & 16777215));
            this.f2765a.writeInt(i & Integer.MAX_VALUE);
            this.f2765a.writeInt(Integer.MAX_VALUE & i2);
            this.f2765a.writeShort(0);
            this.f2765a.mo1105p(this.f2766b);
            this.f2765a.flush();
        }
    }

    static {
        try {
            f2761a = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(al.f89c.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // p000.rl
    /* renamed from: a */
    public dl mo1958a(wm wmVar, boolean z) {
        return new C0558a(wmVar, z);
    }

    @Override // p000.rl
    /* renamed from: b */
    public el mo1959b(vm vmVar, boolean z) {
        return new C0559b(vmVar, z);
    }
}

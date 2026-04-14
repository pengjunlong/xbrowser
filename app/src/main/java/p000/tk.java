package p000;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLProtocolException;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class tk {

    /* renamed from: a */
    public final List<ak> f3112a;

    /* renamed from: b */
    public int f3113b = 0;

    /* renamed from: c */
    public boolean f3114c;

    /* renamed from: d */
    public boolean f3115d;

    public tk(List<ak> list) {
        this.f3112a = list;
    }

    /* renamed from: a */
    public ak m3143a(SSLSocket sSLSocket) {
        ak akVar;
        int i = this.f3113b;
        int size = this.f3112a.size();
        while (true) {
            if (i >= size) {
                akVar = null;
                break;
            }
            akVar = this.f3112a.get(i);
            i++;
            if (akVar.m108g(sSLSocket)) {
                this.f3113b = i;
                break;
            }
        }
        if (akVar != null) {
            this.f3114c = m3145c(sSLSocket);
            uk.f3196b.mo2172b(akVar, sSLSocket, this.f3115d);
            return akVar;
        }
        throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f3115d + ", modes=" + this.f3112a + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
    }

    /* renamed from: b */
    public boolean m3144b(IOException iOException) {
        this.f3115d = true;
        if (!this.f3114c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        boolean z = iOException instanceof SSLHandshakeException;
        if ((z && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) {
            return false;
        }
        return z || (iOException instanceof SSLProtocolException);
    }

    /* renamed from: c */
    public final boolean m3145c(SSLSocket sSLSocket) {
        for (int i = this.f3113b; i < this.f3112a.size(); i++) {
            if (this.f3112a.get(i).m108g(sSLSocket)) {
                return true;
            }
        }
        return false;
    }
}

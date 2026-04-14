package p000;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public interface dk {

    /* renamed from: a */
    public static final dk f1110a = new C0273a();

    /* renamed from: dk$a */
    public static class C0273a implements dk {
        @Override // p000.dk
        /* renamed from: a */
        public List<InetAddress> mo987a(String str) {
            if (str != null) {
                return Arrays.asList(InetAddress.getAllByName(str));
            }
            throw new UnknownHostException("hostname == null");
        }
    }

    /* renamed from: a */
    List<InetAddress> mo987a(String str);
}

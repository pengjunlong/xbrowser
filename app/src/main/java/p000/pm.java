package p000;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* loaded from: classes.dex */
public final class pm implements HostnameVerifier {

    /* renamed from: a */
    public static final pm f2678a = new pm();

    /* renamed from: b */
    public static final Pattern f2679b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* renamed from: a */
    public static List<String> m2751a(X509Certificate x509Certificate) {
        List<String> m2752b = m2752b(x509Certificate, 7);
        List<String> m2752b2 = m2752b(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(m2752b.size() + m2752b2.size());
        arrayList.addAll(m2752b);
        arrayList.addAll(m2752b2);
        return arrayList;
    }

    /* renamed from: b */
    public static List<String> m2752b(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    /* renamed from: d */
    public static boolean m2753d(String str) {
        return f2679b.matcher(str).matches();
    }

    /* renamed from: c */
    public boolean m2754c(String str, X509Certificate x509Certificate) {
        return m2753d(str) ? m2757g(str, x509Certificate) : m2756f(str, x509Certificate);
    }

    /* renamed from: e */
    public final boolean m2755e(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains("*")) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String substring = lowerCase.substring(1);
            if (!str.endsWith(substring)) {
                return false;
            }
            int length = str.length() - substring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m2756f(String str, X509Certificate x509Certificate) {
        String m2589b;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> m2752b = m2752b(x509Certificate, 2);
        int size = m2752b.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (m2755e(lowerCase, m2752b.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (m2589b = new om(x509Certificate.getSubjectX500Principal()).m2589b("cn")) == null) {
            return false;
        }
        return m2755e(lowerCase, m2589b);
    }

    /* renamed from: g */
    public final boolean m2757g(String str, X509Certificate x509Certificate) {
        List<String> m2752b = m2752b(x509Certificate, 7);
        int size = m2752b.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(m2752b.get(i))) {
                return true;
            }
        }
        return false;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m2754c(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }
}

package p000;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class jk {

    /* renamed from: d */
    public static final Pattern f1912d = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");

    /* renamed from: e */
    public static final Pattern f1913e = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");

    /* renamed from: a */
    public final String f1914a;

    /* renamed from: b */
    public final String f1915b;

    /* renamed from: c */
    public final String f1916c;

    public jk(String str, String str2, String str3, String str4) {
        this.f1914a = str;
        this.f1915b = str2;
        this.f1916c = str4;
    }

    /* renamed from: c */
    public static jk m1824c(String str) {
        Matcher matcher = f1912d.matcher(str);
        if (!matcher.lookingAt()) {
            return null;
        }
        String lowerCase = matcher.group(1).toLowerCase(Locale.US);
        String lowerCase2 = matcher.group(2).toLowerCase(Locale.US);
        Matcher matcher2 = f1913e.matcher(str);
        String str2 = null;
        for (int end = matcher.end(); end < str.length(); end = matcher2.end()) {
            matcher2.region(end, str.length());
            if (!matcher2.lookingAt()) {
                return null;
            }
            String group = matcher2.group(1);
            if (group != null && group.equalsIgnoreCase("charset")) {
                String group2 = matcher2.group(2) != null ? matcher2.group(2) : matcher2.group(3);
                if (str2 != null && !group2.equalsIgnoreCase(str2)) {
                    throw new IllegalArgumentException("Multiple different charsets: " + str);
                }
                str2 = group2;
            }
        }
        return new jk(str, lowerCase, lowerCase2, str2);
    }

    /* renamed from: a */
    public Charset m1825a() {
        String str = this.f1916c;
        if (str != null) {
            return Charset.forName(str);
        }
        return null;
    }

    /* renamed from: b */
    public Charset m1826b(Charset charset) {
        String str = this.f1916c;
        return str != null ? Charset.forName(str) : charset;
    }

    /* renamed from: d */
    public String m1827d() {
        return this.f1915b;
    }

    public boolean equals(Object obj) {
        return (obj instanceof jk) && ((jk) obj).f1914a.equals(this.f1914a);
    }

    public int hashCode() {
        return this.f1914a.hashCode();
    }

    public String toString() {
        return this.f1914a;
    }
}

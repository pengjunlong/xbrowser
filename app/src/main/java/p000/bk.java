package p000;

import java.io.UnsupportedEncodingException;

/* loaded from: classes.dex */
public final class bk {
    /* renamed from: a */
    public static String m357a(String str, String str2) {
        try {
            return "Basic " + xm.m3567h((str + ":" + str2).getBytes("ISO-8859-1")).mo1718a();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}

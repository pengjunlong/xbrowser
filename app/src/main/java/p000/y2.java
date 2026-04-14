package p000;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;
import p000.ra;
import p000.x2;

/* loaded from: classes.dex */
public final class y2 {

    /* renamed from: a */
    public z2 f3638a;

    /* renamed from: b */
    public byte[] f3639b = null;

    /* renamed from: d */
    public sa<x2> f3641d = null;

    /* renamed from: c */
    public final ra<byte[]> f3640c = new ra<>(new j5());

    /* renamed from: y2$a */
    public class C0723a implements q5<x2> {
        public C0723a(y2 y2Var) {
        }

        @Override // p000.q5
        /* renamed from: a */
        public final n5<x2> mo1442a(int i) {
            return new x2.C0697a();
        }
    }

    public y2() {
        this.f3638a = null;
        this.f3638a = new z2();
    }

    /* renamed from: e */
    public static File m3582e() {
        return new File(t5.m3060e().getPath() + File.separator + "installationNum");
    }

    /* renamed from: f */
    public static SecretKey m3583f() {
        b4 m289a = b4.m289a();
        v4.m3280c(3, "APIKeyProvider", "Getting legacy apikey: " + m289a.f194b);
        String str = m289a.f194b;
        String m2977a = s5.m2977a(q3.m2766a());
        try {
            return new SecretKeySpec(SecretKeyFactory.getInstance("PBEWithSHA256And256BitAES-CBC-BC").generateSecret(new PBEKeySpec(str.toCharArray(), ByteBuffer.allocate(8).putLong(!TextUtils.isEmpty(m2977a) ? v5.m3303k(m2977a) : Long.MIN_VALUE).array(), 1000, 256)).getEncoded(), "AES");
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            v4.m3281d(4, "InstallationIdProvider", "Error in generate secret key", e);
            return null;
        }
    }

    @SuppressLint({"all"})
    /* renamed from: g */
    public static byte[] m3584g() {
        try {
            byte[] bArr = new byte[16];
            SecureRandom.getInstance("SHA1PRNG").nextBytes(bArr);
            return bArr;
        } catch (NoSuchAlgorithmException e) {
            v4.m3281d(4, "InstallationIdProvider", "Error in generating iv", e);
            return null;
        }
    }

    /* renamed from: a */
    public final void m3585a() {
        if (this.f3641d == null) {
            this.f3641d = new sa<>(m3582e(), "installationNum", 1, new C0723a(this));
            byte[] m3587c = m3587c(m3583f());
            if (m3587c == null || Build.VERSION.SDK_INT < 23) {
                return;
            }
            t5.m3061f(m3582e());
            m3586b(m3587c, ra.EnumC0561a.CRYPTO_ALGO_PADDING_7);
        }
    }

    /* renamed from: b */
    public final boolean m3586b(byte[] bArr, ra.EnumC0561a enumC0561a) {
        try {
            t5.m3061f(m3582e());
            byte[] m3584g = m3584g();
            byte[] m2847b = this.f3640c.m2847b(bArr, m3588d(), new IvParameterSpec(m3584g), enumC0561a);
            this.f3641d.m2982b(m2847b != null ? new x2(m2847b, m3584g, true, enumC0561a.ordinal()) : new x2(bArr, new byte[0], false, enumC0561a.ordinal()));
            return true;
        } catch (IOException e) {
            v4.m3281d(5, "InstallationIdProvider", "Error while generating UUID" + e.getMessage(), e);
            return false;
        }
    }

    /* renamed from: c */
    public final byte[] m3587c(Key key) {
        byte[] bArr = null;
        try {
            x2 m2981a = this.f3641d.m2981a();
            if (m2981a != null) {
                if (m2981a.f3428a) {
                    byte[] bArr2 = m2981a.f3429b;
                    byte[] bArr3 = m2981a.f3430c;
                    ra.EnumC0561a m2848a = ra.EnumC0561a.m2848a(m2981a.f3431d);
                    if (bArr2 != null && bArr3 != null) {
                        bArr = this.f3640c.m2846a(bArr3, key, new IvParameterSpec(bArr2), m2848a);
                    }
                } else {
                    bArr = m2981a.f3430c;
                }
            }
        } catch (IOException unused) {
            v4.m3280c(5, "InstallationIdProvider", "Error while reading Android Install Id. Deleting file.");
        }
        return bArr;
    }

    /* renamed from: d */
    public final Key m3588d() {
        return Build.VERSION.SDK_INT < 23 ? m3583f() : this.f3638a.m3705a();
    }
}

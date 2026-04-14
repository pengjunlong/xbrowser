package p000;

import android.annotation.SuppressLint;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: classes.dex */
public final class ra<ObjectType> {

    /* renamed from: a */
    public n5<ObjectType> f2786a;

    /* renamed from: ra$a */
    public enum EnumC0561a {
        NONE(""),
        CRYPTO_ALGO_PADDING_7("AES/CBC/PKCS7Padding"),
        CRYPTO_ALGO_PADDING_5("AES/CBC/PKCS5Padding");


        /* renamed from: a */
        public String f2791a;

        EnumC0561a(String str) {
            this.f2791a = str;
        }

        /* renamed from: a */
        public static EnumC0561a m2848a(int i) {
            for (EnumC0561a enumC0561a : values()) {
                if (enumC0561a.ordinal() == i) {
                    return enumC0561a;
                }
            }
            return NONE;
        }
    }

    public ra(n5<ObjectType> n5Var) {
        this.f2786a = n5Var;
    }

    /* renamed from: a */
    public final ObjectType m2846a(byte[] bArr, Key key, IvParameterSpec ivParameterSpec, EnumC0561a enumC0561a) {
        String str;
        if (bArr == null || key == null || enumC0561a == null) {
            str = "Cannot decrypt, invalid params.";
        } else {
            try {
                Cipher cipher = Cipher.getInstance(enumC0561a.f2791a);
                cipher.init(2, key, ivParameterSpec);
                return this.f2786a.mo1444b(new ByteArrayInputStream(cipher.doFinal(bArr)));
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                str = "Error in decrypt " + e.getMessage();
            }
        }
        v4.m3280c(5, "FlurryCrypto", str);
        return null;
    }

    @SuppressLint({"TrulyRandom"})
    /* renamed from: b */
    public final byte[] m2847b(ObjectType objecttype, Key key, IvParameterSpec ivParameterSpec, EnumC0561a enumC0561a) {
        String str;
        if (objecttype == null || key == null || enumC0561a == null) {
            str = "Cannot encrypt, invalid params.";
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            this.f2786a.mo1443a(byteArrayOutputStream, objecttype);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            try {
                Cipher cipher = Cipher.getInstance(enumC0561a.f2791a);
                cipher.init(1, key, ivParameterSpec);
                return cipher.doFinal(byteArray);
            } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                str = "Error in encrypt " + e.getMessage();
            }
        }
        v4.m3280c(5, "FlurryCrypto", str);
        return null;
    }
}

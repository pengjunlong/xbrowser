package p000;

import android.annotation.TargetApi;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.Key;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import javax.crypto.KeyGenerator;

/* loaded from: classes.dex */
public final class z2 {

    /* renamed from: a */
    public KeyStore f3755a;

    @TargetApi(23)
    public z2() {
        StringBuilder sb;
        if (Build.VERSION.SDK_INT < 23) {
            return;
        }
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.f3755a = keyStore;
            keyStore.load(null);
            if (this.f3755a == null || this.f3755a.containsAlias("fl.install.id.sec.key")) {
                return;
            }
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder("fl.install.id.sec.key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").setRandomizedEncryptionRequired(false).setDigests("SHA-256", "SHA-512").build());
            keyGenerator.generateKey();
        } catch (IOException e) {
            e = e;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (NullPointerException e2) {
            e = e2;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (InvalidAlgorithmParameterException e3) {
            e = e3;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (KeyStoreException e4) {
            e = e4;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (NoSuchAlgorithmException e5) {
            e = e5;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (NoSuchProviderException e6) {
            e = e6;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (CertificateException e7) {
            e = e7;
            sb = new StringBuilder("Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        } catch (Exception e8) {
            e = e8;
            sb = new StringBuilder("Unknown Error while generating Key");
            sb.append(e.getMessage());
            v4.m3281d(5, "KeystoreProvider", sb.toString(), e);
        }
    }

    /* renamed from: a */
    public final Key m3705a() {
        KeyStore keyStore;
        if (Build.VERSION.SDK_INT < 23 || (keyStore = this.f3755a) == null) {
            return null;
        }
        try {
            return keyStore.getKey("fl.install.id.sec.key", null);
        } catch (KeyStoreException | NoSuchAlgorithmException | UnrecoverableKeyException unused) {
            v4.m3280c(6, "KeystoreProvider", "Error in getting key.");
            return null;
        }
    }
}

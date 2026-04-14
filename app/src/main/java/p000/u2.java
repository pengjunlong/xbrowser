package p000;

import android.content.SharedPreferences;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import p000.a6;

/* loaded from: classes.dex */
public final class u2 extends c6 {

    /* renamed from: i */
    public String f3119i;

    /* renamed from: j */
    public boolean f3120j;

    /* renamed from: k */
    public AtomicBoolean f3121k;

    public u2() {
        super("AdvertisingIdProvider", a6.m48a(a6.EnumC0007b.PROVIDER));
        this.f3121k = new AtomicBoolean(false);
        this.f3119i = "";
        this.f3120j = false;
    }

    /* renamed from: r */
    public static AdvertisingIdClient.Info m3168r() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(q3.m2766a());
            return new AdvertisingIdClient.Info(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Exception e) {
            v4.m3287j("AdvertisingIdProvider", "GOOGLE PLAY SERVICES ERROR: " + e.getMessage());
            v4.m3287j("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        } catch (NoClassDefFoundError unused) {
            v4.m3287j("AdvertisingIdProvider", "There is a problem with the Google Play Services library, which is required for Android Advertising ID support. The Google Play Services library should be integrated in any app shipping in the Play Store that uses analytics or advertising.");
            return null;
        }
    }

    /* renamed from: a */
    public final void m3169a() {
        AdvertisingIdClient.Info m3168r = m3168r();
        if (m3168r != null) {
            this.f3119i = m3168r.getId();
            this.f3120j = !m3168r.isLimitAdTrackingEnabled();
            this.f3121k.set(true);
            if (m3168r != null) {
                h6.m1449d("advertising_id", m3168r.getId());
                boolean isLimitAdTrackingEnabled = m3168r.isLimitAdTrackingEnabled();
                SharedPreferences.Editor edit = q3.m2766a().getSharedPreferences("FLURRY_SHARED_PREFERENCES", 0).edit();
                edit.putBoolean(String.format(Locale.US, "com.flurry.sdk.%s", "ad_tracking_enabled"), isLimitAdTrackingEnabled);
                edit.apply();
            }
        }
    }
}

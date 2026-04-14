package p000;

import android.location.Location;
import android.os.Build;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class q9 extends ga {

    /* renamed from: a */
    public final int f2707a;

    /* renamed from: b */
    public boolean f2708b;

    /* renamed from: c */
    public boolean f2709c;

    /* renamed from: d */
    public final Location f2710d;

    public q9(int i, boolean z, boolean z2, Location location) {
        this.f2707a = i;
        this.f2708b = z;
        this.f2709c = z2;
        this.f2710d = location;
    }

    @Override // p000.ja
    /* renamed from: a */
    public final JSONObject mo54a() {
        Location location;
        double d;
        double d2;
        boolean z;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("fl.report.location.enabled", this.f2708b);
        if (this.f2708b) {
            jSONObject.put("fl.location.permission.status", this.f2709c);
            if (this.f2709c && (location = this.f2710d) != null) {
                boolean z2 = false;
                double d3 = 0.0d;
                if (Build.VERSION.SDK_INT >= 26) {
                    d3 = location.getVerticalAccuracyMeters();
                    d = this.f2710d.getBearingAccuracyDegrees();
                    double speedAccuracyMetersPerSecond = this.f2710d.getSpeedAccuracyMetersPerSecond();
                    boolean hasBearingAccuracy = this.f2710d.hasBearingAccuracy();
                    z = this.f2710d.hasSpeedAccuracy();
                    d2 = speedAccuracyMetersPerSecond;
                    z2 = hasBearingAccuracy;
                } else {
                    d = 0.0d;
                    d2 = 0.0d;
                    z = false;
                }
                jSONObject.put("fl.precision.value", this.f2707a);
                jSONObject.put("fl.latitude.value", this.f2710d.getLatitude());
                jSONObject.put("fl.longitude.value", this.f2710d.getLongitude());
                jSONObject.put("fl.horizontal.accuracy.value", this.f2710d.getAccuracy());
                jSONObject.put("fl.time.epoch.value", this.f2710d.getTime());
                if (Build.VERSION.SDK_INT >= 17) {
                    jSONObject.put("fl.time.uptime.value", TimeUnit.NANOSECONDS.toMillis(this.f2710d.getElapsedRealtimeNanos()));
                }
                jSONObject.put("fl.altitude.value", this.f2710d.getAltitude());
                jSONObject.put("fl.vertical.accuracy.value", d3);
                jSONObject.put("fl.bearing.value", this.f2710d.getBearing());
                jSONObject.put("fl.speed.value", this.f2710d.getSpeed());
                jSONObject.put("fl.bearing.accuracy.available", z2);
                jSONObject.put("fl.speed.accuracy.available", z);
                jSONObject.put("fl.bearing.accuracy.degrees", d);
                jSONObject.put("fl.speed.accuracy.meters.per.sec", d2);
            }
        }
        return jSONObject;
    }
}

package p000;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p000.m7;

/* loaded from: classes.dex */
public final class l7 extends ha {

    /* renamed from: e */
    public static final AtomicInteger f2094e = new AtomicInteger(0);

    public l7(ja jaVar) {
        super(jaVar);
    }

    /* renamed from: h */
    public static m2 m2043h(String str, Map<String, String> map, boolean z, boolean z2, long j, long j2) {
        HashMap hashMap;
        if (map.size() > 10) {
            hashMap = new HashMap();
            hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
            map.clear();
        } else {
            hashMap = null;
        }
        e6.m1041a().m1042b(new l7(new m7(v5.m3294b(str), f2094e.incrementAndGet(), m7.EnumC0459a.CUSTOM_EVENT, map, hashMap, new ArrayList(), z, z2, j, j2)));
        return m2.kFlurryEventRecorded;
    }

    /* renamed from: i */
    public static l7 m2044i(String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2) {
        return new l7(new m7(str, i, map, map2, j, SystemClock.elapsedRealtime(), j2));
    }

    @Override // p000.ka
    /* renamed from: a */
    public final ia mo55a() {
        return ia.ANALYTICS_EVENT;
    }
}

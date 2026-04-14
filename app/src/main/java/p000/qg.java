package p000;

import android.util.Log;
import java.io.File;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class qg extends ub<String> {
    @Override // p000.ub, p000.bc
    /* renamed from: b */
    public String mo309b() {
        return "browser.blacklist";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: d */
    public String mo311d() {
        return "browser.blacklist";
    }

    @Override // p000.ub, p000.bc
    /* renamed from: e */
    public int mo312e() {
        return 5;
    }

    @Override // p000.ub
    /* renamed from: j */
    public ArrayList<String> mo95j(Object obj, int i) {
        if (i == 5) {
            String mo310c = mo310c();
            try {
                File file = new File(ee.m1062d().m1063a(mo310c, 1));
                String m1063a = ee.m1062d().m1063a(mo310c, 9);
                qc.m2776c(file, new File(m1063a));
                rd.m2851M().A0("black-list", m1063a);
            } catch (Exception e) {
                rd.m2851M().A0("black-list", null);
                e.printStackTrace();
            }
        }
        Log.i("ad-block", "load total rules:" + id.d0().a0());
        return new ArrayList<>();
    }
}

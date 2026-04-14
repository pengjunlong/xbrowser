package p000;

import android.text.TextUtils;
import java.util.HashMap;
import p000.ke;

/* loaded from: classes.dex */
public class ac implements vb {

    /* renamed from: ac$a */
    public class C0010a implements ke.InterfaceC0425c {

        /* renamed from: a */
        public final /* synthetic */ String f39a;

        /* renamed from: b */
        public final /* synthetic */ ub f40b;

        /* renamed from: c */
        public final /* synthetic */ cc f41c;

        public C0010a(ac acVar, String str, ub ubVar, cc ccVar) {
            this.f39a = str;
            this.f40b = ubVar;
            this.f41c = ccVar;
        }

        @Override // p000.ke.InterfaceC0425c
        /* renamed from: a */
        public void mo58a(String str) {
            sh shVar = new sh();
            shVar.f2972a = this.f39a;
            shVar.f2973b = str;
            this.f40b.mo314g(shVar, 7);
            cc ccVar = this.f41c;
            if (ccVar != null) {
                ccVar.mo399a(this.f40b);
            }
        }
    }

    public ac() {
        zg zgVar = new zg(false);
        zgVar.mo308a("trans://browser.trans");
        zgVar.mo316i("browser.trans");
        dc.m953e().m963k(zgVar);
    }

    @Override // p000.vb
    /* renamed from: a */
    public void mo57a(String str, boolean z, cc ccVar, HashMap<String, Object> hashMap) {
        ub ubVar = (ub) dc.m953e().m962j(str);
        if (ubVar == null) {
            throw new IllegalStateException("the data source not register");
        }
        try {
            String str2 = (String) hashMap.get("keyword");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            ke.m1913h().m1920k(str2, new C0010a(this, str2, ubVar, ccVar), 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.Locale;

/* loaded from: classes.dex */
public final class h3 extends ta<g3> {

    /* renamed from: j */
    public BroadcastReceiver f1579j;

    /* renamed from: h3$a */
    public class C0358a extends BroadcastReceiver {
        public C0358a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            h3.this.m3070t(h3.m1439x());
        }
    }

    /* renamed from: h3$b */
    public class C0359b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f1581c;

        public C0359b(h3 h3Var, va vaVar) {
            this.f1581c = vaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            this.f1581c.mo927a(h3.m1439x());
        }
    }

    public h3() {
        super("LocaleProvider");
        this.f1579j = new C0358a();
        Context m2766a = q3.m2766a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.LOCALE_CHANGED");
        if (m2766a != null) {
            m2766a.registerReceiver(this.f1579j, intentFilter);
        } else {
            v4.m3280c(6, "LocaleProvider", "Context is null when initializing.");
        }
    }

    /* renamed from: x */
    public static g3 m1439x() {
        return new g3(Locale.getDefault().getLanguage(), Locale.getDefault().getCountry());
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<g3> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0359b(this, vaVar));
    }
}

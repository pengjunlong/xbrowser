package p000;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import java.util.TimeZone;

/* loaded from: classes.dex */
public final class a4 extends ta<String> {

    /* renamed from: j */
    public BroadcastReceiver f15j;

    /* renamed from: a4$a */
    public class C0002a extends BroadcastReceiver {
        public C0002a() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            a4.this.m3070t(TimeZone.getDefault().getID());
        }
    }

    /* renamed from: a4$b */
    public class C0003b extends x5 {

        /* renamed from: c */
        public final /* synthetic */ va f17c;

        public C0003b(a4 a4Var, va vaVar) {
            this.f17c = vaVar;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            this.f17c.mo927a(TimeZone.getDefault().getID());
        }
    }

    public a4() {
        super("TimeZoneProvider");
        this.f15j = new C0002a();
        Context m2766a = q3.m2766a();
        IntentFilter intentFilter = new IntentFilter("android.intent.action.TIMEZONE_CHANGED");
        if (m2766a != null) {
            m2766a.registerReceiver(this.f15j, intentFilter);
        } else {
            v4.m3280c(6, "TimeZoneProvider", "Context is null when initializing.");
        }
    }

    @Override // p000.ta
    /* renamed from: s */
    public final void mo37s(va<String> vaVar) {
        super.mo37s(vaVar);
        mo395l(new C0003b(this, vaVar));
    }
}

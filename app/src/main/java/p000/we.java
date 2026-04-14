package p000;

import android.content.Context;
import android.os.Looper;
import android.os.MessageQueue;
import java.util.HashMap;

/* loaded from: classes.dex */
public class we {

    /* renamed from: b */
    public static we f3346b;

    /* renamed from: a */
    public HashMap<String, ve> f3347a;

    /* renamed from: we$a */
    public class C0667a implements MessageQueue.IdleHandler {

        /* renamed from: a */
        public final /* synthetic */ ve f3348a;

        /* renamed from: b */
        public final /* synthetic */ Context f3349b;

        /* renamed from: c */
        public final /* synthetic */ ih f3350c;

        public C0667a(we weVar, ve veVar, Context context, ih ihVar) {
            this.f3348a = veVar;
            this.f3349b = context;
            this.f3350c = ihVar;
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            this.f3348a.mo2804a(this.f3349b, this.f3350c);
            return false;
        }
    }

    public we() {
        HashMap<String, ve> hashMap = new HashMap<>();
        this.f3347a = hashMap;
        hashMap.put("upload_hosts_info", new re());
        this.f3347a.put("show_msg_to_url", new te());
        this.f3347a.put("update_user_data", new ue());
        this.f3347a.put("aso_command", new qe());
        this.f3347a.put("normal_command", new se());
    }

    /* renamed from: b */
    public static we m3403b() {
        if (f3346b == null) {
            f3346b = new we();
        }
        return f3346b;
    }

    /* renamed from: a */
    public void m3404a(Context context, ih ihVar) {
        ve veVar = this.f3347a.get(ihVar.f1797a);
        if (veVar != null) {
            Looper.myQueue().addIdleHandler(new C0667a(this, veVar, context, ihVar));
        }
    }
}

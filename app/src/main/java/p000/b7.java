package p000;

/* loaded from: classes.dex */
public interface b7 {

    /* renamed from: b7$a */
    public enum EnumC0050a {
        DO_NOT_FLUSH("DO_NOT_FLUSH"),
        REASON_STICKY_SET_COMPLETE("Sticky set is complete"),
        REASON_APP_STATE_CHANGE("App State has changed"),
        REASON_SESSION_FINALIZE("Session Finalized"),
        REASON_APP_CRASH("App crashed"),
        REASON_FORCE_FLUSH("Force to Flush"),
        REASON_STARTUP("App Started"),
        REASON_PUSH_TOKEN_REFRESH("Push Token Refreshed"),
        REASON_DATA_DELETION("Delete Data");


        /* renamed from: a */
        public final String f214a;

        EnumC0050a(String str) {
            this.f214a = str;
        }
    }

    /* renamed from: b */
    void mo305b(ka kaVar);
}

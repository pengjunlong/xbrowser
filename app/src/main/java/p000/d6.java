package p000;

import java.io.File;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import p000.a6;

/* loaded from: classes.dex */
public final class d6 extends c6 implements la {

    /* renamed from: i */
    public PriorityQueue<String> f929i;

    /* renamed from: d6$a */
    public class C0229a extends x5 {

        /* renamed from: c */
        public final /* synthetic */ List f930c;

        public C0229a(List list) {
            this.f930c = list;
        }

        @Override // p000.x5
        /* renamed from: a */
        public final void mo38a() {
            d6.this.f929i.addAll(this.f930c);
            d6.this.m934t();
        }
    }

    public d6() {
        super("FrameLogTestHandler", a6.m48a(a6.EnumC0007b.CORE));
        this.f929i = null;
        this.f929i = new PriorityQueue<>(4, new k6());
    }

    @Override // p000.la
    /* renamed from: a */
    public final void mo299a() {
    }

    @Override // p000.la
    /* renamed from: i */
    public final void mo301i(List<String> list) {
        if (list.size() == 0) {
            v4.m3287j("FrameLogTestHandler", "File List is null or empty");
            return;
        }
        v4.m3287j("FrameLogTestHandler", "Number of files being added:" + list.toString());
        mo395l(new C0229a(list));
    }

    /* renamed from: s */
    public final synchronized void m933s(String str, boolean z) {
        v4.m3287j("FrameLogTestHandler", "File move to test folder for file: " + str + " fileMoved:" + z);
        v4.m3280c(2, "FrameLogTestHandler", "Deleting file " + str + " deleted " + i6.m1604b(str));
        m934t();
    }

    /* renamed from: t */
    public final void m934t() {
        v4.m3287j("FrameLogTestHandler", " Starting processNextFile " + this.f929i.size());
        if (this.f929i.peek() == null) {
            v4.m3287j("FrameLogTestHandler", "No file present to process.");
            return;
        }
        String poll = this.f929i.poll();
        if (i6.m1606d(poll)) {
            File file = new File(poll);
            boolean m2295c = na.m2295c(file, new File(t5.m3056a().toString() + File.separator + "fCompletedInApp", String.format(Locale.US, "completedInApp-%d", Long.valueOf(System.currentTimeMillis()))));
            if (m2295c) {
                m2295c = file.delete();
            }
            m933s(poll, m2295c);
        }
    }
}

package p000;

/* loaded from: classes.dex */
public abstract class wk implements Runnable {

    /* renamed from: a */
    public final String f3401a;

    public wk(String str, Object... objArr) {
        this.f3401a = String.format(str, objArr);
    }

    /* renamed from: c */
    public abstract void mo1204c();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f3401a);
        try {
            mo1204c();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}

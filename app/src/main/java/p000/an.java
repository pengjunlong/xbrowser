package p000;

import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
public class an extends ln {

    /* renamed from: e */
    public ln f92e;

    public an(ln lnVar) {
        if (lnVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f92e = lnVar;
    }

    @Override // p000.ln
    /* renamed from: a */
    public ln mo144a() {
        return this.f92e.mo144a();
    }

    @Override // p000.ln
    /* renamed from: b */
    public ln mo145b() {
        return this.f92e.mo145b();
    }

    @Override // p000.ln
    /* renamed from: c */
    public long mo146c() {
        return this.f92e.mo146c();
    }

    @Override // p000.ln
    /* renamed from: d */
    public ln mo147d(long j) {
        return this.f92e.mo147d(j);
    }

    @Override // p000.ln
    /* renamed from: e */
    public boolean mo148e() {
        return this.f92e.mo148e();
    }

    @Override // p000.ln
    /* renamed from: f */
    public void mo149f() {
        this.f92e.mo149f();
    }

    @Override // p000.ln
    /* renamed from: g */
    public ln mo150g(long j, TimeUnit timeUnit) {
        return this.f92e.mo150g(j, timeUnit);
    }

    @Override // p000.ln
    /* renamed from: h */
    public long mo151h() {
        return this.f92e.mo151h();
    }

    /* renamed from: i */
    public final ln m152i() {
        return this.f92e;
    }

    /* renamed from: j */
    public final an m153j(ln lnVar) {
        if (lnVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.f92e = lnVar;
        return this;
    }
}

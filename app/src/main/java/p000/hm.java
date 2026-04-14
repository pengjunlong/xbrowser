package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class hm extends Exception {

    /* renamed from: b */
    public static final Method f1665b;

    /* renamed from: a */
    public IOException f1666a;

    static {
        Method method;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            method = null;
        }
        f1665b = method;
    }

    public hm(IOException iOException) {
        super(iOException);
        this.f1666a = iOException;
    }

    /* renamed from: a */
    public void m1575a(IOException iOException) {
        m1576b(iOException, this.f1666a);
        this.f1666a = iOException;
    }

    /* renamed from: b */
    public final void m1576b(IOException iOException, IOException iOException2) {
        Method method = f1665b;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: c */
    public IOException m1577c() {
        return this.f1666a;
    }
}

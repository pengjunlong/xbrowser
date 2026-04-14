package p000;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class xk<T> {

    /* renamed from: a */
    public final Class<?> f3598a;

    /* renamed from: b */
    public final String f3599b;

    /* renamed from: c */
    public final Class[] f3600c;

    public xk(Class<?> cls, String str, Class... clsArr) {
        this.f3598a = cls;
        this.f3599b = str;
        this.f3600c = clsArr;
    }

    /* renamed from: b */
    public static Method m3553b(Class<?> cls, String str, Class[] clsArr) {
        try {
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public final Method m3554a(Class<?> cls) {
        Class<?> cls2;
        String str = this.f3599b;
        if (str == null) {
            return null;
        }
        Method m3553b = m3553b(cls, str, this.f3600c);
        if (m3553b == null || (cls2 = this.f3598a) == null || cls2.isAssignableFrom(m3553b.getReturnType())) {
            return m3553b;
        }
        return null;
    }

    /* renamed from: c */
    public Object m3555c(T t, Object... objArr) {
        Method m3554a = m3554a(t.getClass());
        if (m3554a == null) {
            throw new AssertionError("Method " + this.f3599b + " not supported for object " + t);
        }
        try {
            return m3554a.invoke(t, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + m3554a);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    /* renamed from: d */
    public Object m3556d(T t, Object... objArr) {
        Method m3554a = m3554a(t.getClass());
        if (m3554a == null) {
            return null;
        }
        try {
            return m3554a.invoke(t, objArr);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public Object m3557e(T t, Object... objArr) {
        try {
            return m3556d(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* renamed from: f */
    public Object m3558f(T t, Object... objArr) {
        try {
            return m3555c(t, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* renamed from: g */
    public boolean m3559g(T t) {
        return m3554a(t.getClass()) != null;
    }
}

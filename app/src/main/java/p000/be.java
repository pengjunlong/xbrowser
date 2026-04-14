package p000;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.xbrowser.play.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class be {

    /* renamed from: a */
    public int f220a = 0;

    /* renamed from: b */
    public int f221b = 0;

    /* renamed from: c */
    public ArrayList<Character> f222c = new ArrayList<>();

    /* renamed from: d */
    public int f223d;

    /* renamed from: e */
    public int f224e;

    /* renamed from: f */
    public MotionEvent f225f;

    /* renamed from: g */
    public InterfaceC0051a f226g;

    /* renamed from: be$a */
    public interface InterfaceC0051a {
        /* renamed from: a */
        void mo320a(String str);
    }

    public be(Context context, InterfaceC0051a interfaceC0051a) {
        this.f226g = null;
        this.f226g = interfaceC0051a;
        this.f223d = ViewConfiguration.get(context).getScaledTouchSlop();
        this.f224e = context.getResources().getDimensionPixelSize(R.dimen.gesture_min_delta_slot);
    }

    /* renamed from: a */
    public char m317a(MotionEvent motionEvent, MotionEvent motionEvent2) {
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float x2 = motionEvent2.getX() - x;
        float y2 = motionEvent2.getY() - y;
        if (Math.abs(x2) > Math.abs(y2)) {
            if (x2 <= 0.0f || x2 <= this.f223d) {
                return (x2 >= 0.0f || Math.abs(x2) <= ((float) this.f223d)) ? '-' : 'L';
            }
            return 'R';
        }
        if (Math.abs(y2) <= Math.abs(x2)) {
            return '-';
        }
        if (y2 <= 0.0f || y2 <= this.f223d) {
            return (y2 >= 0.0f || Math.abs(y2) <= ((float) this.f223d)) ? '-' : 'U';
        }
        return 'D';
    }

    /* renamed from: b */
    public String m318b() {
        StringBuffer stringBuffer = new StringBuffer();
        Iterator<Character> it = this.f222c.iterator();
        while (it.hasNext()) {
            stringBuffer.append(it.next().charValue());
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005d, code lost:
    
        if (r3 != 'U') goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ab, code lost:
    
        if (r3 != r2.get(r2.size() - 1).charValue()) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (java.lang.Math.toDegrees(java.lang.Math.atan(r2 / r1)) < 30.0d) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007f, code lost:
    
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007d, code lost:
    
        if (java.lang.Math.toDegrees(java.lang.Math.atan(r1 / r2)) < 30.0d) goto L31;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m319c(MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        if (motionEvent.getAction() != 0) {
            if (motionEvent.getAction() == 2) {
                MotionEvent motionEvent2 = this.f225f;
                if (motionEvent2 == null) {
                    return false;
                }
                float x2 = motionEvent2.getX();
                float y2 = this.f225f.getY();
                float abs = Math.abs(x - x2);
                float abs2 = Math.abs(y - y2);
                int i = this.f224e;
                if (abs > i || abs2 > i) {
                    char m317a = m317a(this.f225f, motionEvent);
                    if (m317a != 'D') {
                        if (m317a == 'L' || m317a == 'R') {
                        }
                        boolean z = false;
                        int i2 = (int) ((abs * abs) + (abs2 * abs2));
                        if (!this.f222c.isEmpty()) {
                            ArrayList<Character> arrayList = this.f222c;
                        }
                        this.f222c.add(Character.valueOf(m317a));
                        if (z) {
                            this.f221b += i2;
                        } else {
                            this.f220a += i2;
                        }
                    }
                }
            } else if (motionEvent.getAction() == 1) {
                if (this.f220a < this.f221b) {
                    this.f226g.mo320a(m318b());
                }
                this.f220a = 0;
                this.f221b = 0;
                this.f222c.clear();
            }
            return false;
        }
        this.f225f = MotionEvent.obtain(motionEvent);
        return false;
    }
}

package p000;

import android.view.ContextMenu;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;
import p000.ob;

/* loaded from: classes.dex */
public class cd implements ob.InterfaceC0493a {

    /* renamed from: l */
    public static cd f307l;

    /* renamed from: b */
    public FrameLayout f309b;

    /* renamed from: d */
    public FrameLayout f311d;

    /* renamed from: f */
    public Button f313f;

    /* renamed from: g */
    public PopupWindow f314g;

    /* renamed from: i */
    public int f316i;

    /* renamed from: j */
    public int f317j;

    /* renamed from: k */
    public int f318k;

    /* renamed from: a */
    public BrowserActivity f308a = null;

    /* renamed from: c */
    public boolean f310c = false;

    /* renamed from: e */
    public CharSequence f312e = "1.0x";

    /* renamed from: h */
    public Runnable f315h = new RunnableC0065a();

    /* renamed from: cd$a */
    public class RunnableC0065a implements Runnable {
        public RunnableC0065a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            PopupWindow popupWindow = cd.this.f314g;
            if (popupWindow == null || !popupWindow.isShowing()) {
                cd.this.m408f();
            }
        }
    }

    /* renamed from: cd$b */
    public class ViewOnClickListenerC0066b implements View.OnClickListener {
        public ViewOnClickListenerC0066b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.m413l();
        }
    }

    /* renamed from: cd$c */
    public class ViewOnClickListenerC0067c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f321a;

        public ViewOnClickListenerC0067c(TextView textView) {
            this.f321a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f321a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$d */
    public class ViewOnClickListenerC0068d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f323a;

        public ViewOnClickListenerC0068d(TextView textView) {
            this.f323a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f323a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$e */
    public class ViewOnClickListenerC0069e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f325a;

        public ViewOnClickListenerC0069e(TextView textView) {
            this.f325a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f325a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$f */
    public class ViewOnClickListenerC0070f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f327a;

        public ViewOnClickListenerC0070f(TextView textView) {
            this.f327a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f327a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$g */
    public class ViewOnClickListenerC0071g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f329a;

        public ViewOnClickListenerC0071g(TextView textView) {
            this.f329a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f329a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$h */
    public class ViewOnClickListenerC0072h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ TextView f331a;

        public ViewOnClickListenerC0072h(TextView textView) {
            this.f331a = textView;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            cd.this.f312e = this.f331a.getText();
            cd.this.m414m();
            cd.this.f314g.dismiss();
        }
    }

    /* renamed from: cd$i */
    public class C0073i implements PopupWindow.OnDismissListener {
        public C0073i() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            cd.this.m409h();
        }
    }

    /* renamed from: g */
    public static cd m405g() {
        if (f307l == null) {
            f307l = new cd();
        }
        return f307l;
    }

    @Override // p000.ob.InterfaceC0493a
    /* renamed from: D */
    public void mo406D(ob obVar, ContextMenu.ContextMenuInfo contextMenuInfo) {
    }

    /* renamed from: e */
    public final void m407e(View view) {
        TextView textView = (TextView) view.findViewById(R.id.speed_1);
        m415n(textView);
        textView.setClickable(true);
        textView.setOnClickListener(new ViewOnClickListenerC0067c(textView));
        TextView textView2 = (TextView) view.findViewById(R.id.speed_2);
        m415n(textView2);
        textView2.setClickable(true);
        textView2.setOnClickListener(new ViewOnClickListenerC0068d(textView2));
        TextView textView3 = (TextView) view.findViewById(R.id.speed_3);
        m415n(textView3);
        textView3.setClickable(true);
        textView3.setOnClickListener(new ViewOnClickListenerC0069e(textView3));
        TextView textView4 = (TextView) view.findViewById(R.id.speed_4);
        m415n(textView4);
        textView4.setClickable(true);
        textView4.setOnClickListener(new ViewOnClickListenerC0070f(textView4));
        TextView textView5 = (TextView) view.findViewById(R.id.speed_5);
        m415n(textView5);
        textView5.setClickable(true);
        textView5.setOnClickListener(new ViewOnClickListenerC0071g(textView5));
        TextView textView6 = (TextView) view.findViewById(R.id.speed_6);
        m415n(textView6);
        textView6.setClickable(true);
        textView6.setOnClickListener(new ViewOnClickListenerC0072h(textView6));
    }

    /* renamed from: f */
    public void m408f() {
        this.f311d.removeView(this.f309b);
        this.f310c = false;
    }

    /* renamed from: h */
    public final void m409h() {
        this.f308a.r0().removeCallbacks(this.f315h);
        this.f308a.r0().postDelayed(this.f315h, 3000L);
    }

    /* renamed from: i */
    public void m410i(BrowserActivity browserActivity) {
        this.f308a = browserActivity;
        this.f309b = new FrameLayout(browserActivity);
        this.f309b.addView(View.inflate(this.f308a, R.layout.float_video_control_box, null));
        this.f316i = (int) this.f308a.getResources().getDimension(R.dimen.vidoe_control_bottom_margin);
        this.f317j = (int) this.f308a.getResources().getDimension(R.dimen.vidoe_control_right_margin);
        Button button = (Button) this.f309b.findViewById(R.id.adjust_speed);
        this.f313f = button;
        if (button != null) {
            button.setClickable(true);
            this.f313f.setOnClickListener(new ViewOnClickListenerC0066b());
        }
    }

    /* renamed from: j */
    public void m411j() {
        this.f312e = "1.0x";
        m414m();
    }

    /* renamed from: k */
    public void m412k(FrameLayout frameLayout) {
        this.f311d = frameLayout;
        if (!this.f310c) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 85;
            layoutParams.rightMargin = this.f317j;
            layoutParams.bottomMargin = this.f316i;
            this.f311d.addView(this.f309b, layoutParams);
            this.f310c = true;
        }
        m409h();
    }

    /* renamed from: l */
    public final void m413l() {
        int dimension = (int) this.f308a.getResources().getDimension(R.dimen.speed_menu_width);
        this.f318k = dimension;
        int i = this.f317j + dimension;
        View inflate = View.inflate(this.f308a, R.layout.pop_video_speed, null);
        PopupWindow popupWindow = new PopupWindow(inflate, this.f318k, -2);
        this.f314g = popupWindow;
        popupWindow.setOutsideTouchable(true);
        this.f314g.showAtLocation(this.f311d, 21, i, 0);
        this.f314g.setOnDismissListener(new C0073i());
        m407e(inflate);
    }

    /* renamed from: m */
    public final void m414m() {
        String charSequence = this.f312e.toString();
        String substring = charSequence.substring(0, charSequence.indexOf(120));
        this.f313f.setText(this.f312e);
        this.f308a.m666Z("native_call_update_play_speed(" + substring + ")");
    }

    /* renamed from: n */
    public final void m415n(TextView textView) {
        textView.setTextColor(this.f312e.equals(textView.getText()) ? -16711936 : -1);
    }
}

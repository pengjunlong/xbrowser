package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ef extends ye {

    /* renamed from: a */
    public BrowserActivity f1197a;

    /* renamed from: b */
    public RadioGroup f1198b;

    /* renamed from: c */
    public String f1199c;

    /* renamed from: d */
    public String f1200d;

    /* renamed from: ef$a */
    public class DialogInterfaceOnDismissListenerC0292a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0292a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ef.this.f1197a.m666Z("updateGestureAction('" + ef.this.f1200d + "')");
        }
    }

    /* renamed from: ef$b */
    public class C0293b implements RadioGroup.OnCheckedChangeListener {

        /* renamed from: ef$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                ef.this.f1197a.k0().c0();
            }
        }

        public C0293b() {
        }

        @Override // android.widget.RadioGroup.OnCheckedChangeListener
        public void onCheckedChanged(RadioGroup radioGroup, int i) {
            ef efVar = ef.this;
            efVar.f1199c = efVar.m1087i(efVar.f1198b.getCheckedRadioButtonId());
            ef efVar2 = ef.this;
            if (efVar2.m1086h(efVar2.f1200d, ef.this.f1199c)) {
                return;
            }
            rd.m2851M().P0(ef.this.f1200d, ef.this.f1199c);
            ef.this.dismiss();
            ef.this.f1197a.runOnUiThread(new a());
        }
    }

    public ef(BrowserActivity browserActivity, String str) {
        super(browserActivity);
        this.f1197a = null;
        this.f1198b = null;
        this.f1199c = null;
        this.f1200d = null;
        this.f1197a = browserActivity;
        this.f1200d = str;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        RadioButton radioButton;
        setContentView(R.layout.dlg_change_gesture);
        setOnDismissListener(new DialogInterfaceOnDismissListenerC0292a());
        this.f1198b = (RadioGroup) findViewById(R.id.radioGroup);
        if (this.f1199c == null) {
            this.f1199c = rd.m2851M().m2872K(this.f1200d);
        }
        if (this.f1200d.equals("double_click_blank") && (radioButton = (RadioButton) this.f1198b.findViewById(R.id.ac_toggle_fullscreen)) != null) {
            radioButton.setVisibility(0);
        }
        this.f1198b.check(m1085g(this.f1199c));
        this.f1198b.setOnCheckedChangeListener(new C0293b());
    }

    /* renamed from: g */
    public final int m1085g(String str) {
        return str.equals("new_tab") ? R.id.ac_new_tab : str.equals("refresh") ? R.id.ac_refresh : str.equals("search") ? R.id.ac_do_search : str.equals("go_to_top") ? R.id.ac_goto_top : str.equals("go_to_bottom") ? R.id.ac_goto_bottom : str.equals("close_tab") ? R.id.ac_close_tab : str.equals("remove_tabs") ? R.id.ac_remove_tabs : str.equals("revert_tab") ? R.id.ac_refresh : str.equals("next_tab") ? R.id.ac_next_tab : str.equals("previous_tab") ? R.id.ac_previous_tab : str.equals("add_to_bm") ? R.id.ac_add_to_bm : str.equals("copy_url") ? R.id.ac_copy_url : str.equals("toggle_fullscreen") ? R.id.ac_toggle_fullscreen : str.equals("open_bookmark") ? R.id.ac_open_bm : str.equals("open_history") ? R.id.ac_open_his : str.equals("switch_search_engine") ? R.id.ac_switch_search : R.id.ac_none;
    }

    /* renamed from: h */
    public final boolean m1086h(String str, String str2) {
        int i = 0;
        while (true) {
            String[] strArr = rd.I0;
            if (i >= strArr.length) {
                return false;
            }
            String str3 = strArr[i];
            String m2872K = rd.m2851M().m2872K(str3);
            if (!str2.equals("none") && m2872K.equals(str2) && !str3.equals(str)) {
                Toast.makeText(this.f1197a, this.f1197a.getString(R.string.toast_action_has_bound) + "\"" + this.f1197a.q0(str3) + "\"", 1).show();
                return true;
            }
            i++;
        }
    }

    /* renamed from: i */
    public final String m1087i(int i) {
        return i == R.id.ac_goto_top ? "go_to_top" : i == R.id.ac_goto_bottom ? "go_to_bottom" : i == R.id.ac_do_search ? "search" : i == R.id.ac_refresh ? "refresh" : i == R.id.ac_new_tab ? "new_tab" : i == R.id.ac_remove_tabs ? "remove_tabs" : i == R.id.ac_close_tab ? "close_tab" : i == R.id.ac_revert_close_tab ? "revert_tab" : i == R.id.ac_next_tab ? "next_tab" : i == R.id.ac_previous_tab ? "previous_tab" : i == R.id.ac_add_to_bm ? "add_to_bm" : i == R.id.ac_copy_url ? "copy_url" : i == R.id.ac_toggle_fullscreen ? "toggle_fullscreen" : i == R.id.ac_open_bm ? "open_bookmark" : i == R.id.ac_open_his ? "open_history" : i == R.id.ac_switch_search ? "switch_search_engine" : "none";
    }
}

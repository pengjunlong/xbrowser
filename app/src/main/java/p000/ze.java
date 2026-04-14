package p000;

import android.content.DialogInterface;
import android.os.Bundle;
import android.widget.SeekBar;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class ze extends ye {

    /* renamed from: a */
    public TextView f3824a;

    /* renamed from: b */
    public int f3825b;

    /* renamed from: ze$a */
    public class DialogInterfaceOnDismissListenerC0770a implements DialogInterface.OnDismissListener {
        public DialogInterfaceOnDismissListenerC0770a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            zh.m3761K().e0(ze.this.f3825b);
        }
    }

    /* renamed from: ze$b */
    public class C0771b implements SeekBar.OnSeekBarChangeListener {
        public C0771b() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            ze zeVar = ze.this;
            zeVar.f3825b = 255 - i;
            zeVar.f3824a.setText(((int) ((i / 255.0f) * 100.0f)) + "%");
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public ze(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f3824a = null;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_alpha_seek_bar);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekbar);
        this.f3825b = zh.m3761K().m3770G();
        this.f3824a = (TextView) findViewById(R.id.text_progress);
        seekBar.setMax(255);
        seekBar.setOnSeekBarChangeListener(new C0771b());
        seekBar.setProgress(255 - this.f3825b);
        this.f3824a.setText(((int) (((255 - this.f3825b) / 255.0f) * 100.0f)) + "%");
        setOnDismissListener(new DialogInterfaceOnDismissListenerC0770a());
    }
}

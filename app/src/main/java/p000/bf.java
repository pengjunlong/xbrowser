package p000;

import android.os.Bundle;
import android.util.Log;
import android.widget.SeekBar;
import android.widget.TextView;
import com.mmbox.xbrowser.BrowserActivity;
import com.xbrowser.play.R;

/* loaded from: classes.dex */
public class bf extends ye {

    /* renamed from: a */
    public BrowserActivity f227a;

    /* renamed from: b */
    public TextView f228b;

    /* renamed from: bf$a */
    public class C0052a implements SeekBar.OnSeekBarChangeListener {
        public C0052a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
            if (rd.m2851M().j0() != i) {
                bf.this.f228b.setText(rd.m2852Q(i) + "%");
                rd.m2851M().S0(i);
                bf.this.f227a.G1();
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }

    public bf(BrowserActivity browserActivity) {
        super(browserActivity);
        this.f227a = null;
        this.f228b = null;
        this.f227a = browserActivity;
    }

    @Override // p000.ye
    /* renamed from: a */
    public void mo87a(Bundle bundle) {
        setContentView(R.layout.dlg_font_seek_bar);
        SeekBar seekBar = (SeekBar) findViewById(R.id.seekbar);
        this.f228b = (TextView) findViewById(R.id.text_progress);
        seekBar.setMax(20);
        int j0 = rd.m2851M().j0();
        Log.i("font-size", "current progress :" + j0);
        seekBar.setOnSeekBarChangeListener(new C0052a());
        seekBar.setProgress(j0);
        this.f228b.setText(rd.m2852Q(j0) + "%");
    }
}

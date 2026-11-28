package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.window.OnBackInvokedCallback;
import com.bytedance.sdk.component.utils.iqz;
import com.bytedance.sdk.openadsdk.utils.bjh;
import com.bytedance.sdk.openadsdk.utils.zak;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class TTBaseActivity extends Activity {
    protected String fkt;
    protected boolean tf = false;
    private OnBackInvokedCallback zmn;

    protected boolean fb() {
        return false;
    }

    private static class zmn implements OnBackInvokedCallback {
        private final WeakReference<TTBaseActivity> zmn;

        zmn(TTBaseActivity tTBaseActivity) {
            this.zmn = new WeakReference<>(tTBaseActivity);
        }

        @Override // android.window.OnBackInvokedCallback
        public void onBackInvoked() {
            TTBaseActivity tTBaseActivity = this.zmn.get();
            if (tTBaseActivity != null) {
                tTBaseActivity.rt();
            }
        }
    }

    protected void rt() {
        onBackPressed();
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (fb() && bjh.zmn()) {
            this.zmn = new zmn(this);
            getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.zmn);
        }
    }

    @Override // android.app.Activity
    protected void onResume() {
        if (Build.VERSION.SDK_INT <= 28 && Build.VERSION.SDK_INT >= 24) {
            try {
                super.onResume();
                return;
            } catch (IllegalArgumentException e) {
                iqz.zmn("TTBaseActivity", "super.onResume() run fail", e);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                    return;
                } catch (Exception e2) {
                    iqz.zmn("TTBaseActivity", "onResume set mCalled fail", e2);
                    return;
                }
            }
        }
        super.onResume();
    }

    @Override // android.app.Activity
    protected void onPause() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                try {
                    super.onPause();
                    return;
                } catch (Exception unused) {
                    return;
                }
            } catch (IllegalArgumentException unused2) {
                Field declaredField = Activity.class.getDeclaredField("mCalled");
                declaredField.setAccessible(true);
                declaredField.set(this, Boolean.TRUE);
                return;
            }
        }
        super.onPause();
    }

    public void zn(boolean z) {
        this.tf = z;
    }

    @Override // android.app.Activity
    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (!bjh.zmn() || this.zmn == null) {
            return;
        }
        getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.zmn);
        this.zmn = null;
    }

    protected void kgc() {
        try {
            if (!zak.fs() || Build.VERSION.SDK_INT < 29) {
                return;
            }
            getWindow().getDecorView().setForceDarkAllowed(false);
        } catch (Throwable unused) {
        }
    }
}

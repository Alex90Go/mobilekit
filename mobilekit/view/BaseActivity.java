package mobilekit.view;

import android.app.Activity;
import android.os.Bundle;

/**
 * Base activity: status bar color, back handling hook,
 * a place to collect shared state.
 */
public abstract class BaseActivity extends Activity {

    protected String screenName;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        screenName = name();
    }

    /** Screen name for analytics; override. */
    protected String name() {
        return getClass().getSimpleName();
    }

    @Override
    public void onBackPressed() {
        if (!confirmBack()) {
            super.onBackPressed();
        }
    }

    /** Return false to allow going back. */
    protected boolean confirmBack() {
        return false;
    }
}

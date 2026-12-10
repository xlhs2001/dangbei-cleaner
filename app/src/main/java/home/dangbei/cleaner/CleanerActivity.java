package home.dangbei.cleaner;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import java.io.DataOutputStream;
import java.io.OutputStream;

public class CleanerActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        boolean ok = false;
        try {
            Process p = Runtime.getRuntime().exec("su");
            OutputStream os = p.getOutputStream();
            DataOutputStream dos = new DataOutputStream(os);
            dos.writeBytes("am force-stop com.dangbei.tvlauncher\n");
            dos.writeBytes("pm disable com.dangbei.tvlauncher/com.umeng.message.RegistrationReceiver\n");
            dos.writeBytes("pm disable com.dangbei.tvlauncher/com.umeng.message.SystemReceiver\n");
            dos.writeBytes("pm disable com.dangbei.tvlauncher/com.umeng.message.UmengMessageCallbackHandlerService\n");
            dos.writeBytes("pm disable com.dangbei.tvlauncher/com.umeng.message.MessageReceiver\n");
            dos.writeBytes("exit\n");
            dos.flush();
            int code = p.waitFor();
            ok = (code == 0);
        } catch (Throwable t) {
            ok = false;
        }
        Toast.makeText(this, ok ? "当贝已清理，已回极简桌面" : "清理失败，请授权 root", Toast.LENGTH_LONG).show();
        // 清理完主动回 Quiet TV 桌面
        try {
            Intent home = new Intent(Intent.ACTION_MAIN);
            home.addCategory(Intent.CATEGORY_HOME);
            home.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(home);
        } catch (Throwable t) {}
        finish();
    }
}

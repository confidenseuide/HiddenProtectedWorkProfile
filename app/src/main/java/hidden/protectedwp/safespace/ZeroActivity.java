package hidden.protectedwp.safespace;

import android.app.*;
import android.app.admin.*;
import android.content.*;
import android.content.pm.*;
import android.os.*;
import java.util.*;
import android.widget.*;
import android.view.*;
import android.view.inputmethod.*;

public class ZeroActivity extends Activity {

  private void setAppsVisibility(final boolean visible) {
    final DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
    final ComponentName admin = new ComponentName(this, MyDeviceAdminReceiver.class);
    final PackageManager pm = getPackageManager();

    if (!dpm.isProfileOwnerApp(getPackageName())) return;

    List<ApplicationInfo> packages = pm.getInstalledApplications(PackageManager.MATCH_UNINSTALLED_PACKAGES);

    for (ApplicationInfo app : packages) {
        String pkg = app.packageName;

        if (pkg.equals(getPackageName())) {continue;}
		if (!pm.queryIntentServices(new Intent("android.view.InputMethod").setPackage(pkg), 0).isEmpty()) {continue;}
		if (getApplicationContext().getSharedPreferences("DisablePrefs", MODE_PRIVATE).getStringSet("disabled_pkgs", Collections.emptySet()).contains(pkg)) continue;


        Intent launcherIntent = new Intent(Intent.ACTION_MAIN, null);
        launcherIntent.addCategory(Intent.CATEGORY_LAUNCHER);
        launcherIntent.setPackage(pkg);

		List<ResolveInfo> activities = pm.queryIntentActivities(launcherIntent, 
                PackageManager.MATCH_DISABLED_COMPONENTS | PackageManager.MATCH_UNINSTALLED_PACKAGES);

        if (activities != null && !activities.isEmpty()) {
            try {
                dpm.setApplicationHidden(admin, pkg, !visible);
            } catch (Exception ignored) {
            }
        }
    } }

  @Override
    protected void onResume() {
        super.onResume();  
         SharedPreferences prefsDH = this.createDeviceProtectedStorageContext().getSharedPreferences("UPM", MODE_PRIVATE);
		 if (prefsDH.getBoolean("UPM", false)) {						
			 prefsDH.edit().putBoolean("UPM1", true).commit();					 					    
		 }         
		setAppsVisibility(true);
        Intent intent = new Intent(this, ActionsActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
        startActivity(intent);
        finishAndRemoveTask();
    }
}

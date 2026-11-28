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

public class MainActivity extends Activity {

	private void showWorkProfileCreatedDialog() {
    createDeviceProtectedStorageContext().getSharedPreferences("prefs", Context.MODE_PRIVATE).edit().putBoolean("AlertAlarm", false).apply();	
	final android.app.Dialog dialog = new android.app.Dialog(this, android.R.style.Theme_NoTitleBar_Fullscreen);
    
    android.view.Window window = dialog.getWindow();
    if (window != null) {
        
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_SECURE);
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        
        window.getDecorView().setSystemUiVisibility(
                android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | android.view.View.SYSTEM_UI_FLAG_FULLSCREEN
                | android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
        
        window.setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(android.graphics.Color.TRANSPARENT));
    }

    android.util.DisplayMetrics dm = getResources().getDisplayMetrics();
    int pX = (int) (dm.widthPixels * 0.08f);

    android.widget.FrameLayout root = new android.widget.FrameLayout(this);
    root.setBackgroundColor(android.graphics.Color.BLACK);
    root.setLayoutParams(new android.view.ViewGroup.LayoutParams(-1, -1));
    
    android.widget.LinearLayout card = new android.widget.LinearLayout(this);
    card.setOrientation(android.widget.LinearLayout.VERTICAL);
    
    android.graphics.drawable.GradientDrawable shape = new android.graphics.drawable.GradientDrawable();
    shape.setShape(android.graphics.drawable.GradientDrawable.RECTANGLE);
    shape.setColor(0xFFFFFFFF);
    shape.setCornerRadius(15f);
    card.setBackground(shape);
    
    card.setPadding(pX, pX, pX, pX);
    
    android.widget.FrameLayout.LayoutParams cardParams = new android.widget.FrameLayout.LayoutParams(
            (int)(dm.widthPixels * 0.75f), 
            android.view.ViewGroup.LayoutParams.WRAP_CONTENT);
    cardParams.gravity = android.view.Gravity.CENTER;
    card.setLayoutParams(cardParams);
    
    android.widget.TextView tv = new android.widget.TextView(this);
    tv.setText("Work Profile is created, but now you are in Main Profile. You can start Work Profile via notification in notification bar. Notification Title: \"ProtectedWorkProfile\". If you don't see the notification, just wait a few seconds. In Main Profile you can delete this app if you want more stealth.");
    tv.setTextColor(0xFF333333);
    tv.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 16);
    card.addView(tv);

    android.widget.Button btn = new android.widget.Button(this);    
	btn.setText("OK");	
		
    btn.setTypeface(null, android.graphics.Typeface.BOLD);
    android.widget.LinearLayout.LayoutParams btnParams = new android.widget.LinearLayout.LayoutParams(-2, -2);
    btnParams.gravity = android.view.Gravity.END;
    btnParams.topMargin = (int)(pX * 0.5f);
    btn.setOnClickListener(v -> {
        dialog.dismiss();
        finish();
    });
    card.addView(btn, btnParams);

    root.addView(card);

    dialog.setContentView(root);
    dialog.setCancelable(false);
    dialog.show();
	}

	private void showOnboarding() {
    final android.app.Dialog dialog = new android.app.Dialog(this, android.R.style.Theme_NoTitleBar_Fullscreen);
    android.view.Window window = dialog.getWindow();
    if (window != null) {
		window.addFlags(WindowManager.LayoutParams.FLAG_SECURE); 
        window.addFlags(android.view.WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
                | android.view.WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON);
        
        window.getDecorView().setSystemUiVisibility(
                android.view.View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                | android.view.View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                | android.view.View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                | android.view.View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                | android.view.View.SYSTEM_UI_FLAG_FULLSCREEN
                | android.view.View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
    }

    android.util.DisplayMetrics dm = getResources().getDisplayMetrics();
    float scaleFactor = (float) Math.sqrt(dm.widthPixels * dm.heightPixels);
    float textPx = scaleFactor * 0.025f;
    int pX = (int) (dm.widthPixels * 0.08f);

    android.widget.LinearLayout root = new android.widget.LinearLayout(this);
    root.setOrientation(android.widget.LinearLayout.VERTICAL);
    root.setBackgroundColor(0xFFFFFFFF);

    android.widget.LinearLayout headerContainer = new android.widget.LinearLayout(this);
    headerContainer.setOrientation(android.widget.LinearLayout.VERTICAL);
    headerContainer.setBackgroundColor(0xFF6A0D91);
    android.widget.LinearLayout.LayoutParams hParams = new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f);
    
    android.view.View spacer = new android.view.View(this);
    headerContainer.addView(spacer, new android.widget.LinearLayout.LayoutParams(-1, 0, 1.0f));

    android.widget.TextView titleTv = new android.widget.TextView(this);
    titleTv.setText("HiddenProtectedWorkProfile");
    titleTv.setTextColor(0xFFFFFFFF);
    titleTv.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX, scaleFactor * 0.035f);
    titleTv.setPadding(pX, 0, pX, (int)(pX * 0.5f));
    headerContainer.addView(titleTv);
    
    root.addView(headerContainer, hParams);

    android.widget.ScrollView scroll = new android.widget.ScrollView(this);
    android.widget.LinearLayout.LayoutParams sParams = new android.widget.LinearLayout.LayoutParams(-1, 0, 2.0f);
    
    android.widget.TextView tv = new android.widget.TextView(this);
    tv.setPadding(pX, (int)(pX * 0.8f), pX, pX);
    tv.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX, textPx);
    tv.setTextColor(0xFF333333);
    tv.setLineSpacing(0, 1.2f);
	tv.setTypeface(null, android.graphics.Typeface.BOLD); 
    tv.setText("Hello! This is HiddenProtectedWorkProfile app.\n" +
            "This app creates work profile that hide work apps and that will be transferred to BFU state on screen off and that will be destroyed on any USB connection except for simple charging from power brick\n\n" +
            "Just click start -> next -> next ->... to create profile.\n\n" +
			"Peculiarity: App will be hidden in profile and when others hidden you can't see profile in launcher\n\n"+
		    "Before work profile enabling, this app: \n" +
            "Disables backup, camera and screenshots in work profile (to protect your privacy)\n"+
			"Enables some system components (browser, keyboard) and allows app installation\n" +
            "Sets unlocking security requirements to help you choose the optimal password length and type\n"+
			"When profile created it opens control panel screen where you can manage profile and set a password (PLEASE, DO IT! YOU NEED A SEPARATE PASSWORD TO ENCRYPT DATA AFTER SCREEN OFF!)\n\n"+			
			"Don't use USB data connection, Type-C headphones, don't charge phone from PC and other phones if you don't want destroy work profile.\nIf you want to use USB for data transfer or debugging (etc.) without destroying profile, just click \"pause work apps\". In other cases, USB protection must be enabled and profile must be enabled. After creating profile please remove work profile button from quick settings bar so that protection cannot be disabled on lock screen. Don't pause work apps without reason. When deleting profile, system may display notification. ​If you want that others can't see it, disable notifications on lock screen.\n\n"+
			"WARNING: This app may not work on systems with autostart restrictions, for example, on Xiaomi devices.\n");  
	
	scroll.addView(tv);
    root.addView(scroll, sParams);

    android.view.View divider = new android.view.View(this);
    divider.setBackgroundColor(0xFFDCDCDC);
    root.addView(divider, new android.widget.LinearLayout.LayoutParams(-1, 3));
		
    android.widget.RelativeLayout bottomBar = new android.widget.RelativeLayout(this);
    bottomBar.setBackgroundColor(0xFFF5F5F5);
    bottomBar.setPadding(pX, (int)(pX * 0.2f), pX, (int)(pX * 0.2f));

    android.widget.Button btn = new android.widget.Button(this);
    btn.setText("START >");
    btn.setTextColor(0xFF333333);
    btn.setBackgroundColor(0);
    btn.setTypeface(null, android.graphics.Typeface.BOLD);
    btn.setTextSize(android.util.TypedValue.COMPLEX_UNIT_PX, textPx * 0.9f);

    android.widget.RelativeLayout.LayoutParams btnParams = new android.widget.RelativeLayout.LayoutParams(-2, -2);
    btnParams.addRule(android.widget.RelativeLayout.ALIGN_PARENT_RIGHT);
    bottomBar.addView(btn, btnParams);

    root.addView(bottomBar, new android.widget.LinearLayout.LayoutParams(-1, -2));

    btn.setOnClickListener(v -> {
        
		Intent intent = new Intent(DevicePolicyManager.ACTION_PROVISION_MANAGED_PROFILE);
		intent.putExtra(DevicePolicyManager.EXTRA_PROVISIONING_DEVICE_ADMIN_COMPONENT_NAME, new ComponentName(this, MyDeviceAdminReceiver.class));
		intent.putExtra(DevicePolicyManager.EXTRA_PROVISIONING_ALLOW_OFFLINE, true);
		startActivityForResult(intent, 100);
		
        dialog.dismiss();
    });

    dialog.setContentView(root);
    dialog.setCancelable(false);
    dialog.show();
	}
	
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

		final DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);

        final TextView tv = new TextView(this);
        tv.setBackgroundColor(0xFF000000);
        tv.setTextColor(0xFFFFFFFF);
        tv.setTextSize(120);
        tv.setGravity(17);
        setContentView(tv);
        getWindow().getDecorView().setSystemUiVisibility(5894);
                
		if (!dpm.isProfileOwnerApp(getPackageName())) {			 
            if (!hasWorkProfile()) {
                showOnboarding();	
            }
        }
    }

	@Override
	protected void onActivityResult(int requestCode, int resultCode, Intent data) {
	if (requestCode == 100 && resultCode == Activity.RESULT_OK) {        
		createDeviceProtectedStorageContext().getSharedPreferences("prefs", Context.MODE_PRIVATE).edit().putBoolean("AlertAlarm", true).apply();									
	}}

    @Override
    protected void onResume() {
        super.onResume();
        
		KeyguardManager keyguardManager = (KeyguardManager) getSystemService(Context.KEYGUARD_SERVICE);        
		if (keyguardManager != null && keyguardManager.isKeyguardLocked()) finish();    
				
		if (!isWorkProfileContext() && createDeviceProtectedStorageContext().getSharedPreferences("prefs", Context.MODE_PRIVATE).getBoolean("AlertAlarm", false)) showWorkProfileCreatedDialog();		

		getWindow().getDecorView().setKeepScreenOn(true);
        getWindow().getDecorView().setSystemUiVisibility(
			View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
			| View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
			| View.SYSTEM_UI_FLAG_FULLSCREEN
			| View.SYSTEM_UI_FLAG_LAYOUT_STABLE
			| View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
			| View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        );
		if (isWorkProfileContext() && !createDeviceProtectedStorageContext().getSharedPreferences("prefs", Context.MODE_PRIVATE).getBoolean("isDoneFS", false)) {
			DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
			ComponentName admin = new ComponentName(this, MyDeviceAdminReceiver.class);  
	        dpm.setProfileEnabled(admin);				
			Context appContext = getApplicationContext();
			Intent actions = new Intent(appContext, CopeActivity.class);
			actions.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
			appContext.startActivity(actions);		
			createDeviceProtectedStorageContext().getSharedPreferences("prefs", Context.MODE_PRIVATE).edit().putBoolean("isDoneFS", true).commit();					   
		} else if (isWorkProfileContext()) {
			Context appContext = getApplicationContext();
			Intent actions = new Intent(appContext, ActionsActivity.class);
			actions.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_MULTIPLE_TASK);
			appContext.startActivity(actions);
		}
    }


    private boolean isWorkProfileContext() {
        DevicePolicyManager dpm = (DevicePolicyManager) getSystemService(Context.DEVICE_POLICY_SERVICE);
        return dpm.isProfileOwnerApp(getPackageName());
    }

    private boolean hasWorkProfile() {
    LauncherApps launcherApps = (LauncherApps) getSystemService(Context.LAUNCHER_APPS_SERVICE);
    UserManager userManager = (UserManager) getSystemService(Context.USER_SERVICE);
    
    if (launcherApps != null && userManager != null) {
        List<UserHandle> profiles = userManager.getUserProfiles();
        
        for (UserHandle profile : profiles) {
            if (userManager.getSerialNumberForUser(profile) == 0) {
                continue;
            }
            
            try {
                if (launcherApps.isPackageEnabled(getPackageName(), profile)) {
                    return true;
                }
            } catch (Throwable e) {}
        }
    }
    return false;
	}
}

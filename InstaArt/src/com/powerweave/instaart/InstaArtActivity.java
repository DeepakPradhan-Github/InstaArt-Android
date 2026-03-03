package com.powerweave.instaart;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.Timestamp;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

import org.apache.http.HttpResponse;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.gcm.GCMRegistrar;
import com.google.android.gms.gcm.GoogleCloudMessaging;

import static com.powerweave.instaart.CommonUtilities.SENDER_ID;

public class InstaArtActivity extends Activity {
	
	private boolean mFirstLanch;
	private EditText txtUserName, txtPassword;
	private ProgressDialog mProgressDialog;
	private String mUserName, mPassword;
	private Message msg;
	 public static final String EXTRA_MESSAGE = "message";
	    public static final String PROPERTY_REG_ID = "registration_id";
	    private static final String PROPERTY_APP_VERSION = "appVersion";
	    private static final String PROPERTY_ON_SERVER_EXPIRATION_TIME = "onServerExpirationTimeMs";
	    public static final long REGISTRATION_EXPIRY_TIME_MS = 1000 * 3600 * 24 * 7;
	    String SENDER_ID = "191541320325";
	    static final String TAG = "GCMDemo";
	    TextView mDisplay;
	    GoogleCloudMessaging gcm;
	    AtomicInteger msgId = new AtomicInteger();
	    SharedPreferences prefs;
	    Context context;

	    public static String regid;
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        mFirstLanch = getSharedPreferences(Constants.AWS_PREF, Context.MODE_WORLD_READABLE).getBoolean(Constants.PREF_FIRST_LAUNCH, false);
        System.out.println("mFirstLanch=== "+mFirstLanch);
    	if(mFirstLanch==true){
    		
//    		mApplication.changeState(Constants.SCREEN_LOGIN, "");
    		Intent intent= new Intent(InstaArtActivity.this, TabsActivity.class);
			startActivity(intent);
    		finish();
    	}
        setContentView(R.layout.loginpage);
        
        mDisplay = (TextView) findViewById(R.id.textView1);
        context = getApplicationContext();
        regid = getRegistrationId(context);
        System.out.println("### regid "+regid);

        if (regid.length() == 0) {
            registerBackground();
        }
        gcm = GoogleCloudMessaging.getInstance(this);
        
        
        Button btn_signin=(Button)findViewById(R.id.btn_signin);
        btn_signin.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				/*Intent intent= new Intent(InstaArtActivity.this, TabsActivity.class);
				startActivity(intent);*/		
				validateLogin();
			}		
		});
        
        TextView btnRegister=(TextView)findViewById(R.id.btnRegister); 
        btnRegister.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				Intent intent= new Intent(InstaArtActivity.this, NewUserRegistration.class);
				startActivity(intent);				
			}
		});
        
        TextView forgot_passwd_tv=(TextView)findViewById(R.id.forgot_passwd_tv); 
        forgot_passwd_tv.setOnClickListener(new OnClickListener() {
			
			@Override
			public void onClick(View v) {
				// TODO Auto-generated method stub
				String url ="http://www.awsomeapp.com/forgot.jsp";
		        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
		        startActivity(intent);			
			}
		});      
    }
    
    private void validateLogin() {
    	txtUserName = (EditText)findViewById(R.id.edt_username);
        txtPassword = (EditText)findViewById(R.id.edt_password);
        context = this;            		
		mProgressDialog = ProgressDialog.show(InstaArtActivity.this, "", "Please Wait..");
		mUserName = txtUserName.getText().toString();
		mPassword = txtPassword.getText().toString();
		msg = Message.obtain();
		msg.what = 2;
		loginPage.sendMessageDelayed(msg, 0);
    		
	}
    
	public static String loginname = null;
	private AlertDialog alertDialog = null;
	private Handler loginPage = new Handler()
	{
		@Override
		public void handleMessage(Message msg)
		{
			switch(msg.what)
			{
				case 2:
				{
					try
					{
//					getSharedPreferences(Constants.AWS_PREF, Context.MODE_WORLD_READABLE)
//					.edit().putBoolean(Constants.PREF_FIRST_LAUNCH, true).commit();
//				mApplication.changeState(Constants.SCREEN_SPLASH, "");
//				mProgressDialog.dismiss();
//				finish();
//					
					String mUrl = Constants.WEBLOGIN_WEBSERVICE_URL + Constants.WEBLOGIN_WEBSERVICE_PARAM1 + mUserName+
					
//					String mUrl ="http://10.0.0.34:8080/login.do;?"+Constants.WEBLOGIN_WEBSERVICE_PARAM1 + mUserName
							Constants.WEBLOGIN_WEBSERVICE_PARAM2 + mPassword + Constants.APPREQUEST;
					System.out.println("mUrl==...  "+mUrl);
					String responce = webServiceCall(mUrl);
					System.out.println("responce... "+responce);
					if(responce != null && !"".equalsIgnoreCase(responce))
					{
						if(!responce.equalsIgnoreCase("inactive"))
						{
						if(!responce.equalsIgnoreCase("invalidlogin"))
						{
							String[] responceDetails = responce.split("\\~");
							if(responceDetails[0].equalsIgnoreCase("VALID"))
							{
								ArrayList<String> loginDtls = new ArrayList<String>();
								loginDtls.add(txtUserName.getText().toString());
								loginDtls.add(txtPassword.getText().toString());
								System.out.println("loginDtls== "+loginDtls);
//								mApplication.addDatabaseRecords(Constants.QUERY_ADD_LOGIN_DETAILS, loginDtls);
								
								getSharedPreferences(Constants.AWS_PREF, Context.MODE_WORLD_READABLE)
									.edit().putBoolean(Constants.PREF_FIRST_LAUNCH, true).commit();
								
//								mApplication.changeState(Constants.SCREEN_MAINPANEL, "");
								Intent intent= new Intent(InstaArtActivity.this, TabsActivity.class);
								startActivity(intent);
								
//								loginname = txtUserName.getText().toString();
								mProgressDialog.dismiss();
								finish();
							}
						}
						else
						{
							mProgressDialog.dismiss();
							Toast.makeText(InstaArtActivity.this, "Please check your login details.", Toast.LENGTH_SHORT).show();
						}
						}
						else{
							 alertDialog = new AlertDialog.Builder(context).setIcon(R.drawable.ic_launcher)
							.setTitle("Inactive User")
							.setMessage("You are registered but not activated. Activation link has been sent to your e-mail. Please activate your account via that link.  Trouble getting activation link via email ? Click SMS button to get link via SMS")
							.setPositiveButton("SMS", new DialogInterface.OnClickListener() 
							{
								public void onClick(DialogInterface dialog, int whichButton) 
								{
									mProgressDialog.dismiss();
									alertDialog.dismiss();

//									sendemailnsms_dialog_text_entry.xml
									Intent intent = new Intent(context,TextLinkScreenActivity.class);
									startActivity(intent);
//									finish();
								}
							})
							.setNegativeButton("Cancel",new DialogInterface.OnClickListener() 
							{
								public void onClick(DialogInterface dialog,int whichButton) 
								{
									mProgressDialog.dismiss();
									alertDialog.dismiss();
								}
							})
							.create();
							alertDialog.show();
						}
					}
					else
					{
						mProgressDialog.dismiss();
//						Toast.makeText(LoginDetail.this, "Please check your login details.", Toast.LENGTH_SHORT).show();
						Toast.makeText(InstaArtActivity.this, "Network Problem. Try again later.", Toast.LENGTH_SHORT).show();
					}
					}
					catch(Exception e)
					{
						System.out.println("in catch....login screen..");
						Toast.makeText(InstaArtActivity.this, "Network Problem. Try again later.", Toast.LENGTH_SHORT).show();
						e.printStackTrace();
					}
					break; 
				}
			}
		}

		private String webServiceCall(String...parameters) {
			int responceStatus;
			String responceData = null;
			InputStream mInputStream = null;
			if(parameters != null)
			{
				String getUrl = parameters[0];
				try
				{
					URL mUrl = new URL(getUrl);
					URLConnection conn = mUrl.openConnection();
					HttpURLConnection httpConn = (HttpURLConnection) conn;
					httpConn.setAllowUserInteraction(false);
					httpConn.setInstanceFollowRedirects(true);
					httpConn.setRequestMethod("GET");
					httpConn.connect(); 
					
					responceStatus = httpConn.getResponseCode();                 
					if (responceStatus == HttpURLConnection.HTTP_OK) {
						mInputStream = httpConn.getInputStream();
						if(mInputStream != null)
						{
							BufferedReader r = new BufferedReader(new InputStreamReader(mInputStream));
							StringBuilder total = new StringBuilder();
							while ((responceData = r.readLine()) != null) {
							    total.append(responceData);
							}
							responceData = total.toString();
						}
					} 
				}
				catch(Exception ex)
				{
					ex.printStackTrace();
				}
			}
			return responceData;
		}
	};
	
	
    
    /**
     * Gets the current registration id for application on GCM service.
     * <p>
     * If result is empty, the registration has failed.
     *
     * @return registration id, or empty string if the registration is not
     *         complete.
     */
    public String getRegistrationId(Context context) {
        final SharedPreferences prefs = getGCMPreferences(context);
        String registrationId = prefs.getString(PROPERTY_REG_ID, "");
        if (registrationId.length() == 0) {
            Log.v(TAG, "Registration not found.");
            return "";
        }
        // check if app was updated; if so, it must clear registration id to
        // avoid a race condition if GCM sends a message
        int registeredVersion = prefs.getInt(PROPERTY_APP_VERSION, Integer.MIN_VALUE);
        int currentVersion = getAppVersion(context);
        if (registeredVersion != currentVersion || isRegistrationExpired()) {
            Log.v(TAG, "App version changed or registration expired.");
            return "";
        }
        return registrationId;
    }

  

    /**
     * @return Application's {@code SharedPreferences}.
     */
    private SharedPreferences getGCMPreferences(Context context) {
        return getSharedPreferences(InstaArtActivity.class.getSimpleName(), 
                Context.MODE_PRIVATE);
    }
    
    /**
     * @return Application's version code from the {@code PackageManager}.
     */
    private static int getAppVersion(Context context) {
        try {
            PackageInfo packageInfo = context.getPackageManager()
                    .getPackageInfo(context.getPackageName(), 0);
            return packageInfo.versionCode;
        } catch (NameNotFoundException e) {
            // should never happen
            throw new RuntimeException("Could not get package name: " + e);
        }
    }

    /**
     * Checks if the registration has expired.
     *
     * <p>To avoid the scenario where the device sends the registration to the
     * server but the server loses it, the app developer may choose to re-register
     * after REGISTRATION_EXPIRY_TIME_MS.
     *
     * @return true if the registration has expired.
     */
    private boolean isRegistrationExpired() {
        final SharedPreferences prefs = getGCMPreferences(context);
        // checks if the information is not stale
        long expirationTime =
                prefs.getLong(PROPERTY_ON_SERVER_EXPIRATION_TIME, -1);
        return System.currentTimeMillis() > expirationTime;
    }
    
    /**
     * Registers the application with GCM servers asynchronously.
     * <p>
     * Stores the registration id, app versionCode, and expiration time in the 
     * application's shared preferences.
     */
    private void registerBackground() {
        new AsyncTask() {
            
        	protected void onPostExecute(String msg) {
        		mDisplay.append(msg + "\n");
        	};
           
            

			@Override
			protected Object doInBackground(Object... params) {

                String msg = "";
                try {
                    if (gcm == null) {
                        gcm = GoogleCloudMessaging.getInstance(context);
                    }
                    regid = gcm.register(SENDER_ID);
                    System.out.println("@@@ regid"+regid);
                    msg = "Device registered, registration id=" + regid;

                    // You should send the registration ID to your server over HTTP,
                    // so it can use GCM/HTTP or CCS to send messages to your app.

                    // For this demo: we don't need to send it because the device
                    // will send upstream messages to a server that echo back the message
                    // using the 'from' address in the message.

                    // Save the regid - no need to register again.
                    setRegistrationId(context, regid);
                } catch (IOException ex) {
                    msg = "Error :" + ex.getMessage();
                }
                return msg;
            
				
			}
        }.execute(null, null, null);
    }
    
    /**
     * Stores the registration id, app versionCode, and expiration time in the
     * application's {@code SharedPreferences}.
     *
     * @param context application's context.
     * @param regId registration id
     */
    private void setRegistrationId(Context context, String regId) {
        final SharedPreferences prefs = getGCMPreferences(context);
        int appVersion = getAppVersion(context);
        Log.v(TAG, "Saving regId on app version " + appVersion);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString(PROPERTY_REG_ID, regId);
        editor.putInt(PROPERTY_APP_VERSION, appVersion);
        long expirationTime = System.currentTimeMillis() + REGISTRATION_EXPIRY_TIME_MS;

        Log.v(TAG, "Setting registration expiry time to " );
        editor.putLong(PROPERTY_ON_SERVER_EXPIRATION_TIME, expirationTime);
        editor.commit();
    }
 
}
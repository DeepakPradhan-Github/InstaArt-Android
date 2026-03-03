package com.powerweave.instaart;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;


public class SplashScreenActivity extends Activity{   
      
    private static final int STOPSPLASH = 0;  
    //time duration in millisecond for which your splash screen should visible to  
      //user. here i have taken 3 second  
    private static final long SPLASHTIME = 3000;  
  
    //handler for splash screen  
    private Handler splashHandler = new Handler() {  
         @Override  
         public void handleMessage(Message msg) {  
              switch (msg.what) {  
                case STOPSPLASH:  
                    //Generating and Starting new intent on splash time out   
                    Intent intent = new Intent(getApplicationContext(), InstaArtActivity.class);  
                    startActivity(intent);  
                        SplashScreenActivity.this.finish();   
                    break;  
              }  
              super.handleMessage(msg);  
         }  
    };  
      
    @Override  
    public void onCreate(Bundle savedInstanceState) {  
        super.onCreate(savedInstanceState);  
        setContentView(R.layout.splash_screen_layout);  
         
        //Generating message and sending it to splash handle   
        Message msg = new Message();        
        msg.what = STOPSPLASH;        
        splashHandler.sendMessageDelayed(msg, SPLASHTIME);  
    }  
   


}

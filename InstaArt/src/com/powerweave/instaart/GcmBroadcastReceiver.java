package com.powerweave.instaart;

import java.util.Random;

import com.google.android.gms.gcm.GoogleCloudMessaging;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

/**
 * Handling of GCM messages.
 */
public class GcmBroadcastReceiver extends BroadcastReceiver {
    static final String TAG = "GCMDemo";
    public static final int NOTIFICATION_ID = 1;
    private NotificationManager mNotificationManager;
    Notification builder;
    Context ctx;
    @Override
    public void onReceive(Context context, Intent intent) {
        GoogleCloudMessaging gcm = GoogleCloudMessaging.getInstance(context);
        ctx = context;
        String messageType = gcm.getMessageType(intent);
        System.out.println("#### messagetYpe "+messageType);
        if (GoogleCloudMessaging.MESSAGE_TYPE_SEND_ERROR.equals(messageType)) {
            sendNotification("Send error: " + intent.getExtras().toString());
        } else if (GoogleCloudMessaging.MESSAGE_TYPE_DELETED.equals(messageType)) {
            sendNotification("Deleted messages on server: " +
                    intent.getExtras().toString());
        } else {
            sendNotification("Received: " + intent.getExtras().toString());
            System.out.println("#### Inside Send Notification ");
            
        }
        setResultCode(Activity.RESULT_OK);
    }

    // Put the GCM message into a notification and post it.
    private void sendNotification(String msg) {
    	
    	System.out.println("Message from server "+msg);
    	 NotificationManager mNotificationManager = (NotificationManager) ctx.getSystemService(Context.NOTIFICATION_SERVICE);
    	    Notification notification = new Notification(R.drawable.logo, "Insta Art", System.currentTimeMillis());
    	    Intent notificationIntent = new Intent(ctx, InstaArtActivity.class);

    	    Random r = new Random();
    	    int notificationId = r.nextInt();
    	    notificationIntent.putExtra("n_id", notificationId);
    	    PendingIntent contentIntent = PendingIntent.getActivity(ctx, notificationId, notificationIntent, PendingIntent.FLAG_UPDATE_CURRENT);
    	    notification.defaults |= Notification.DEFAULT_SOUND;
    	    notification.setLatestEventInfo(ctx, "Insta-Art", msg, contentIntent);
    	    mNotificationManager.notify(notificationId, notification);
    
    	/*
        mNotificationManager = (NotificationManager)
                ctx.getSystemService(Context.NOTIFICATION_SERVICE);

        PendingIntent contentIntent = PendingIntent.getActivity(ctx, 0,
                new Intent(ctx, InstaArtActivity.class), 0);
        
        Notification noti = new Notification(ctx)
        .setContentTitle("New mail from " )
        .setContentText(msg)
        .setSmallIcon(R.drawable.ic_launcher)        
        .build();

        Notification mBuilder =
                new Notification(ctx)
        .setSmallIcon(R.drawable.ic_launcher)
        .setContentTitle("GCM Notification")
        .setStyle(new NotificationCompat.BigTextStyle()
        .bigText(msg))
        .setContentText(msg);

        mBuilder.setContentIntent(contentIntent);
        mNotificationManager.notify(NOTIFICATION_ID, mBuilder.build());
    */}

	
}
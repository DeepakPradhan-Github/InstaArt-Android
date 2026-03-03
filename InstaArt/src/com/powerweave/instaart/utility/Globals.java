package com.powerweave.instaart.utility;

import android.location.Location;

public class Globals 
{
	/*public static double currentLatitude = 18.533333;
	public static double currentLongitude = 73.866667;*/
	
	public static double currentLatitude  = 0.0;
	public static double currentLongitude = 0.0;
	
	public static double previousLatitude = -1.0;
	public static double previousLongitude = -1.0;
	
	/*public static double searchStoreLongitude = -1.0;
	public static double searchStoreLaitude = -1.0;*/
	
	public static Location gpsLocation = null;
	
	public static int currentRadius = 50;
	public static int previousRadius = 0;
	
	public static String responseFormat = "json";
	public static String deviceId = null;
	public static String deviceOSVersion = null;
	
	public static String appVersion = null;
	
	public static boolean IS_DIALOG_ACTIVE = false;
	public static boolean isAppDownloadLocationCaptured = false;
	/**
	 constants required for testing testing purpose
	*/
	//pittsburgh 40.4405556 , -79.9961111
	// pune location 18.533333, 73.866667
	//          37.332068 , -122.030425

	/*public static double testingLatitude = 40.4405556;
	public static double testingLongitude = -79.9961111;*/
	
	public static boolean isNetworkAvailable = true;
	public static boolean shouldRefreshScreen = true;
	
	public static int testingCount = 0;
	
	public static ThreadPool threadPool = null;
	
	/**
	 * required by capture download
	 */
	
	/**
	 * required by image cache
	 */
	
	public static String imageCacheFolderPath;
	public static String internalAppImageCachePath;
	
	//this will vary for sd-card and for within app cache
	public static int imageCacheLimit;
	
	public static String fileName = "PolpromoImage";
	
}

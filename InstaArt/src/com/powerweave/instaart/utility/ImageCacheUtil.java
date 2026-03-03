package com.powerweave.instaart.utility;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;
import android.content.Context;
import android.os.Environment;


public class ImageCacheUtil
{
	public static String createImgCacheDirPathInSdCard()
	{
//		String imageCacheFolderName =  Constants.IMAGE_CACHE_DIR_SDCARD;
		String imageCacheFolderName =  "SelcoAlbum" ;
		String extStorageDirectory = Environment.getExternalStorageDirectory().toString();
		String imageCacheDirPath =  extStorageDirectory + "/" + imageCacheFolderName ;
		return imageCacheDirPath; 
	}
	
	public static boolean checkIfImageCacheDirExistsInSdCard()
	{
		//check if cache directory exists or not
		String imageCacheDirPath = createImgCacheDirPathInSdCard();
		File qpImageCacheDir = new File(imageCacheDirPath);
		
		if(qpImageCacheDir.exists() && qpImageCacheDir.isDirectory()) 
		{
		    return true;
		}
		else
		{
			return false;
		}
	}
	
	/**
	 * @return true if image cache directory is created in sdcard, false otherwise
	 */
	public static boolean createImageCacheDirectoryInSdCard()
	{
		
		// check if cache folder already exists
		boolean result = false;
		if(checkSDCardAvailabiltyAndWriteAccess() == true)
		{
			
			if(checkIfImageCacheDirExistsInSdCard() == false)
			{
				String imageCacheDirPath = createImgCacheDirPathInSdCard();
				
				try 
				{
					//make the image cache directory
					File qpImageCacheDir = new File(imageCacheDirPath);
					result = qpImageCacheDir.mkdir();
					
					//failed to create folder try again with process 2
					if(result == false)
					{
						qpImageCacheDir.mkdirs();
					}
					
					//make .nomedia file so that image don't show up in the cache folder
//					File noMedia = new File(imageCacheDirPath, ".nomedia");
//					noMedia.createNewFile();
				} 
				catch (Exception e)
				{
				}
			}
			else
			{
				// true as directory already exists
				result = true;
			}
		}
		else
		{
			result = false;
		}
		return result;
	}
	/**
	 * @return true if sd card is available and we have read write access, false otherwise
	 */
	public static boolean checkSDCardAvailabiltyAndWriteAccess()
	{
		boolean externalStorageAvailable = false;
		boolean externalStorageWriteable = false;
		String state = Environment.getExternalStorageState();

		if (Environment.MEDIA_MOUNTED.equals(state)) 
		{
		    // We can read and write the media
		    externalStorageAvailable = externalStorageWriteable = true;
		}
		else if (Environment.MEDIA_MOUNTED_READ_ONLY.equals(state))
		{
		    // We can only read the media
		    externalStorageAvailable = true;
		    externalStorageWriteable = false;
		}
		else
		{		    
			// Something else is wrong. It may be one of many other states, but all we need
		    //  to know is we can neither read nor write
		    externalStorageAvailable = externalStorageWriteable = false;
		}
		
		//check if variable values to send the result back
		if(externalStorageAvailable == true && externalStorageWriteable == true)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	
//	public static void maintainImageCache()
//	{
//		
//		File qpImageCacheDir = new File(Globals.imageCacheFolderPath);
//		
//		//file size greater than caching limit that we have specified, then start deleting the file based on LRU
//		if(FileOperations.getFolderSize(qpImageCacheDir) > Globals.imageCacheLimit)
//		{
//			cleanup();
//		}
//	}
//	
//   
//    /**
//     * @description This method is used to delete files from the cache based on LRU. It deleted files until cache folder shrinks back to
//     * predefined limit.
//     */
//    private static void cleanup()
//    {
//    	File qpImageCacheDir = new File(Globals.imageCacheFolderPath);
//		
//		//get all the file in image cache
//        File[] files = qpImageCacheDir.listFiles();
//       
//        if (files!=null) 
//        {
//        	ArrayList<ImageDetails> imgCachefileDetails = new ArrayList<ImageDetails>();
//            for (File file : files) 
//            {
//            	ImageDetails imageDetails = new ImageDetails(file.getPath(), GetFileLastAccessTime.getfileLastAccessedTimeInSeconds(file));
//            	imgCachefileDetails.add(imageDetails);
//            }
//           
//            Collections.sort(imgCachefileDetails,new ImageCacheSort());
//           
//            while(FileOperations.getFolderSize(qpImageCacheDir) > Globals.imageCacheLimit)
//            {
//            	//delete the least used file from from cache
//            	ImageDetails imageDetails =  imgCachefileDetails.get(0);
//            	FileOperations.deleteFile(imageDetails.getImageFilePath());
//            	imgCachefileDetails.remove(0);
//            }
//        }
//    }
//    
    /**
     * @description This method is used so that all the files that have not been used within 30 days are deleted from cache. in this way we
     * will ensure that user does not have any images cached with him that is n more useful. 
     */
    public static void deleteFileFrmSDCard()
    {
	
    	try
    	{
    	File qpImageCacheDir = new File(Globals.imageCacheFolderPath);
		//get all the file in image cache
        File[] files = qpImageCacheDir.listFiles();
        
        if (files!=null) 
        {
        	//get current system time
//        	long currentTime = System.currentTimeMillis();
//        	
//        	//Minimum time for which file should have been accessed
//        	long minLastAccesstime = (currentTime/1000) - Constants.FILE_NOT_USED_SINCE_LIMIT;
        	
            for (File file : files) 
            {
//            	long fileLastAccessTime = GetFileLastAccessTime.getfileLastAccessedTimeInSeconds(file);
//            	
//            	if( (fileLastAccessTime != -1 ) && (fileLastAccessTime < minLastAccesstime))
//            	{
            		//file is older than limit of 30 days so delete it
            		file.delete();
//            	}
            }
            
        }  
    	}
    	catch (Exception e) {
          e.printStackTrace();
		}
    	
    }
//    
//    
//    /**
//     * @param context
//     * @description This method will print the info about files inside image cache. Can be used for testing purpose
//     */
//    public static void printImageCacheInfo()
//	{
//    	File qpImageCacheDir = new File(Globals.imageCacheFolderPath);
//		
//		//get all the file in image cache
//        File[] files = qpImageCacheDir.listFiles();
//       
//        if (files!=null) 
//        {
//        	ArrayList<ImageDetails> imgCachefileDetails = new ArrayList<ImageDetails>();
//            for (File file : files) 
//            {
//            	ImageDetails imageDetails = new ImageDetails(file.getPath(), GetFileLastAccessTime.getfileLastAccessedTimeInSeconds(file));
//            	imgCachefileDetails.add(imageDetails);
//            }
//            
//            Collections.sort(imgCachefileDetails,new ImageCacheSort());
//            
//            //convert hashset to tree set and then apply polling
//            Iterator<ImageDetails> iterator = imgCachefileDetails.iterator();
//            while(iterator.hasNext())
//            {
//            	ImageDetails imageDetails = iterator.next();
//            	System.out.println("file name is "+imageDetails.getImageFilePath() +" : "+imageDetails.getLastAccessedTime());
//            }
//        }
//        else
//        {
//        	System.out.println("no files exists");
//        }
//	}
//    
    /**
     * @param context 
     * @return returns the path in which images will be cached, it can be either in sd card or inside internal
     *  application cache folder
     */
    public static String createImageCacheFolderPath(Context context)
	{
    	String imagesFolderPath = null;
		boolean isImageCacheFolderCreated = ImageCacheUtil.createImageCacheDirectoryInSdCard();
		
		//imagesFolderPath = Globals.internalAppImageCachePath;
		if(isImageCacheFolderCreated)
		{
			imagesFolderPath = ImageCacheUtil.createImgCacheDirPathInSdCard();
		}
		else
		{				
			//sd card does not exits or there is some problem that occurred due to which folder is not created
			//save images to application cache
			imagesFolderPath = Globals.internalAppImageCachePath;
		}
		
		return imagesFolderPath;
	}
//    
//    public static void startImageCachManagementProcess(Context context)
//	{
//		//initialize variables for image cache ie where images must be stores and image cache limit
//    	Globals.internalAppImageCachePath = context.getCacheDir().getPath();
//    	Globals.imageCacheFolderPath = ImageCacheUtil.createImageCacheFolderPath(context);
//		
//		
//		boolean copyFromAppCacheToSdcardCache = false;
//		if(Globals.imageCacheFolderPath != null)
//		{
//			// we are storing images in internal app memory
//			if(Globals.imageCacheFolderPath.equals(context.getCacheDir().getPath()))
//			{
//				Globals.imageCacheLimit = Constants.IMAGE_CACHE_LIMIT_APP_MEMORY;
//			}
//			else
//			{
//				// we are storing images in sd card
//				Globals.imageCacheLimit = Constants.IMAGE_CACHE_LIMIT_SDCARD;
//				
//				if( areFileAvailableInInternalAppCache(context) == true )
//				{
//					copyFromAppCacheToSdcardCache = true;
//					//some files exists in internal cache folder, we must copy them first
//				}
//			}
//		}
//		
//		//start thread for image cache management
//		Runnable manageImageCacheThread = new ManageImageCacheThread(copyFromAppCacheToSdcardCache);
//		Globals.threadPool.runTask(manageImageCacheThread);
//	}
//    
//    /**
//     * @param context - context of calling class
//     * @return true if internal app cache has some files, false otherwise
//     */
//    public static boolean areFileAvailableInInternalAppCache(Context context)
//    {
//    	long internalAppCacheSize = FileOperations.getFolderSize(context.getCacheDir());
//    	
//    	if(internalAppCacheSize > 0)
//    	{
//    		return true;
//    	}
//    	else
//    	{
//    		return false;
//    	}
//    	
//    }
//    
//	/**
//	 * @description This method is used to copy the files from internal app cache to sd card cache. It is used in
//	 * situation when device does not have sdcard initally (hence we cache image within internall app) but then in
//	 * next launch of the app device detects sd card. Hence we copy the files
//	 */
//	public static void copyFilesFromAppCacheToSDCardCache() 
//	{
//		try 
//		{
//			File internallAppImageCacheDir = new File(Globals.internalAppImageCachePath);
//
//			if(internallAppImageCacheDir.isDirectory())
//			{
//				File[] files = internallAppImageCacheDir.listFiles();
//				
//				if (files!=null) 
//			    {
//			    	for (File file : files)
//			    	{
//			    		//copy files to sd-card cache
//			    		String srcFilePath = file.getPath();
//			    		String srcfileName = srcFilePath.substring(srcFilePath.lastIndexOf("/"), srcFilePath.length());
//			    		String dstFilePath = ImageCacheUtil.createImgCacheDirPathInSdCard() + srcfileName;
//			    		FileOperations.copyFile(srcFilePath,dstFilePath);
//			    	}
//			    }
//			}
//		} 
//		catch (Exception e)
//		{
//			
//		}
//		
//	}
	
}

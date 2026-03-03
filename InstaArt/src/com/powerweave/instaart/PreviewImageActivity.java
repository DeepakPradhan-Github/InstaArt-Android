package com.powerweave.instaart;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;

import com.powerweave.instaart.R.array;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.database.Cursor;
import android.database.CursorJoiner.Result;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.SumPathEffect;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

public class PreviewImageActivity extends Activity implements OnClickListener{
	 static String path;    
	 String upperImage = "";
	 String lowerImage="";
	 String upperUploadFilePath ;
	 String upperUploadFileName ;
	 String lowerUploadFilePath ;
	 String lowerUploadFileName ;
	 String lowerFileExtension;
	 String upperFileExtension;
	 String type_of_job;	
	 String submittedThumbnailImage;
	 String submittedSampleLogoThumbnailImage;
	 int serverResponseCode = 0;
	 Boolean  UPLOAD_IMAGE_TO_SERVER=false;
	 String fromActivity;
	 String arrayIndex;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.preview_layout);
		Intent intent = getIntent();
		Bundle bundle=intent.getExtras();
		fromActivity = bundle.getString("ACTIVITY");
		type_of_job = bundle.getString("TYPE_OF_JOB");
		System.out.println("### TYPE_OF_JOB "+type_of_job);
		Button galleryBtn=(Button)findViewById(R.id.upperGalleryBtn);
		galleryBtn.setOnClickListener(this);
		Button upperCameraBtn=(Button)findViewById(R.id.upperCameraBtn);
		upperCameraBtn.setOnClickListener(this);
		Button lowerGalleryBtn=(Button)findViewById(R.id.lowerGalleryBtn);
		lowerGalleryBtn.setOnClickListener(this);
		Button lowerCameraBtn=(Button)findViewById(R.id.lowerCameraBtn);
		lowerCameraBtn.setOnClickListener(this);
		Button imageUploadBtn=(Button)findViewById(R.id.imageUploadBtn);
		imageUploadBtn.setOnClickListener(this);
		Button back_btn=(Button)findViewById(R.id.back_btn);
		back_btn.setOnClickListener(this);
		
		
		TextView upper_header=(TextView)findViewById(R.id.upper_header);
		TextView lower_header=(TextView)findViewById(R.id.lower_header);
		if(type_of_job.equalsIgnoreCase("Vector Art"))
		{
			upper_header.setText("Upload File");
			lower_header.setText(" ");
			
		}
		else if(type_of_job.equalsIgnoreCase("Image Editing"))
		{
			upper_header.setText("Upload Sample File ");
			lower_header.setText("Upload CleanUp Image");			
		}
		else if(type_of_job.equalsIgnoreCase("Digitizing"))				
		{
			upper_header.setText("Upload File");
			lower_header.setText(" ");
			
		}
		else if(type_of_job.equalsIgnoreCase("Virtual Samples"))
		{
			upper_header.setText("Upload Product Images");
			lower_header.setText("Upload Logos");
			
		}
		else if(type_of_job.equalsIgnoreCase("Product Templates"))
		{

			upper_header.setText("Upload Product Images");
			lower_header.setText("Upload Completed Sample file ");
		}
		
		if(fromActivity.equalsIgnoreCase("ShowDetailsActivity"))
		{
			submittedThumbnailImage = bundle.getString("SubmittedThumbnailImage");
			arrayIndex = bundle.getString("ArrayIndex");
			if(type_of_job.equalsIgnoreCase("Image Editing") || type_of_job.equalsIgnoreCase("Image Editing") || type_of_job.equalsIgnoreCase("Product Templates"))
			{				
				submittedSampleLogoThumbnailImage = bundle.getString("SubmittedSampleLogoThumbnailImage");
			}	
			upperImage=getFileNameFromPath(submittedThumbnailImage);
			System.out.println("### upperImage "+upperImage);
			lowerImage=getFileNameFromPath(submittedSampleLogoThumbnailImage);				
			System.out.println("### lowerImage "+lowerImage);
			
			showChangeImageOption();
		}
		else		
			showOptions();	
		
	}

	private void showChangeImageOption() {		
		TableRow upper_camera_tabl_row=(TableRow)findViewById(R.id.upper_camera_tabl_row);
		upper_camera_tabl_row.setVisibility(View.GONE);
		TableRow upper_gallery_tabl_row=(TableRow)findViewById(R.id.upper_gallery_tabl_row);
		upper_gallery_tabl_row.setVisibility(View.GONE);
		TableRow upper_camera_txt_tabl_row=(TableRow)findViewById(R.id.upper_camera_txt_tabl_row);
		upper_camera_txt_tabl_row.setVisibility(View.GONE);
		TableRow upper_gallery_txt_tabl_row=(TableRow)findViewById(R.id.upper_gallery_txt_tabl_row);
		upper_gallery_txt_tabl_row.setVisibility(View.GONE);
		TableRow upper_changeImage_tabl_row=(TableRow)findViewById(R.id.upper_changeImage_tabl_row);
		upper_changeImage_tabl_row.setVisibility(View.VISIBLE);
		
		TableRow lower_camera_tabl_row=(TableRow)findViewById(R.id.lower_camera_tabl_row);
		lower_camera_tabl_row.setVisibility(View.GONE);
		TableRow lower_gallery_tabl_row=(TableRow)findViewById(R.id.lower_gallery_tabl_row);
		lower_gallery_tabl_row.setVisibility(View.GONE);
		TableRow lower_camera_txt_tabl_row=(TableRow)findViewById(R.id.lower_camera_txt_tabl_row);
		lower_camera_txt_tabl_row.setVisibility(View.GONE);
		TableRow lower_gallery_txt_tabl_row=(TableRow)findViewById(R.id.lower_gallery_txt_tabl_row);
		lower_gallery_txt_tabl_row.setVisibility(View.GONE);
		TableRow lower_changeImage_tabl_row=(TableRow)findViewById(R.id.lower_changeImage_tabl_row);
		lower_changeImage_tabl_row.setVisibility(View.VISIBLE);
		
		showOptions();		
		Button upperChangeImgBtn=(Button)findViewById(R.id.upperChangeImgBtn);		
		upperChangeImgBtn.setOnClickListener(this);
		Button lowerChangeImgBtn=(Button)findViewById(R.id.lowerChangeImgBtn);
		lowerChangeImgBtn.setOnClickListener(this);			
		
		Bitmap upperBitmapImg=DownloadImage(submittedThumbnailImage);
		ImageView upperProdIconImage=(ImageView)findViewById(R.id.upperProdIconImage);
		upperProdIconImage.setImageBitmap(upperBitmapImg);
		
		if(type_of_job.equalsIgnoreCase("Image Editing") || type_of_job.equalsIgnoreCase("Image Editing") || type_of_job.equalsIgnoreCase("Product Templates"))
		{
			Bitmap lowerBitmapImg=DownloadImage(submittedSampleLogoThumbnailImage);
			ImageView lowerProdIconImage=(ImageView)findViewById(R.id.lowerProdIconImage);
			lowerProdIconImage.setImageBitmap(lowerBitmapImg);
		}	
		
		
	}

	private void showOptions() {
		if(type_of_job.equalsIgnoreCase("Vector Art") || type_of_job.equalsIgnoreCase("Digitizing"))
		{
			LinearLayout linearLayout=(LinearLayout)findViewById(R.id.lowerUploadFileLayout);
			linearLayout.setVisibility(View.GONE);
		}		
	}

	@Override
	public void onClick(View v) {
		switch (v.getId()) 
		{
			case R.id.upperCameraBtn:
				openCamera("startUpperCamera");
				break;
			case R.id.upperGalleryBtn:
				openGallery("startUpperGallery");	
				break;
			case R.id.lowerCameraBtn:
				openCamera("startLowerCamera");
				break;
			case R.id.lowerGalleryBtn:
				openGallery("startLowerGallery");	
				break;
			case R.id.imageUploadBtn:
				imageUpload();	
				break;
			case R.id.upperChangeImgBtn:
				TableRow upper_camera_tabl_row=(TableRow)findViewById(R.id.upper_camera_tabl_row);
				upper_camera_tabl_row.setVisibility(View.VISIBLE);
				TableRow upper_gallery_tabl_row=(TableRow)findViewById(R.id.upper_gallery_tabl_row);
				upper_gallery_tabl_row.setVisibility(View.VISIBLE);
				TableRow upper_camera_txt_tabl_row=(TableRow)findViewById(R.id.upper_camera_txt_tabl_row);
				upper_camera_txt_tabl_row.setVisibility(View.VISIBLE);
				TableRow upper_gallery_txt_tabl_row=(TableRow)findViewById(R.id.upper_gallery_txt_tabl_row);
				upper_gallery_txt_tabl_row.setVisibility(View.VISIBLE);
				TableRow upper_changeImage_tabl_row=(TableRow)findViewById(R.id.upper_changeImage_tabl_row);
				upper_changeImage_tabl_row.setVisibility(View.GONE);
				break;
			case R.id.lowerChangeImgBtn:
				TableRow lower_camera_tabl_row=(TableRow)findViewById(R.id.lower_camera_tabl_row);
				lower_camera_tabl_row.setVisibility(View.VISIBLE);
				TableRow lower_gallery_tabl_row=(TableRow)findViewById(R.id.lower_gallery_tabl_row);
				lower_gallery_tabl_row.setVisibility(View.VISIBLE);
				TableRow lower_camera_txt_tabl_row=(TableRow)findViewById(R.id.lower_camera_txt_tabl_row);
				lower_camera_txt_tabl_row.setVisibility(View.VISIBLE);
				TableRow lower_gallery_txt_tabl_row=(TableRow)findViewById(R.id.lower_gallery_txt_tabl_row);
				lower_gallery_txt_tabl_row.setVisibility(View.VISIBLE);
				TableRow lower_changeImage_tabl_row=(TableRow)findViewById(R.id.lower_changeImage_tabl_row);
				lower_changeImage_tabl_row.setVisibility(View.GONE);
				break;
			case R.id.back_btn:
				finish();
				break;				
			default:
				break;
		}		
	}
	

	public void openGallery(String startGallery) {
		Intent pickImageIntent = new   Intent(Intent.ACTION_PICK,
		android.provider.MediaStore.Images.Media.INTERNAL_CONTENT_URI );
		pickImageIntent.setType("image/*");
		if(startGallery.equalsIgnoreCase("startUpperGallery"))			
			startActivityForResult(Intent.createChooser(pickImageIntent, "Select Picture"),1);
		else
			startActivityForResult(Intent.createChooser(pickImageIntent, "Select Picture"),2);
	}

	public void openCamera(String startCamera) {		
	Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
	File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
	File output = new File(dir, startCamera+".png");
	cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,Uri.fromFile(output));
	path = output.getAbsolutePath().trim(); 
	System.out.println("path "+path );
	if(startCamera.equalsIgnoreCase("startUpperCamera"))		
		startActivityForResult(cameraIntent, 0);
	else
		startActivityForResult(cameraIntent, 3);
	}

		@Override
		public void onActivityResult(int requestCode, int resultCode, Intent data) {
		    if (resultCode == RESULT_OK) {
		    	UPLOAD_IMAGE_TO_SERVER=true;
		        if (requestCode == 1 || requestCode == 0) {
		        // currImageURI is the global variable I’m using to hold the content:
		        	String str[]=null;
		        	if(requestCode==1)
		        	{	
		        		Uri currImageURI = data.getData();
			            System.out.println("currImageURI "+currImageURI);
			            System.out.println("Current image Path is ----->" + getRealPathFromURI(currImageURI));		         
			            str= (getRealPathFromURI(currImageURI)).split("/");
		        	}
		        	else if(requestCode==0)
		        	{
		        		System.out.println("### onActivityResult PATH "+path);	        	
		        		str=path.split("/");
		        	}				            
		            for (int i = 0; i < str.length; i++) {
		            	if(i==str.length-1)
		            	{
		            		upperUploadFileName=(str[i]+"").trim();
		            		
		            	}
		            	else
		            	{
		            		if(i==0)
		            		{
		            			upperUploadFilePath="/".trim();
		            		}
		            		else
		            			upperUploadFilePath=(upperUploadFilePath+str[i]+"/").trim();
		            	}
		            }	            
		            System.out.println("upperUploadFileName "+upperUploadFileName);
		            System.out.println("upperUploadFilePath "+upperUploadFilePath);	   
		            
		            File file = new  File(upperUploadFilePath+upperUploadFileName);		            
					Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
					bitmap = Bitmap.createScaledBitmap(bitmap,150, 150, true);
					ImageView upperProdIconImage=(ImageView)findViewById(R.id.upperProdIconImage);
					upperProdIconImage.setImageBitmap(bitmap);
					
					upperFileExtension=upperUploadFileName.substring(upperUploadFileName.length()-3, upperUploadFileName.length());
					
		           /* String extension=upperUploadFileName.substring(upperUploadFileName.length()-3, upperUploadFileName.length());	            
		            Intent intent= new Intent(PreviewImageActivity.this, FormSubmitActivity.class);   
		            intent.putExtra("ACTIVITY", "SelectOptionActivity");
		       	  	intent.putExtra("FILENAME", upperUploadFileName);
		       	  	intent.putExtra("FILEPATH", upperUploadFilePath);
		       	  	intent.putExtra("EXTENSION", extension);          	
		       	  	startActivity(intent);*/       	    
		        }
		        else
		        {			        
			        // currImageURI is the global variable I’m using to hold the content:
			        	String str[]=null;
			        	if(requestCode==2)
			        	{	
			        		Uri currImageURI = data.getData();
				            System.out.println("currImageURI "+currImageURI);
				            System.out.println("Current image Path is ----->" + getRealPathFromURI(currImageURI));		         
				            str= (getRealPathFromURI(currImageURI)).split("/");
			        	}
			        	else if(requestCode==3)
			        	{
			        		System.out.println("### onActivityResult PATH "+path);	        	
			        		str=path.split("/");
			        	}				            
			            for (int i = 0; i < str.length; i++) {
			            	if(i==str.length-1)
			            	{
			            		lowerUploadFileName=(str[i]+"").trim();
			            		
			            	}
			            	else
			            	{
			            		if(i==0)
			            		{
			            			lowerUploadFilePath="/".trim();
			            		}
			            		else
			            			lowerUploadFilePath=(lowerUploadFilePath+str[i]+"/").trim();
			            	}
			            }	            
			            System.out.println("lowerUploadFileName "+lowerUploadFileName);
			            System.out.println("lowerUploadFilePath "+lowerUploadFilePath);	   
			            
			            File file = new  File(lowerUploadFilePath+lowerUploadFileName);		            
						Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
						bitmap = Bitmap.createScaledBitmap(bitmap,150, 150, true);
						ImageView lowerProdIconImage=(ImageView)findViewById(R.id.lowerProdIconImage);
						lowerProdIconImage.setImageBitmap(bitmap);
						
						lowerFileExtension=lowerUploadFileName.substring(lowerUploadFileName.length()-3, lowerUploadFileName.length());
				
		        }
		    }	    
		}
		public String getRealPathFromURI(Uri contentUri) {
		    // can post image
		    String [] proj={MediaStore.Images.Media.DATA};
		    Cursor cursor = managedQuery( contentUri,
		                    proj, // Which columns to return
		                    null,       // WHERE clause; which rows to return (all rows)
		                    null,       // WHERE clause selection arguments (none)
		                    null); // Order-by clause (ascending by name)
		    int column_index = cursor.getColumnIndexOrThrow(MediaStore.Images.Media.DATA);
		    cursor.moveToFirst();
		    return cursor.getString(column_index);
		}
		
		private void imageUpload() {
			/*uploadFile(upperUploadFilePath+upperUploadFileName, upperFileExtension);
				System.out.println("## upperUploadFilePath+upperUploadFileName, upperFileExtension "+ upperUploadFilePath+" "+upperUploadFileName+"" + upperFileExtension);
			if(type_of_job.equalsIgnoreCase("Digitizing") || type_of_job.equalsIgnoreCase("Virtual Samples") || 
					type_of_job.equalsIgnoreCase("Product Templates") || type_of_job.equalsIgnoreCase("Brochures and Flyers"))
			{
				System.out.println("## lowerUploadFilePath+lowerUploadFileName, lowerFileExtension"+ lowerUploadFilePath+" "+lowerUploadFileName+"" + lowerFileExtension);
				uploadFile(lowerUploadFilePath+lowerUploadFileName, lowerFileExtension);
			}
			if(serverResponseCode == 200)
			{
				Intent intent =new Intent(PreviewImageActivity.this, FormSubmitActivity.class);
				intent.putExtra("TYPE_OF_JOB", type_of_job);
				intent.putExtra("ACTIVITY", "PrevieImageActivity");
				startActivity(intent);
			}*/
			
			new ImageUploadTask().execute();			
			
			
		}

		public int uploadFile(String sourceFileUri, String extension, String imageUpload) {           
	        
	        String fileName = sourceFileUri;  
	        HttpURLConnection conn = null;
	        DataOutputStream dos = null;
	        int bytesRead, bytesAvailable, bufferSize;
	        byte[] buffer;
	        int maxBufferSize = 1 * 1024 * 1024; 
	        File sourceFile = new File(sourceFileUri); 
	         
	        if (!sourceFile.isFile()) {               
	            /*dialog.dismiss();                 
	             Log.e("uploadFile", "Source File not exist :"
	                                 +filepath + "" + filename);*/
	              
	            /* runOnUiThread(new Runnable() {
	                 public void run() {
	                     messageText.setText("Source File not exist :"
	                             +filepath + "" + filename);
	                 }
	             });*/ 
	             
	             return 0;            
	        }
	        else
	        {
	             try {                     
	                 
	            	 String upLoadServerUri = "http://awsomeapp.com/InstaArt/ImageUpload.do?filename="+"image."+extension;
	                 FileInputStream fileInputStream = new FileInputStream(sourceFile);
	                 URL url = new URL(upLoadServerUri);
	                  
	                 // Open a HTTP  connection to  the URL
	                 conn = (HttpURLConnection) url.openConnection(); 
	                 conn.setDoInput(true); // Allow Inputs
	                 conn.setDoOutput(true); // Allow Outputs
	                 conn.setUseCaches(false); // Don't use a Cached Copy
	                 conn.setRequestMethod("POST");
	                 conn.setRequestProperty("Connection", "Keep-Alive");
	                 conn.setRequestProperty("ENCTYPE", "multipart/form-data");
	                 conn.setRequestProperty("Content-Type", "multipart/form-data;boundary=");
	                 conn.setRequestProperty("uploaded_file", fileName); 
	                  
	                 dos = new DataOutputStream(conn.getOutputStream());
	        
	                 // create a buffer of  maximum size
	                 bytesAvailable = fileInputStream.available(); 
	        
	                 bufferSize = Math.min(bytesAvailable, maxBufferSize);
	                 buffer = new byte[bufferSize];
	        
	                 // read file and write it into form...
	                 bytesRead = fileInputStream.read(buffer, 0, bufferSize);                
	                 
	                 while (bytesRead > 0) {
	                      
	                   dos.write(buffer, 0, bufferSize);
	                   bytesAvailable = fileInputStream.available();
	                   bufferSize = Math.min(bytesAvailable, maxBufferSize);
	                   bytesRead = fileInputStream.read(buffer, 0, bufferSize);            
	                 }       
	               
	                 String line="";
	                 BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
	                 while ((line = reader.readLine()) != null) {
	                	 if(imageUpload.equalsIgnoreCase("ForUpperImage"))
	                	 {
	                		 upperImage=line;
	                	 	System.out.println("### imageUpload.equalsIgnoreCase(ForUpperImage)  "+upperImage);
	                	 }	
	                	 else
	                	 {	 
	                		 lowerImage=line;
	                		 System.out.println("### imageUpload.equalsIgnoreCase(ForLowerImage)  "+lowerImage);
	                	 }	 
	       		    }
	                 
	                 // Responses from the server (code and message)
	                 serverResponseCode = conn.getResponseCode();
	                 String serverResponseMessage = conn.getResponseMessage();        
	                 System.out.println("### serverResponseMessage "+serverResponseMessage);
	                /*   
	                 Log.i("uploadFile", "HTTP Response is : "
	                         + serverResponseMessage + ": " + serverResponseCode);
	                  
	                 if(serverResponseCode == 200){
	                      
	                     runOnUiThread(new Runnable() {
	                          public void run() {                            
	                              Toast.makeText(PreviewImageActivity.this, "File Upload Complete.", 
	                                           Toast.LENGTH_SHORT).show();
	                          }
	                      });                
	                 }
	                 System.out.println("### serverResponseMessage "+serverResponseMessage);
	                 if(serverResponseMessage.equalsIgnoreCase("OK"))
	                 {
	                	 Toast.makeText(PreviewImageActivity.this, "File Upload Sucess.", 
	                             Toast.LENGTH_SHORT).show();
	                	 
	                 }
	                 else
	                 {
	                	 Toast.makeText(PreviewImageActivity.this, "File Upload Failed.", 
	                             Toast.LENGTH_SHORT).show();
	                 }*/
	                  
	                 //close the streams //
	                 fileInputStream.close();
	                 dos.flush();
	                 dos.close();
	                   
	            } catch (MalformedURLException ex) {
	            	
	            	Log.e("uploadFile", "Inside Maformed Url Exception"
	                        +fileName );
	                 
	                
	                ex.printStackTrace();
	                 
	   
	            } catch (Exception e) {
	            	Log.e("uploadFile", "Inside Normal Exception"
	                      + fileName);
	                 e.printStackTrace();
	               
	                e.printStackTrace();

	            }
	            finally
	            {
	            
	            }
	                  
	            return serverResponseCode; 
	             
	        }  // End else block
		}
		public Bitmap DownloadImage(String URL)
	    {  
	    	System.out.println("## URL"+URL);
	        Bitmap bitmap = null;
	        InputStream in = null;        
	        try {
	            in = OpenHttpConnection(URL);
	            bitmap = BitmapFactory.decodeStream(in);
	            in.close();
	        } catch (IOException e1) {
	            // TODO Auto-generated catch block
	            e1.printStackTrace();
	        }
	        return bitmap;                
	    }
		
		public InputStream OpenHttpConnection(String urlString) 
	    throws IOException
	    {
	        InputStream in = null;
	        int response = -1;
	                
	        URL url = new URL(urlString); 
	        URLConnection conn = url.openConnection();
	                  
	        if (!(conn instanceof HttpURLConnection))                     
	            throw new IOException("Not an HTTP connection");
	         
	        try{
	            HttpURLConnection httpConn = (HttpURLConnection) conn;
	            httpConn.setAllowUserInteraction(false);
	            httpConn.setInstanceFollowRedirects(true);
	            httpConn.setRequestMethod("GET");
	            httpConn.connect(); 
	 
	            response = httpConn.getResponseCode();                 
	            if (response == HttpURLConnection.HTTP_OK) {
	                in = httpConn.getInputStream();                                 
	            }                     
	        }
	        catch (Exception ex)
	        {
	            throw new IOException("Error connecting");            
	        }
	        return in;     
	    }
		
		public String getFileNameFromPath(String path)
		{
			System.out.println("path "+path);
			String fileName="";
			String str[];
			if(!(path==null) )
			{
				str=path.split("/");
				for (int i = 0; i < str.length; i++) {
	            	if(i==str.length-1)
	            	{
	            		fileName=(str[i]+"").trim();	            		
	            	}	            	
	            }			
			}			
			return fileName;
		}
		
		
	private class ImageUploadTask extends AsyncTask<String , String , String>
	{
		Dialog myDialog;
		@Override
		protected void onPreExecute() {
			// TODO Auto-generated method stub
			super.onPreExecute();
			myDialog = new Dialog(PreviewImageActivity.this);
        	myDialog.setContentView(R.layout.custom_dialog);        	
        	myDialog.setCancelable(true);
        	myDialog.show();
		}
		
		@Override
		protected String doInBackground(String... params) {
			// TODO Auto-generated method stub
			if(UPLOAD_IMAGE_TO_SERVER==true)
			{	
				uploadFile(upperUploadFilePath+upperUploadFileName, upperFileExtension, "ForUpperImage");			
				if(type_of_job.equalsIgnoreCase("Image Editing") || type_of_job.equalsIgnoreCase("Virtual Samples") || 
					type_of_job.equalsIgnoreCase("Product Templates"))
				{
					System.out.println("## lowerUploadFilePath+lowerUploadFileName, lowerFileExtension"+ lowerUploadFilePath+" "+lowerUploadFileName+"" + lowerFileExtension);
					uploadFile(lowerUploadFilePath+lowerUploadFileName, lowerFileExtension, "ForLowerImage");
				}
			}	
			return null;
		}	

		@Override
		protected void onPostExecute(String result) {
			// TODO Auto-generated method stub
			super.onPostExecute(result);
			myDialog.dismiss();
			System.out.println("#### upperimage "+upperImage);
			System.out.println("#### lowerImage "+lowerImage);
			
			if(fromActivity.equalsIgnoreCase("SelectOptionActivity") && UPLOAD_IMAGE_TO_SERVER==true)			
			{
				if(serverResponseCode == 200)
				{			
					Intent intent =new Intent(PreviewImageActivity.this, FormSubmitActivity.class);
					intent.putExtra("TYPE_OF_JOB", type_of_job);
					intent.putExtra("ACTIVITY", "PrevieImageActivity");
					intent.putExtra("UPPER_IMAGE_NAME", upperImage);
					intent.putExtra("LOWER_IMAGE_NAME", lowerImage);			
					startActivity(intent);
				}
				else
				{
					Toast.makeText(PreviewImageActivity.this, "File Upload Not Complete.", 
	                        Toast.LENGTH_SHORT).show();
				}
			}
			else if(fromActivity.equalsIgnoreCase("ShowDetailsActivity") && UPLOAD_IMAGE_TO_SERVER==true)
			{				
				Intent intent =new Intent(PreviewImageActivity.this, FormSubmitActivity.class);
				intent.putExtra("TYPE_OF_JOB", type_of_job);
				intent.putExtra("ACTIVITY", "UpdateFormActivity");
				intent.putExtra("UPPER_IMAGE_NAME", upperImage);
				intent.putExtra("LOWER_IMAGE_NAME", lowerImage);
				intent.putExtra("ArrayIndex", arrayIndex+"");
				startActivity(intent);				
			}
			else if(fromActivity.equalsIgnoreCase("ShowDetailsActivity") && UPLOAD_IMAGE_TO_SERVER==false)
			{			
				
				
				Intent intent =new Intent(PreviewImageActivity.this, FormSubmitActivity.class);
				intent.putExtra("TYPE_OF_JOB", type_of_job);
				intent.putExtra("ACTIVITY", "UpdateFormActivity");
				intent.putExtra("UPPER_IMAGE_NAME", upperImage);
				intent.putExtra("LOWER_IMAGE_NAME", lowerImage);
				intent.putExtra("ArrayIndex", arrayIndex+"");
				startActivity(intent);
				
			}
		}		
	}	
}

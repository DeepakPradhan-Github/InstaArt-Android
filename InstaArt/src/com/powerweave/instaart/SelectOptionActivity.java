package com.powerweave.instaart;


import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import com.powerweave.instaart.R;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.hardware.Camera;
import android.net.Uri;
import android.os.Bundle;
import android.os.DropBoxManager;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

public class SelectOptionActivity extends Activity implements OnClickListener{
	
	String uploadFilePath ;
    String uploadFileName ;
    int serverResponseCode = 0;
    ProgressDialog dialog = null;        
    String upLoadServerUri = null;    
    static String path;    
    String vaFileName = "";
    Spinner spinner;
   
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.select_option_layout);		
		/*Button galleryBtn=(Button)findViewById(R.id.galleryBtn);
		galleryBtn.setOnClickListener(this);
		Button cameraBtn=(Button)findViewById(R.id.cameraBtn);
		cameraBtn.setOnClickListener(this);*/
		Button viewJobHistory=(Button)findViewById(R.id.viewJobHistory);
		viewJobHistory.setOnClickListener(this);
		Button sendArt=(Button)findViewById(R.id.sendArt);
		sendArt.setOnClickListener(this);
		spinner = (Spinner)findViewById(R.id.type_job_spnr);	

	}	
	
	public void openGallery() {
			Intent pickImageIntent = new   Intent(Intent.ACTION_PICK,
			android.provider.MediaStore.Images.Media.INTERNAL_CONTENT_URI );
			pickImageIntent.setType("image/*");
			startActivityForResult(Intent.createChooser(pickImageIntent, "Select Picture"),1);		  
	}
	
	public void openCamera() {		
		Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
		File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
		File output = new File(dir,"gtumca.png");
		cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,Uri.fromFile(output));
		path = output.getAbsolutePath().trim(); 
		System.out.println("path "+path );
		startActivityForResult(cameraIntent, 0);
	}
	
	@Override
	public void onActivityResult(int requestCode, int resultCode, Intent data) {
	    if (resultCode == RESULT_OK) {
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
	            		uploadFileName=(str[i]+"").trim();
	            		
	            	}
	            	else
	            	{
	            		if(i==0)
	            		{
	            			uploadFilePath="/".trim();
	            		}
	            		else
	            			uploadFilePath=(uploadFilePath+str[i]+"/").trim();
	            	}
	            }	            
	            System.out.println("uploadFileName "+uploadFileName);
	            System.out.println("uploadFilePath "+uploadFilePath);	            
	            String extension=uploadFileName.substring(uploadFileName.length()-3, uploadFileName.length());	            
	            Intent intent= new Intent(SelectOptionActivity.this, FormSubmitActivity.class);   
	            intent.putExtra("ACTIVITY", "SelectOptionActivity");
           	  	intent.putExtra("FILENAME", uploadFileName);
           	  	intent.putExtra("FILEPATH", uploadFilePath);
           	  	intent.putExtra("EXTENSION", extension);          	
           	  	startActivity(intent);       	    
	        }
	    }	    
	}
	 
	// And to convert the image URI to the direct file system path of the image file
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

	
	@Override
	public void onClick(View v) {	
		switch (v.getId()) 
		{
			/*case R.id.cameraBtn:
				openCamera();
				break;
			case R.id.galleryBtn:
				openGallery();	
				break;*/
			case R.id.sendArt:
				showSendJobOption();	
				
				
				break;
			case R.id.viewJobHistory:
				Intent intent=new Intent(SelectOptionActivity.this, ViewHistoryActivity.class);
				startActivity(intent);				
				break;	
			default:
				break;
		}		
	}

	private void showSendJobOption() {
		spinner.setVisibility(View.VISIBLE);
		spinner.performClick();
		spinner.setOnItemSelectedListener(new OnItemSelectedListener() {
			@Override
			public void onItemSelected(AdapterView<?> arg0, View arg1,
					int arg2, long arg3) {
				System.out.println("arg2 "+arg2);
				if(arg2>0)
				{
					String value=spinner.getSelectedItem().toString().trim();
					spinner.setVisibility(View.GONE);
					System.out.println("## Value "+value);
					Intent intent1=new Intent(SelectOptionActivity.this, PreviewImageActivity.class);
					intent1.putExtra("TYPE_OF_JOB", value);
					intent1.putExtra("ACTIVITY", "SelectOptionActivity");
					startActivity(intent1);	
					
				}				
			}

			@Override
			public void onNothingSelected(AdapterView<?> arg0) {
				// TODO Auto-generated method stub
				spinner.setVisibility(View.GONE);
			}
		   

		});
	
	}
}


package com.powerweave.instaart;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import android.app.Activity;
import android.app.Dialog;
import android.app.DownloadManager;
import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class ShowDetailsActivity extends Activity implements OnClickListener{
	String 	jobId, userId,typeOfJob, po, turnaroundTime,
			instruction, couponCode , submissionDate, jobStatus, 
			submittedThumbnailImage, submittedSampleLogoThumbnailImage, completedImage;
	String width, height, metric, colors;
	String outputFormat;
	public static Bitmap bitmap;
	String arrayIndex="";
	Intent intent;
	
	
//	numberOfCleanups, outputPurpose, outputFileResolution, imprint_process, outputFormat,  
//	sampleFileName,sampleSampleFileName, cleanupImageName, cleanupSampleImageName,
//	submittedImage, 
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {	
		super.onCreate(savedInstanceState);
		setContentView(R.layout.show_details);		
		intent = this.getIntent();
		new RetreiveBrandsTask().execute();
		
		
	/*	width= intent.getStringExtra("Width");
		height= intent.getStringExtra("Height");
		metric= intent.getStringExtra("Metric");
		colors= intent.getStringExtra("Colors");		
		numberOfCleanups= intent.getStringExtra("NumberOfCleanups");
		outputPurpose= intent.getStringExtra("OutputPurpose");
		outputFileResolution= intent.getStringExtra("OutputFileResolution");
		imprint_process= intent.getStringExtra("ImprintProcess");
		outputFormat= intent.getStringExtra("OutputFormat");
		sampleSampleFileName= intent.getStringExtra("SampleSampleFileName");
		cleanupImageName= intent.getStringExtra("CleanupImageName");		
		cleanupSampleImageName= intent.getStringExtra("CleanupSampleImageName");
		sampleFileName= intent.getStringExtra("SampleFileName");		
		submittedImage= intent.getStringExtra("SubmittedImage");*/		
	}
	
	private class RetreiveBrandsTask extends android.os.AsyncTask<String, Integer, String>
	{
		Dialog myDialog;
		@Override
		protected void onPreExecute() {
			// TODO Auto-generated method stub
			super.onPreExecute();
			myDialog = new Dialog(ShowDetailsActivity.this);
        	myDialog.setContentView(R.layout.custom_dialog);        	
        	myDialog.setCancelable(true);
        	myDialog.show();
		}

		@Override
		protected java.lang.String doInBackground(java.lang.String... arg0) {	
			jobId= intent.getStringExtra("JobId");
			userId= intent.getStringExtra("UserId");
			typeOfJob= intent.getStringExtra("TypeOfJob");
			po= intent.getStringExtra("PO");	
			outputFormat= intent.getStringExtra("OutputFormat");
			turnaroundTime= intent.getStringExtra("TurnaroundTime");
			instruction= intent.getStringExtra("Instruction");
			couponCode= intent.getStringExtra("CouponCode");
			submissionDate= intent.getStringExtra("SubmissionDate");
			jobStatus= intent.getStringExtra("JobStatus");		
			submittedThumbnailImage= intent.getStringExtra("SubmittedThumbnailImage");
			submittedSampleLogoThumbnailImage= intent.getStringExtra("SubmittedSampleLogoThumbnailImage");
			completedImage= intent.getStringExtra("CompletedImage");
			arrayIndex= intent.getStringExtra("ArrayIndex");
						
			return null;
		}
		
		@Override
		protected void onPostExecute(String result) {			
			super.onPostExecute(result);			
			init();
			myDialog.dismiss();
		}
		
	}
	
	private void init() {
		bitmap = DownloadImage(submittedThumbnailImage);
		ImageView prodIconImage = (ImageView) findViewById(R.id.prodIconImage);
		prodIconImage.setImageBitmap(bitmap);
		TextView jobIdTxtView=(TextView)findViewById(R.id.jobIdTxtView);
		jobIdTxtView.setText(":		"+jobId);
		TextView dateSendTxtView=(TextView)findViewById(R.id.dateSendTxtView);
		dateSendTxtView.setText(":		"+submissionDate);
		TextView jobTypeTxtView=(TextView)findViewById(R.id.jobTypeTxtView);
		jobTypeTxtView.setText(":		"+typeOfJob);
		TextView jobStatusTxtView=(TextView)findViewById(R.id.jobStatusTxtView);
		jobStatusTxtView.setText(":		"+jobStatus);
		TextView poTxtView=(TextView)findViewById(R.id.poTxtView);
		poTxtView.setText(":		"+po);
		TextView outputFormatTxtView=(TextView)findViewById(R.id.outputFormatTxtView);
		outputFormatTxtView.setText(":		"+outputFormat);
		/*TextView noOfCleanupsTxtView=(TextView)findViewById(R.id.noOfCleanupsTxtView);
		noOfCleanupsTxtView.setText(numberOfCleanups);
		TextView outputPurposeTxtView=(TextView)findViewById(R.id.outputPurposeTxtView);
		outputPurposeTxtView.setText(outputPurpose);
		TextView resolutionTxtView=(TextView)findViewById(R.id.resolutionTxtView);
		resolutionTxtView.setText(outputFileResolution);
		TextView outputFormatTxtView=(TextView)findViewById(R.id.outputFormatTxtView);
		outputFormatTxtView.setText(outputFormat);*/
		/*TextView turnaroundTimeTxtView=(TextView)findViewById(R.id.turnaroundTimeTxtView);
		turnaroundTimeTxtView.setText(turnaroundTime);
		TextView instructionTxtView=(TextView)findViewById(R.id.instructionTxtView);
		instructionTxtView.setText(instruction);
		TextView couponCodeTxtView=(TextView)findViewById(R.id.couponCodeTxtView);
		couponCodeTxtView.setText(couponCode);*/		
		
		Button downloadImageBtn=(Button)findViewById(R.id.downloadImageBtn);		
		downloadImageBtn.setOnClickListener(this);
		if(jobStatus.equalsIgnoreCase("PENDING"))
		{
			downloadImageBtn.setBackgroundResource(R.drawable.edit_job_btn);
			
		}
		else
		{
			downloadImageBtn.setBackgroundResource(R.drawable.download_img_btn);
		}
		/*Button editJobBtn=(Button)findViewById(R.id.editJobBtn);
		editJobBtn.setOnClickListener(this);*/
		
		Button backBtn=(Button)findViewById(R.id.backBtn);		
		backBtn.setOnClickListener(this);
		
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
    
	@Override
	public void onClick(View v) {
		
		switch (v.getId()) {
			case R.id.backBtn:
				finish();
				break;
			case R.id.downloadImageBtn:				
				if(jobStatus.equalsIgnoreCase("PENDING"))
				{
					editJob();
					
				}
				else
				{
					saveImage();
				}
				
				break;
			default:
				
			break;
		}		
	}
	 
		
		public void saveImage(){
			try {
				//set the download URL, a url that points to a file on the internet
				//this is the file to be downloaded
				URL url = new URL(completedImage);

				//create the new connection
				HttpURLConnection urlConnection = (HttpURLConnection) url.openConnection();

				//set up some things on the connection
				urlConnection.setRequestMethod("GET");
				urlConnection.setDoOutput(true);

				//and connect!
				urlConnection.connect();

				//set the path where we want to save the file
				//in this case, going to save it on the root directory of the
				//sd card.
				File SDCardRoot = Environment.getExternalStorageDirectory();
				//create a new file, specifying the path, and the filename
				//which we want to save the file as.
				File file = new File(SDCardRoot,"img.png");

				//this will be used to write the downloaded data into the file we created
				FileOutputStream fileOutput = new FileOutputStream(file);

				//this will be used in reading the data from the internet
				InputStream inputStream = urlConnection.getInputStream();

				//this is the total size of the file
				int totalSize = urlConnection.getContentLength();
				//variable to store total downloaded bytes
				int downloadedSize = 0;

				//create a buffer...
				byte[] buffer = new byte[1024];
				int bufferLength = 0; //used to store a temporary size of the buffer
				
				

				//now, read through the input buffer and write the contents to the file
				while ( (bufferLength = inputStream.read(buffer)) > 0 ) {					
					//add the data in the buffer to the file in the file output stream (the file on the sd card
					fileOutput.write(buffer, 0, bufferLength);
					//add up the size so we know how much is downloaded
					downloadedSize += bufferLength;
					//this is where you would do something to report the prgress, like this maybe
//					updateProgress(downloadedSize, totalSize);
				}
				//close the output stream when done
				
				fileOutput.close();

			//catch some possible errors...
			} catch (MalformedURLException e) {
				e.printStackTrace();
			} catch (IOException e) {
				e.printStackTrace();
			}
			// see http://androidsnippets.com/download-an-http-file-to-sdcard-with-progress-notification
		}
		
		private void editJob() {
			
			System.out.println("### submittedThumbnailImage Inside Show Details"+submittedThumbnailImage );
			System.out.println("### submittedSampleLogoThumbnailImage Inside Show Details"+submittedSampleLogoThumbnailImage );
			
			Intent intent =new Intent(ShowDetailsActivity.this, PreviewImageActivity.class);
			intent.putExtra("ACTIVITY", "ShowDetailsActivity");
			intent.putExtra("JobId", jobId);
			intent.putExtra("UserId", userId);
			intent.putExtra("TYPE_OF_JOB", typeOfJob);
			intent.putExtra("PO", po);
			intent.putExtra("Width", width);
			intent.putExtra("Height", height);
			intent.putExtra("Metric", metric);
			intent.putExtra("Colors", colors);			
			/*intent.putExtra("NumberOfCleanups", numberOfCleanups);
			intent.putExtra("OutputPurpose", outputPurpose);
			intent.putExtra("OutputFileResolution", outputFileResolution);
			intent.putExtra("ImprintProcess", imprint_process);			
			intent.putExtra("OutputFormat", outputFormat);*/
			intent.putExtra("TurnaroundTime", turnaroundTime);
			intent.putExtra("Instruction", instruction);
			intent.putExtra("CouponCode", couponCode);
			intent.putExtra("SubmissionDate", submissionDate);
			intent.putExtra("JobStatus", jobStatus);
			/*intent.putExtra("SampleFileName", sampleFileName);
			intent.putExtra("SampleSampleFileName", sampleSampleFileName);		
			System.out.println("## sampleSampleFileName"+sampleSampleFileName);
			intent.putExtra("CleanupImageName", cleanupImageName);
			intent.putExtra("CleanupSampleImageName", cleanupSampleImageName);	
			intent.putExtra("CleanupImageName", cleanupImageName);
			intent.putExtra("CleanupSampleImageName", cleanupSampleImageName);
			intent.putExtra("SubmittedImage", submittedImage);*/
			intent.putExtra("SubmittedThumbnailImage", submittedThumbnailImage);
			intent.putExtra("SubmittedSampleLogoThumbnailImage", submittedSampleLogoThumbnailImage);			
			intent.putExtra("CompletedImage", completedImage);
			intent.putExtra("ArrayIndex", arrayIndex+"");
			startActivity(intent);
			
		}
}

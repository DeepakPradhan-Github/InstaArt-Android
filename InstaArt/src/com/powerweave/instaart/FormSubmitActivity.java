package com.powerweave.instaart;

import java.io.BufferedInputStream;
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
import java.util.ArrayList;
import java.util.HashMap;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.ProgressDialog;
import android.content.ContentProviderOperation.Builder;
import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.CursorJoiner.Result;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.MediaRecorder.OutputFormat;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

public class FormSubmitActivity extends Activity implements OnClickListener, OnItemSelectedListener{	
	String typeOfJob, po, size, width, height,metric,size_spnr_value, colors, imprint_process, output_format,filename, filepath;
	String cleanUps, outputPurpose, resolution;
	String turnaround_time, comments, coupon_code;
	String threads, expected_stitches, embrodery_location;
	String sample, imprint_location, noOfSample;
	String template;
	String message="";
	String message_deliver="";
	Button nextBtn;
	Button sendBtn;
	Button detailsBtn, deliverBtn,  backBtn;
	TableLayout details_layout,delivery_layout;
//	Spinner type_job_spnr;
	String vaFileName = "";
	String submittedSampleLogoImage="";
	String extension = "";
	int serverResponseCode = 0;
	String fromActivity;
	String jobId, userId, submissionDate, jobStatus, sampleFileName, sampleSampleFileName, cleanupImageName, cleanupSampleImageName, submittedImage, submittedThumbnailImage, completedImage;
	static String path;
	int arrayIndex;
	
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		setContentView(R.layout.form_submit);
		Intent intent = getIntent();
		Bundle bundle=intent.getExtras();
		typeOfJob=bundle.getString("TYPE_OF_JOB");
		System.out.println("## TYPE_OF_JOB"+typeOfJob);
		fromActivity=bundle.getString("ACTIVITY");
		vaFileName=bundle.getString("UPPER_IMAGE_NAME");	
		submittedSampleLogoImage=bundle.getString("LOWER_IMAGE_NAME");	
		if(fromActivity.equalsIgnoreCase("UpdateFormActivity"))
		{
			ViewHistoryActivity viewHistoryActivity=new ViewHistoryActivity();
			ArrayList productDataFormSubmit=viewHistoryActivity.productData;
			arrayIndex=Integer.parseInt(bundle.getString("ArrayIndex"));
			if(typeOfJob.equalsIgnoreCase("Vector Art"))
			{
				jobId= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("JobId");
				po= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("PO");
				width= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Width");
				height= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Height");
				metric= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Metric");
				colors= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Colors");			
				imprint_process= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("ImprintProcess");
				output_format= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFormat");
				turnaround_time= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("TurnaroundTime");
				comments= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Instruction");
				coupon_code= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("CouponCode");	
				
				System.out.println("## turn AroudTime "+turnaround_time);
				
			}
			else if(typeOfJob.equalsIgnoreCase("Image Editing"))
			{
				jobId= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("JobId");
				po= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("PO");
				cleanUps= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("NumberOfCleanups");
				outputPurpose= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputPurpose");
				output_format= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFormat");
				resolution= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFileResolution");
				turnaround_time= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("TurnaroundTime");
				comments= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Instruction");
				coupon_code= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("CouponCode");
				
			}
			else if(typeOfJob.equalsIgnoreCase("Digitizing"))				
			{		
				jobId= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("JobId");
				po= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("PO");
				width= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Width");
				height= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Height");
				metric= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Metric");
				output_format= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFormat");
				turnaround_time= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("TurnaroundTime");
				comments= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Instruction");
				coupon_code= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("CouponCode");
				expected_stitches= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("ExpectedNoOfStitches");
				embrodery_location= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("EmbroideryLocation");				
			}
			else if(typeOfJob.equalsIgnoreCase("Virtual Samples"))
			{
				jobId= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("JobId");
				po= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("PO");
				imprint_process= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("ImprintProcess");
				output_format= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFormat");
				resolution= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFileResolution");
				turnaround_time= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("TurnaroundTime");
				comments= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Instruction");
				coupon_code= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("CouponCode");
				imprint_location= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("ImprintLocation");
				noOfSample= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("NoOfSample");
						
			}
			else if(typeOfJob.equalsIgnoreCase("Product Templates"))
			{	
				jobId= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("JobId");
				po= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("PO");
				template= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("NoOfTemplate");
				output_format= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("OutputFormat");
				turnaround_time= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("TurnaroundTime");
				comments= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("Instruction");
				coupon_code= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("CouponCode");
				
			}			
		}
		/*
		if(fromActivity.equalsIgnoreCase("SelectOptionActivity"))
		{
			filename=bundle.getString("FILENAME");
			filepath=bundle.getString("FILEPATH");
			extension=bundle.getString("EXTENSION");
			new Thread( new Runnable() {
	             public void run() {
	                  runOnUiThread(new Runnable() {
	                         public void run() {
	                             
	                         }
	                     });                                                 
	                  uploadFile(filepath + "" + filename);                                                      
	             }
	           }).start(); 
		}
		else if(fromActivity.equalsIgnoreCase("ShowDetailsActivity"))
		{
			
			jobId= intent.getStringExtra("JobId");
			userId= intent.getStringExtra("UserId");
			typeOfJob= intent.getStringExtra("TypeOfJob");
			if(typeOfJob.equalsIgnoreCase("Vector Art"))
			{	
				po= intent.getStringExtra("PO");
				width= intent.getStringExtra("Width");
				height= intent.getStringExtra("Height");
				metric= intent.getStringExtra("Metric");
				colors= intent.getStringExtra("Colors");			
				imprint_process= intent.getStringExtra("ImprintProcess");
				output_format= intent.getStringExtra("OutputFormat");
				turnaround_time= intent.getStringExtra("TurnaroundTime");
				comments= intent.getStringExtra("Instruction");
				coupon_code= intent.getStringExtra("CouponCode");
			}
			else if(typeOfJob.equalsIgnoreCase("Image Editing"))
			{
				po= intent.getStringExtra("PO");
				cleanUps= intent.getStringExtra("NumberOfCleanups");
				outputPurpose= intent.getStringExtra("OutputPurpose");
				output_format= intent.getStringExtra("OutputFormat");
				resolution= intent.getStringExtra("OutputFileResolution");
				turnaround_time= intent.getStringExtra("TurnaroundTime");
				comments= intent.getStringExtra("Instruction");
				coupon_code= intent.getStringExtra("CouponCode");
			}			
			
			
			submissionDate= intent.getStringExtra("SubmissionDate");			
			jobStatus= intent.getStringExtra("JobStatus");
			sampleFileName= intent.getStringExtra("SampleFileName");
			sampleSampleFileName= intent.getStringExtra("SampleSampleFileName");
			cleanupImageName= intent.getStringExtra("CleanupImageName");		
			cleanupSampleImageName= intent.getStringExtra("CleanupSampleImageName");
			submittedImage= intent.getStringExtra("SubmittedImage");
			submittedThumbnailImage= intent.getStringExtra("SubmittedThumbnailImage");
			completedImage= intent.getStringExtra("CompletedImage");
			
		}
		*/	
		detailsBtn=(Button)findViewById(R.id.detailsBtn);
		detailsBtn.setOnClickListener(this);
		nextBtn =(Button)findViewById(R.id.nextBtn);
		nextBtn.setOnClickListener(this);
		sendBtn =(Button)findViewById(R.id.sendBtn);
		sendBtn.setOnClickListener(this);
		/*Button imageBtn=(Button)findViewById(R.id.imageBtn);
		imageBtn.setOnClickListener(this);*/
		backBtn=(Button)findViewById(R.id.backBtn);
		backBtn.setOnClickListener(this);				
//		type_job_spnr=(Spinner)findViewById(R.id.type_job_spnr);
//		type_job_spnr.setOnItemSelectedListener(this);	
		
		TextView type_job_tv=(TextView)findViewById(R.id.type_job_tv);
		type_job_tv.setText(typeOfJob);
		
		Button back_btn=(Button)findViewById(R.id.back_btn);
		back_btn.setOnClickListener(this);
		
		// Created for soft keyboard not to display while launching		
		this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN); 
		
		showFormLayout();
		
//		showImageLayout();
	}
	
	

	private void validateDetailsForm() {		
//		type_job_spnr=(Spinner)findViewById(R.id.type_job_spnr);
		EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
		EditText size1_edtxt=(EditText)findViewById(R.id.size1_edtxt);
		EditText size2_edtxt=(EditText)findViewById(R.id.size2_edtxt);
		Spinner metric_spnr=(Spinner)findViewById(R.id.metric_spnr);
		Spinner colors_spnr=(Spinner)findViewById(R.id.colors_spnr);
		Spinner imprint_process_spnr=(Spinner)findViewById(R.id.imprint_process_spnr);
		Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
		
		EditText cleanups_edtxt=(EditText)findViewById(R.id.cleanups_edtxt);
		Spinner output_purpose_spnr=(Spinner)findViewById(R.id.output_purpose_spnr);
		Spinner resolution_spnr=(Spinner)findViewById(R.id.resolution_spnr);
		
		EditText threads_edtxt=(EditText)findViewById(R.id.threads_edtxt);
		EditText expected_stitches_edtxt=(EditText)findViewById(R.id.expected_stitches_edtxt);
		EditText embroidery_location_edtxt=(EditText)findViewById(R.id.embroidery_location_edtxt);
		
		EditText imprint_location_edtxt=(EditText)findViewById(R.id.imprint_location_edtxt);
		
		EditText templates_edtxt=(EditText)findViewById(R.id.templates_edtxt);
		
		
//		typeOfJob = type_job_spnr.getSelectedItem().toString().trim();	
		System.out.println("## Type OF job "+typeOfJob);
		if(typeOfJob.equalsIgnoreCase("Vector Art"))
		{	
			if(po_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter PO #"+"\n";			
			}
			else
			{
				po=po_edtxt.getText().toString().trim();
			}		
			if(size1_edtxt.getText().toString().trim()==null)			
			{			
				width="0";			
			}
			else
			{
				width=size1_edtxt.getText().toString().trim();
			}
			if(size2_edtxt.getText().toString().trim()==null)			
			{			
				height="0";		
				
			}
			else
			{
				height=size2_edtxt.getText().toString().trim();
			}
			metric=metric_spnr.getSelectedItem().toString().trim();
			
			if(colors_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select No of Colors"+"\n";
			}
			else
			{
				colors=colors_spnr.getSelectedItem().toString().trim();
			}
			if(imprint_process_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Imprint Process"+"\n";
			}
			else
			{
				imprint_process=imprint_process_spnr.getSelectedItem().toString().trim();
			}
			if(output_format_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Format"+"\n";
			}
			else
			{
				output_format=output_format_spnr.getSelectedItem().toString().trim();
			}
			if(po_edtxt.getText().toString().trim()==null || colors_spnr.getSelectedItemPosition()==0 || 
					imprint_process_spnr.getSelectedItemPosition()==0 || output_format_spnr.getSelectedItemPosition()==0)
			{
				new AlertDialog.Builder(FormSubmitActivity.this)        
		        .setMessage(message)
		        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface dialog, int whichButton) {
		            
		            message="";
		            }
		        })		        
		       .create().show();
			}
			else
			{
				System.out.println("typeOfJob, po, size, size_spnr_value, colors, imprint_process, output_format"+typeOfJob+ po+ size+ size_spnr_value+ colors+ imprint_process+ output_format);
				showDetails();
				buttonShades();
			}
		}
		else if(typeOfJob.equalsIgnoreCase("Image Editing"))
		{
			if(po_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter PO #"+"\n";			
			}
			else
			{
				po=po_edtxt.getText().toString().trim();
			}
			if(cleanups_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter no. of Cleanups"+"\n";			
			}
			else
			{
				cleanUps=cleanups_edtxt.getText().toString().trim();
			}
			if(output_purpose_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Purpose"+"\n";
			}
			else
			{
				outputPurpose=output_purpose_spnr.getSelectedItem().toString().trim();
			}
			if(output_format_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Format"+"\n";
			}
			else
			{
				output_format=output_format_spnr.getSelectedItem().toString().trim();
			}
			if(resolution_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output File Resolution"+"\n";
			}
			else
			{
				resolution=resolution_spnr.getSelectedItem().toString().trim();
			}
			if(po_edtxt.getText().toString().trim().length()==0 || cleanups_edtxt.getText().toString().trim().length()==0 || 
					output_purpose_spnr.getSelectedItemPosition()==0 || output_format_spnr.getSelectedItemPosition()==0 || resolution_spnr.getSelectedItemPosition()==0)
			{
				new AlertDialog.Builder(FormSubmitActivity.this)        
		        .setMessage(message)
		        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface dialog, int whichButton) {
		            
		            message="";
		            }
		        })		        
		       .create().show();
			}
			else
			{
				System.out.println("typeOfJob, po, size, size_spnr_value, colors, imprint_process, output_format"+typeOfJob+ po+ size+ size_spnr_value+ colors+ imprint_process+ output_format);
				showDetails();
				buttonShades();
			}			
		}
		else if(typeOfJob.equalsIgnoreCase("Digitizing"))
		{
			
			if(po_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter PO #"+"\n";			
			}
			else
			{
				po=po_edtxt.getText().toString().trim();
			}		
			if(size1_edtxt.getText().toString().trim()==null)			
			{			
				width="0";			
			}
			else
			{
				width=size1_edtxt.getText().toString().trim();
			}
			if(size2_edtxt.getText().toString().trim()==null)			
			{			
				height="0";		
				
			}
			else
			{
				height=size2_edtxt.getText().toString().trim();
			}
			
			metric=metric_spnr.getSelectedItem().toString().trim();
			if(output_format_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Format"+"\n";
			}
			else
			{
				output_format=output_format_spnr.getSelectedItem().toString().trim();
			}
			
			if(threads_edtxt.getText().toString().trim().length()==0)
			{
				message=message+"Enter # of Threads"+"\n";			
			}
			else
			{
				threads=threads_edtxt.getText().toString().trim();
			}
			
			if(expected_stitches_edtxt.getText().toString().trim().length()==0)
			{
				message=message+"Enter Expected # of Stitches"+"\n";			
			}
			else
			{
				expected_stitches=expected_stitches_edtxt.getText().toString().trim();
			}
			
			if(embroidery_location_edtxt.getText().toString().trim().length()==0)
			{
				message=message+"Enter Embrodery Location"+"\n";			
			}
			else
			{
				embrodery_location=embroidery_location_edtxt.getText().toString().trim();
			}			
			
			if(po_edtxt.getText().toString().trim().length()==0 || threads_edtxt.getText().toString().trim().length()==0 || output_format_spnr.getSelectedItemPosition()==0 || 
					expected_stitches_edtxt.getText().toString().trim().length()==0 || embroidery_location_edtxt.getText().toString().trim().length()==0)
			{
				new AlertDialog.Builder(FormSubmitActivity.this)        
		        .setMessage(message)
		        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface dialog, int whichButton) {
		            
		            message="";
		            }
		        })		        
		       .create().show();
			}
			else
			{
				System.out.println("typeOfJob, po, size, size_spnr_value, colors, imprint_process, output_format"+typeOfJob+ po+ size+ size_spnr_value+ colors+ imprint_process+ output_format);
				showDetails();
				buttonShades();
			}
			
		}
		else if (typeOfJob.equalsIgnoreCase("Virtual Samples"))
		{
			if(po_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter PO #"+"\n";			
			}
			else
			{
				po=po_edtxt.getText().toString().trim();
			}
			
			
			sample="Single";			
			
			if(imprint_location_edtxt.getText().toString().trim().length()==0)
			{
				message=message+"Please Enter Imprint Location"+"\n";			
			}
			else
			{
				imprint_location=imprint_location_edtxt.getText().toString().trim();
			}
			
			if(imprint_process_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Imprint Process"+"\n";
			}
			else
			{
				imprint_process=imprint_process_spnr.getSelectedItem().toString().trim();
			}
			if(output_format_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Format"+"\n";
			}
			else
			{
				output_format=output_format_spnr.getSelectedItem().toString().trim();
			}
			if(resolution_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output File Resolution"+"\n";
			}
			else
			{
				resolution=resolution_spnr.getSelectedItem().toString().trim();
			}	
			if(po_edtxt.getText().toString().trim()==null || imprint_location_edtxt.getText().toString().trim().length()==0 || 
					imprint_process_spnr.getSelectedItemPosition()==0 || output_format_spnr.getSelectedItemPosition()==0)
			{
				new AlertDialog.Builder(FormSubmitActivity.this)        
		        .setMessage(message)
		        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface dialog, int whichButton) {
		            
		            message="";
		            }
		        })		        
		       .create().show();
			}
			else
			{
				System.out.println("typeOfJob, po, size, size_spnr_value, colors, imprint_process, output_format"+typeOfJob+ po+ size+ size_spnr_value+ colors+ imprint_process+ output_format);
				showDetails();
				buttonShades();
			}
		}
		else if (typeOfJob.equalsIgnoreCase("Product Templates"))
		{
			if(po_edtxt.getText().toString().trim().length()==0)
			{
				message="Please Enter PO #"+"\n";			
			}
			else
			{
				po=po_edtxt.getText().toString().trim();
			}
			if(templates_edtxt.getText().toString().trim().length()==0)
			{
				message=message+"Please Select No. of Template"+"\n";			
			}
			else
			{
				template=templates_edtxt.getText().toString().trim();
			}
			if(output_format_spnr.getSelectedItemPosition()==0)
			{
				message=message+"Please Select Output Format"+"\n";
			}
			else
			{
				output_format=output_format_spnr.getSelectedItem().toString().trim();
			}
			if(po_edtxt.getText().toString().trim()==null || templates_edtxt.getText().toString().trim().length()==0 || 
					output_format_spnr.getSelectedItemPosition()==0)
			{
				new AlertDialog.Builder(FormSubmitActivity.this)        
		        .setMessage(message)
		        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
		            public void onClick(DialogInterface dialog, int whichButton) {
		            
		            message="";
		            }
		        })		        
		       .create().show();
			}
			else
			{
				System.out.println("typeOfJob, po, size, size_spnr_value, colors, imprint_process, output_format"+typeOfJob+ po+ size+ size_spnr_value+ colors+ imprint_process+ output_format);
				showDetails();
				buttonShades();
			}
		}		
	}	
	

	private void showDetails() {
		
		TableLayout details_layout=(TableLayout)findViewById(R.id.details_layout);
		TableLayout delivery_layout=(TableLayout)findViewById(R.id.delivery_layout);
//		TableLayout image_layout=(TableLayout)findViewById(R.id.image_layout);
		ScrollView scroll_layout=(ScrollView)findViewById(R.id.scroll_layout);
		scroll_layout.setVisibility(View.GONE);
		details_layout.setVisibility(View.GONE);
		delivery_layout.setVisibility(View.VISIBLE);
//		image_layout.setVisibility(View.GONE);		
	}

	private void validateDeliveryForm() {
		
		Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
		EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
		EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);		
		
		
		if(turnaround_time_spnr.getSelectedItemPosition()==0)
		{
			message_deliver="Please Select Turnaound Time"+"\n";			
		}
		else
		{
			turnaround_time=turnaround_time_spnr.getSelectedItem().toString().trim();
		}
		
		if(comment_edtxt.getText().toString().trim().length()==0)			
		{			
			message_deliver=message_deliver+"Please Enter Instruction"+"\n";
		}
		else
		{
			comments=comment_edtxt.getText().toString().trim();
//			size_spnr_value=size_spnr.getSelectedItem().toString().trim();
		}

		coupon_code=coupon_code_edtxt.getText().toString().trim();
		
		if(comment_edtxt.getText().toString().trim().length()==0 || turnaround_time_spnr.getSelectedItemPosition()==0)
		{
			new AlertDialog.Builder(FormSubmitActivity.this)        
	        .setMessage(message_deliver)
	        .setPositiveButton("Ok", new DialogInterface.OnClickListener() {
	            public void onClick(DialogInterface dialog, int whichButton) {
	            
	            	message_deliver="";
	            }
	        })		        
	       .create().show();
		}
		else
		{
			System.out.println("turnaround_time_spnr "+turnaround_time);
			System.out.println("comments "+comments);
			System.out.println("coupon_code "+coupon_code);
			
			width="10";
			height="10";
			metric="10";
			String link="";
			System.out.println("### vaFileName "+vaFileName);
			if(fromActivity.equalsIgnoreCase("UpdateFormActivity"))
			{
				if(typeOfJob.equalsIgnoreCase("Vector Art"))
				{	
					link= "http://awsomeapp.com/InstaArt/JobUpdate.do?" + "JobId="+jobId+"&"+
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&Width="+width+"&Height="+height+"&Metric="+metric+
							"&Colors="+colors+"&ImprintProcess="+imprint_process+"&OutputFormat="+output_format+"" +
							"&TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+
							"&SubmittedImage="+vaFileName;
				}
				else if(typeOfJob.equalsIgnoreCase("Image Editing"))
				{
					link="http://awsomeapp.com/InstaArt/JobUpdate.do?" + "JobId="+jobId+"&"+
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&OutputFormat="+output_format+"&TurnaroundTime="+turnaround_time+
							"&Instruction="+comments+"&CouponCode="+coupon_code+"&NumberOfCleanups="+cleanUps+"&OutputPurpose="+outputPurpose+"&OutputFileResolution="+resolution+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				else if(typeOfJob.equalsIgnoreCase("Digitizing"))
				{
					link= "http://awsomeapp.com/InstaArt/JobUpdate.do?" + "JobId="+jobId+"&"+
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&Width="+width+"&Height="+height+"&Metric="+metric+
							"Threads="+threads+"&ExpectedNoOfStitches="+expected_stitches+"&EmbroideryLocation="+embrodery_location+"&OutputFormat="+output_format+"&" +
							"TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName;
				}
				else if(typeOfJob.equalsIgnoreCase("Virtual Samples"))
				{
					link= "http://awsomeapp.com/InstaArt/JobUpdate.do?" + "JobId="+jobId+"&"+
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&NoOfSample=1&ImprintLocation="+imprint_location+"" +
							"&ImprintProcess="+imprint_process+"&OutputFormat="+output_format+"&OutputFileResolution="+resolution+"&" +
							"TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				else if(typeOfJob.equalsIgnoreCase("Product Templates"))
				{
					link="http://awsomeapp.com/InstaArt/JobUpdate.do?" + "JobId="+jobId+"&"+
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&OutputFormat="+output_format+""  +"&NoOfTemplate="+template+
							"&TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				
			}
			else
			{
				if(typeOfJob.equalsIgnoreCase("Vector Art"))
				{	
					link= "http://awsomeapp.com/InstaArt/JobUpload.do?" +
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&Width="+width+"&Height="+height+"&Metric="+metric+
							"&Colors="+colors+"&ImprintProcess="+imprint_process+"&OutputFormat="+output_format+"" +
							"&TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+
							"&SubmittedImage="+vaFileName;
				}
				else if(typeOfJob.equalsIgnoreCase("Image Editing"))
				{
					link="http://awsomeapp.com/InstaArt/JobUpload.do?" +
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&OutputFormat="+output_format+"&TurnaroundTime="+turnaround_time+
							"&Instruction="+comments+"&CouponCode="+coupon_code+"&NumberOfCleanups="+cleanUps+"&OutputPurpose="+outputPurpose+"&OutputFileResolution="+resolution+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				else if(typeOfJob.equalsIgnoreCase("Digitizing"))
				{
					link= "http://awsomeapp.com/InstaArt/JobUpload.do?" +
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&Width="+width+"&Height="+height+"&Metric="+metric+
							"Threads="+threads+"&ExpectedNoOfStitches="+expected_stitches+"&EmbroideryLocation="+embrodery_location+"&OutputFormat="+output_format+"&" +
							"TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName;
				}
				else if(typeOfJob.equalsIgnoreCase("Virtual Samples"))
				{
					link= "http://awsomeapp.com/InstaArt/JobUpload.do?" +
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&NoOfSample=1&ImprintLocation="+imprint_location+"" +
							"&ImprintProcess="+imprint_process+"&OutputFormat="+output_format+"&OutputFileResolution="+resolution+"&" +
							"TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				else if(typeOfJob.equalsIgnoreCase("Product Templates"))
				{
					link="http://awsomeapp.com/InstaArt/JobUpload.do?" +
							"UserId=deepakp&TypeOfJob="+typeOfJob+"&PO="+po+"&OutputFormat="+output_format+"" +"&NoOfTemplate="+template+
							"&TurnaroundTime="+turnaround_time+"&Instruction="+comments+"&CouponCode="+coupon_code+""+
							"&SubmittedImage="+vaFileName+"&SubmittedSampleLogoImage="+submittedSampleLogoImage;
				}
				
			}
			
			link=link.trim().replace(" ", "%20");
			try {
					Dialog myDialog = new Dialog(FormSubmitActivity.this);
		        	myDialog.setContentView(R.layout.custom_dialog);        	
		        	myDialog.setCancelable(true);
		        	myDialog.show();
					 
					StrictMode.ThreadPolicy policy = new StrictMode.ThreadPolicy.Builder().permitAll().build();
					StrictMode.setThreadPolicy(policy); 	
					URL url = new URL(link);
					HttpURLConnection con = (HttpURLConnection) url.openConnection();
					readStream(con.getInputStream());
					int serverResponseCode = con.getResponseCode();
		            String serverResponseMessage = con.getResponseMessage(); 
		            Log.i("uploadFile", "HTTP Response is : "
		                         + serverResponseMessage + ": " + serverResponseCode);
		            if(serverResponseCode == 200){
	                     Toast.makeText(FormSubmitActivity.this, "Message upload Complete", Toast.LENGTH_SHORT).show();  
		            }
		            Intent intent=new Intent(FormSubmitActivity.this, SelectOptionActivity.class);
		            startActivity(intent);	
		            myDialog.dismiss();
				  } 
			catch (Exception e) {
				  e.printStackTrace();
			}			
		}		
	}
	
	private void readStream(InputStream in) {
		  BufferedReader reader = null;
		  try 
		  {
		    reader = new BufferedReader(new InputStreamReader(in));
		    String line = "";
		    while ((line = reader.readLine()) != null) 
		    {
		      System.out.println("###"+line);
		    }
		  } 
		  catch (IOException e) 
		  {
		    e.printStackTrace();
		  } 
		  finally 
		  {
		    if (reader != null) 
		    {
		      try 
		      {
		        reader.close();
		      } 
		      catch (IOException e) 
		      {
		        e.printStackTrace();
		       }
		    }
		  }
	} 

	@Override
	public void onClick(View v) {
		TableLayout details_layout=(TableLayout)findViewById(R.id.details_layout);
		TableLayout delivery_layout=(TableLayout)findViewById(R.id.delivery_layout);
//		TableLayout image_layout=(TableLayout)findViewById(R.id.image_layout);
		ScrollView scroll_layout=(ScrollView)findViewById(R.id.scroll_layout);
		
		switch (v.getId()) {		
			case R.id.nextBtn:
				validateDetailsForm();				
				break;
			case R.id.detailsBtn:				
				scroll_layout.setVisibility(View.VISIBLE);
				details_layout.setVisibility(View.VISIBLE);
				delivery_layout.setVisibility(View.GONE);	
//				image_layout.setVisibility(View.GONE);
				buttonShades();
			case R.id.backBtn:				
				scroll_layout.setVisibility(View.VISIBLE);
				details_layout.setVisibility(View.VISIBLE);
				delivery_layout.setVisibility(View.GONE);	
//				image_layout.setVisibility(View.GONE);
				buttonShades();
				break;
			case R.id.sendBtn:
				validateDeliveryForm();
				break;
			/*case R.id.imageBtn:
				showImageLayout();				
				break;
			case R.id.show_form_btn:
				showFormLayout();
			case R.id.change_image_btn:
				changeImageMethod();	*/
			case R.id.back_btn:
				finish();
				break;	
			default:
				
				break;
		}
		
	}
	
	private void changeImageMethod() {
		android.app.AlertDialog.Builder builder = new AlertDialog.Builder(this);
	    builder.setMessage("Load Image From : -");
	    builder.setCancelable(true);
	    builder.setPositiveButton("Camera", new cameraClickListener());
	    builder.setNegativeButton("Gallery", new galleryClickListener());
	    AlertDialog dialog = builder.create();
	    dialog.show();		
	}
	
	private final class cameraClickListener implements
	  DialogInterface.OnClickListener {
	  public void onClick(DialogInterface dialog, int which) {
		  Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
			File dir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
			File output = new File(dir,"gtumca.png");
			cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT,Uri.fromFile(output));
			path = output.getAbsolutePath().trim(); 
			System.out.println("path "+path );
			startActivityForResult(cameraIntent, 0);
	  }
	}

	private final class galleryClickListener implements
	    DialogInterface.OnClickListener {
	  public void onClick(DialogInterface dialog, int which) {
		  
		Intent pickImageIntent = new   Intent(Intent.ACTION_PICK,
		android.provider.MediaStore.Images.Media.INTERNAL_CONTENT_URI );
		pickImageIntent.setType("image/*");
		startActivityForResult(Intent.createChooser(pickImageIntent, "Select Picture"),1);
	  }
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
	            		filename=(str[i]+"").trim();
	            		
	            	}
	            	else
	            	{
	            		if(i==0)
	            		{
	            			filepath="/".trim();
	            		}
	            		else
	            			filepath=(filepath+str[i]+"/").trim();
	            	}
	            }	            
	                        
	            String extension=filename.substring(filename.length()-3, filename.length());
	            System.out.println("filename "+filename);
	            System.out.println("filepath "+filepath);	
	            System.out.println("extension "+extension);	 
	            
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


	private void showFormLayout() {
		TableLayout details_layout=(TableLayout)findViewById(R.id.details_layout);
		TableLayout delivery_layout=(TableLayout)findViewById(R.id.delivery_layout);
//		TableLayout image_layout=(TableLayout)findViewById(R.id.image_layout);
		ScrollView scroll_layout=(ScrollView)findViewById(R.id.scroll_layout);
		scroll_layout.setVisibility(View.VISIBLE);
		details_layout.setVisibility(View.VISIBLE);
		delivery_layout.setVisibility(View.GONE);
//		image_layout.setVisibility(View.GONE);
		buttonShades();
		showTypeOfJobForm();
		if(fromActivity.equalsIgnoreCase("UpdateFormActivity"))
		{
//			type_job_spnr=(Spinner)findViewById(R.id.type_job_spnr);
			if(typeOfJob.equalsIgnoreCase("Vector Art"))
			{
//				type_job_spnr.setSelection(0);
				
				EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
				po_edtxt.setText(po);
				po_edtxt.setFocusable(false);
				po_edtxt.setClickable(true);
				
				EditText size1_edtxt=(EditText)findViewById(R.id.size1_edtxt);
				size1_edtxt.setText(height);
				
				EditText size2_edtxt=(EditText)findViewById(R.id.size2_edtxt);
				size2_edtxt.setText(width);
				
				Spinner metric_spnr=(Spinner)findViewById(R.id.metric_spnr);
				if(metric.equalsIgnoreCase("as per actual"))
				{
					metric_spnr.setSelection(0);
					
				}
				else if(metric.equalsIgnoreCase("inches"))
				{
					metric_spnr.setSelection(1);
					
				}
				else if(metric.equalsIgnoreCase("mm"))
				{
					metric_spnr.setSelection(2);
					
				}
				else if(metric.equalsIgnoreCase("cm"))
				{
					metric_spnr.setSelection(3);
					
				}
				
				Spinner colors_spnr=(Spinner)findViewById(R.id.colors_spnr);
				switch (Integer.parseInt(colors.trim())) {
				case 1:
					colors_spnr.setSelection(1);
					break;
				case 2:
					colors_spnr.setSelection(2);
					break;
				case 3:
					colors_spnr.setSelection(3);
					break;
				case 4:
					colors_spnr.setSelection(4);
					break;
				case 5:
					colors_spnr.setSelection(5);
					break;		
				default:
					colors_spnr.setSelection(0);
					break;
				}
				
				Spinner imprint_process_spnr=(Spinner)findViewById(R.id.imprint_process_spnr);
				if(imprint_process.equalsIgnoreCase("Select"))
				{
					imprint_process_spnr.setSelection(0);
				}
				else if(imprint_process.equalsIgnoreCase("Screen"))
				{
					imprint_process_spnr.setSelection(1);
				}
				else if(imprint_process.equalsIgnoreCase("Decal"))
				{
					imprint_process_spnr.setSelection(2);
				}
				else if(imprint_process.equalsIgnoreCase("Hot Stamped"))
				{
					imprint_process_spnr.setSelection(3);
				}
				else if(imprint_process.equalsIgnoreCase("Emboridery"))
				{
					imprint_process_spnr.setSelection(4);
				}
				else if(imprint_process.equalsIgnoreCase("Pad"))
				{
					imprint_process_spnr.setSelection(5);
				}
				else if(imprint_process.equalsIgnoreCase("Emboss/Deboss"))
				{
					imprint_process_spnr.setSelection(6);
				}
				else if(imprint_process.equalsIgnoreCase("Transfer"))
				{
					imprint_process_spnr.setSelection(7);
				}
				else if(imprint_process.equalsIgnoreCase("Laser Engraved"))
				{
					imprint_process_spnr.setSelection(8);
				}
				else if(imprint_process.equalsIgnoreCase("Sublimation"))
				{
					imprint_process_spnr.setSelection(9);
				}
				else if(imprint_process.equalsIgnoreCase("Puff"))
				{
					imprint_process_spnr.setSelection(10);
				}
				else if(imprint_process.equalsIgnoreCase("Flexographic"))
				{
					imprint_process_spnr.setSelection(11);
				}
				else if(imprint_process.equalsIgnoreCase("Etch"))
				{
					imprint_process_spnr.setSelection(12);
				}
				else if(imprint_process.equalsIgnoreCase("Others"))
				{
					imprint_process_spnr.setSelection(13);
				}	
				
				Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
				if(output_format.equalsIgnoreCase("Select"))
				{
					output_format_spnr.setSelection(0);
				}
				else if(output_format.equalsIgnoreCase("Corel Draw(.CDR)"))
				{
					output_format_spnr.setSelection(1);
				}
				else if(output_format.equalsIgnoreCase("Post Script(.EPS)"))
				{
					output_format_spnr.setSelection(2);
				}
				else if(output_format.equalsIgnoreCase("Illustrator(.AI)"))
				{
					output_format_spnr.setSelection(3);
				}
				else if(output_format.equalsIgnoreCase("Windows Meta File(.WMF)"))
				{
					output_format_spnr.setSelection(4);
				}
				else if(output_format.equalsIgnoreCase("Corel WordPerfect Graphic(.CGM)"))
				{
					output_format_spnr.setSelection(5);
				}
				else if(output_format.equalsIgnoreCase("DXF-Auto CAD(.DXF)"))
				{
					output_format_spnr.setSelection(6);
				}
				else if(output_format.equalsIgnoreCase("Portable Network Graphic(.PNG)"))
				{
					output_format_spnr.setSelection(7);
				}
				else if(output_format.equalsIgnoreCase("Windows Bitmap(.BNP)"))
				{
					output_format_spnr.setSelection(8);
				}
				else if(output_format.equalsIgnoreCase("Corel Photopaint Image(.CPT)"))
				{
					output_format_spnr.setSelection(9);
				}
				else if(output_format.equalsIgnoreCase("Compuserve Bitmap(.GIF)"))
				{
					output_format_spnr.setSelection(10);
				}
				else if(output_format.equalsIgnoreCase("JPEG Bitmap(.JPEG)"))
				{
					output_format_spnr.setSelection(11);
				}
				else if(output_format.equalsIgnoreCase("Adode Photoshop(.PSD)"))
				{
					output_format_spnr.setSelection(12);
				}
				else if(output_format.equalsIgnoreCase("Scitex CT Bitmap(.SCT)"))
				{
					output_format_spnr.setSelection(13);
				}
				else if(output_format.equalsIgnoreCase("Targa Bitmap(.TGA)"))
				{
					output_format_spnr.setSelection(14);
				}
				else if(output_format.equalsIgnoreCase("Tiff Bitmap(.TIF)"))
				{
					output_format_spnr.setSelection(15);
				}
				else if(output_format.equalsIgnoreCase("Paint Brush(.PCX)"))
				{
					output_format_spnr.setSelection(16);
				}
				else if(output_format.equalsIgnoreCase("Adobe Portable Document(.PDF)"))
				{
					output_format_spnr.setSelection(17);
				}
				else if(output_format.equalsIgnoreCase("Other"))
				{
					output_format_spnr.setSelection(18);
				}
				else if(output_format.equalsIgnoreCase("N/A"))
				{
					output_format_spnr.setSelection(19);
				}
				else if(output_format.equalsIgnoreCase("DST"))
				{
					output_format_spnr.setSelection(20);
				}
				
				System.out.println("### turnAround time "+turnaround_time);
				Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
				if(turnaround_time.equalsIgnoreCase("Select"))
				{
					turnaround_time_spnr.setSelection(0);
				}
				else if(turnaround_time.equalsIgnoreCase("Standard > 24Hrs"))
				{
					turnaround_time_spnr.setSelection(1);
				}
				else if(turnaround_time.equalsIgnoreCase("Urgent"))
				{
					turnaround_time_spnr.setSelection(2);
				}
				else if(turnaround_time.equalsIgnoreCase("N/A"))
				{
					turnaround_time_spnr.setSelection(3);
				}
				
				EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
				comment_edtxt.setText(comments);
				
				EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);
				coupon_code_edtxt.setText(coupon_code);
			}
			else if(typeOfJob.equalsIgnoreCase("Image Editing"))
			{
//				type_job_spnr.setSelection(1);
				
				EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
				po_edtxt.setText(po);
				po_edtxt.setFocusable(false);
				po_edtxt.setClickable(true);

				EditText cleanups_edtxt=(EditText)findViewById(R.id.cleanups_edtxt);
				cleanups_edtxt.setText(cleanUps);
				
				Spinner output_purpose_spnr=(Spinner)findViewById(R.id.output_purpose_spnr);
				if(outputPurpose.equalsIgnoreCase("Select"))
				{
					output_purpose_spnr.setSelection(0);
				}
				else if(outputPurpose.equalsIgnoreCase("Website"))
				{
					output_purpose_spnr.setSelection(1);
				}
				else if(outputPurpose.equalsIgnoreCase("Flyres"))
				{
					output_purpose_spnr.setSelection(2);
				}
				else if(outputPurpose.equalsIgnoreCase("Catalog"))
				{
					output_purpose_spnr.setSelection(3);
				}					
				
				Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
				if(output_format.equalsIgnoreCase("Select"))
				{
					output_format_spnr.setSelection(0);
				}
				else if(output_format.equalsIgnoreCase("Corel Draw(.CDR)"))
				{
					output_format_spnr.setSelection(1);
				}
				else if(output_format.equalsIgnoreCase("Post Script(.EPS)"))
				{
					output_format_spnr.setSelection(2);
				}
				else if(output_format.equalsIgnoreCase("Illustrator(.AI)"))
				{
					output_format_spnr.setSelection(3);
				}
				else if(output_format.equalsIgnoreCase("Windows Meta File(.WMF)"))
				{
					output_format_spnr.setSelection(4);
				}
				else if(output_format.equalsIgnoreCase("Corel WordPerfect Graphic(.CGM)"))
				{
					output_format_spnr.setSelection(5);
				}
				else if(output_format.equalsIgnoreCase("DXF-Auto CAD(.DXF)"))
				{
					output_format_spnr.setSelection(6);
				}
				else if(output_format.equalsIgnoreCase("Portable Network Graphic(.PNG)"))
				{
					output_format_spnr.setSelection(7);
				}
				else if(output_format.equalsIgnoreCase("Windows Bitmap(.BNP)"))
				{
					output_format_spnr.setSelection(8);
				}
				else if(output_format.equalsIgnoreCase("Corel Photopaint Image(.CPT)"))
				{
					output_format_spnr.setSelection(9);
				}
				else if(output_format.equalsIgnoreCase("Compuserve Bitmap(.GIF)"))
				{
					output_format_spnr.setSelection(10);
				}
				else if(output_format.equalsIgnoreCase("JPEG Bitmap(.JPEG)"))
				{
					output_format_spnr.setSelection(11);
				}
				else if(output_format.equalsIgnoreCase("Adode Photoshop(.PSD)"))
				{
					output_format_spnr.setSelection(12);
				}
				else if(output_format.equalsIgnoreCase("Scitex CT Bitmap(.SCT)"))
				{
					output_format_spnr.setSelection(13);
				}
				else if(output_format.equalsIgnoreCase("Targa Bitmap(.TGA)"))
				{
					output_format_spnr.setSelection(14);
				}
				else if(output_format.equalsIgnoreCase("Tiff Bitmap(.TIF)"))
				{
					output_format_spnr.setSelection(15);
				}
				else if(output_format.equalsIgnoreCase("Paint Brush(.PCX)"))
				{
					output_format_spnr.setSelection(16);
				}
				else if(output_format.equalsIgnoreCase("Adobe Portable Document(.PDF)"))
				{
					output_format_spnr.setSelection(17);
				}
				else if(output_format.equalsIgnoreCase("Other"))
				{
					output_format_spnr.setSelection(18);
				}
				else if(output_format.equalsIgnoreCase("N/A"))
				{
					output_format_spnr.setSelection(19);
				}
				else if(output_format.equalsIgnoreCase("DST"))
				{
					output_format_spnr.setSelection(20);
				}				
				
				Spinner resolution_spnr=(Spinner)findViewById(R.id.resolution_spnr);
				switch (Integer.parseInt(resolution.trim())) {
				case 100:
					resolution_spnr.setSelection(1);
					break;
				case 200:
					resolution_spnr.setSelection(2);
					break;
				case 300:
					resolution_spnr.setSelection(3);
					break;
				case 400:
					resolution_spnr.setSelection(4);
					break;
				case 500:
					resolution_spnr.setSelection(5);
					break;		
				default:
					resolution_spnr.setSelection(0);
					break;
				}
				
				Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
				if(turnaround_time.equalsIgnoreCase("Select"))
				{
					turnaround_time_spnr.setSelection(0);
				}
				else if(turnaround_time.equalsIgnoreCase("Standard > 24Hrs"))
				{
					turnaround_time_spnr.setSelection(1);
				}
				else if(turnaround_time.equalsIgnoreCase("Urgent"))
				{
					turnaround_time_spnr.setSelection(2);
				}
				else if(turnaround_time.equalsIgnoreCase("N/A"))
				{
					turnaround_time_spnr.setSelection(3);
				}
				
				EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
				comment_edtxt.setText(comments);
				
				EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);
				coupon_code_edtxt.setText(coupon_code);			
			}
			else if(typeOfJob.equalsIgnoreCase("Digitizing"))
			{
				EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
				po_edtxt.setText(po);
				po_edtxt.setFocusable(false);
				po_edtxt.setClickable(true);
				
				EditText size1_edtxt=(EditText)findViewById(R.id.size1_edtxt);
				size1_edtxt.setText(height);
				
				EditText size2_edtxt=(EditText)findViewById(R.id.size2_edtxt);
				size2_edtxt.setText(width);
				
				Spinner metric_spnr=(Spinner)findViewById(R.id.metric_spnr);
				if(metric.equalsIgnoreCase("as per actual"))
				{
					metric_spnr.setSelection(0);
					
				}
				else if(metric.equalsIgnoreCase("inches"))
				{
					metric_spnr.setSelection(1);
					
				}
				else if(metric.equalsIgnoreCase("mm"))
				{
					metric_spnr.setSelection(2);
					
				}
				else if(metric.equalsIgnoreCase("cm"))
				{
					metric_spnr.setSelection(3);
					
				}
				
				Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
				if(output_format.equalsIgnoreCase("Select"))
				{
					output_format_spnr.setSelection(0);
				}
				else if(output_format.equalsIgnoreCase("Corel Draw(.CDR)"))
				{
					output_format_spnr.setSelection(1);
				}
				else if(output_format.equalsIgnoreCase("Post Script(.EPS)"))
				{
					output_format_spnr.setSelection(2);
				}
				else if(output_format.equalsIgnoreCase("Illustrator(.AI)"))
				{
					output_format_spnr.setSelection(3);
				}
				else if(output_format.equalsIgnoreCase("Windows Meta File(.WMF)"))
				{
					output_format_spnr.setSelection(4);
				}
				else if(output_format.equalsIgnoreCase("Corel WordPerfect Graphic(.CGM)"))
				{
					output_format_spnr.setSelection(5);
				}
				else if(output_format.equalsIgnoreCase("DXF-Auto CAD(.DXF)"))
				{
					output_format_spnr.setSelection(6);
				}
				else if(output_format.equalsIgnoreCase("Portable Network Graphic(.PNG)"))
				{
					output_format_spnr.setSelection(7);
				}
				else if(output_format.equalsIgnoreCase("Windows Bitmap(.BNP)"))
				{
					output_format_spnr.setSelection(8);
				}
				else if(output_format.equalsIgnoreCase("Corel Photopaint Image(.CPT)"))
				{
					output_format_spnr.setSelection(9);
				}
				else if(output_format.equalsIgnoreCase("Compuserve Bitmap(.GIF)"))
				{
					output_format_spnr.setSelection(10);
				}
				else if(output_format.equalsIgnoreCase("JPEG Bitmap(.JPEG)"))
				{
					output_format_spnr.setSelection(11);
				}
				else if(output_format.equalsIgnoreCase("Adode Photoshop(.PSD)"))
				{
					output_format_spnr.setSelection(12);
				}
				else if(output_format.equalsIgnoreCase("Scitex CT Bitmap(.SCT)"))
				{
					output_format_spnr.setSelection(13);
				}
				else if(output_format.equalsIgnoreCase("Targa Bitmap(.TGA)"))
				{
					output_format_spnr.setSelection(14);
				}
				else if(output_format.equalsIgnoreCase("Tiff Bitmap(.TIF)"))
				{
					output_format_spnr.setSelection(15);
				}
				else if(output_format.equalsIgnoreCase("Paint Brush(.PCX)"))
				{
					output_format_spnr.setSelection(16);
				}
				else if(output_format.equalsIgnoreCase("Adobe Portable Document(.PDF)"))
				{
					output_format_spnr.setSelection(17);
				}
				else if(output_format.equalsIgnoreCase("Other"))
				{
					output_format_spnr.setSelection(18);
				}
				else if(output_format.equalsIgnoreCase("N/A"))
				{
					output_format_spnr.setSelection(19);
				}
				else if(output_format.equalsIgnoreCase("DST"))
				{
					output_format_spnr.setSelection(20);
				}			
				
				EditText expected_stitches_edtxt=(EditText)findViewById(R.id.expected_stitches_edtxt);
				expected_stitches_edtxt.setText(embrodery_location);
				
				EditText embroidery_location_edtxt=(EditText)findViewById(R.id.embroidery_location_edtxt);
				embroidery_location_edtxt.setText(coupon_code);
				
				Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
				if(turnaround_time.equalsIgnoreCase("Select"))
				{
					turnaround_time_spnr.setSelection(0);
				}
				else if(turnaround_time.equalsIgnoreCase("Standard > 24Hrs"))
				{
					turnaround_time_spnr.setSelection(1);
				}
				else if(turnaround_time.equalsIgnoreCase("Urgent"))
				{
					turnaround_time_spnr.setSelection(2);
				}
				else if(turnaround_time.equalsIgnoreCase("N/A"))
				{
					turnaround_time_spnr.setSelection(3);
				}
				
				EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
				comment_edtxt.setText(comments);
				
				EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);
				coupon_code_edtxt.setText(coupon_code);				
				
			}
			else if(typeOfJob.equalsIgnoreCase("Virtual Samples"))
			{
				EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
				po_edtxt.setText(po);
				po_edtxt.setFocusable(false);
				po_edtxt.setClickable(true);
				
				Spinner imprint_process_spnr=(Spinner)findViewById(R.id.imprint_process_spnr);
				if(imprint_process.equalsIgnoreCase("Select"))
				{
					imprint_process_spnr.setSelection(0);
				}
				else if(imprint_process.equalsIgnoreCase("Screen"))
				{
					imprint_process_spnr.setSelection(1);
				}
				else if(imprint_process.equalsIgnoreCase("Decal"))
				{
					imprint_process_spnr.setSelection(2);
				}
				else if(imprint_process.equalsIgnoreCase("Hot Stamped"))
				{
					imprint_process_spnr.setSelection(3);
				}
				else if(imprint_process.equalsIgnoreCase("Emboridery"))
				{
					imprint_process_spnr.setSelection(4);
				}
				else if(imprint_process.equalsIgnoreCase("Pad"))
				{
					imprint_process_spnr.setSelection(5);
				}
				else if(imprint_process.equalsIgnoreCase("Emboss/Deboss"))
				{
					imprint_process_spnr.setSelection(6);
				}
				else if(imprint_process.equalsIgnoreCase("Transfer"))
				{
					imprint_process_spnr.setSelection(7);
				}
				else if(imprint_process.equalsIgnoreCase("Laser Engraved"))
				{
					imprint_process_spnr.setSelection(8);
				}
				else if(imprint_process.equalsIgnoreCase("Sublimation"))
				{
					imprint_process_spnr.setSelection(9);
				}
				else if(imprint_process.equalsIgnoreCase("Puff"))
				{
					imprint_process_spnr.setSelection(10);
				}
				else if(imprint_process.equalsIgnoreCase("Flexographic"))
				{
					imprint_process_spnr.setSelection(11);
				}
				else if(imprint_process.equalsIgnoreCase("Etch"))
				{
					imprint_process_spnr.setSelection(12);
				}
				else if(imprint_process.equalsIgnoreCase("Others"))
				{
					imprint_process_spnr.setSelection(13);
				}	
				
				Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
				if(output_format.equalsIgnoreCase("Select"))
				{
					output_format_spnr.setSelection(0);
				}
				else if(output_format.equalsIgnoreCase("Corel Draw(.CDR)"))
				{
					output_format_spnr.setSelection(1);
				}
				else if(output_format.equalsIgnoreCase("Post Script(.EPS)"))
				{
					output_format_spnr.setSelection(2);
				}
				else if(output_format.equalsIgnoreCase("Illustrator(.AI)"))
				{
					output_format_spnr.setSelection(3);
				}
				else if(output_format.equalsIgnoreCase("Windows Meta File(.WMF)"))
				{
					output_format_spnr.setSelection(4);
				}
				else if(output_format.equalsIgnoreCase("Corel WordPerfect Graphic(.CGM)"))
				{
					output_format_spnr.setSelection(5);
				}
				else if(output_format.equalsIgnoreCase("DXF-Auto CAD(.DXF)"))
				{
					output_format_spnr.setSelection(6);
				}
				else if(output_format.equalsIgnoreCase("Portable Network Graphic(.PNG)"))
				{
					output_format_spnr.setSelection(7);
				}
				else if(output_format.equalsIgnoreCase("Windows Bitmap(.BNP)"))
				{
					output_format_spnr.setSelection(8);
				}
				else if(output_format.equalsIgnoreCase("Corel Photopaint Image(.CPT)"))
				{
					output_format_spnr.setSelection(9);
				}
				else if(output_format.equalsIgnoreCase("Compuserve Bitmap(.GIF)"))
				{
					output_format_spnr.setSelection(10);
				}
				else if(output_format.equalsIgnoreCase("JPEG Bitmap(.JPEG)"))
				{
					output_format_spnr.setSelection(11);
				}
				else if(output_format.equalsIgnoreCase("Adode Photoshop(.PSD)"))
				{
					output_format_spnr.setSelection(12);
				}
				else if(output_format.equalsIgnoreCase("Scitex CT Bitmap(.SCT)"))
				{
					output_format_spnr.setSelection(13);
				}
				else if(output_format.equalsIgnoreCase("Targa Bitmap(.TGA)"))
				{
					output_format_spnr.setSelection(14);
				}
				else if(output_format.equalsIgnoreCase("Tiff Bitmap(.TIF)"))
				{
					output_format_spnr.setSelection(15);
				}
				else if(output_format.equalsIgnoreCase("Paint Brush(.PCX)"))
				{
					output_format_spnr.setSelection(16);
				}
				else if(output_format.equalsIgnoreCase("Adobe Portable Document(.PDF)"))
				{
					output_format_spnr.setSelection(17);
				}
				else if(output_format.equalsIgnoreCase("Other"))
				{
					output_format_spnr.setSelection(18);
				}
				else if(output_format.equalsIgnoreCase("N/A"))
				{
					output_format_spnr.setSelection(19);
				}
				else if(output_format.equalsIgnoreCase("DST"))
				{
					output_format_spnr.setSelection(20);
				}
				
				Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
				if(turnaround_time.equalsIgnoreCase("Select"))
				{
					turnaround_time_spnr.setSelection(0);
				}
				else if(turnaround_time.equalsIgnoreCase("Standard > 24Hrs"))
				{
					turnaround_time_spnr.setSelection(1);
				}
				else if(turnaround_time.equalsIgnoreCase("Urgent"))
				{
					turnaround_time_spnr.setSelection(2);
				}
				else if(turnaround_time.equalsIgnoreCase("N/A"))
				{
					turnaround_time_spnr.setSelection(3);
				}
				
				EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
				comment_edtxt.setText(comments);
				
				EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);
				coupon_code_edtxt.setText(coupon_code);
				
				Spinner resolution_spnr=(Spinner)findViewById(R.id.resolution_spnr);
				switch (Integer.parseInt(resolution.trim())) {
				case 100:
					resolution_spnr.setSelection(1);
					break;
				case 200:
					resolution_spnr.setSelection(2);
					break;
				case 300:
					resolution_spnr.setSelection(3);
					break;
				case 400:
					resolution_spnr.setSelection(4);
					break;
				case 500:
					resolution_spnr.setSelection(5);
					break;		
				default:
					resolution_spnr.setSelection(0);
					break;
				}		
				
				EditText imprint_location_edtxt=(EditText)findViewById(R.id.imprint_location_edtxt);
				imprint_location_edtxt.setText(imprint_location);			
				
				
//				noOfSample= (String) ((HashMap) productDataFormSubmit.get(arrayIndex)).get("NoOfSample");
				
			}
			else if(typeOfJob.equalsIgnoreCase("Product Templates"))
			{
				EditText po_edtxt=(EditText)findViewById(R.id.po_edtxt);
				po_edtxt.setText(po);
				po_edtxt.setFocusable(false);
				po_edtxt.setClickable(true);
				
				EditText templates_edtxt=(EditText)findViewById(R.id.templates_edtxt);
				templates_edtxt.setText(template);
				
				Spinner output_format_spnr=(Spinner)findViewById(R.id.output_format_spnr);
				if(output_format.equalsIgnoreCase("Select"))
				{
					output_format_spnr.setSelection(0);
				}
				else if(output_format.equalsIgnoreCase("Corel Draw(.CDR)"))
				{
					output_format_spnr.setSelection(1);
				}
				else if(output_format.equalsIgnoreCase("Post Script(.EPS)"))
				{
					output_format_spnr.setSelection(2);
				}
				else if(output_format.equalsIgnoreCase("Illustrator(.AI)"))
				{
					output_format_spnr.setSelection(3);
				}
				else if(output_format.equalsIgnoreCase("Windows Meta File(.WMF)"))
				{
					output_format_spnr.setSelection(4);
				}
				else if(output_format.equalsIgnoreCase("Corel WordPerfect Graphic(.CGM)"))
				{
					output_format_spnr.setSelection(5);
				}
				else if(output_format.equalsIgnoreCase("DXF-Auto CAD(.DXF)"))
				{
					output_format_spnr.setSelection(6);
				}
				else if(output_format.equalsIgnoreCase("Portable Network Graphic(.PNG)"))
				{
					output_format_spnr.setSelection(7);
				}
				else if(output_format.equalsIgnoreCase("Windows Bitmap(.BNP)"))
				{
					output_format_spnr.setSelection(8);
				}
				else if(output_format.equalsIgnoreCase("Corel Photopaint Image(.CPT)"))
				{
					output_format_spnr.setSelection(9);
				}
				else if(output_format.equalsIgnoreCase("Compuserve Bitmap(.GIF)"))
				{
					output_format_spnr.setSelection(10);
				}
				else if(output_format.equalsIgnoreCase("JPEG Bitmap(.JPEG)"))
				{
					output_format_spnr.setSelection(11);
				}
				else if(output_format.equalsIgnoreCase("Adode Photoshop(.PSD)"))
				{
					output_format_spnr.setSelection(12);
				}
				else if(output_format.equalsIgnoreCase("Scitex CT Bitmap(.SCT)"))
				{
					output_format_spnr.setSelection(13);
				}
				else if(output_format.equalsIgnoreCase("Targa Bitmap(.TGA)"))
				{
					output_format_spnr.setSelection(14);
				}
				else if(output_format.equalsIgnoreCase("Tiff Bitmap(.TIF)"))
				{
					output_format_spnr.setSelection(15);
				}
				else if(output_format.equalsIgnoreCase("Paint Brush(.PCX)"))
				{
					output_format_spnr.setSelection(16);
				}
				else if(output_format.equalsIgnoreCase("Adobe Portable Document(.PDF)"))
				{
					output_format_spnr.setSelection(17);
				}
				else if(output_format.equalsIgnoreCase("Other"))
				{
					output_format_spnr.setSelection(18);
				}
				else if(output_format.equalsIgnoreCase("N/A"))
				{
					output_format_spnr.setSelection(19);
				}
				else if(output_format.equalsIgnoreCase("DST"))
				{
					output_format_spnr.setSelection(20);
				}
				
				Spinner turnaround_time_spnr=(Spinner)findViewById(R.id.turnaround_time_spnr);
				if(turnaround_time.equalsIgnoreCase("Select"))
				{
					turnaround_time_spnr.setSelection(0);
				}
				else if(turnaround_time.equalsIgnoreCase("Standard > 24Hrs"))
				{
					turnaround_time_spnr.setSelection(1);
				}
				else if(turnaround_time.equalsIgnoreCase("Urgent"))
				{
					turnaround_time_spnr.setSelection(2);
				}
				else if(turnaround_time.equalsIgnoreCase("N/A"))
				{
					turnaround_time_spnr.setSelection(3);
				}
				
				EditText comment_edtxt=(EditText)findViewById(R.id.comment_edtxt);
				comment_edtxt.setText(comments);
				
				EditText coupon_code_edtxt=(EditText)findViewById(R.id.coupon_code_edtxt);
				coupon_code_edtxt.setText(coupon_code);			
				
			}
			
			
		}
		
	}



	private void showImageLayout() {
		TableLayout details_layout=(TableLayout)findViewById(R.id.details_layout);
		TableLayout delivery_layout=(TableLayout)findViewById(R.id.delivery_layout);
//		TableLayout image_layout=(TableLayout)findViewById(R.id.image_layout);
		ScrollView scroll_layout=(ScrollView)findViewById(R.id.scroll_layout);
		scroll_layout.setVisibility(View.GONE);
		details_layout.setVisibility(View.GONE);
		delivery_layout.setVisibility(View.GONE);	
//		image_layout.setVisibility(View.VISIBLE);
//		ImageView image_iv=(ImageView)findViewById(R.id.image_iv);
		System.out.println("### file path "+filepath+filename);
/*		if(fromActivity.equalsIgnoreCase("SelectOptionActivity"))
		{		
			File file = new  File(filepath+filename);
			Bitmap bitmap = BitmapFactory.decodeFile(file.getAbsolutePath());
			bitmap = Bitmap.createScaledBitmap(bitmap,150, 150, true);
			image_iv.setImageBitmap(bitmap);
		}
		else
		{
			ShowDetailsActivity showDetailsActivity=new ShowDetailsActivity();
			Bitmap bitmap =showDetailsActivity.bitmap;
			bitmap = Bitmap.createScaledBitmap(bitmap,150, 150, true);
			image_iv.setImageBitmap(bitmap);
		}
*/		
		buttonShades();		
		/*Button show_form_btn=(Button)findViewById(R.id.show_form_btn);
		show_form_btn.setOnClickListener(this);
		
		Button change_image_btn=(Button)findViewById(R.id.change_image_btn);
		change_image_btn.setOnClickListener(this);		*/
	}

	public void buttonShades(){
		TableLayout details_layout=(TableLayout)findViewById(R.id.details_layout);
		TableLayout delivery_layout=(TableLayout)findViewById(R.id.delivery_layout);
//		TableLayout image_layout=(TableLayout)findViewById(R.id.image_layout);
		
		Button detailsBtn=(Button)findViewById(R.id.detailsBtn);
		Button deliveryBtn=(Button)findViewById(R.id.deliveryBtn);
//		Button imageBtn=(Button)findViewById(R.id.imageBtn);
		
		if(details_layout.getVisibility()==View.VISIBLE)
		{
			detailsBtn.setBackgroundResource(R.drawable.details_selected);
			deliveryBtn.setBackgroundResource(R.drawable.delivery);
//			deliveryBtn.setBackgroundColor(0);
//			imageBtn.setBackgroundColor(0);
		}
		else if(delivery_layout.getVisibility()==View.VISIBLE)
		{
			deliveryBtn.setBackgroundResource(R.drawable.delivery_selected);
			detailsBtn.setBackgroundResource(R.drawable.details);
//			deliveryBtn.setBackgroundResource(R.drawable.search_inner_box);
//			imageBtn.setBackgroundColor(0);
		}
		/*else if(image_layout.getVisibility()==View.VISIBLE)
		{
			detailsBtn.setBackgroundColor(0);
			deliveryBtn.setBackgroundColor(0);
			imageBtn.setBackgroundResource(R.drawable.search_inner_box);
		}*/
		
	}
	
	public void showTypeOfJobForm()
	{
		TableRow po_tabl_row=(TableRow)findViewById(R.id.po_tabl_row);
		TableRow size_tabl_row=(TableRow)findViewById(R.id.size_tabl_row);
		TableRow metric_tabl_row=(TableRow)findViewById(R.id.metric_tabl_row);
		TableRow colors_tabl_row=(TableRow)findViewById(R.id.colors_tabl_row);
		TableRow imprint_process_tabl_row=(TableRow)findViewById(R.id.imprint_process_tabl_row);
		TableRow output_format_tabl_row=(TableRow)findViewById(R.id.output_format_tabl_row);
		
		TableRow cleanups_tabl_row=(TableRow)findViewById(R.id.cleanups_tabl_row);
		TableRow output_purpose_tabl_row=(TableRow)findViewById(R.id.output_purpose_tabl_row);
		TableRow resolution_tabl_row=(TableRow)findViewById(R.id.resolution_tabl_row);		
		
		TableRow threads_tabl_row=(TableRow)findViewById(R.id.threads_tabl_row);
		TableRow expected_stitches_tabl_row=(TableRow)findViewById(R.id.expected_stitches_tabl_row);
		TableRow embroidery_location_tabl_row=(TableRow)findViewById(R.id.embroidery_location_tabl_row);	
		
		TableRow sample_tabl_row=(TableRow)findViewById(R.id.sample_tabl_row);		
		TableRow imprint_location_tabl_row=(TableRow)findViewById(R.id.imprint_location_tabl_row);
		
		TableRow templates_tabl_row=(TableRow)findViewById(R.id.templates_tabl_row);		
		
		if(typeOfJob.equalsIgnoreCase("Vector Art"))
		{					
				po_tabl_row.setVisibility(View.VISIBLE);
				size_tabl_row.setVisibility(View.VISIBLE);
				metric_tabl_row.setVisibility(View.VISIBLE);
				colors_tabl_row.setVisibility(View.VISIBLE);
				imprint_process_tabl_row.setVisibility(View.VISIBLE);
				output_format_tabl_row.setVisibility(View.VISIBLE);
				
				cleanups_tabl_row.setVisibility(View.GONE);
				output_purpose_tabl_row.setVisibility(View.GONE);
				resolution_tabl_row.setVisibility(View.GONE);
		
		}
		else if(typeOfJob.equalsIgnoreCase("Image Editing"))
		{
				po_tabl_row.setVisibility(View.VISIBLE);
				cleanups_tabl_row.setVisibility(View.VISIBLE);
				output_purpose_tabl_row.setVisibility(View.VISIBLE);			
				output_format_tabl_row.setVisibility(View.VISIBLE);			
				resolution_tabl_row.setVisibility(View.VISIBLE);
				
				size_tabl_row.setVisibility(View.GONE);
				metric_tabl_row.setVisibility(View.GONE);
				colors_tabl_row.setVisibility(View.GONE);
				imprint_process_tabl_row.setVisibility(View.GONE);			
		
		}
		else if(typeOfJob.equalsIgnoreCase("Digitizing"))
		{
			po_tabl_row.setVisibility(View.VISIBLE);
			size_tabl_row.setVisibility(View.VISIBLE);
			threads_tabl_row.setVisibility(View.VISIBLE);
			expected_stitches_tabl_row.setVisibility(View.VISIBLE);
			embroidery_location_tabl_row.setVisibility(View.VISIBLE);
			output_format_tabl_row.setVisibility(View.VISIBLE);	
			
			colors_tabl_row.setVisibility(View.GONE);
			imprint_process_tabl_row.setVisibility(View.GONE);					
			cleanups_tabl_row.setVisibility(View.GONE);
			output_purpose_tabl_row.setVisibility(View.GONE);
			resolution_tabl_row.setVisibility(View.GONE);
			
		}
		else if(typeOfJob.equalsIgnoreCase("Virtual Samples"))
		{
			po_tabl_row.setVisibility(View.VISIBLE);
			sample_tabl_row.setVisibility(View.VISIBLE);
			imprint_location_tabl_row.setVisibility(View.VISIBLE);
			imprint_process_tabl_row.setVisibility(View.VISIBLE);
			output_format_tabl_row.setVisibility(View.VISIBLE);
			resolution_tabl_row.setVisibility(View.VISIBLE);			
		}
		else if(typeOfJob.equalsIgnoreCase("Product Templates"))
		{
			templates_tabl_row.setVisibility(View.VISIBLE);
			po_tabl_row.setVisibility(View.VISIBLE);
			output_format_tabl_row.setVisibility(View.VISIBLE);			
		}		
	
		
	}
	
	

	@Override
	public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2,
			long arg3) {
		TableRow po_tabl_row=(TableRow)findViewById(R.id.po_tabl_row);
		TableRow size_tabl_row=(TableRow)findViewById(R.id.size_tabl_row);
		TableRow metric_tabl_row=(TableRow)findViewById(R.id.metric_tabl_row);
		TableRow colors_tabl_row=(TableRow)findViewById(R.id.colors_tabl_row);
		TableRow imprint_process_tabl_row=(TableRow)findViewById(R.id.imprint_process_tabl_row);
		TableRow output_format_tabl_row=(TableRow)findViewById(R.id.output_format_tabl_row);
		
		TableRow cleanups_tabl_row=(TableRow)findViewById(R.id.cleanups_tabl_row);
		TableRow output_purpose_tabl_row=(TableRow)findViewById(R.id.output_purpose_tabl_row);
		TableRow resolution_tabl_row=(TableRow)findViewById(R.id.resolution_tabl_row);		
		
		switch (arg2) {
			case 0:
				System.out.println("Vector Art");			
				po_tabl_row.setVisibility(View.VISIBLE);
				size_tabl_row.setVisibility(View.VISIBLE);
				metric_tabl_row.setVisibility(View.VISIBLE);
				colors_tabl_row.setVisibility(View.VISIBLE);
				imprint_process_tabl_row.setVisibility(View.VISIBLE);
				output_format_tabl_row.setVisibility(View.VISIBLE);
				
				cleanups_tabl_row.setVisibility(View.GONE);
				output_purpose_tabl_row.setVisibility(View.GONE);
				resolution_tabl_row.setVisibility(View.GONE);
				break;
			case 1:
				System.out.println("Image Editing");
				po_tabl_row.setVisibility(View.VISIBLE);
				cleanups_tabl_row.setVisibility(View.VISIBLE);
				output_purpose_tabl_row.setVisibility(View.VISIBLE);			
				output_format_tabl_row.setVisibility(View.VISIBLE);			
				resolution_tabl_row.setVisibility(View.VISIBLE);
				
				size_tabl_row.setVisibility(View.GONE);
				metric_tabl_row.setVisibility(View.GONE);
				colors_tabl_row.setVisibility(View.GONE);
				imprint_process_tabl_row.setVisibility(View.GONE);			
				break;
			default:
				break;
		}
		
		
	}

	@Override
	public void onNothingSelected(AdapterView<?> arg0) {
		// TODO Auto-generated method stub
		
	}
	
public int uploadFile(String sourceFileUri) {           
        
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
                 
            	 String upLoadServerUri = "http://10.0.190.118:8585/InstaArt/ImageUpload.do?filename="+"image."+extension;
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
                	 vaFileName=line;
       		      
       		    }
                 
                 // Responses from the server (code and message)
                 serverResponseCode = conn.getResponseCode();
                 String serverResponseMessage = conn.getResponseMessage();                 
                   
                 Log.i("uploadFile", "HTTP Response is : "
                         + serverResponseMessage + ": " + serverResponseCode);
                  
                 if(serverResponseCode == 200){
                      
                     runOnUiThread(new Runnable() {
                          public void run() {                            
                              Toast.makeText(FormSubmitActivity.this, "File Upload Complete.", 
                                           Toast.LENGTH_SHORT).show();
                          }
                      });                
                 }
                 System.out.println("### serverResponseMessage "+serverResponseMessage);
                 if(serverResponseMessage.equalsIgnoreCase("OK"))
                 {
                	 Toast.makeText(FormSubmitActivity.this, "File Upload Sucess.", 
                             Toast.LENGTH_SHORT).show();
                	 
                 }
                 else
                 {
                	 Toast.makeText(FormSubmitActivity.this, "File Upload Failed.", 
                             Toast.LENGTH_SHORT).show();
                 }
                  
                 //close the streams //
                 fileInputStream.close();
                 dos.flush();
                 dos.close();
                   
            } catch (MalformedURLException ex) {
            	
            	Log.e("uploadFile", "Inside Maformed Url Exception"
                        +fileName + "" + filepath);
                 
                
                ex.printStackTrace();
                 
   
            } catch (Exception e) {
            	Log.e("uploadFile", "Inside Normal Exception"
                        +filepath + "" + fileName);
                 e.printStackTrace();
               
                e.printStackTrace();

            }
                  
            return serverResponseCode; 
             
        }  // End else block
	}

/*	private class imgUploadThread implements Runnable{
		@Override
		public void run() {
			uploadFile(filepath + "" + filename);			
		}		
	}
	
	private class formUploadTask extends AsyncTask<String, String, String>
	{
		@Override
		protected void onPreExecute() {			
			
			super.onPreExecute();
		}

		@Override
		protected String doInBackground(String... params) {
			imgUploadThread=new Thread(new imgUploadThread());
			imgUploadThread.start();
			return null;
		}
		
		@Override
		protected void onPostExecute(String result) {
			// TODO Auto-generated method stub
			super.onPostExecute(result);
		}
		
	}*/
	
}

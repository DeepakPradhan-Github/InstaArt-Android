package com.powerweave.instaart;

import java.util.ArrayList;
import java.util.HashMap;
import com.powerweave.instaart.utility.DownloadDataInstaArt;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.ListView;
import com.powerweave.instaart.R;
import com.powerweave.intaart.lazyloadinglist.LazyAdapter;


public class ViewHistoryActivity extends Activity implements OnItemClickListener{
	public static ArrayList productData;
	public static int position;
	LazyAdapter adapter;
	private ListView mListView;
	private Context context;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		// TODO Auto-generated method stub
		super.onCreate(savedInstanceState);
		
		setContentView(R.layout.view_history_layout);
		new RetreiveBrandsTask().execute();
		
	}
	
	private class RetreiveBrandsTask extends android.os.AsyncTask<String, Integer, String>
	{
		Dialog myDialog;
		@Override
		protected void onPreExecute() {
			// TODO Auto-generated method stub
			super.onPreExecute();
			myDialog = new Dialog(ViewHistoryActivity.this);
        	myDialog.setContentView(R.layout.custom_dialog);        	
        	myDialog.setCancelable(true);
        	myDialog.show();
		}

		@Override
		protected java.lang.String doInBackground(java.lang.String... arg0) {
			getCategoryData();
			return null;
		}
		
		@Override
		protected void onPostExecute(String result) {			
			super.onPostExecute(result);
			setCategoryData();
			myDialog.dismiss();
			Button backBtn =(Button)findViewById(R.id.backBtn);
			backBtn.setOnClickListener(new OnClickListener() {
				
				@Override
				public void onClick(View v) {
					finish();
					
				}
			});
		}
		
	}

	private void getCategoryData() {
		mListView = (ListView)findViewById(R.id.listCategories);
		DownloadDataInstaArt downloadData = new DownloadDataInstaArt(context);
		String url="http://awsomeapp.com/InstaArt/JobDownload.do?UserId=deepakp";
		 productData = downloadData.getDataFromServer(url);			
		 System.out.println("isSubCategoryExist url == CatProductListUrl === "+url);
		 System.out.println("productData=== "+productData);		 
	}
	
	private void setCategoryData() {
		
		String[] imagesArray;
		imagesArray = new String[productData.size()]; 
    	for(int i =0;i<productData.size();i++)
    	{
    		HashMap hm = (HashMap) productData.get(i);    		    		 			
    		imagesArray[i] = (String) hm.get("SubmittedThumbnailImage");			
    	}    	
    	adapter=new LazyAdapter(this, imagesArray,productData);
        mListView.setAdapter(adapter);
        mListView.setOnItemClickListener(this);
		
	}

	@Override
	public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
		String jobId= (String) ((HashMap) productData.get(arg2)).get("JobId");
		String userId= (String) ((HashMap) productData.get(arg2)).get("UserId");
		String typeOfJob= (String) ((HashMap) productData.get(arg2)).get("TypeOfJob");
		String po= (String) ((HashMap) productData.get(arg2)).get("PO");
		
		String turnaroundTime= (String) ((HashMap) productData.get(arg2)).get("TurnaroundTime");
		String instruction= (String) ((HashMap) productData.get(arg2)).get("Instruction");
		String couponCode= (String) ((HashMap) productData.get(arg2)).get("CouponCode");
		String submissionDate= (String) ((HashMap) productData.get(arg2)).get("SubmissionDate");
		String jobStatus= (String) ((HashMap) productData.get(arg2)).get("JobStatus");		
		String submittedThumbnailImage= (String) ((HashMap) productData.get(arg2)).get("SubmittedThumbnailImage");
		String submittedSampleLogoThumbnailImage= (String) ((HashMap) productData.get(arg2)).get("SubmittedSampleLogoThumbnailImage");		
		String completedImage= (String) ((HashMap) productData.get(arg2)).get("CompletedImage");	
		String outputFormat= (String) ((HashMap) productData.get(arg2)).get("OutputFormat");
		
		/*String width= (String) ((HashMap) productData.get(arg2)).get("Width");
		String height= (String) ((HashMap) productData.get(arg2)).get("Height");
		String metric= (String) ((HashMap) productData.get(arg2)).get("Metric");
		String colors= (String) ((HashMap) productData.get(arg2)).get("Colors");
		String numberOfCleanups= (String) ((HashMap) productData.get(arg2)).get("NumberOfCleanups");
		String outputPurpose= (String) ((HashMap) productData.get(arg2)).get("OutputPurpose");
		String imprint_process= (String) ((HashMap) productData.get(arg2)).get("ImprintProcess");
		String outputFileResolution= (String) ((HashMap) productData.get(arg2)).get("OutputFileResolution");
		String outputFormat= (String) ((HashMap) productData.get(arg2)).get("OutputFormat");
		String sampleFileName= (String) ((HashMap) productData.get(arg2)).get("SampleFileName");
		String sampleSampleFileName= (String) ((HashMap) productData.get(arg2)).get("SampleSampleFileName");		
		String cleanupImageName= (String) ((HashMap) productData.get(arg2)).get("CleanupImageName");
		String cleanupSampleImageName= (String) ((HashMap) productData.get(arg2)).get("CleanupSampleImageName");
		String submittedImage= (String) ((HashMap) productData.get(arg2)).get("SubmittedImage");*/
		
		System.out.println("### submittedThumbnailImage Inside ViewHistory"+submittedThumbnailImage );
		System.out.println("### submittedSampleLogoThumbnailImage Inside ViewHistory"+submittedSampleLogoThumbnailImage );
		
		Intent intent =new Intent(this, ShowDetailsActivity.class);
		intent.putExtra("JobId", jobId);
		intent.putExtra("UserId", userId);
		intent.putExtra("TypeOfJob", typeOfJob);
		intent.putExtra("PO", po);		
		intent.putExtra("TurnaroundTime", turnaroundTime);
		intent.putExtra("Instruction", instruction);
		intent.putExtra("CouponCode", couponCode);
		intent.putExtra("SubmissionDate", submissionDate);
		intent.putExtra("JobStatus", jobStatus);		
		intent.putExtra("SubmittedThumbnailImage", submittedThumbnailImage);
		intent.putExtra("SubmittedSampleLogoThumbnailImage", submittedSampleLogoThumbnailImage);		
		intent.putExtra("CompletedImage", completedImage);
		intent.putExtra("ArrayIndex", arg2+"");
		intent.putExtra("OutputFormat", outputFormat);
		startActivity(intent);		
		
		/*intent.putExtra("Width", width);
		intent.putExtra("Height", height);
		intent.putExtra("Metric", metric);
		intent.putExtra("Colors", colors);
		intent.putExtra("NumberOfCleanups", numberOfCleanups);
		intent.putExtra("OutputPurpose", outputPurpose);
		intent.putExtra("OutputFileResolution", outputFileResolution);
		intent.putExtra("ImprintProcess", imprint_process);		
		intent.putExtra("OutputFormat", outputFormat);
		intent.putExtra("SampleFileName", sampleFileName);
		intent.putExtra("SampleSampleFileName", sampleSampleFileName);		
		System.out.println("## sampleSampleFileName"+sampleSampleFileName);
		intent.putExtra("CleanupImageName", cleanupImageName);
		intent.putExtra("CleanupSampleImageName", cleanupSampleImageName);	
		intent.putExtra("CleanupImageName", cleanupImageName);
		intent.putExtra("CleanupSampleImageName", cleanupSampleImageName);
		intent.putExtra("SubmittedImage", submittedImage);*/
	}
	
	

}

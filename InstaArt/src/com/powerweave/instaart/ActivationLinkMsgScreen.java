package com.powerweave.instaart;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageButton;

public class ActivationLinkMsgScreen extends Activity implements OnClickListener{
	
	private ImageButton openAWSappBtn;
	
	
	@Override
	public void onCreate(Bundle mBundle)
	{
		super.onCreate(mBundle);

		
       setContentView(R.layout.activationlinkscreen);
		
//	   tracker.trackEvent(
//	                "Clicks",  // Category
//	                "Button",  // Action
//	                "clicked", // Label
//	                77);       // Value
//	         tracker.setCustomVar(1, "Navigation Type", "Button click", 2);
	   
		
		
		openAWSappBtn = (ImageButton)findViewById(R.id.openAWSappBtn);
		openAWSappBtn.setOnClickListener(this);
	}
	  
	@Override
	public void onClick(View v) {
		if(v.getId() == R.id.openAWSappBtn)
		{
		  Intent intent=new Intent(ActivationLinkMsgScreen.this, InstaArtActivity.class);
		  startActivity(intent);
		  finish(); 
		}
	}
}
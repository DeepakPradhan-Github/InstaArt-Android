package com.powerweave.instaart;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.http.HttpResponse;

import com.powerweave.instaart.utility.NetworkConnection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.AdapterView.OnItemSelectedListener;



public class NewUserRegistration extends Activity implements OnClickListener, OnItemSelectedListener
{
	public static final int REGISTER_USER = 1;
	private Spinner mSpinnerType, mUserType;
	private ImageButton btnRegister;
	private String typeText, finalUrl, userText;
	private boolean finalFlag = false;
	private Message msg;
	private EditText mName, mEmail, mPassword, mPhone, mNumber,pramotionalCode;
	
	
	@Override
	public void onCreate(Bundle mBundle)
	{
		super.onCreate(mBundle);		
	   setContentView(R.layout.newuser);

		mSpinnerType = (Spinner)findViewById(R.id.newUserType);
		mSpinnerType.setOnItemSelectedListener(this);
		mUserType = (Spinner)findViewById(R.id.newType);
		mUserType.setOnItemSelectedListener(this);
		btnRegister = (ImageButton)findViewById(R.id.newUserDone);
		btnRegister.setOnClickListener(this);
		mName = (EditText)findViewById(R.id.newUserName);
		mEmail = (EditText)findViewById(R.id.newUserEmail);
		mPassword = (EditText)findViewById(R.id.newUserPassword);
		mPhone = (EditText)findViewById(R.id.newUserPhone);
		mNumber = (EditText)findViewById(R.id.newUserNumber);
		pramotionalCode = (EditText)findViewById(R.id.pramotionalCode);
		mName.setFocusableInTouchMode(true);
		InputMethodManager imm = (InputMethodManager)getSystemService(Context.INPUT_METHOD_SERVICE);
		imm.hideSoftInputFromWindow(mName.getWindowToken(), 0);
		loadSpinner();
	}
	
	public void loadSpinner()
	{
		ArrayAdapter<CharSequence> spinnerType = ArrayAdapter.createFromResource(NewUserRegistration.this,
				R.array.registration_type, android.R.layout.simple_spinner_item);
		spinnerType.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		mSpinnerType.setAdapter(spinnerType);
		ArrayAdapter<CharSequence> userType = ArrayAdapter.createFromResource(NewUserRegistration.this, 
				R.array.user_tyep, android.R.layout.simple_spinner_item);
		userType.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
		mUserType.setAdapter(userType);
	}
	
	private boolean isEmailValid(String email)
	{
		String expression = "^[\\w\\-]([\\.\\w])+[\\w]+@([\\w\\-]+\\.)+[A-Z]{2,4}$";
        CharSequence inputStr = email;
        Pattern pattern = Pattern.compile(expression, Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(inputStr);
        return matcher.matches();
	}
	
	@Override
	public void onClick(View v) 
	{
		if(v.getId() == btnRegister.getId())
		{
			finalFlag = false;
			if(mName.getText().toString().equalsIgnoreCase("")){
				mName.setError("Please Enter Your name");
				finalFlag = true;
			}
			if(mEmail.getText().toString().equalsIgnoreCase("")){
				mEmail.setError("Please Enter Your Email Address");
				finalFlag = true;
			}
			else if(!isEmailValid(mEmail.getText().toString().trim()))
			{
				mEmail.setError("Please Enter Correct Email Address");
				finalFlag = true;
			}
			if(mPassword.getText().toString().equalsIgnoreCase("")){
				mPassword.setError("Please Enter Your Password");
				finalFlag = true;
			}
			if(mNumber.getText().toString().equalsIgnoreCase("")){
				mNumber.setError("Please Enter Your Number");
				finalFlag = true;
			}
			if(!finalFlag){
				try
				{
//					String promoCode = 
					if(typeText.contains(" "))
						typeText = typeText.replace(" ", "%20");
				
				InstaArtActivity instaArtActivity=new InstaArtActivity();				
		        String regid1 = instaArtActivity.regid;
		        System.out.println("@@@@ Reg Id "+regid1);
		        finalUrl ="http://awsomeapp.com/register.do;?name="+mName.getText().toString().replace(" ", "%20") +"&email="+mEmail.getText().toString()+"&phone="+ mPhone.getText().toString()+"&asi="+typeText+"&usertype="+userText.replace(" ", "%20")+"&num="+mNumber.getText().toString().replace(" ", "%20") + "&pwd="+ mPassword.getText().toString() + "&prcode="+ pramotionalCode.getText().toString().replace(" ", "%20") +"&requestFlag=Android"+"&AndroidDeviceToken="+regid1;
		        System.out.println("@@@@ final URl "+finalUrl);
				msg = Message.obtain();
				msg.what = REGISTER_USER;
				registrationHandle.sendMessage(msg);
				}
				catch(Exception e)
				{
				  e.printStackTrace();
				}
			}else{
				Toast.makeText(NewUserRegistration.this, "Deatils Provided by you is not as per the requirement.", Toast.LENGTH_LONG).show();
			}
		}
	}

	@Override
	public void onItemSelected(AdapterView<?> adapter, View mView, int position, long mLong) 
	{
		if(adapter.getId() == mSpinnerType.getId()){
			typeText = adapter.getItemAtPosition(position).toString();
		}else if(adapter.getId() == mUserType.getId()){
			userText = adapter.getItemAtPosition(position).toString();
		}
	}

	@Override
	public void onNothingSelected(AdapterView<?> adapter) 
	{	
	}
	
	Handler registrationHandle = new Handler()
	{
		@Override
		public void handleMessage(Message msg)
		{
			switch(msg.what)
			{
				case REGISTER_USER:
				{
					try
					{
//					mApplication.changeState(Constants.SCREEN_ACTIVATE_USER, "");
//					finish();
					
					///Temp... //
					
					NetworkConnection netConn =new NetworkConnection();
					HttpResponse httpResp = netConn.executeHttpGet(finalUrl);
					String responce = netConn.getResponseAsString(httpResp);
					
//					String responce = mApplication.webServiceCall(finalUrl);
					if(responce != null && !"".equalsIgnoreCase(responce))
					{
						if(responce.equalsIgnoreCase("Email Already Exist")){
							Toast.makeText(NewUserRegistration.this, "Given Email Address already Exist", Toast.LENGTH_LONG).show();
						}else if(responce.equalsIgnoreCase("Mail Not Send")){
							Toast.makeText(NewUserRegistration.this, "Sorry! Please try Again", Toast.LENGTH_LONG).show();
						}else if(responce.equalsIgnoreCase("Mail Send")){
							
//							Toast.makeText(NewUserRegistration.this, "Mail Send to the given Email Id", Toast.LENGTH_LONG).show();
							
							Intent intent=new Intent(NewUserRegistration.this, ActivationLinkMsgScreen.class);
							startActivity(intent);
							finish();
						}else{
							Toast.makeText(NewUserRegistration.this, "Sorry !", Toast.LENGTH_LONG);
						}
					}
					else
					{
//						Toast.makeText(NewUserRegistration.this, "Network Problem. Try again later.", Toast.LENGTH_LONG).show();						
					}
					}
					catch(Exception e)
					{
						System.out.println("in catch....regis screen..");
						Toast.makeText(NewUserRegistration.this, "Network Problem. Try again later.", Toast.LENGTH_LONG).show();
						e.printStackTrace();
					}
					break;
				}
			}
		}
	};
}

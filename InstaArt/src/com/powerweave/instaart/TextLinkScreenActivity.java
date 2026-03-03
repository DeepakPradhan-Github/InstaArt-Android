package com.powerweave.instaart;

import org.apache.http.HttpResponse;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;



public class TextLinkScreenActivity extends Activity implements OnClickListener
{
	
//	private EditText txtUserName, txtPassword;
//	private String mUserName, mPassword;
	private Button textLinkBtn;
//	Button btnPrivacy, btnTermService;
	private TextView email_editTxt,cellNumber_editTxt;
	private Message msg;
	private ProgressDialog mProgressDialog;
//	private boolean mFirstLanch;
	
	private Context context;
	@Override
	public void onCreate(Bundle mBundle)
	{
		super.onCreate(mBundle);
		
		setContentView(R.layout.sendemailnsmsscreen);

	         
	
//		txtUserName = (EditText)findViewById(R.id.edt_username);
//        txtPassword = (EditText)findViewById(R.id.edt_password);
        context = this;
       
        textLinkBtn = (Button)findViewById(R.id.textLinkBtn);
        textLinkBtn.setOnClickListener(this);
        
        email_editTxt = (TextView)findViewById(R.id.email_edit);
       
        cellNumber_editTxt = (TextView)findViewById(R.id.cellNumber_edit);
	}

	/*@Override
	public void onDestroy()
	{
		super.onDestroy();
		loginPage.removeMessages(Constants.LOGINPAGE_HANDLER);
	}*/
	
	@Override
	public void onClick(View v) 
	{
		if(v.getId() == textLinkBtn.getId())
		{
//			mProgressDialog = ProgressDialog.show(TextLinkScreen.this, "", "Please Wait..");
//			mUserName = txtUserName.getText().toString();
//			mPassword = txtPassword.getText().toString();
			msg = Message.obtain();
			msg.what = 2;
			loginPage.sendMessageDelayed(msg, 0);
		}
	}
	private boolean finalFlag = false;
	private AlertDialog alertDialog = null;
	Handler loginPage = new Handler()
	{
		@Override
		public void handleMessage(Message msg)
		{
			switch(msg.what)
			{
				case 2:
				{
					try
					{
						finalFlag = false;
						if(email_editTxt.getText().toString().equalsIgnoreCase(""))
						{
							email_editTxt.setError("Please Enter Your Email Id");
							finalFlag = true;
						}
						if(cellNumber_editTxt.getText().toString().equalsIgnoreCase(""))
						{
							cellNumber_editTxt.setError("Please Enter Cell Numbere");
							finalFlag = true;
						}
						if(!finalFlag){
							try
							{
								mProgressDialog = ProgressDialog.show(TextLinkScreenActivity.this, "", "Please Wait..");
								String url = "http://awsomeapp.com/smsactivationlink.do?email="+email_editTxt.getText().toString().trim()+"&phone="+cellNumber_editTxt.getText().toString().trim()+"&requestFlag=appRequest";
									 
									NetworkConnection netConn =new NetworkConnection();
									HttpResponse httpResp = netConn.executeHttpGet(url);
									String responce = netConn.getResponseAsString(httpResp);
									System.out.println("responce== "+responce);
									mProgressDialog.dismiss();
//									String responce = mApplication.webServiceCall(finalUrl);
									if(responce != null && !"".equalsIgnoreCase(responce))
									{
										if(responce.equalsIgnoreCase("InvalidMail")){
											Toast.makeText(TextLinkScreenActivity.this, "Given Email Address is invalid.", Toast.LENGTH_LONG).show();
										}else if(responce.equalsIgnoreCase("InvalidPhone")){
											Toast.makeText(TextLinkScreenActivity.this, "Given Cell Number is invalid.", Toast.LENGTH_LONG).show();
										}
										else if(responce.equalsIgnoreCase("Active")){
											Toast.makeText(TextLinkScreenActivity.this, "You are allready active user.", Toast.LENGTH_LONG).show();
										}
										else if(responce.equalsIgnoreCase("Send")){
											
											Toast.makeText(TextLinkScreenActivity.this, "SMS send successfully", Toast.LENGTH_LONG).show();
											
//											mApplication.changeState(Constants.SCREEN_LOGIN, "");
//											mProgressDialog.dismiss();
											finish();
										}
										else{
											Toast.makeText(TextLinkScreenActivity.this, "Sorry Invalid Input !", Toast.LENGTH_LONG).show();
										}
										
//										mProgressDialog.dismiss();
//										finish();
									}
									else
									{
										Toast.makeText(TextLinkScreenActivity.this, "Network Problem. Try again later", Toast.LENGTH_LONG).show();
									}
							}
							catch(Exception e)
							{
								System.out.println("in catch....text link screen..");
								if(mProgressDialog.isShowing())
								mProgressDialog.dismiss();
							  e.printStackTrace();
							  Toast.makeText(TextLinkScreenActivity.this, "Network Problem. Try again later", Toast.LENGTH_LONG).show();
							}
						}
						else{
//							Toast.makeText(TextLinkScreen.this, "Deatils Provided by you is not as per the requirement.", Toast.LENGTH_LONG).show();
						}
					}
					catch(Exception e)
					{
						if(mProgressDialog.isShowing())
						mProgressDialog.dismiss();
						e.printStackTrace();
						Toast.makeText(TextLinkScreenActivity.this, "Network Problem. Try again later", Toast.LENGTH_LONG).show();
					}
					break;
				}
			}
		}
	};
}
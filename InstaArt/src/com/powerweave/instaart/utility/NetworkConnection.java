package com.powerweave.instaart.utility;

import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.ParseException;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;

//import com.qponomics.utility.Timer.Timer;
//import com.qponomics.utility.Timer.TimerCallback;

public class NetworkConnection
{	
		
	/**
	@param 			url - url of the web sercive you want to send request to
	@param 			arguments - parameters accepted by webservice in name value pair
	@return			response object returned by web service
	@description	This method sends post request to api and returns 
					back raw response object.
	*/
	public HttpResponse executeHttpPost(String url, ArrayList<NameValuePair> arguments) 
	{  
		HttpResponse response = null;
		HttpParams httpParameters = new BasicHttpParams();
		
		// Set the timeout in milliseconds until a connection is established.
		int timeoutConnection = 30000;
		HttpConnectionParams.setConnectionTimeout(httpParameters, timeoutConnection);
		
		// Set the default socket timeout (SO_TIMEOUT) 
		// in milliseconds which is the timeout for waiting for data.
		int timeoutSocket = 10000;
		HttpConnectionParams.setSoTimeout(httpParameters, timeoutSocket);
	    
		// Create a new HttpClient and Post Header  
		DefaultHttpClient httpclient = new DefaultHttpClient(httpParameters);  
	    HttpPost httppost = new HttpPost(url);  
	  
	    try 
	    {  	        
	        httppost.setEntity(new UrlEncodedFormEntity(arguments));  
  	        // Execute HTTP Post Request  
	        response = httpclient.execute(httppost);  
	    } 
	    catch (ClientProtocolException e) 
	    {  
	        e.printStackTrace();
	    } 
	    catch (IOException e) 
	    {  
	        e.printStackTrace();
	    }
	    return response;  
	} 
	
	/**
	@param			url	- url of the web service you want to send request to
	@return			response object returned by web service
	@description	This method sends get request to api and returns 
					back raw response object.
	*/
	
	public HttpResponse executeHttpGet(String url)
	{
		HttpResponse responseGet = null;
		try 
		{
			HttpParams httpParameters = new BasicHttpParams();
			
			// Set the timeout in milliseconds until a connection is established.
			int timeoutConnection = 30000;
			HttpConnectionParams.setConnectionTimeout(httpParameters, timeoutConnection);
			
			// Set the default socket timeout (SO_TIMEOUT) 
			// in milliseconds which is the timeout for waiting for data.
			int timeoutSocket = 10000;
			HttpConnectionParams.setSoTimeout(httpParameters, timeoutSocket);

			DefaultHttpClient httpClient = new DefaultHttpClient(httpParameters);
			HttpGet serverUrl = new HttpGet(new URI(url));
			responseGet = httpClient.execute(serverUrl);
			System.out.println("Network Data "+url);
			System.out.println("Network serverUrl "+serverUrl);
		} 
		catch (ClientProtocolException e) 
		{
			e.printStackTrace();
		}
		catch (UnknownHostException e)
		{
			e.printStackTrace();
		}
		catch (InterruptedIOException iioe)
		{
			iioe.printStackTrace();
			// Exception thrown when network timeout occurs
		    System.err.println ("Remote host timed out during read operation");
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		catch (URISyntaxException e) {
			e.printStackTrace();
		}
		return responseGet;
	}
	
	/**
	@param			respose object returned by webservice
	@return			String from response object
	@description	This metod extracts String from the response object
	*/
	public String getResponseAsString(HttpResponse response)
	{
		try 
		{
			HttpEntity resEntity = response.getEntity();  
			if (resEntity != null) 
			{    
			    return EntityUtils.toString(resEntity);
			}
		} 
		catch (ParseException e) 
		{
			e.printStackTrace();
		}
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		return null;
	}
	
	/**
	@param			respose - response object returned by webservice
	@return			Input stream of response object
	@description	This method returns the inputstream from the response object
	*/
	public InputStream getResponseAsInputStream(HttpResponse response)
	{
		try 
		{
		  HttpEntity getResponseEntity = response.getEntity();
		  return getResponseEntity.getContent();
		} 
		catch (IllegalStateException e) 
		{
		  e.printStackTrace();
		} 
		catch (IOException e) 
		{
			e.printStackTrace();
		}
		return null;
	}
}
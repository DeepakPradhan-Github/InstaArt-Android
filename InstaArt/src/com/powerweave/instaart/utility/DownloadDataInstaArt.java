package com.powerweave.instaart.utility;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import org.apache.http.HttpResponse;
import org.apache.http.NameValuePair;
import org.apache.http.client.ClientProtocolException;
import org.apache.http.client.HttpClient;
import org.apache.http.client.entity.UrlEncodedFormEntity;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.protocol.HTTP;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;

public class DownloadDataInstaArt {	

	private Context context = null;
	// private Handler handler = null;

	private ArrayList<Object> dataList = null;

	public DownloadDataInstaArt(Context context) {

		this.context = context;
		// this.handler = handler;
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Object> getData(String file_name, HttpPost httppost_name,
			List<NameValuePair> nvps_List) {
		String file = file_name;
		File dataFile = null;
		FileInputStream fin = null;
		ObjectInputStream in = null;

		dataFile = new File("data/data/com.ga511/files/" + file);

		if (file.length() > 0 && dataFile.exists()) {
			// //Log.i(getClass().getSimpleName(),":   File exists inside........");
			try {
				fin = new FileInputStream(dataFile);
				in = new ObjectInputStream(fin);
				// Deserialize the object
				dataList = (ArrayList<Object>) in.readObject();
				in.close();
			} catch (Exception e) {
				Log.e(getClass().getSimpleName(),
						":raised in reading datafile, getList(): "
								+ e.toString());
			} finally {
				fin = null;
				in = null;
				dataFile = null;
			}
		} else {
			dataList = getData(httppost_name, nvps_List);
		}
		return dataList;
	}
	
	NetworkConnection networkConnection;
	public ArrayList getDataFromServer(String url)
	{
		System.out.println("DOWNLOAD DATA URL "+url);
		networkConnection = new NetworkConnection();
		HttpResponse response = null;
		InputStream responseInputStream = null;
					
//		String url = "http://awsomeapp.com/selectsupp.do;?requestFlag=appRequest1";
		
				response = networkConnection.executeHttpGet(url);
				ArrayList al=null;
				
				if(response != null) //web service has returned data 
				{
					// send input stream obtained from server to Gson parser
					
					String responseString = null;
					
							responseInputStream = networkConnection.getResponseAsInputStream(response);
					
							 al= this.getParseData(responseInputStream);
				}
//				DownloadData downloadData = new DownloadData(context);
					
				return al;
		}			
	
			

	public ArrayList<Object> getParseGetReqData() {

		// Log.i(getClass().getSimpleName(), ": 123456 networkStatus "+
		// networkStatus());
		// Log.i(getClass().getSimpleName(), "nvps_List"+ nvps_List);
		if (networkStatus() == false)
			return null;

		String url ="XmlHandler.java";
//		String url = "http://www.brickset.com/webservices/brickset.asmx/login?u=priyankadeosthali&p=technic2212";
		
		HttpGet httpget = null;
		try {
			httpget = new HttpGet(new URI(url));
		} catch (URISyntaxException e1) {
			e1.printStackTrace();
			
		} 
//		new HttpGet(new URI("http://www.brickset.com/webservices/brickset.asmx/login?u=priyankadeosthali&p=technic2212"));
		//HttpPost httppost = new HttpPost("http://www.brickset.com/webservices/brickset.asmx/login?u=priyankadeosthali&p=technic2212");
		List<NameValuePair> nvps = new ArrayList();
		HttpClient httpclient = null;
		HttpResponse response = null;
		InputStream is = null;
		SAXParserFactory spf = null;
		SAXParser sp = null;
		XMLReader xr = null;
		XmlHandler xmlhandler = null;
		FileOutputStream fOs = null;
		FileInputStream fIs = null;
		File tempFile = null;

		// //Log.i(getClass().getSimpleName(),":   File not exists inside........");
		// Log.i(getClass().getSimpleName(), ": networkStatus TRUE ");

		try {
			int ch;

			httpclient = new DefaultHttpClient();
			
			//httppost.setEntity(new UrlEncodedFormEntity(nvps, HTTP.UTF_8));
//			httpget.se
//			setEntity(new UrlEncodedFormEntity(nvps, HTTP.UTF_8));
//			response = httpclient.execute(httppost);
			//response = httpclient.execute(httpget);
			
			//HttpGet serverUrl = new HttpGet(new URI(url));
			response = httpclient.execute(httpget);
			
			// //Log.i(getClass().getSimpleName(),"  Loading from url....");
			is = response.getEntity().getContent();

			spf = SAXParserFactory.newInstance();
			sp = spf.newSAXParser();
			// Get the XMLReader of the SAXParser we created.
			xr = sp.getXMLReader();
			// Create a new ContentHandler and apply it to the XML-Reader.
			xmlhandler = new XmlHandler();
			xr.setContentHandler(xmlhandler);

			StringBuilder sb = new StringBuilder();
			byte[] buffer = new byte[512];
			int bytes_read = 0;

			while ((bytes_read = is.read(buffer, 0, buffer.length)) > 0) {
				sb.append(new String(buffer, 0, bytes_read));
			}
			// Log.i(getClass().getSimpleName(),"downloadedData is::"+sb.toString());
			xr.parse(new InputSource(new ByteArrayInputStream(sb.toString()
					.getBytes("UTF-8"))));
			/* Our ExampleHandler now provides the parsed data to us. */
			dataList = xmlhandler.getParsedData();
			
			//System.out.println("In getGetData dataList== :) ..."+dataList);
			// Log.i(getClass().getSimpleName(),"downloadedData dataList is::"+dataList);

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			Log.e(getClass().getSimpleName(), "ClientProtocolException raised"
					+ e.toString());
		} catch (Exception e) {

//			ShowDialogBox showDialogBox = new ShowDialogBox(context,
//					"Network Unreachable.");
//			showDialogBox.showAlertDialogBoxForGpsNotAvilable();
//			// TODO Auto-generated catch block
//			Log.e(getClass().getSimpleName(), "Exception raised" + e.toString());
		} finally {
			httpclient = null;
			httpget = null;
			nvps = null;
			response = null;
			spf = null;
			sp = null;
			xr = null;
			xmlhandler = null;
			is = null;
			fOs = null;
			fIs = null;
			tempFile = null;
		}

		// //Log.i(getClass().getSimpleName(),"downloaded records are:::"+dataList.size());
		return dataList;
	}
	
	public ArrayList<Object> getParseData(InputStream responseStream) {

//		if (networkStatus() == false)
//			return null;
		InputStream is =responseStream;
		SAXParserFactory spf = null;
		SAXParser sp = null;
		XMLReader xr = null;
		XmlHandler xmlhandler = null;

		try {

			spf = SAXParserFactory.newInstance();
			sp = spf.newSAXParser();
			// Get the XMLReader of the SAXParser we created.
			xr = sp.getXMLReader();
			// Create a new ContentHandler and apply it to the XML-Reader.
			xmlhandler = new XmlHandler();
			xr.setContentHandler(xmlhandler);

			StringBuilder sb = new StringBuilder();
			byte[] buffer = new byte[512];
			int bytes_read = 0;

			while ((bytes_read = is.read(buffer, 0, buffer.length)) > 0) {
				sb.append(new String(buffer, 0, bytes_read));
			}
			// Log.i(getClass().getSimpleName(),"downloadedData is::"+sb.toString());
			
			
//			File file = new File("c:\\file-utf.xml");
//			InputStream inputStream= new FileInputStream(file);
//			Reader reader = new InputStreamReader(inputStream,"UTF-8");
//			 
//			InputSource is1 = new InputSource(reader);
//			is1.setEncoding("UTF-8");
//			 
//			saxParser.parse(is1, handler);
			
			xr.parse(new InputSource(new ByteArrayInputStream(sb.toString()
					.getBytes("UTF-8"))));
			/* Our ExampleHandler now provides the parsed data to us. */
			dataList = xmlhandler.getParsedData();
			
//			HashMap<String, Object> dataList1 = xmlhandler.getParsedDataMap();
//			System.out.println("dataList=== "+dataList1);
		
			// Log.i(getClass().getSimpleName(),"downloadedData dataList is::"+dataList);

		} catch (ClientProtocolException e) {
			e.printStackTrace();
			//System.out.println("1...");
			// TODO Auto-generated catch block
			Log.e(getClass().getSimpleName(), "ClientProtocolException raised"
					+ e.toString());
		} catch (Exception e) {
			//System.out.println("2...");
			e.printStackTrace();
			
//			ShowDialogBox showDialogBox = new ShowDialogBox(context,
//					"Network Unreachable.");
//			showDialogBox.showAlertDialogBoxForGpsNotAvilable();
//			// TODO Auto-generated catch block
//			Log.e(getClass().getSimpleName(), "Exception raised" + e.toString());
		} finally {

//			response = null;
			spf = null;
			sp = null;
			xr = null;
			xmlhandler = null;
			is = null;
		}
		// //Log.i(getClass().getSimpleName(),"downloaded records are:::"+dataList.size());
		return dataList;
	}

	
	
	
	public ArrayList<Object> getData(HttpPost httppost_name,
			List<NameValuePair> nvps_List) {

		// Log.i(getClass().getSimpleName(), ": 123456 networkStatus "+
		// networkStatus());
		// Log.i(getClass().getSimpleName(), "nvps_List"+ nvps_List);

		if (networkStatus() == false)
			return null;

		// String file = file_name;
		HttpPost httppost = httppost_name;
		List<NameValuePair> nvps = nvps_List;
		HttpClient httpclient = null;
		HttpResponse response = null;
		InputStream is = null;
		SAXParserFactory spf = null;
		SAXParser sp = null;
		XMLReader xr = null;
		XmlHandler xmlhandler = null;
		FileOutputStream fOs = null;
		FileInputStream fIs = null;
		File tempFile = null;

		// //Log.i(getClass().getSimpleName(),":   File not exists inside........");
		// Log.i(getClass().getSimpleName(), ": networkStatus TRUE ");

		try {
			int ch;

			httpclient = new DefaultHttpClient();
			httppost.setEntity(new UrlEncodedFormEntity(nvps, HTTP.UTF_8));
			response = httpclient.execute(httppost);
			// //Log.i(getClass().getSimpleName(),"  Loading from url....");
			is = response.getEntity().getContent();

			spf = SAXParserFactory.newInstance();
			sp = spf.newSAXParser();
			// Get the XMLReader of the SAXParser we created.
			xr = sp.getXMLReader();
			// Create a new ContentHandler and apply it to the XML-Reader.
			xmlhandler = new XmlHandler();
			xr.setContentHandler(xmlhandler);

			StringBuilder sb = new StringBuilder();
			byte[] buffer = new byte[512];
			int bytes_read = 0;

			while ((bytes_read = is.read(buffer, 0, buffer.length)) > 0) {
				sb.append(new String(buffer, 0, bytes_read));
			}
			// Log.i(getClass().getSimpleName(),"downloadedData is::"+sb.toString());
			xr.parse(new InputSource(new ByteArrayInputStream(sb.toString()
					.getBytes("UTF-8"))));
			/* Our ExampleHandler now provides the parsed data to us. */
			dataList = xmlhandler.getParsedData();
			// Log.i(getClass().getSimpleName(),"downloadedData dataList is::"+dataList);

		} catch (ClientProtocolException e) {
			// TODO Auto-generated catch block
			Log.e(getClass().getSimpleName(), "ClientProtocolException raised"
					+ e.toString());
		} catch (Exception e) {
			
			Log.e(getClass().getSimpleName(), "Exception raised" + e.toString());
		} finally {
			httpclient = null;
			httppost = null;
			nvps = null;
			response = null;
			spf = null;
			sp = null;
			xr = null;
			xmlhandler = null;
			is = null;
			fOs = null;
			fIs = null;
			tempFile = null;
		}

		// //Log.i(getClass().getSimpleName(),"downloaded records are:::"+dataList.size());
		return dataList;
	}

	@SuppressWarnings("unchecked")
	public ArrayList<Object> getData(String file) {
		FileInputStream fin = null;
		ObjectInputStream in = null;

		// //Log.i(getClass().getSimpleName(),": getList  File inside........");
		try {
			fin = new FileInputStream(file);
			in = new ObjectInputStream(fin);
			// Deserialize the object
			dataList = (ArrayList<Object>) in.readObject();
			in.close();
		} catch (Exception e) {
			Log.e(getClass().getSimpleName(),
					":getData(String file): " + e.toString());
		} finally {
			fin = null;
			in = null;
			file = null;
		}
		return dataList;
	}

	/**
	 * 
	 * @param file
	 *            - The name of file that you want to create
	 * @param data
	 *            - the arraylist containig data that you want to write to te
	 *            file
	 * @return true if file is created successfully and false otherwise
	 */
	public boolean putData(String file, ArrayList<Object> data) {
		boolean return_Value = false;
		// File tempFile = new File(file);
		dataList = data;
		FileOutputStream fOut = null;
		ObjectOutputStream out = null;
		if (file.length() > 0) {
			try {
				fOut = context.openFileOutput(file, Context.MODE_PRIVATE);
				out = new ObjectOutputStream(fOut);
				out.writeObject(dataList);
				out.close();
				return_Value = true;
			} catch (Exception e) {
				return_Value = false;
				Log.e(getClass().getSimpleName(),
						"putData(String file, ArrayList<Object> data):...."
								+ e.toString());
			} finally {
				fOut = null;
				out = null;
			}
		}
		return return_Value;
	}

	public boolean networkStatus() {
		boolean status = false;
		int i = 0;
		try {
			String service = Context.CONNECTIVITY_SERVICE;
			ConnectivityManager connectivity = (ConnectivityManager) context
					.getSystemService(service);
			connectivity.setNetworkPreference(1);

			NetworkInfo networkInfo[] = connectivity.getAllNetworkInfo();
			int cnt = networkInfo.length;

			for (i = 0; i < cnt; i++) {
				String ss = networkInfo[i].getTypeName();
				if (networkInfo[i].isConnected() == true) {
					status = true;
				}
			}
		}  
		catch (Exception ee) {
		Log.e(getClass().getSimpleName(), " Error at :=" + ee.toString());
		}
		return status;
	}
	
}

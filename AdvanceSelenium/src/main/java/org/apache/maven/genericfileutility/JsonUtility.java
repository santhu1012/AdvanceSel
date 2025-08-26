package org.apache.maven.genericfileutility;

import java.io.FileReader;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

public class JsonUtility
{
	
	public String getDataFromJsonFile(String key) throws Throwable 
	{
		FileReader fileR = new FileReader("C:\\Users\\user\\Desktop\\data\\appCommonData.json");
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(fileR);
		JSONObject map = (JSONObject)obj;
		String data = (String) map.get(key);
		return data;
		
	}

}

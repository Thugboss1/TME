// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json;

import com.google.gson.JsonElement;
import de.keksuccino.konkrete.web.WebUtils;
import java.net.URL;
import java.util.Iterator;
import de.keksuccino.konkrete.file.FileUtils;
import java.io.File;
import com.google.gson.JsonArray;
import de.keksuccino.konkrete.json.jsonpath.JsonPath;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils
{
    public static List<String> getJsonValueByPath(final String jsonString, final String jsonParsingPath) {
        final List<String> l = new ArrayList<String>();
        try {
            final Object j = JsonPath.read(jsonString, jsonParsingPath, new Predicate[0]);
            if (j instanceof JsonArray) {
                ((JsonArray)j).forEach(element -> {
                    String value2 = element.toString();
                    if (value2.startsWith("\"") && value2.endsWith("\"")) {
                        final String value3 = value2.substring(1);
                        new StringBuilder(new StringBuilder(value3).reverse().substring(1));
                        final StringBuilder sb;
                        value2 = sb.reverse().toString();
                    }
                    l.add(value2);
                    return;
                });
            }
            else {
                String value = j.toString();
                if (value.startsWith("\"") && value.endsWith("\"")) {
                    value = value.substring(1);
                    value = new StringBuilder(new StringBuilder(value).reverse().substring(1)).reverse().toString();
                }
                l.add(value);
            }
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        return l;
    }
    
    public static List<String> getJsonValueByPath(final File jsonFile, final String jsonParsingPath) {
        if (jsonFile != null && jsonFile.isFile()) {
            final List<String> lines = FileUtils.getFileLines(jsonFile);
            String json = "";
            for (final String s : lines) {
                json += s;
            }
            return getJsonValueByPath(json, jsonParsingPath);
        }
        return new ArrayList<String>();
    }
    
    public static List<String> getJsonValueByPath(final URL jsonWebURL, final String jsonParsingPath) {
        if (jsonWebURL != null) {
            try {
                if (WebUtils.isValidUrl(jsonWebURL.toString())) {
                    final List<String> lines = WebUtils.getPlainTextContentOfPage(jsonWebURL);
                    String json = "";
                    for (final String s : lines) {
                        json += s;
                    }
                    return getJsonValueByPath(json, jsonParsingPath);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        return new ArrayList<String>();
    }
}

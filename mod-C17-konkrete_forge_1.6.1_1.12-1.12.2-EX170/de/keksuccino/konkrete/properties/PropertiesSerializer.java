// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.properties;

import java.util.Map;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import de.keksuccino.konkrete.file.FileUtils;
import java.io.File;

public class PropertiesSerializer
{
    public static PropertiesSet getProperties(final String filePath) {
        final File f = new File(filePath);
        if (f.exists() && f.isFile()) {
            final List<String> lines = FileUtils.getFileLines(f);
            final List<PropertiesSection> data = new ArrayList<PropertiesSection>();
            String propertiesType = null;
            PropertiesSection currentData = null;
            boolean insideData = false;
            for (final String s : lines) {
                final String comp = s.replace(" ", "");
                if (comp.startsWith("type=") && !insideData) {
                    propertiesType = comp.split("[=]", 2)[1];
                }
                else if (comp.endsWith("{")) {
                    if (!insideData) {
                        insideData = true;
                    }
                    else {
                        System.out.println("######################### WARNING #########################");
                        System.out.println("Invalid properties found in '" + filePath + "'! (Leaking properties section; Missing '}')");
                        System.out.println("###########################################################");
                        if (currentData != null) {
                            data.add(currentData);
                        }
                    }
                    currentData = new PropertiesSection(comp.split("[{]")[0]);
                }
                else if (comp.startsWith("}") && insideData) {
                    data.add(currentData);
                    insideData = false;
                }
                else {
                    if (!insideData || !comp.contains("=")) {
                        continue;
                    }
                    String value = s.split("[=]", 2)[1];
                    if (value.startsWith(" ")) {
                        value = value.substring(1);
                    }
                    currentData.addEntry(comp.split("[=]", 2)[0], value);
                }
            }
            if (propertiesType != null) {
                final PropertiesSet set = new PropertiesSet(propertiesType);
                for (final PropertiesSection d : data) {
                    set.addProperties(d);
                }
                return set;
            }
            System.out.println("######################### WARNING #########################");
            System.out.println("Invalid properties file found: " + filePath + " (Missing properties type)");
            System.out.println("###########################################################");
        }
        return null;
    }
    
    public static void writeProperties(final PropertiesSet props, final String path) {
        try {
            final List<PropertiesSection> l = props.getProperties();
            final File f = new File(path);
            if (f.getName().contains(".") && !f.getName().startsWith(".")) {
                final File parent = f.getParentFile();
                if (parent != null && parent.isDirectory() && !parent.exists()) {
                    parent.mkdirs();
                }
                f.createNewFile();
                String data = "";
                data = data + "type = " + props.getPropertiesType() + "\n\n";
                for (final PropertiesSection ps : l) {
                    data = data + ps.getSectionType() + " {\n";
                    for (final Map.Entry<String, String> e : ps.getEntries().entrySet()) {
                        data = data + "  " + e.getKey() + " = " + e.getValue() + "\n";
                    }
                    data += "}\n\n";
                }
                FileUtils.writeTextToFile(f, false, data);
            }
            else {
                System.out.println("############### CANNOT WRITE PROPERTIES! PATH IS NOT A FILE!");
            }
        }
        catch (final Exception e2) {
            e2.printStackTrace();
        }
    }
}

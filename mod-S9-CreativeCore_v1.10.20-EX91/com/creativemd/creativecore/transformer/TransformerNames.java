// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.transformer;

import java.io.IOException;
import java.util.Comparator;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class TransformerNames
{
    public static boolean obfuscated;
    private static ArrayList<ClassName> classes;
    private static ArrayList<MethodName> methods;
    private static ArrayList<FieldName> fields;
    
    public static void emptyLists() {
        TransformerNames.classes.clear();
        TransformerNames.fields.clear();
        TransformerNames.methods.clear();
    }
    
    public static String patchDESC(String desc) {
        if (TransformerNames.obfuscated) {
            for (int i = 0; i < TransformerNames.classes.size(); ++i) {
                desc = desc.replace(TransformerNames.classes.get(i).name, TransformerNames.classes.get(i).obfname);
            }
        }
        return desc;
    }
    
    public static String patchClassName(final String className) {
        if (TransformerNames.obfuscated) {
            for (int i = 0; i < TransformerNames.classes.size(); ++i) {
                if (className.equals(TransformerNames.classes.get(i).name)) {
                    return TransformerNames.classes.get(i).obfname;
                }
            }
        }
        return className;
    }
    
    public static String patchFieldName(final String fieldName, final Class parent) {
        return patchFieldName(fieldName, patchClassName(parent.getName()));
    }
    
    public static String patchFieldName(final String fieldName, final String parentName) {
        if (TransformerNames.obfuscated) {
            for (int i = 0; i < TransformerNames.fields.size(); ++i) {
                if (fieldName.equals(TransformerNames.fields.get(i).name) && parentName.equals(TransformerNames.fields.get(i).parent)) {
                    return TransformerNames.fields.get(i).obfname;
                }
            }
        }
        return fieldName;
    }
    
    public static String patchMethodName(final String methodName, final String desc, final Class parent) {
        return patchMethodName(methodName, desc, patchClassName(parent.getName()));
    }
    
    public static String patchMethodName(final String methodName, final String desc, final String parentName) {
        if (TransformerNames.obfuscated) {
            final String obfdesc = patchDESC(desc);
            for (int i = 0; i < TransformerNames.methods.size(); ++i) {
                if (methodName.equals(TransformerNames.methods.get(i).name) && parentName.equals(TransformerNames.methods.get(i).parent) && TransformerNames.methods.get(i).desc.equals(obfdesc)) {
                    return TransformerNames.methods.get(i).obfname;
                }
            }
        }
        return methodName;
    }
    
    static {
        TransformerNames.obfuscated = false;
        TransformerNames.classes = new ArrayList<ClassName>();
        TransformerNames.methods = new ArrayList<MethodName>();
        TransformerNames.fields = new ArrayList<FieldName>();
        try {
            final InputStreamReader reader = new InputStreamReader(TransformerNames.class.getResourceAsStream("notch-mcp.srg"));
            final BufferedReader bf = new BufferedReader(reader);
            String line = null;
            while ((line = bf.readLine()) != null) {
                final String[] parts = line.split(" ");
                if (line.startsWith("CL:")) {
                    if (parts.length != 3) {
                        continue;
                    }
                    TransformerNames.classes.add(new ClassName(parts[2], parts[1]));
                }
                else if (line.startsWith("FD:")) {
                    if (parts.length != 3) {
                        continue;
                    }
                    String[] splitted = parts[2].split("/");
                    final String name = splitted[splitted.length - 1];
                    splitted = parts[1].split("/");
                    TransformerNames.fields.add(new FieldName(name, splitted[1], splitted[0]));
                }
                else {
                    if (!line.startsWith("MD:") || parts.length != 5) {
                        continue;
                    }
                    String[] splitted = parts[3].split("/");
                    final String name = splitted[splitted.length - 1];
                    splitted = parts[1].split("/");
                    TransformerNames.methods.add(new MethodName(name, splitted[1], splitted[0], parts[2]));
                }
            }
            bf.close();
            reader.close();
            TransformerNames.classes.sort(new Comparator<ClassName>() {
                @Override
                public int compare(final ClassName arg0, final ClassName arg1) {
                    if (arg0.name.length() > arg1.name.length()) {
                        return -1;
                    }
                    if (arg0.name.length() == arg1.name.length()) {
                        return 0;
                    }
                    return 1;
                }
            });
        }
        catch (final IOException e) {
            e.printStackTrace();
        }
    }
    
    private static class ClassName
    {
        public final String name;
        public final String obfname;
        
        public ClassName(final String name, final String obfname) {
            this.name = name;
            this.obfname = obfname;
        }
    }
    
    private static class FieldName extends ClassName
    {
        public final String parent;
        
        public FieldName(final String name, final String obfname, final String parent) {
            super(name, obfname);
            this.parent = parent;
        }
    }
    
    private static class MethodName extends FieldName
    {
        public final String desc;
        
        public MethodName(final String name, final String obfname, final String parent, final String desc) {
            super(name, obfname, parent);
            this.desc = desc;
        }
    }
}

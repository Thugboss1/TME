// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.script;

import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.util.Iterator;
import java.lang.annotation.Annotation;
import com.bloodnbonesgaming.lib.util.FileHelper;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import com.google.common.collect.Sets;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.Set;

public class ScriptDocumentationHandler
{
    private static Set<ASMDataTable.ASMData> scriptDocs;
    
    public static void setScriptDocs(final ASMDataTable asmTable) {
        ScriptDocumentationHandler.scriptDocs = Sets.newHashSet((Iterable)asmTable.getAll(ScriptClassDocumentation.class.getCanonicalName()));
    }
    
    public static void copyDocumentationFolder(final Class<?> classInJar, final String destination) {
        if (BNBGamingLib.proxy.client()) {
            FileHelper.copyDirectoryFromJar(classInJar, "/documentation/", destination);
        }
    }
    
    public static void printAnnotatedDocumentation(final String modDirectory) {
        if (BNBGamingLib.proxy.client()) {
            for (final ASMDataTable.ASMData data : ScriptDocumentationHandler.scriptDocs) {
                try {
                    final Class<?> asmClass = Class.forName(data.getClassName());
                    if (!asmClass.getName().startsWith(modDirectory)) {
                        continue;
                    }
                    final ScriptClassDocumentation classAnn = asmClass.getAnnotation(ScriptClassDocumentation.class);
                    String printString = "";
                    final String classExplaination = classAnn.classExplaination();
                    if (!classExplaination.isEmpty()) {
                        printString = printString.concat(lineWrap(classExplaination) + System.lineSeparator());
                        printString = printString.concat(System.lineSeparator());
                        printString = printString.concat(System.lineSeparator());
                        printString = printString.concat(System.lineSeparator());
                    }
                    final Constructor<?>[] constructors2;
                    final Constructor[] constructors = constructors2 = asmClass.getConstructors();
                    for (final Constructor constructor : constructors2) {
                        if (constructor.isAnnotationPresent(ScriptMethodDocumentation.class)) {
                            final ScriptMethodDocumentation anno = (ScriptMethodDocumentation)constructor.getDeclaredAnnotation(ScriptMethodDocumentation.class);
                            final String usage = anno.usage();
                            final String notes = anno.notes();
                            final String defaultValues = anno.defaultValues();
                            String args;
                            if (constructor.isAnnotationPresent(ScriptArgs.class)) {
                                final ScriptArgs argsAnno = (ScriptArgs)constructor.getDeclaredAnnotation(ScriptArgs.class);
                                final ArgType[] argTypes = argsAnno.args();
                                String temp = "";
                                for (int i = 0; i < argTypes.length; ++i) {
                                    if (i > 0) {
                                        temp = temp.concat(", ");
                                    }
                                    temp = temp.concat(argTypes[i].toString());
                                }
                                args = temp;
                            }
                            else {
                                args = anno.args();
                            }
                            String methodString = "Constructor:" + System.lineSeparator();
                            if (args != null && !args.isEmpty()) {
                                methodString = methodString.concat("    Arguments:" + System.lineSeparator());
                                methodString = methodString.concat("        " + args + System.lineSeparator());
                            }
                            if (usage != null && !usage.isEmpty()) {
                                methodString = methodString.concat("    Argument Usage:" + System.lineSeparator());
                                methodString = methodString.concat("        " + usage + System.lineSeparator());
                            }
                            if (defaultValues != null && !defaultValues.isEmpty()) {
                                methodString = methodString.concat("    Default Values:" + System.lineSeparator());
                                methodString = methodString.concat("        " + defaultValues + System.lineSeparator());
                            }
                            if (notes != null && !notes.isEmpty()) {
                                methodString = methodString.concat("    Notes:" + System.lineSeparator());
                                methodString = methodString.concat("        " + notes + System.lineSeparator());
                            }
                            methodString = methodString.concat(System.lineSeparator());
                            printString = printString.concat(methodString);
                        }
                    }
                    final Method[] methods2;
                    final Method[] methods = methods2 = asmClass.getMethods();
                    for (final Method method : methods2) {
                        if (method.isAnnotationPresent(ScriptMethodDocumentation.class)) {
                            final ScriptMethodDocumentation anno2 = method.getAnnotation(ScriptMethodDocumentation.class);
                            final String usage2 = anno2.usage();
                            final String notes2 = anno2.notes();
                            final String defaultValues2 = anno2.defaultValues();
                            String args2;
                            if (method.isAnnotationPresent(ScriptArgs.class)) {
                                final ScriptArgs argsAnno2 = method.getAnnotation(ScriptArgs.class);
                                final ArgType[] argTypes2 = argsAnno2.args();
                                String temp2 = "";
                                for (int j = 0; j < argTypes2.length; ++j) {
                                    if (j > 0) {
                                        temp2 = temp2.concat(", ");
                                    }
                                    temp2 = temp2.concat(argTypes2[j].toString());
                                }
                                args2 = temp2;
                            }
                            else {
                                args2 = anno2.args();
                            }
                            String methodString2 = method.getName() + ":" + System.lineSeparator();
                            if (args2 != null && !args2.isEmpty()) {
                                methodString2 = methodString2.concat("    Arguments:" + System.lineSeparator());
                                methodString2 = methodString2.concat("        " + args2 + System.lineSeparator());
                            }
                            if (usage2 != null && !usage2.isEmpty()) {
                                methodString2 = methodString2.concat("    Usage:" + System.lineSeparator());
                                methodString2 = methodString2.concat("        " + usage2 + System.lineSeparator());
                            }
                            if (defaultValues2 != null && !defaultValues2.isEmpty()) {
                                methodString2 = methodString2.concat("    Default Values:" + System.lineSeparator());
                                methodString2 = methodString2.concat("        " + defaultValues2 + System.lineSeparator());
                            }
                            if (notes2 != null && !notes2.isEmpty()) {
                                methodString2 = methodString2.concat("    Notes:" + System.lineSeparator());
                                methodString2 = methodString2.concat("        " + notes2 + System.lineSeparator());
                            }
                            methodString2 = methodString2.concat(System.lineSeparator());
                            printString = printString.concat(methodString2);
                        }
                    }
                    if (printString.isEmpty()) {
                        continue;
                    }
                    FileHelper.writeText(classAnn.documentationFile() + ".txt", printString);
                }
                catch (final ClassNotFoundException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    
    public static String lineWrap(final String input) {
        final StringBuilder builder = new StringBuilder(input);
        int nextWrap = 80;
        while (builder.length() > nextWrap) {
            final int index = builder.indexOf(" ", nextWrap);
            if (index == -1) {
                nextWrap = builder.length();
            }
            else {
                nextWrap = index + System.lineSeparator().length() + 81;
                builder.insert(index + 1, System.lineSeparator());
            }
        }
        return builder.toString();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.util.StringUtil;
import java.util.Enumeration;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.io.StringReader;
import java.io.Reader;
import java.util.ArrayList;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.FileInputStream;
import stanhebben.zenscript.compiler.EnvironmentGlobal;
import stanhebben.zenscript.compiler.ClassNameGenerator;
import java.util.HashMap;
import org.objectweb.asm.MethodVisitor;
import stanhebben.zenscript.expression.partial.PartialScriptReference;
import java.util.Iterator;
import org.objectweb.asm.ClassWriter;
import java.io.IOException;
import java.io.FileOutputStream;
import stanhebben.zenscript.statements.Statement;
import stanhebben.zenscript.statements.StatementReturn;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.symbols.SymbolArgument;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import stanhebben.zenscript.symbols.SymbolZenStaticMethod;
import stanhebben.zenscript.definitions.ParsedFunction;
import java.util.Arrays;
import stanhebben.zenscript.symbols.SymbolScriptReference;
import java.io.File;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.symbols.SymbolGlobalValue;
import stanhebben.zenscript.definitions.ParsedGlobalValue;
import stanhebben.zenscript.compiler.IEnvironmentClass;
import stanhebben.zenscript.compiler.EnvironmentMethod;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.symbols.SymbolZenClass;
import stanhebben.zenscript.definitions.zenclasses.ParsedZenClass;
import stanhebben.zenscript.compiler.EnvironmentClass;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.compiler.ZenClassWriter;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.List;
import java.util.Map;

public class ZenModule
{
    public static final Map<String, byte[]> classes;
    public static final Map<String, Class> loadedClasses;
    private final MyClassLoader classLoader;
    
    public ZenModule(final Map<String, byte[]> clazzes, final ClassLoader baseClassLoader) {
        ZenModule.classes.putAll(clazzes);
        this.classLoader = new MyClassLoader(baseClassLoader);
    }
    
    public static void compileScripts(final String mainFileName, final List<ZenParsedFile> scripts, final IEnvironmentGlobal environmentGlobal, final boolean debug) {
        final ClassWriter clsMain = new ZenClassWriter(2);
        clsMain.visitSource(mainFileName, (String)null);
        clsMain.visit(52, 1, "__ZenMain__", (String)null, ZenTypeUtil.internal(Object.class), new String[] { ZenTypeUtil.internal(Runnable.class) });
        final MethodOutput mainRun = new MethodOutput((ClassVisitor)clsMain, 1, "run", "()V", null, null);
        mainRun.start();
        for (final ZenParsedFile script : scripts) {
            final ClassWriter clsScript = new ZenClassWriter(2);
            clsScript.visitSource(script.getFileName(), (String)null);
            final EnvironmentClass environmentScript = new EnvironmentClass((ClassVisitor)clsScript, script.getEnvironment());
            clsScript.visit(52, 1, script.getClassName().replace('.', '/'), (String)null, ZenTypeUtil.internal(Object.class), new String[] { ZenTypeUtil.internal(Runnable.class) });
            if (!script.getClasses().isEmpty()) {
                for (final Map.Entry<String, ParsedZenClass> entry : script.getClasses().entrySet()) {
                    environmentScript.putValue(entry.getKey(), new SymbolZenClass(entry.getValue().type), entry.getValue().position);
                }
            }
            if (!script.getGlobals().isEmpty()) {
                final MethodOutput clinit = new MethodOutput((ClassVisitor)clsScript, 8, "<clinit>", "()V", null, null);
                final EnvironmentMethod clinitEnvironment = new EnvironmentMethod(clinit, environmentScript);
                clinit.start();
                for (final Map.Entry<String, ParsedGlobalValue> entry2 : script.getGlobals().entrySet()) {
                    final ParsedGlobalValue value = entry2.getValue();
                    if (value.isGlobal()) {
                        environmentGlobal.putValue(entry2.getKey(), new SymbolGlobalValue(value, clinitEnvironment), value.getPosition());
                    }
                    else {
                        environmentScript.putValue(entry2.getKey(), new SymbolGlobalValue(value, clinitEnvironment), value.getPosition());
                    }
                }
                clinit.ret();
                clinit.end();
            }
            if (!script.getFunctions().isEmpty() || !script.getGlobals().isEmpty() || !script.getClasses().isEmpty()) {
                String fileName = script.getFileName();
                if (fileName.startsWith("scripts.zip" + File.separator)) {
                    fileName = fileName.substring(12);
                }
                final String[] splitName = fileName.replaceAll("\\.zip", "").split("\\.|\\" + File.separator);
                final PartialScriptReference reference = SymbolScriptReference.getOrCreateReference(environmentGlobal);
                if (splitName.length != 0) {
                    reference.addScriptOrDirectory(environmentScript, Arrays.copyOfRange(splitName, 0, splitName.length - 1));
                }
            }
            for (final Map.Entry<String, ParsedFunction> function : script.getFunctions().entrySet()) {
                final ParsedFunction fn = function.getValue();
                environmentScript.putValue(function.getKey(), new SymbolZenStaticMethod(script.getClassName(), fn.getName(), fn.getSignature(), fn.getArguments(), fn.getReturnType()), fn.getPosition());
            }
            for (final Map.Entry<String, ParsedFunction> function : script.getFunctions().entrySet()) {
                final ParsedFunction fn = function.getValue();
                final String signature = fn.getSignature();
                final MethodOutput methodOutput = new MethodOutput((ClassVisitor)clsScript, 9, function.getKey(), signature, null, null);
                final EnvironmentMethod methodEnvironment = new EnvironmentMethod(methodOutput, environmentScript);
                final List<ParsedFunctionArgument> arguments = function.getValue().getArguments();
                int i = 0;
                int j = 0;
                while (i < arguments.size()) {
                    final ParsedFunctionArgument argument = arguments.get(i);
                    methodEnvironment.putValue(argument.getName(), new SymbolArgument(i + j, argument.getType()), fn.getPosition());
                    if (argument.getType().isLarge()) {
                        ++j;
                    }
                    ++i;
                }
                methodOutput.start();
                final Statement[] statements2;
                final Statement[] statements = statements2 = fn.getStatements();
                for (final Statement statement : statements2) {
                    statement.compile(methodEnvironment);
                }
                if (function.getValue().getReturnType() != ZenType.VOID) {
                    if (statements.length > 0 && statements[statements.length - 1] instanceof StatementReturn) {
                        if (((StatementReturn)statements[statements.length - 1]).getExpression() != null) {
                            fn.getReturnType().defaultValue(fn.getPosition()).compile(true, methodEnvironment);
                            methodOutput.returnType(fn.getReturnType().toASMType());
                        }
                    }
                    else {
                        fn.getReturnType().defaultValue(fn.getPosition()).compile(true, methodEnvironment);
                        methodOutput.returnType(fn.getReturnType().toASMType());
                    }
                }
                else if (statements.length == 0 || !(statements[statements.length - 1] instanceof StatementReturn)) {
                    methodOutput.ret();
                }
                methodOutput.end();
            }
            if (script.getStatements().size() > 0) {
                final MethodOutput scriptOutput = new MethodOutput((ClassVisitor)clsScript, 9, "__script__", "()V", null, null);
                final IEnvironmentMethod functionMethod = new EnvironmentMethod(scriptOutput, environmentScript);
                scriptOutput.start();
                for (final Statement statement2 : script.getStatements()) {
                    statement2.compile(functionMethod);
                }
                scriptOutput.ret();
                scriptOutput.end();
                mainRun.invokeStatic(script.getClassName().replace('.', '/'), "__script__", "()V");
            }
            clsScript.visitEnd();
            environmentGlobal.putClass(script.getClassName(), clsScript.toByteArray());
        }
        mainRun.ret();
        mainRun.end();
        clsMain.visitEnd();
        final MethodVisitor constructor = clsMain.visitMethod(1, "<init>", "()V", (String)null, (String[])null);
        constructor.visitCode();
        constructor.visitVarInsn(25, 0);
        constructor.visitMethodInsn(183, "java/lang/Object", "<init>", "()V", false);
        constructor.visitInsn(177);
        constructor.visitMaxs(0, 0);
        constructor.visitEnd();
        if (debug) {
            try {
                final File outputDir = new File("generated");
                outputDir.mkdir();
                for (final String className : environmentGlobal.getClassNames()) {
                    final File outputFile = new File(outputDir, className.replace('.', '/') + ".class");
                    if (!outputFile.getParentFile().exists()) {
                        outputFile.getParentFile().mkdirs();
                    }
                    final FileOutputStream output = new FileOutputStream(outputFile);
                    output.write(environmentGlobal.getClass(className));
                    output.close();
                }
            }
            catch (final IOException ex) {
                ex.printStackTrace();
            }
        }
        environmentGlobal.putClass("__ZenMain__", clsMain.toByteArray());
    }
    
    public static ZenModule compileScriptFile(final File single, final IZenCompileEnvironment environment, final ClassLoader baseClassLoader) throws IOException {
        final Map<String, byte[]> classes = new HashMap<String, byte[]>();
        final ClassNameGenerator nameGen = new ClassNameGenerator();
        final EnvironmentGlobal environmentGlobal = new EnvironmentGlobal(environment, classes, nameGen);
        final String filename = single.getName();
        final String className = extractClassName(filename);
        final FileInputStream input = new FileInputStream(single);
        final Reader reader = new InputStreamReader(new BufferedInputStream(input));
        final ZenTokener parser = new ZenTokener(reader, environment, filename, false);
        final ZenParsedFile file = new ZenParsedFile(filename, className, parser, environmentGlobal);
        reader.close();
        final List<ZenParsedFile> files = new ArrayList<ZenParsedFile>();
        files.add(file);
        compileScripts(filename, files, environmentGlobal, false);
        generateDebug(classes);
        return new ZenModule(classes, baseClassLoader);
    }
    
    public static ZenModule compileScriptString(final String script, final String name, final IZenCompileEnvironment environment, final ClassLoader baseClassLoader) throws IOException {
        final Map<String, byte[]> classes = new HashMap<String, byte[]>();
        final ClassNameGenerator nameGen = new ClassNameGenerator();
        final EnvironmentGlobal environmentGlobal = new EnvironmentGlobal(environment, classes, nameGen);
        final String className = extractClassName(name);
        final StringReader reader = new StringReader(script);
        final ZenTokener parser = new ZenTokener(reader, environment, name, false);
        final ZenParsedFile file = new ZenParsedFile(name, className, parser, environmentGlobal);
        reader.close();
        final List<ZenParsedFile> files = new ArrayList<ZenParsedFile>();
        files.add(file);
        compileScripts(name, files, environmentGlobal, false);
        generateDebug(classes);
        return new ZenModule(classes, baseClassLoader);
    }
    
    public static ZenModule compileZip(final File file, final String subdir, final IZenCompileEnvironment environment, final ClassLoader baseClassLoader) throws IOException {
        final Map<String, byte[]> classes = new HashMap<String, byte[]>();
        final ClassNameGenerator nameGen = new ClassNameGenerator();
        final EnvironmentGlobal environmentGlobal = new EnvironmentGlobal(environment, classes, nameGen);
        final List<ZenParsedFile> files = new ArrayList<ZenParsedFile>();
        final ZipFile zipFile = new ZipFile(file);
        final Enumeration<? extends ZipEntry> entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            final ZipEntry entry = (ZipEntry)entries.nextElement();
            if (entry.getName().startsWith(subdir) && !entry.getName().equals(subdir)) {
                final String filename = entry.getName().substring(subdir.length());
                final String className = extractClassName(filename);
                final Reader reader = new InputStreamReader(new BufferedInputStream(zipFile.getInputStream(entry)));
                final ZenTokener parser = new ZenTokener(reader, environment, filename, false);
                final ZenParsedFile pfile = new ZenParsedFile(filename, className, parser, environmentGlobal);
                files.add(pfile);
                reader.close();
            }
        }
        final String filename2 = file.getName();
        compileScripts(filename2, files, environmentGlobal, true);
        return new ZenModule(classes, baseClassLoader);
    }
    
    private static void generateDebug(final Map<String, byte[]> classes) throws IOException {
        final File outputDir = new File("generated");
        outputDir.mkdir();
        for (final Map.Entry<String, byte[]> entry : classes.entrySet()) {
            final File outputFile = new File(outputDir, entry.getKey().replace('.', '/') + ".class");
            if (!outputFile.getParentFile().exists()) {
                outputFile.getParentFile().mkdirs();
            }
            final FileOutputStream output = new FileOutputStream(outputFile);
            output.write(entry.getValue());
            output.close();
        }
    }
    
    public static String extractClassName(String filename) {
        filename = filename.replace('\\', '/');
        if (filename.startsWith("/")) {
            filename = filename.substring(1);
        }
        final int lastDot = filename.lastIndexOf(46);
        if (lastDot > 0) {
            filename = filename.substring(0, lastDot);
        }
        filename = filename.replace(".", "_");
        filename = filename.replace(" ", "_");
        final int lastSlash = filename.lastIndexOf(47);
        String dir;
        String name;
        if (lastSlash > 0) {
            dir = filename.substring(0, lastSlash);
            name = filename.substring(lastSlash + 1);
        }
        else {
            name = filename;
            dir = "";
        }
        return ((dir.length() > 0) ? (dir.replace('/', '\\') + "\\") : "") + StringUtil.capitalize(name);
    }
    
    public Runnable getMain() {
        try {
            return (Runnable)this.classLoader.loadClass("__ZenMain__").newInstance();
        }
        catch (final InstantiationException | IllegalAccessException | ClassNotFoundException e) {
            return null;
        }
    }
    
    static {
        classes = new HashMap<String, byte[]>();
        loadedClasses = new HashMap<String, Class>();
    }
    
    private class MyClassLoader extends ClassLoader
    {
        private MyClassLoader(final ClassLoader baseClassLoader) {
            super(baseClassLoader);
        }
        
        public Class<?> findClass(final String name) throws ClassNotFoundException {
            if (ZenModule.loadedClasses.containsKey(name)) {
                return ZenModule.loadedClasses.get(name);
            }
            if (!ZenModule.classes.containsKey(name)) {
                return super.findClass(name);
            }
            final byte[] bytes = ZenModule.classes.get(name);
            if ("__ZenMain__".equals(name)) {
                return this.defineClass(name, bytes, 0, bytes.length);
            }
            ZenModule.loadedClasses.put(name, this.defineClass(name, bytes, 0, bytes.length));
            return ZenModule.loadedClasses.get(name);
        }
        
        @Override
        public Class<?> loadClass(final String name) throws ClassNotFoundException {
            if (ZenModule.loadedClasses.containsKey(name)) {
                return ZenModule.loadedClasses.get(name);
            }
            if (!ZenModule.classes.containsKey(name)) {
                return super.loadClass(name);
            }
            final byte[] bytes = ZenModule.classes.get(name);
            if ("__ZenMain__".equals(name)) {
                return this.defineClass(name, bytes, 0, bytes.length);
            }
            ZenModule.loadedClasses.put(name, this.defineClass(name, bytes, 0, bytes.length));
            return ZenModule.loadedClasses.get(name);
        }
    }
}

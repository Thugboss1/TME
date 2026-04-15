// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib.util.script;

import net.minecraftforge.fml.common.Loader;
import org.apache.commons.lang3.math.NumberUtils;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.advancements.critereon.EnchantmentPredicate;
import net.minecraft.advancements.critereon.MinMaxBounds;
import com.bloodnbonesgaming.lib.util.data.ItemBlockData;
import java.lang.reflect.Constructor;
import java.lang.reflect.Parameter;
import java.math.BigDecimal;
import java.lang.reflect.InvocationTargetException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import org.apache.commons.lang3.StringUtils;
import java.util.Iterator;
import com.bloodnbonesgaming.lib.BNBGamingLib;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScriptParser
{
    private Object mainObj;
    private final Map<String, Object> localVariables;
    private final List<String> script;
    private final String fileName;
    private final Map<String, Class> classKeywords;
    private static final Object WRONG_SIDE;
    private boolean canceled;
    
    public ScriptParser(final List<String> script, final String fileName, final Object mainObj, final Map<String, Class> classKeywords, final Map<String, Object> localVariables) {
        this.localVariables = new HashMap<String, Object>();
        this.canceled = false;
        this.mainObj = mainObj;
        this.script = script;
        this.fileName = fileName;
        this.classKeywords = classKeywords;
        if (localVariables != null) {
            this.localVariables.putAll(localVariables);
        }
        this.localVariables.put("Parser", this);
    }
    
    public void setLocalVariable(final String name, final Object variable) {
        this.localVariables.put(name, variable);
    }
    
    public boolean hasLocalVariable(final String name) {
        return this.localVariables.containsKey(name);
    }
    
    public Object getLocalVariable(final String name) {
        return this.localVariables.get(name);
    }
    
    public Class<?> getClassForKeyword(final String keyword) {
        if (this.classKeywords != null && this.classKeywords.containsKey(keyword)) {
            return this.classKeywords.get(keyword);
        }
        return ScriptUtil.getClassForKeyword(keyword);
    }
    
    public boolean parseScript() {
        for (final String line : this.script) {
            if (this.canceled) {
                break;
            }
            if (line.isEmpty() || line.startsWith("#") || line.startsWith("//")) {
                continue;
            }
            try {
                if (!this.checkLocalVariable(line) && !this.checkMethod(line)) {
                    throw new Exception("Not a local variable or method call.");
                }
                continue;
            }
            catch (final Throwable e) {
                BNBGamingLib.libInstance.getLog().error("Error reading script in file " + this.fileName + " on line " + (this.script.indexOf(line) + 1) + ((e.getMessage() != null) ? (": " + e.getMessage()) : ": See stack trace below."));
                if (e.getMessage() != null) {
                    continue;
                }
                e.printStackTrace();
            }
        }
        return this.canceled;
    }
    
    public boolean checkMethod(final String line) throws Throwable {
        if (line.contains("(")) {
            this.handleMethod(line);
            return true;
        }
        return false;
    }
    
    public Object handleMethod(final String line) throws Throwable {
        final Object reference = this.getMethodCallObject(line);
        if (reference == ScriptParser.WRONG_SIDE) {
            return ScriptParser.WRONG_SIDE;
        }
        String method;
        if (reference != this.mainObj) {
            method = this.splitMethodCall(line);
        }
        else {
            method = line;
        }
        return this.splitMethodNameAndBody(method, reference);
    }
    
    public Object getMethodCallObject(final String line) throws Exception {
        Object reference;
        if (line.contains(".") && line.indexOf(".") < line.indexOf("(")) {
            final String[] split = line.split("\\.", 2);
            if (!this.hasLocalVariable(split[0])) {
                throw new Exception("Referenced variable " + split[0] + " cannot be found.");
            }
            reference = this.getLocalVariable(split[0]);
        }
        else {
            reference = this.mainObj;
        }
        return reference;
    }
    
    public String splitMethodCall(final String line) throws Exception {
        String string;
        if (line.contains(".") && line.indexOf(".") < line.indexOf("(")) {
            final String[] split = line.split("\\.", 2);
            if (!this.hasLocalVariable(split[0])) {
                throw new Exception("Referenced variable " + split[0] + " cannot be found.");
            }
            string = split[1];
        }
        else {
            string = line;
        }
        return string;
    }
    
    public Object splitMethodNameAndBody(final String line, final Object reference) throws Throwable {
        final int start = line.indexOf("(");
        final int end = StringUtils.lastIndexOf((CharSequence)line, (CharSequence)")");
        final String[] split = { line.substring(0, start), line.substring(start + 1, end) };
        if (split.length > 1) {
            return this.findAndCallMethod(reference, split[0], split[1]);
        }
        return this.findAndCallMethod(reference, split[0], null);
    }
    
    public String[] trim(final String[] array) {
        final String[] trimmed = new String[array.length];
        for (int i = 0; i < array.length; ++i) {
            trimmed[i] = array[i].trim();
        }
        return trimmed;
    }
    
    private String[] splitArguments(String body) {
        body = body.trim();
        if (body.isEmpty()) {
            return new String[0];
        }
        if (!body.contains(",")) {
            return new String[] { body };
        }
        final List<String> args = new ArrayList<String>();
        int nestCurly = 0;
        int nestSquare = 0;
        int nestAngle = 0;
        int lastArg = -1;
        for (int i = 0; i < body.length(); ++i) {
            if (i == body.length() - 1) {
                args.add(body.substring(lastArg + 1, i + 1));
                break;
            }
            final String current = Character.toString(body.charAt(i));
            if (current.equalsIgnoreCase("{")) {
                ++nestCurly;
            }
            else if (current.equalsIgnoreCase("}")) {
                --nestCurly;
            }
            else if (nestCurly <= 0) {
                if (current.equalsIgnoreCase("[")) {
                    ++nestSquare;
                }
                else if (current.equalsIgnoreCase("]")) {
                    --nestSquare;
                }
                else if (nestSquare <= 0) {
                    if (current.equalsIgnoreCase("<")) {
                        ++nestAngle;
                    }
                    else if (current.equalsIgnoreCase(">")) {
                        --nestAngle;
                    }
                    else if (nestAngle <= 0) {
                        if (current.equalsIgnoreCase(",")) {
                            if (StringUtils.countMatches((CharSequence)body.substring(i), (CharSequence)"\"") % 2 != 1) {
                                args.add(body.substring(lastArg + 1, i));
                                lastArg = i;
                            }
                        }
                    }
                }
            }
        }
        final String[] argArray = new String[args.size()];
        for (int j = 0; j < argArray.length; ++j) {
            argArray[j] = args.get(j);
        }
        return argArray;
    }
    
    public Object findAndCallMethod(final Object reference, final String methodName, final String methodBody) throws Throwable {
        final List<Method> possibleMethods = new ArrayList<Method>();
        for (final Method method : reference.getClass().getMethods()) {
            if (method.getName().equals(methodName)) {
                possibleMethods.add(method);
            }
        }
        if (possibleMethods.isEmpty()) {
            throw new Exception("No method of name " + methodName + " could be found.");
        }
        if (methodBody != null) {
            final String[] trimmed = this.trim(this.splitArguments(methodBody));
            final Object[] arguments = this.parseArguments(trimmed);
            Method genericMethod = null;
        Label_0147:
            for (final Method method2 : possibleMethods) {
                if (method2.getParameterCount() == 1) {
                    final Class<?> type = method2.getParameterTypes()[0];
                    if (type.isArray() && type.getComponentType() == Object.class) {
                        genericMethod = method2;
                        continue;
                    }
                }
                if (method2.getParameterCount() == arguments.length) {
                    if (method2.isAnnotationPresent(ScriptArgs.class)) {
                        final ScriptArgs anno = method2.getAnnotation(ScriptArgs.class);
                        final ArgType[] argTypes = anno.args();
                        final Object[] args = ArgType.transformArgs(arguments, argTypes);
                        if (args != null) {
                            try {
                                if (!BNBGamingLib.proxy.client() && method2.isAnnotationPresent(ClientOnly.class)) {
                                    return ScriptParser.WRONG_SIDE;
                                }
                                return method2.invoke(reference, args);
                            }
                            catch (final Exception e) {
                                if (e instanceof InvocationTargetException) {
                                    throw new Exception(((InvocationTargetException)e).getCause().getLocalizedMessage());
                                }
                                throw new Exception(e.getLocalizedMessage());
                            }
                        }
                        BNBGamingLib.libInstance.getLog().info("Args could not be cast using annotation");
                    }
                    else {
                        final Parameter[] parameters = method2.getParameters();
                        final Object[] castArgs = new Object[arguments.length];
                        System.arraycopy(arguments, 0, castArgs, 0, arguments.length);
                        for (int i = 0; i < arguments.length; ++i) {
                            if (arguments[i] == null) {
                                if (parameters[i].getType().isPrimitive()) {
                                    continue Label_0147;
                                }
                            }
                            else {
                                final Class<?> type2 = parameters[i].getType();
                                if (type2.isPrimitive()) {
                                    if (type2 == Boolean.TYPE && arguments[i].getClass() != Boolean.class) {
                                        continue Label_0147;
                                    }
                                    if (type2 == Byte.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).byteValueExact();
                                    }
                                    else if (type2 == Short.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).shortValueExact();
                                    }
                                    else if (type2 == Integer.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).intValueExact();
                                    }
                                    else if (type2 == Double.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).doubleValue();
                                    }
                                    else if (type2 == Float.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).floatValue();
                                    }
                                    else if (type2 == Long.TYPE) {
                                        if (arguments[i].getClass() != BigDecimal.class) {
                                            continue Label_0147;
                                        }
                                        castArgs[i] = ((BigDecimal)arguments[i]).longValueExact();
                                    }
                                }
                                else if (type2 == Byte.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).byteValueExact();
                                }
                                else if (type2 == Short.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).shortValueExact();
                                }
                                else if (type2 == Integer.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).intValueExact();
                                }
                                else if (type2 == Double.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).doubleValue();
                                }
                                else if (type2 == Float.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).floatValue();
                                }
                                else if (type2 == Long.class) {
                                    if (arguments[i].getClass() != BigDecimal.class) {
                                        continue Label_0147;
                                    }
                                    castArgs[i] = ((BigDecimal)arguments[i]).longValueExact();
                                }
                                else if (!type2.isAssignableFrom(arguments[i].getClass())) {
                                    continue Label_0147;
                                }
                            }
                        }
                        try {
                            if (!BNBGamingLib.proxy.client() && method2.isAnnotationPresent(ClientOnly.class)) {
                                return ScriptParser.WRONG_SIDE;
                            }
                            return method2.invoke(reference, castArgs);
                        }
                        catch (final Exception e2) {
                            if (e2 instanceof InvocationTargetException) {
                                throw ((InvocationTargetException)e2).getCause();
                            }
                            throw new Exception(e2.getLocalizedMessage());
                        }
                    }
                }
            }
            if (genericMethod != null) {
                try {
                    if (!BNBGamingLib.proxy.client() && genericMethod.isAnnotationPresent(ClientOnly.class)) {
                        return ScriptParser.WRONG_SIDE;
                    }
                    return genericMethod.invoke(reference, arguments);
                }
                catch (final Exception e3) {
                    if (e3 instanceof InvocationTargetException) {
                        throw new Exception(((InvocationTargetException)e3).getCause().getLocalizedMessage());
                    }
                    throw new Exception(e3.getLocalizedMessage());
                }
            }
            throw new Exception("No method of name " + methodName + " found with the correct parameters.");
        }
        for (final Method method3 : possibleMethods) {
            if (method3.getParameterCount() == 0) {
                try {
                    if (!BNBGamingLib.proxy.client() && method3.isAnnotationPresent(ClientOnly.class)) {
                        return ScriptParser.WRONG_SIDE;
                    }
                    return method3.invoke(reference, (Object[])null);
                }
                catch (final Exception e4) {
                    if (e4 instanceof InvocationTargetException) {
                        throw new Exception(((InvocationTargetException)e4).getCause().getLocalizedMessage());
                    }
                    throw new Exception(e4.getLocalizedMessage());
                }
            }
        }
        throw new Exception("No method of name " + methodName + " found with the correct number of arguments.");
    }
    
    public Object findAndCallConstructor(final Class<?> clazz, final String methodBody) throws Exception {
        if (methodBody != null && !methodBody.isEmpty()) {
            final String[] trimmed = this.trim(this.splitArguments(methodBody));
            final Object[] arguments = this.parseArguments(trimmed);
            Constructor<?> genericConstructor = null;
            for (final Constructor<?> constructor : clazz.getConstructors()) {
                Label_0756: {
                    if (constructor.getParameterCount() == 1) {
                        final Class<?> type = constructor.getParameterTypes()[0];
                        if (type.isArray() && type.getComponentType() == Object.class) {
                            genericConstructor = constructor;
                            break Label_0756;
                        }
                    }
                    if (constructor.getParameterCount() == arguments.length) {
                        if (constructor.isAnnotationPresent(ScriptArgs.class)) {
                            final ScriptArgs anno = constructor.getAnnotation(ScriptArgs.class);
                            final ArgType[] argTypes = anno.args();
                            final Object[] args = ArgType.transformArgs(arguments, argTypes);
                            if (args != null) {
                                try {
                                    if (!BNBGamingLib.proxy.client() && constructor.isAnnotationPresent(ClientOnly.class)) {
                                        return ScriptParser.WRONG_SIDE;
                                    }
                                    return constructor.newInstance(args);
                                }
                                catch (final Exception e) {
                                    if (e instanceof InvocationTargetException) {
                                        throw new Exception(((InvocationTargetException)e).getCause().getLocalizedMessage());
                                    }
                                    throw new Exception(e.getLocalizedMessage());
                                }
                            }
                            BNBGamingLib.libInstance.getLog().info("Args could not be cast using annotation");
                        }
                        else {
                            final Parameter[] parameters = constructor.getParameters();
                            final Object[] castArgs = new Object[arguments.length];
                            System.arraycopy(arguments, 0, castArgs, 0, arguments.length);
                            for (int i = 0; i < parameters.length; ++i) {
                                if (arguments[i] == null) {
                                    if (parameters[i].getType().isPrimitive()) {
                                        break Label_0756;
                                    }
                                }
                                else {
                                    final Class<?> type2 = parameters[i].getType();
                                    if (type2.isPrimitive()) {
                                        if (type2 == Boolean.TYPE && arguments[i].getClass() != Boolean.class) {
                                            break Label_0756;
                                        }
                                        if (type2 == Byte.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).byteValueExact();
                                        }
                                        else if (type2 == Short.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).shortValueExact();
                                        }
                                        else if (type2 == Integer.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).intValueExact();
                                        }
                                        else if (type2 == Double.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).doubleValue();
                                        }
                                        else if (type2 == Float.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).floatValue();
                                        }
                                        else if (type2 == Long.TYPE) {
                                            if (arguments[i].getClass() != BigDecimal.class) {
                                                break Label_0756;
                                            }
                                            castArgs[i] = ((BigDecimal)arguments[i]).longValueExact();
                                        }
                                    }
                                    else if (!type2.isAssignableFrom(arguments[i].getClass())) {
                                        break Label_0756;
                                    }
                                }
                            }
                            try {
                                if (!BNBGamingLib.proxy.client() && constructor.isAnnotationPresent(ClientOnly.class)) {
                                    return ScriptParser.WRONG_SIDE;
                                }
                                return constructor.newInstance(castArgs);
                            }
                            catch (final Exception e2) {
                                if (e2 instanceof InvocationTargetException) {
                                    throw new Exception("Failed to create new instance of constructor: " + ((InvocationTargetException)e2).getCause().getLocalizedMessage());
                                }
                                throw new Exception("Failed to create new instance of constructor: " + e2.getLocalizedMessage());
                            }
                        }
                    }
                }
            }
            if (genericConstructor != null) {
                try {
                    if (!BNBGamingLib.proxy.client() && genericConstructor.isAnnotationPresent(ClientOnly.class)) {
                        return ScriptParser.WRONG_SIDE;
                    }
                    return genericConstructor.newInstance(arguments);
                }
                catch (final Exception e3) {
                    if (e3 instanceof InvocationTargetException) {
                        throw new Exception(((InvocationTargetException)e3).getCause().getLocalizedMessage());
                    }
                    throw new Exception(e3.getLocalizedMessage());
                }
            }
            throw new Exception("No constructor found with the correct parameters.");
        }
        for (final Constructor<?> constructor2 : clazz.getConstructors()) {
            if (constructor2.getParameterCount() == 0) {
                try {
                    if (!BNBGamingLib.proxy.client() && constructor2.isAnnotationPresent(ClientOnly.class)) {
                        return ScriptParser.WRONG_SIDE;
                    }
                    return constructor2.newInstance((Object[])null);
                }
                catch (final Exception e4) {
                    if (e4 instanceof InvocationTargetException) {
                        throw new Exception(((InvocationTargetException)e4).getCause().getLocalizedMessage());
                    }
                    throw new Exception(e4.getLocalizedMessage());
                }
            }
        }
        throw new Exception("No constructor found with the correct number of arguments.");
    }
    
    public Object[] parseArguments(String[] arguments) throws Exception {
        arguments = this.trim(arguments);
        final Object[] args = new Object[arguments.length];
        for (int i = 0; i < arguments.length; ++i) {
            if (arguments[i].equalsIgnoreCase("null")) {
                args[i] = null;
            }
            else if (this.hasLocalVariable(arguments[i])) {
                args[i] = this.getLocalVariable(arguments[i]);
            }
            else {
                final String string = this.parseToString(arguments[i]);
                if (string != null) {
                    args[i] = string;
                }
                else {
                    final Boolean bool = this.parseToBoolean(arguments[i]);
                    if (bool != null) {
                        args[i] = bool;
                    }
                    else {
                        final BigDecimal numArg = this.parseToBigDecimal(arguments[i]);
                        if (numArg != null) {
                            args[i] = numArg;
                        }
                        else {
                            final int[] intArray = this.parseToIntArray(arguments[i]);
                            if (intArray != null) {
                                args[i] = intArray;
                            }
                            else {
                                final float[] floatArray = this.parseToFloatArray(arguments[i]);
                                if (floatArray != null) {
                                    args[i] = floatArray;
                                }
                                else {
                                    final String[] stringArray = this.parseToStringArray(arguments[i]);
                                    if (stringArray != null) {
                                        args[i] = stringArray;
                                    }
                                    else {
                                        final ItemBlockData itemBlockData = this.parseToItemBlock(arguments[i]);
                                        if (itemBlockData != null) {
                                            args[i] = itemBlockData;
                                        }
                                        else {
                                            final MinMaxBounds bounds = this.parseToMinMaxBounds(arguments[i]);
                                            if (bounds == null) {
                                                throw new Exception("Argument " + (i + 1) + " could not be cast to anything.");
                                            }
                                            args[i] = bounds;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return args;
    }
    
    private String parseToString(final String arg) {
        if (arg.startsWith("\"") && arg.endsWith("\"")) {
            return arg.substring(1, arg.length() - 1);
        }
        if (arg.startsWith("{") && arg.endsWith("}")) {
            return arg;
        }
        return null;
    }
    
    private BigDecimal parseToBigDecimal(final String arg) {
        try {
            if (arg.startsWith("0x")) {
                return new BigDecimal(Integer.parseUnsignedInt(arg.substring(2), 16));
            }
            if (arg.startsWith("#")) {
                return new BigDecimal(Integer.parseUnsignedInt(arg.substring(1), 16));
            }
            return new BigDecimal(arg);
        }
        catch (final NumberFormatException ex) {
            return null;
        }
    }
    
    private Boolean parseToBoolean(final String arg) {
        if (arg.equalsIgnoreCase("true")) {
            return true;
        }
        if (arg.equalsIgnoreCase("false")) {
            return false;
        }
        return null;
    }
    
    private int[] parseToIntArray(final String arg) {
        if (arg.startsWith("[") && arg.endsWith("]")) {
            String array = new String(arg);
            array = StringUtils.removeStart(array, "[");
            array = StringUtils.removeEnd(array, "]");
            String[] sections = this.splitArguments(array);
            sections = this.trim(sections);
            final int[] ints = new int[sections.length];
            for (int ii = 0; ii < sections.length; ++ii) {
                final String section = sections[ii];
                try {
                    ints[ii] = Integer.parseInt(section);
                }
                catch (final NumberFormatException e) {
                    return null;
                }
            }
            return ints;
        }
        return null;
    }
    
    private float[] parseToFloatArray(final String arg) {
        if (arg.startsWith("[") && arg.endsWith("]")) {
            String array = new String(arg);
            array = StringUtils.removeStart(array, "[");
            array = StringUtils.removeEnd(array, "]");
            String[] sections = this.splitArguments(array);
            sections = this.trim(sections);
            final float[] floats = new float[sections.length];
            for (int ii = 0; ii < sections.length; ++ii) {
                final String section = sections[ii];
                try {
                    floats[ii] = Float.parseFloat(section);
                }
                catch (final NumberFormatException e) {
                    return null;
                }
            }
            return floats;
        }
        return null;
    }
    
    private String[] parseToStringArray(final String arg) {
        if (arg.startsWith("[") && arg.endsWith("]")) {
            String array = new String(arg);
            array = StringUtils.removeStart(array, "[");
            array = StringUtils.removeEnd(array, "]");
            String[] sections = this.splitArguments(array);
            sections = this.trim(sections);
            final String[] strings = new String[sections.length];
            for (int i = 0; i < sections.length; ++i) {
                if (!sections[i].startsWith("\"") || !sections[i].endsWith("\"")) {
                    return null;
                }
                strings[i] = sections[i].substring(1, sections[i].length() - 1);
            }
            return strings;
        }
        return null;
    }
    
    private ItemBlockData parseToItemBlock(final String arg) throws Exception {
        if (arg.startsWith("<") && arg.endsWith(">")) {
            final ItemBlockData data = new ItemBlockData();
            final String[] trimmed = this.trim(this.splitArguments(arg.substring(1, arg.length() - 1)));
            for (int i = 0; i < trimmed.length; ++i) {
                if (trimmed[i].startsWith("ore:")) {
                    data.setOre(trimmed[i].substring(4));
                }
                else if (trimmed[i].startsWith("state:")) {
                    data.setStateJson(trimmed[i].substring(6));
                }
                else if (trimmed[i].startsWith("meta:")) {
                    data.setMeta(this.parseToMinMaxBounds(trimmed[i].substring(5)));
                }
                else if (trimmed[i].startsWith("count:")) {
                    data.setCount(this.parseToMinMaxBounds(trimmed[i].substring(6)));
                }
                else if (trimmed[i].startsWith("durability:")) {
                    data.setCount(this.parseToMinMaxBounds(trimmed[i].substring(11)));
                }
                else if (trimmed[i].startsWith("enchant:")) {
                    final String sub = trimmed[i].substring(8);
                    if (sub.startsWith("[") && sub.endsWith("]")) {
                        final String[] trim;
                        final String[] splitArray = trim = this.trim(this.splitArguments(sub.substring(1, sub.length() - 1)));
                        for (final String split : trim) {
                            data.addEnchantment(this.parseToEnchantPredicate(split));
                        }
                    }
                    else {
                        data.addEnchantment(this.parseToEnchantPredicate(sub));
                    }
                }
                else if (trimmed[i].startsWith("potion:")) {
                    data.setPotion(trimmed[i].substring(7));
                }
                else if (trimmed[i].startsWith("nbt:")) {
                    data.setNBT(trimmed[i].substring(4));
                }
                else if (trimmed[i].startsWith("state:")) {
                    data.setStateJson(trimmed[i].substring(6));
                }
                else if (trimmed[i].startsWith("tile:")) {
                    data.setTileNBT(trimmed[i].substring(5));
                }
                else {
                    final String[] split2 = trimmed[i].split(":");
                    if (split2.length > 2) {
                        data.setLocation(split2[0] + ":" + split2[1]);
                        data.setMeta(this.parseToMinMaxBounds(split2[2]));
                    }
                    else {
                        data.setLocation(trimmed[i]);
                    }
                }
            }
            return data;
        }
        return null;
    }
    
    private EnchantmentPredicate parseToEnchantPredicate(final String arg) throws Exception {
        Enchantment enchant = null;
        MinMaxBounds levels = MinMaxBounds.field_192516_a;
        if (!Character.isAlphabetic(arg.charAt(0))) {
            return new EnchantmentPredicate((Enchantment)null, this.parseToMinMaxBounds(arg));
        }
        final String[] split = this.trim(arg.split(":", 3));
        final MinMaxBounds bounds = this.parseToMinMaxBounds(split[split.length - 1]);
        if (bounds != null) {
            levels = bounds;
            if (split.length > 2) {
                final String location = split[0] + ":" + split[1];
                enchant = Enchantment.func_180305_b(location);
                if (enchant == null) {
                    throw new Exception(location + " is not a valid enchantment id!");
                }
            }
            else {
                final String location = split[0];
                enchant = Enchantment.func_180305_b(location);
                if (enchant == null) {
                    throw new Exception(location + " is not a valid enchantment id!");
                }
            }
            return new EnchantmentPredicate(enchant, levels);
        }
        if (split.length > 1) {
            final String location = split[0] + ":" + split[1];
            enchant = Enchantment.func_180305_b(location);
            if (enchant == null) {
                throw new Exception(location + " is not a valid enchantment id!");
            }
        }
        else {
            final String location = split[0];
            enchant = Enchantment.func_180305_b(location);
            if (enchant == null) {
                throw new Exception(location + " is not a valid enchantment id!");
            }
        }
        return new EnchantmentPredicate(enchant, levels);
    }
    
    private MinMaxBounds parseToMinMaxBounds(final String arg) throws Exception {
        if (arg.contains("~")) {
            if (arg.startsWith("~")) {
                final String max = arg.substring(1).trim();
                if (NumberUtils.isCreatable(max)) {
                    return new MinMaxBounds((Float)null, Float.valueOf(NumberUtils.createNumber(max).floatValue()));
                }
                return null;
            }
            else if (arg.endsWith("~")) {
                final String min = arg.substring(0, arg.length() - 1);
                if (NumberUtils.isCreatable(min)) {
                    return new MinMaxBounds(Float.valueOf(NumberUtils.createNumber(min).floatValue()), (Float)null);
                }
                return null;
            }
            else {
                final String[] split = arg.split("~");
                if (NumberUtils.isCreatable(split[0].trim()) && NumberUtils.isCreatable(split[1].trim())) {
                    return new MinMaxBounds(Float.valueOf(NumberUtils.createNumber(split[0]).floatValue()), Float.valueOf(NumberUtils.createNumber(split[1]).floatValue()));
                }
                return null;
            }
        }
        else {
            if (NumberUtils.isCreatable(arg)) {
                return new MinMaxBounds(Float.valueOf(NumberUtils.createNumber(arg).floatValue()), Float.valueOf(NumberUtils.createNumber(arg).floatValue()));
            }
            return null;
        }
    }
    
    public boolean checkLocalVariable(final String line) throws Throwable {
        if (!line.contains("=")) {
            return false;
        }
        final String[] split = line.split("=");
        final String trimName = split[0].trim();
        String trimMethod = split[1].trim();
        if (!trimMethod.startsWith("new")) {
            final Object reference = this.handleMethod(trimMethod);
            if (reference != null) {
                this.setLocalVariable(trimName, reference);
                return true;
            }
            throw new Exception("Reference Null");
        }
        else {
            trimMethod = trimMethod.replace("new ", "").trim();
            final int start = trimMethod.indexOf("(");
            final int end = StringUtils.lastIndexOf((CharSequence)trimMethod, (CharSequence)")");
            final String[] methodSplit = { trimMethod.substring(0, start), trimMethod.substring(start + 1, end) };
            final Class<?> clazz = this.getClassForKeyword(methodSplit[0]);
            if (clazz == null) {
                throw new Exception("No class keyword found for '" + methodSplit[0] + "'");
            }
            Object returnObj;
            if (methodSplit.length == 1) {
                returnObj = this.findAndCallConstructor(clazz, "");
            }
            else {
                methodSplit[1] = methodSplit[1].trim();
                returnObj = this.findAndCallConstructor(clazz, methodSplit[1]);
            }
            if (returnObj != null) {
                this.setLocalVariable(trimName, returnObj);
                return true;
            }
            throw new Exception("Reference Null");
        }
    }
    
    public void addRequiredMod(final String modID) {
        if (!Loader.isModLoaded(modID)) {
            this.canceled = true;
            BNBGamingLib.libInstance.getLog().debug("Canceled reading script in file " + this.fileName + " due to: missing mod `" + modID + "`");
        }
    }
    
    static {
        WRONG_SIDE = new Object();
    }
}

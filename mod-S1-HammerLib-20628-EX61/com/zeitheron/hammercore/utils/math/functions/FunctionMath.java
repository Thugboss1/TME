// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math.functions;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import java.util.Set;
import java.security.SecureRandom;

public class FunctionMath extends ExpressionFunction
{
    private static final SecureRandom rand;
    public static final FunctionMath inst;
    private final Set<String> allowedFuncs;
    
    public FunctionMath() {
        super("Math");
        this.allowedFuncs = new HashSet<String>();
        for (final Method m : Math.class.getMethods()) {
            if (Modifier.isStatic(m.getModifiers()) && Modifier.isPublic(m.getModifiers()) && m.getParameterTypes().length == 1 && (m.getParameterTypes()[0] == Double.TYPE || m.getParameterTypes()[0] == Double.class)) {
                this.allowedFuncs.add(m.getName());
            }
        }
    }
    
    @Override
    public boolean accepts(String functionName, final double x) {
        functionName = functionName.toLowerCase();
        return this.allowedFuncs.contains(functionName) || functionName.equals("rand");
    }
    
    @Override
    public double apply(String functionName, double x) {
        functionName = functionName.toLowerCase();
        if (functionName.equals("rand")) {
            return FunctionMath.rand.nextInt(Integer.MAX_VALUE) / 2.147483647E9 * x;
        }
        if (functionName.equals("sin") || functionName.equals("cos") || functionName.equals("tan")) {
            x = Math.toRadians(x);
        }
        try {
            return (double)Math.class.getMethod(functionName, Double.TYPE).invoke(null, x);
        }
        catch (final Throwable t) {
            return x;
        }
    }
    
    static {
        rand = new SecureRandom((System.currentTimeMillis() + System.nanoTime() + "").getBytes());
        inst = new FunctionMath();
    }
}

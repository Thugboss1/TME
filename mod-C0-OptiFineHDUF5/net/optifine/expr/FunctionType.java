// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.expr;

import java.util.HashMap;
import net.optifine.shaders.uniform.Smoother;
import net.optifine.util.MathUtils;
import java.util.Map;

public enum FunctionType
{
    PLUS(10, ExpressionType.FLOAT, "+", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    MINUS(10, ExpressionType.FLOAT, "-", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    MUL(11, ExpressionType.FLOAT, "*", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    DIV(11, ExpressionType.FLOAT, "/", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    MOD(11, ExpressionType.FLOAT, "%", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    NEG(12, ExpressionType.FLOAT, "neg", new ExpressionType[] { ExpressionType.FLOAT }), 
    PI(ExpressionType.FLOAT, "pi", new ExpressionType[0]), 
    SIN(ExpressionType.FLOAT, "sin", new ExpressionType[] { ExpressionType.FLOAT }), 
    COS(ExpressionType.FLOAT, "cos", new ExpressionType[] { ExpressionType.FLOAT }), 
    ASIN(ExpressionType.FLOAT, "asin", new ExpressionType[] { ExpressionType.FLOAT }), 
    ACOS(ExpressionType.FLOAT, "acos", new ExpressionType[] { ExpressionType.FLOAT }), 
    TAN(ExpressionType.FLOAT, "tan", new ExpressionType[] { ExpressionType.FLOAT }), 
    ATAN(ExpressionType.FLOAT, "atan", new ExpressionType[] { ExpressionType.FLOAT }), 
    ATAN2(ExpressionType.FLOAT, "atan2", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    TORAD(ExpressionType.FLOAT, "torad", new ExpressionType[] { ExpressionType.FLOAT }), 
    TODEG(ExpressionType.FLOAT, "todeg", new ExpressionType[] { ExpressionType.FLOAT }), 
    MIN(ExpressionType.FLOAT, "min", (IParameters)new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)), 
    MAX(ExpressionType.FLOAT, "max", (IParameters)new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT)), 
    CLAMP(ExpressionType.FLOAT, "clamp", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    ABS(ExpressionType.FLOAT, "abs", new ExpressionType[] { ExpressionType.FLOAT }), 
    FLOOR(ExpressionType.FLOAT, "floor", new ExpressionType[] { ExpressionType.FLOAT }), 
    CEIL(ExpressionType.FLOAT, "ceil", new ExpressionType[] { ExpressionType.FLOAT }), 
    EXP(ExpressionType.FLOAT, "exp", new ExpressionType[] { ExpressionType.FLOAT }), 
    FRAC(ExpressionType.FLOAT, "frac", new ExpressionType[] { ExpressionType.FLOAT }), 
    LOG(ExpressionType.FLOAT, "log", new ExpressionType[] { ExpressionType.FLOAT }), 
    POW(ExpressionType.FLOAT, "pow", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    RANDOM(ExpressionType.FLOAT, "random", new ExpressionType[0]), 
    ROUND(ExpressionType.FLOAT, "round", new ExpressionType[] { ExpressionType.FLOAT }), 
    SIGNUM(ExpressionType.FLOAT, "signum", new ExpressionType[] { ExpressionType.FLOAT }), 
    SQRT(ExpressionType.FLOAT, "sqrt", new ExpressionType[] { ExpressionType.FLOAT }), 
    FMOD(ExpressionType.FLOAT, "fmod", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    TIME(ExpressionType.FLOAT, "time", new ExpressionType[0]), 
    IF(ExpressionType.FLOAT, "if", (IParameters)new ParametersVariable().first(ExpressionType.BOOL, ExpressionType.FLOAT).repeat(ExpressionType.BOOL, ExpressionType.FLOAT).last(ExpressionType.FLOAT)), 
    NOT(12, ExpressionType.BOOL, "!", new ExpressionType[] { ExpressionType.BOOL }), 
    AND(3, ExpressionType.BOOL, "&&", new ExpressionType[] { ExpressionType.BOOL, ExpressionType.BOOL }), 
    OR(2, ExpressionType.BOOL, "||", new ExpressionType[] { ExpressionType.BOOL, ExpressionType.BOOL }), 
    GREATER(8, ExpressionType.BOOL, ">", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    GREATER_OR_EQUAL(8, ExpressionType.BOOL, ">=", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    SMALLER(8, ExpressionType.BOOL, "<", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    SMALLER_OR_EQUAL(8, ExpressionType.BOOL, "<=", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    EQUAL(7, ExpressionType.BOOL, "==", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    NOT_EQUAL(7, ExpressionType.BOOL, "!=", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    BETWEEN(7, ExpressionType.BOOL, "between", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    EQUALS(7, ExpressionType.BOOL, "equals", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    IN(ExpressionType.BOOL, "in", (IParameters)new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).last(ExpressionType.FLOAT)), 
    SMOOTH(ExpressionType.FLOAT, "smooth", (IParameters)new ParametersVariable().first(ExpressionType.FLOAT).repeat(ExpressionType.FLOAT).maxCount(4)), 
    TRUE(ExpressionType.BOOL, "true", new ExpressionType[0]), 
    FALSE(ExpressionType.BOOL, "false", new ExpressionType[0]), 
    VEC2(ExpressionType.FLOAT_ARRAY, "vec2", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    VEC3(ExpressionType.FLOAT_ARRAY, "vec3", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT }), 
    VEC4(ExpressionType.FLOAT_ARRAY, "vec4", new ExpressionType[] { ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT, ExpressionType.FLOAT });
    
    private int precedence;
    private ExpressionType expressionType;
    private String name;
    private IParameters parameters;
    public static FunctionType[] VALUES;
    private static final Map<Integer, Float> mapSmooth;
    
    private FunctionType(final ExpressionType expressionType, final String name, final ExpressionType[] parameterTypes) {
        this(0, expressionType, name, parameterTypes);
    }
    
    private FunctionType(final int precedence, final ExpressionType expressionType, final String name, final ExpressionType[] parameterTypes) {
        this(precedence, expressionType, name, new Parameters(parameterTypes));
    }
    
    private FunctionType(final ExpressionType expressionType, final String name, final IParameters parameters) {
        this(0, expressionType, name, parameters);
    }
    
    private FunctionType(final int precedence, final ExpressionType expressionType, final String name, final IParameters parameters) {
        this.precedence = precedence;
        this.expressionType = expressionType;
        this.name = name;
        this.parameters = parameters;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getPrecedence() {
        return this.precedence;
    }
    
    public ExpressionType getExpressionType() {
        return this.expressionType;
    }
    
    public IParameters getParameters() {
        return this.parameters;
    }
    
    public int getParameterCount(final IExpression[] arguments) {
        return this.parameters.getParameterTypes(arguments).length;
    }
    
    public ExpressionType[] getParameterTypes(final IExpression[] arguments) {
        return this.parameters.getParameterTypes(arguments);
    }
    
    public float evalFloat(final IExpression[] args) {
        switch (this) {
            case PLUS: {
                return evalFloat(args, 0) + evalFloat(args, 1);
            }
            case MINUS: {
                return evalFloat(args, 0) - evalFloat(args, 1);
            }
            case MUL: {
                return evalFloat(args, 0) * evalFloat(args, 1);
            }
            case DIV: {
                return evalFloat(args, 0) / evalFloat(args, 1);
            }
            case MOD: {
                final float modX = evalFloat(args, 0);
                final float modY = evalFloat(args, 1);
                return modX - modY * (int)(modX / modY);
            }
            case NEG: {
                return -evalFloat(args, 0);
            }
            case PI: {
                return rk.PI;
            }
            case SIN: {
                return rk.a(evalFloat(args, 0));
            }
            case COS: {
                return rk.b(evalFloat(args, 0));
            }
            case ASIN: {
                return MathUtils.asin(evalFloat(args, 0));
            }
            case ACOS: {
                return MathUtils.acos(evalFloat(args, 0));
            }
            case TAN: {
                return (float)Math.tan(evalFloat(args, 0));
            }
            case ATAN: {
                return (float)Math.atan(evalFloat(args, 0));
            }
            case ATAN2: {
                return (float)rk.c((double)evalFloat(args, 0), (double)evalFloat(args, 1));
            }
            case TORAD: {
                return MathUtils.toRad(evalFloat(args, 0));
            }
            case TODEG: {
                return MathUtils.toDeg(evalFloat(args, 0));
            }
            case MIN: {
                return this.getMin(args);
            }
            case MAX: {
                return this.getMax(args);
            }
            case CLAMP: {
                return rk.a(evalFloat(args, 0), evalFloat(args, 1), evalFloat(args, 2));
            }
            case ABS: {
                return rk.e(evalFloat(args, 0));
            }
            case EXP: {
                return (float)Math.exp(evalFloat(args, 0));
            }
            case FLOOR: {
                return (float)rk.d(evalFloat(args, 0));
            }
            case CEIL: {
                return (float)rk.f(evalFloat(args, 0));
            }
            case FRAC: {
                return (float)rk.h((double)evalFloat(args, 0));
            }
            case LOG: {
                return (float)Math.log(evalFloat(args, 0));
            }
            case POW: {
                return (float)Math.pow(evalFloat(args, 0), evalFloat(args, 1));
            }
            case RANDOM: {
                return (float)Math.random();
            }
            case ROUND: {
                return (float)Math.round(evalFloat(args, 0));
            }
            case SIGNUM: {
                return Math.signum(evalFloat(args, 0));
            }
            case SQRT: {
                return rk.c(evalFloat(args, 0));
            }
            case FMOD: {
                final float fmodX = evalFloat(args, 0);
                final float fmodY = evalFloat(args, 1);
                return fmodX - fmodY * rk.d(fmodX / fmodY);
            }
            case TIME: {
                final bib mc = bib.z();
                final amu world = (amu)mc.f;
                if (world == null) {
                    return 0.0f;
                }
                return world.R() % 24000L + mc.aj();
            }
            case IF: {
                final int countChecks = (args.length - 1) / 2;
                for (int i = 0; i < countChecks; ++i) {
                    final int index = i * 2;
                    if (evalBool(args, index)) {
                        return evalFloat(args, index + 1);
                    }
                }
                return evalFloat(args, countChecks * 2);
            }
            case SMOOTH: {
                final int id = (int)evalFloat(args, 0);
                final float valRaw = evalFloat(args, 1);
                final float valFadeUp = (args.length > 2) ? evalFloat(args, 2) : 1.0f;
                final float valFadeDown = (args.length > 3) ? evalFloat(args, 3) : valFadeUp;
                final float valSmooth = Smoother.getSmoothValue(id, valRaw, valFadeUp, valFadeDown);
                return valSmooth;
            }
            default: {
                Config.warn("Unknown function type: " + this);
                return 0.0f;
            }
        }
    }
    
    private float getMin(final IExpression[] exprs) {
        if (exprs.length == 2) {
            return Math.min(evalFloat(exprs, 0), evalFloat(exprs, 1));
        }
        float valMin = evalFloat(exprs, 0);
        for (int i = 1; i < exprs.length; ++i) {
            final float valExpr = evalFloat(exprs, i);
            if (valExpr < valMin) {
                valMin = valExpr;
            }
        }
        return valMin;
    }
    
    private float getMax(final IExpression[] exprs) {
        if (exprs.length == 2) {
            return Math.max(evalFloat(exprs, 0), evalFloat(exprs, 1));
        }
        float valMax = evalFloat(exprs, 0);
        for (int i = 1; i < exprs.length; ++i) {
            final float valExpr = evalFloat(exprs, i);
            if (valExpr > valMax) {
                valMax = valExpr;
            }
        }
        return valMax;
    }
    
    private static float evalFloat(final IExpression[] exprs, final int index) {
        final IExpressionFloat ef = (IExpressionFloat)exprs[index];
        final float val = ef.eval();
        return val;
    }
    
    public boolean evalBool(final IExpression[] args) {
        switch (this) {
            case TRUE: {
                return true;
            }
            case FALSE: {
                return false;
            }
            case NOT: {
                return !evalBool(args, 0);
            }
            case AND: {
                return evalBool(args, 0) && evalBool(args, 1);
            }
            case OR: {
                return evalBool(args, 0) || evalBool(args, 1);
            }
            case GREATER: {
                return evalFloat(args, 0) > evalFloat(args, 1);
            }
            case GREATER_OR_EQUAL: {
                return evalFloat(args, 0) >= evalFloat(args, 1);
            }
            case SMALLER: {
                return evalFloat(args, 0) < evalFloat(args, 1);
            }
            case SMALLER_OR_EQUAL: {
                return evalFloat(args, 0) <= evalFloat(args, 1);
            }
            case EQUAL: {
                return evalFloat(args, 0) == evalFloat(args, 1);
            }
            case NOT_EQUAL: {
                return evalFloat(args, 0) != evalFloat(args, 1);
            }
            case BETWEEN: {
                final float val = evalFloat(args, 0);
                return val >= evalFloat(args, 1) && val <= evalFloat(args, 2);
            }
            case EQUALS: {
                final float diff = evalFloat(args, 0) - evalFloat(args, 1);
                final float delta = evalFloat(args, 2);
                return Math.abs(diff) <= delta;
            }
            case IN: {
                final float valIn = evalFloat(args, 0);
                for (int i = 1; i < args.length; ++i) {
                    final float valCheck = evalFloat(args, i);
                    if (valIn == valCheck) {
                        return true;
                    }
                }
                return false;
            }
            default: {
                Config.warn("Unknown function type: " + this);
                return false;
            }
        }
    }
    
    private static boolean evalBool(final IExpression[] exprs, final int index) {
        final IExpressionBool eb = (IExpressionBool)exprs[index];
        final boolean val = eb.eval();
        return val;
    }
    
    public float[] evalFloatArray(final IExpression[] args) {
        switch (this) {
            case VEC2: {
                return new float[] { evalFloat(args, 0), evalFloat(args, 1) };
            }
            case VEC3: {
                return new float[] { evalFloat(args, 0), evalFloat(args, 1), evalFloat(args, 2) };
            }
            case VEC4: {
                return new float[] { evalFloat(args, 0), evalFloat(args, 1), evalFloat(args, 2), evalFloat(args, 3) };
            }
            default: {
                Config.warn("Unknown function type: " + this);
                return null;
            }
        }
    }
    
    public static FunctionType parse(final String str) {
        for (int i = 0; i < FunctionType.VALUES.length; ++i) {
            final FunctionType ef = FunctionType.VALUES[i];
            if (ef.getName().equals(str)) {
                return ef;
            }
        }
        return null;
    }
    
    static {
        FunctionType.VALUES = values();
        mapSmooth = new HashMap<Integer, Float>();
    }
}

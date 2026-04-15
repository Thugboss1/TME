// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeVariableDouble;

public class DefaultContexts
{
    public static final FunctionContext MATH_SCALAR;
    public static final FunctionContext MATH_VECTOR;
    public static final FunctionContext RENDERING;
    public static final FunctionContext LOCALIZATION;
    public static final FunctionContext CONFIG;
    public static final NodeVariableDouble RENDER_PARTIAL_TICKS;
    private static final FunctionContext[] CTX_ARRAY_ALL;
    
    public static FunctionContext createWithAll() {
        return createWithAll("all");
    }
    
    public static FunctionContext createWithAll(final String name) {
        return new FunctionContext(name, DefaultContexts.CTX_ARRAY_ALL);
    }
    
    static {
        MATH_SCALAR = new FunctionContext("Math: Scalar");
        MATH_VECTOR = new FunctionContext("Math: Vector", new FunctionContext[] { NodeTypes.VEC_LONG, NodeTypes.VEC_DOUBLE });
        RENDERING = new FunctionContext("Rendering");
        LOCALIZATION = new FunctionContext("Localization");
        CONFIG = new FunctionContext("Config");
        CTX_ARRAY_ALL = new FunctionContext[] { NodeTypes.STRING, DefaultContexts.MATH_SCALAR, DefaultContexts.MATH_VECTOR, DefaultContexts.RENDERING, DefaultContexts.LOCALIZATION };
        DefaultContexts.MATH_SCALAR.putConstantDouble("pi", 3.141592653589793);
        DefaultContexts.MATH_SCALAR.putConstantDouble("e", 2.718281828459045);
        DefaultContexts.MATH_SCALAR.put_l_l("abs", Math::abs, a -> "abs( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_d("abs", Math::abs, a -> "abs( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_l("round", Math::round, a -> "round( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_l("floor", a -> (long)Math.floor(a), a -> "floor( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_l("ceil", a -> (long)Math.ceil(a), a -> "ceil( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_l("sign", a -> (a == 0.0) ? 0L : ((a < 0.0) ? -1L : 1L), a -> "sign( " + a + ")");
        DefaultContexts.MATH_SCALAR.put_d_d("log", Math::log);
        DefaultContexts.MATH_SCALAR.put_d_d("log10", Math::log10);
        DefaultContexts.MATH_SCALAR.put_d_d("sqrt", Math::sqrt);
        DefaultContexts.MATH_SCALAR.put_d_d("cbrt", Math::cbrt);
        DefaultContexts.MATH_SCALAR.put_d_d("degrees", Math::toDegrees);
        DefaultContexts.MATH_SCALAR.put_d_d("radians", Math::toRadians);
        DefaultContexts.MATH_SCALAR.put_d_d("round_float", a -> Math.round(a * 1.0E10) / 1.0E10);
        DefaultContexts.MATH_SCALAR.put_d_d("sin", Math::sin);
        DefaultContexts.MATH_SCALAR.put_d_d("cos", Math::cos);
        DefaultContexts.MATH_SCALAR.put_d_d("tan", Math::tan);
        DefaultContexts.MATH_SCALAR.put_d_d("asin", Math::asin);
        DefaultContexts.MATH_SCALAR.put_d_d("acos", Math::acos);
        DefaultContexts.MATH_SCALAR.put_d_d("atan", Math::atan);
        DefaultContexts.MATH_SCALAR.put_dd_d("atan2", Math::atan2);
        DefaultContexts.MATH_SCALAR.put_d_d("sinh", Math::sinh);
        DefaultContexts.MATH_SCALAR.put_d_d("cosh", Math::cosh);
        DefaultContexts.MATH_SCALAR.put_d_d("tanh", Math::tanh);
        DefaultContexts.MATH_SCALAR.put_ll_l("min", Math::min);
        DefaultContexts.MATH_SCALAR.put_ll_l("max", Math::max);
        DefaultContexts.MATH_SCALAR.put_dd_d("min", Math::min);
        DefaultContexts.MATH_SCALAR.put_dd_d("max", Math::max);
        DefaultContexts.MATH_SCALAR.put_dd_d("pow", Math::pow);
        DefaultContexts.MATH_SCALAR.put_ddd_d("clamp", (c, min, max) -> Math.max(Math.min(c, max), min));
        DefaultContexts.MATH_SCALAR.put_lll_l("clamp", (c, min, max) -> Math.max(Math.min(c, max), min));
        RENDER_PARTIAL_TICKS = DefaultContexts.RENDERING.putVariableDouble("partial_ticks");
    }
}

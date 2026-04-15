// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.baked.insn.BakedTranslateFunctional;
import alexiil.mc.mod.load.baked.insn.BakedTranslateSimple;
import alexiil.mc.mod.load.baked.insn.BakedColourFunctionalTogether;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.baked.insn.BakedColourFunctional;
import alexiil.mc.mod.load.baked.insn.BakedColourSimple;
import alexiil.mc.mod.load.baked.insn.BakedScaleFunctional;
import alexiil.mc.mod.load.baked.insn.BakedScaleSimple;
import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.insn.BakedRotationFunctional;
import alexiil.mc.mod.load.baked.insn.BakedRotationSimple;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.baked.insn.BakedInsn;

public abstract class JsonInsn extends JsonConfigurable<JsonInsn, BakedInsn>
{
    public static class JsonInsnRotate extends JsonInsn
    {
        public final String angle;
        public final String x;
        public final String y;
        public final String z;
        
        public JsonInsnRotate(final String angle, final String x, final String y, final String z) {
            this.angle = angle;
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public BakedInsn actuallyBake(final FunctionContext functions) throws InvalidExpressionException {
            final IExpressionNode.INodeDouble _a = GenericExpressionCompiler.compileExpressionDouble(this.angle, functions);
            final IExpressionNode.INodeDouble _x = GenericExpressionCompiler.compileExpressionDouble(this.x, functions);
            final IExpressionNode.INodeDouble _y = GenericExpressionCompiler.compileExpressionDouble(this.y, functions);
            final IExpressionNode.INodeDouble _z = GenericExpressionCompiler.compileExpressionDouble(this.z, functions);
            if (_a instanceof NodeConstantDouble && _x instanceof NodeConstantDouble && _y instanceof NodeConstantDouble && _z instanceof NodeConstantDouble) {
                return new BakedRotationSimple(_a.evaluate(), _x.evaluate(), _y.evaluate(), _z.evaluate());
            }
            return new BakedRotationFunctional(_a, _x, _y, _z);
        }
    }
    
    public static class JsonInsnScale extends JsonInsn
    {
        public final String x;
        public final String y;
        public final String z;
        
        public JsonInsnScale(final String x, final String y, final String z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public BakedInsn actuallyBake(final FunctionContext functions) throws InvalidExpressionException {
            final IExpressionNode.INodeDouble _x = GenericExpressionCompiler.compileExpressionDouble(this.x, functions);
            final IExpressionNode.INodeDouble _y = GenericExpressionCompiler.compileExpressionDouble(this.y, functions);
            final IExpressionNode.INodeDouble _z = GenericExpressionCompiler.compileExpressionDouble(this.z, functions);
            if (_x instanceof NodeConstantDouble && _y instanceof NodeConstantDouble && _z instanceof NodeConstantDouble) {
                return new BakedScaleSimple(_x.evaluate(), _y.evaluate(), _z.evaluate());
            }
            return new BakedScaleFunctional(_x, _y, _z);
        }
    }
    
    public static class JsonInsnColourSplit extends JsonInsn
    {
        public final String a;
        public final String r;
        public final String g;
        public final String b;
        
        public JsonInsnColourSplit(final String a, final String r, final String g, final String b) {
            this.a = a;
            this.r = r;
            this.g = g;
            this.b = b;
        }
        
        public BakedInsn actuallyBake(final FunctionContext functions) throws InvalidExpressionException {
            final IExpressionNode.INodeDouble _a = GenericExpressionCompiler.compileExpressionDouble(this.a, functions);
            final IExpressionNode.INodeDouble _r = GenericExpressionCompiler.compileExpressionDouble(this.r, functions);
            final IExpressionNode.INodeDouble _g = GenericExpressionCompiler.compileExpressionDouble(this.g, functions);
            final IExpressionNode.INodeDouble _b = GenericExpressionCompiler.compileExpressionDouble(this.b, functions);
            if (_a instanceof NodeConstantDouble && _r instanceof NodeConstantDouble && _g instanceof NodeConstantDouble && _b instanceof NodeConstantDouble) {
                return new BakedColourSimple((float)_a.evaluate(), (float)_r.evaluate(), (float)_g.evaluate(), (float)_b.evaluate());
            }
            return new BakedColourFunctional(_a, _r, _g, _b);
        }
    }
    
    public static class JsonInsnColourTogether extends JsonInsn
    {
        public final String argb;
        
        public JsonInsnColourTogether(final String argb) {
            this.setSource(this.argb = argb);
        }
        
        public BakedInsn actuallyBake(final FunctionContext context) throws InvalidExpressionException {
            final IExpressionNode.INodeLong _argb = GenericExpressionCompiler.compileExpressionLong(this.argb, context);
            if (_argb instanceof NodeConstantLong) {
                final long value = ((NodeConstantLong)_argb).value;
                final float a = (value >> 24 & 0xFFL) / 255.0f;
                final float r = (value >> 16 & 0xFFL) / 255.0f;
                final float g = (value >> 8 & 0xFFL) / 255.0f;
                final float b = (value & 0xFFL) / 255.0f;
                return new BakedColourSimple(a, r, g, b);
            }
            return new BakedColourFunctionalTogether(_argb);
        }
    }
    
    public static class JsonInsnTranslate extends JsonInsn
    {
        public final String x;
        public final String y;
        public final String z;
        
        public JsonInsnTranslate(final String x, final String y, final String z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }
        
        public BakedInsn actuallyBake(final FunctionContext context) throws InvalidExpressionException {
            final IExpressionNode.INodeDouble _x = GenericExpressionCompiler.compileExpressionDouble(this.x, context);
            final IExpressionNode.INodeDouble _y = GenericExpressionCompiler.compileExpressionDouble(this.y, context);
            final IExpressionNode.INodeDouble _z = GenericExpressionCompiler.compileExpressionDouble(this.z, context);
            if (_x instanceof NodeConstantDouble && _y instanceof NodeConstantDouble && _z instanceof NodeConstantDouble) {
                return new BakedTranslateSimple(_x.evaluate(), _y.evaluate(), _z.evaluate());
            }
            return new BakedTranslateFunctional(_x, _y, _z);
        }
    }
}

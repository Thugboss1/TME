// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json.subtypes;

import alexiil.mc.mod.load.baked.BakedConfigurable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.baked.action.ActionSound;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.GenericExpressionCompiler;
import alexiil.mc.mod.load.baked.BakedAction;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.FunctionContext;
import alexiil.mc.mod.load.json.JsonAction;

public class JsonActionSound extends JsonAction
{
    public final String sound;
    public final String repeat;
    
    public JsonActionSound(final String conditionStart, final String conditionEnd, final String sound, final String repeat) {
        super(conditionStart, conditionEnd);
        this.sound = sound;
        this.repeat = repeat;
    }
    
    @Override
    protected BakedAction actuallyBake(final FunctionContext functions) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean start = GenericExpressionCompiler.compileExpressionBoolean(this.conditionStart, functions);
        final IExpressionNode.INodeBoolean end = GenericExpressionCompiler.compileExpressionBoolean(this.conditionStart, functions);
        final IExpressionNode.INodeObject<String> _sound = GenericExpressionCompiler.compileExpressionString(this.sound, functions);
        final IExpressionNode.INodeBoolean _repeat = GenericExpressionCompiler.compileExpressionBoolean(this.repeat, functions);
        return new ActionSound(start, end, _sound, _repeat);
    }
}

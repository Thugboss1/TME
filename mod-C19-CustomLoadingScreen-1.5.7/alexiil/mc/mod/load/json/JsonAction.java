// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

import alexiil.mc.mod.load.baked.BakedAction;

public abstract class JsonAction extends JsonConfigurable<JsonAction, BakedAction>
{
    public final String conditionStart;
    public final String conditionEnd;
    
    public JsonAction(final String conditionStart, final String conditionEnd) {
        this.conditionStart = conditionStart;
        this.conditionEnd = conditionEnd;
    }
}

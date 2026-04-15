// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import javax.annotation.Nullable;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public abstract class NodeFuncBase implements INodeFunc
{
    protected boolean canInline;
    @Nullable
    private String deprecationMessage;
    private INodeFunc deprecationRecomendation;
    
    public NodeFuncBase() {
        this.canInline = true;
    }
    
    public NodeFuncBase setNeverInline() {
        this.canInline = false;
        return this;
    }
    
    public NodeFuncBase deprecate(final String msg) {
        return this.deprecate(msg, null);
    }
    
    public NodeFuncBase deprecate(final INodeFunc useInstead) {
        return this.deprecate(null, useInstead);
    }
    
    public NodeFuncBase deprecate(final String msg, final INodeFunc useInstead) {
        this.deprecationMessage = msg;
        this.deprecationRecomendation = useInstead;
        return this;
    }
    
    public boolean isDeprecated() {
        return this.deprecationMessage != null || this.deprecationRecomendation != null;
    }
    
    @Nullable
    public String getDeprecationMessage() {
        return this.deprecationMessage;
    }
    
    @Nullable
    public INodeFunc getDeprecationRecomendation() {
        return this.deprecationRecomendation;
    }
    
    public interface IFunctionNode
    {
        NodeFuncBase getFunction();
    }
}

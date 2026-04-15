// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.mc1120.block.expand;

import crafttweaker.mc1120.block.MCMobilityFlag;
import net.minecraft.block.material.EnumPushReaction;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import crafttweaker.api.block.IMobilityFlag;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.block.IMobilityFlag")
@ZenRegister
public class ExpandMobilityFlag
{
    private static final IMobilityFlag NORMAL;
    private static final IMobilityFlag DESTROY;
    private static final IMobilityFlag BLOCK;
    private static final IMobilityFlag IGNORE;
    private static final IMobilityFlag PUSH_ONLY;
    
    @ZenMethodStatic
    public static IMobilityFlag normal() {
        return ExpandMobilityFlag.NORMAL;
    }
    
    @ZenMethodStatic
    public static IMobilityFlag destroy() {
        return ExpandMobilityFlag.DESTROY;
    }
    
    @ZenMethodStatic
    public static IMobilityFlag block() {
        return ExpandMobilityFlag.BLOCK;
    }
    
    @ZenMethodStatic
    public static IMobilityFlag ignore() {
        return ExpandMobilityFlag.IGNORE;
    }
    
    @ZenMethodStatic
    public static IMobilityFlag pushOnly() {
        return ExpandMobilityFlag.PUSH_ONLY;
    }
    
    static {
        NORMAL = new MCMobilityFlag(EnumPushReaction.NORMAL);
        DESTROY = new MCMobilityFlag(EnumPushReaction.DESTROY);
        BLOCK = new MCMobilityFlag(EnumPushReaction.BLOCK);
        IGNORE = new MCMobilityFlag(EnumPushReaction.IGNORE);
        PUSH_ONLY = new MCMobilityFlag(EnumPushReaction.PUSH_ONLY);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.block;

import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.annotations.ZenRegister;
import stanhebben.zenscript.annotations.ZenClass;

@ZenClass("crafttweaker.block.IMaterial")
@ZenRegister
public interface IMaterial
{
    @ZenMethod
    @ZenGetter("blocksLight")
    boolean blocksLight();
    
    @ZenMethod
    @ZenGetter("blocksMovement")
    boolean blocksMovement();
    
    @ZenMethod
    @ZenGetter("canBurn")
    boolean getCanBurn();
    
    @ZenMethod
    @ZenGetter("mobilityFlag")
    IMobilityFlag getMobilityFlag();
    
    @ZenMethod
    @ZenGetter("liquid")
    boolean isLiquid();
    
    @ZenMethod
    @ZenGetter("opaque")
    boolean isOpaque();
    
    @ZenMethod
    @ZenGetter("replaceable")
    boolean isReplaceable();
    
    @ZenMethod
    @ZenGetter("solid")
    boolean isSolid();
    
    @ZenMethod
    @ZenGetter("toolNotRequired")
    boolean isToolNotRequired();
    
    @ZenMethod
    IMaterial setReplaceable();
    
    @ZenMethod
    boolean matches(final IMaterial p0);
    
    Object getInternal();
}

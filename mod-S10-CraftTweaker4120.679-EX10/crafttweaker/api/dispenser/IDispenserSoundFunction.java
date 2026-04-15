// 
// Decompiled by Procyon v0.6.0
// 

package crafttweaker.api.dispenser;

import stanhebben.zenscript.annotations.ZenClass;
import crafttweaker.annotations.ZenRegister;

@ZenRegister
@ZenClass("crafttweaker.dispenser.IDispenserSoundFunction")
public interface IDispenserSoundFunction
{
    DispenserSound apply(final IBlockSource p0);
}

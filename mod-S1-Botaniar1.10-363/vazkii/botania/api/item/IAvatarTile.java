// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.item;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.api.mana.IManaReceiver;

public interface IAvatarTile extends IManaReceiver
{
    IItemHandler getInventory();
    
    EnumFacing getAvatarFacing();
    
    int getElapsedFunctionalTicks();
    
    boolean isEnabled();
}

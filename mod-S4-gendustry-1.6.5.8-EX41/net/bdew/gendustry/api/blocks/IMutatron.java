// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.api.blocks;

import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;

public interface IMutatron extends IWorkerMachine
{
    ItemStack getParent1();
    
    ItemStack getParent2();
    
    GameProfile getOwner();
}

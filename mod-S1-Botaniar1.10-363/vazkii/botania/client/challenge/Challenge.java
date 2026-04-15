// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.challenge;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;

public class Challenge
{
    public final String unlocalizedName;
    public final ItemStack icon;
    public final EnumChallengeLevel level;
    public boolean complete;
    
    public Challenge(final String unlocalizedName, final ItemStack icon, final EnumChallengeLevel level) {
        this.complete = false;
        this.unlocalizedName = unlocalizedName;
        this.icon = icon;
        this.level = level;
    }
    
    public void writeToNBT(final NBTTagCompound cmp) {
        cmp.func_74757_a(this.unlocalizedName, this.complete);
    }
    
    public void readFromNBT(final NBTTagCompound cmp) {
        this.complete = cmp.func_74767_n(this.unlocalizedName);
    }
}

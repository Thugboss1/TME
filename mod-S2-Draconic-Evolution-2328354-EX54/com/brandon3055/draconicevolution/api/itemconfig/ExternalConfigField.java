// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;

public class ExternalConfigField extends IntegerConfigField
{
    private final Object mod;
    private final int guiID;
    private final String unloacalizedButtonText;
    
    public ExternalConfigField(final String name, final String description, final Object mod, final int guiID, final String buttonText) {
        super(name, 0, 0, 1, description, IItemConfigField.EnumControlType.TOGGLE);
        this.mod = mod;
        this.guiID = guiID;
        this.unloacalizedButtonText = buttonText;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getReadableValue() {
        return I18n.func_135052_a(this.unloacalizedButtonText, new Object[0]);
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound compound) {
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
    }
    
    @Override
    public void handleButton(final IItemConfigField.EnumButton button, final int data, final EntityPlayer player, final PlayerSlot slot) {
        player.openGui(this.mod, this.guiID, player.field_70170_p, slot.getSlotIndex(), slot.getCatIndex(), 0);
    }
}

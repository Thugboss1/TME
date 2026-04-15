// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.api.itemconfig;

import net.minecraftforge.fml.common.FMLLog;
import java.util.Map;
import net.minecraft.nbt.NBTTagCompound;
import com.brandon3055.brandonscore.inventory.PlayerSlot;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public interface IItemConfigField
{
    String getName();
    
    String getUnlocalizedName();
    
    @SideOnly(Side.CLIENT)
    String getReadableValue();
    
    String getValueFraction(final double p0);
    
    String getDescription();
    
    Object getMin();
    
    Object getMax();
    
    Object getValue();
    
    double getFractionalValue();
    
    @Deprecated
    void handleButton(final EnumButton p0, final int p1);
    
    default void handleButton(final EnumButton button, final int data, final EntityPlayer player, final PlayerSlot itemSlot) {
        this.handleButton(button, data);
    }
    
    void writeToNBT(final NBTTagCompound p0);
    
    void readFromNBT(final NBTTagCompound p0);
    
    EnumControlType getType();
    
    Map<Integer, String> getValues();
    
    public enum EnumControlType
    {
        PLUS1_MINUS1, 
        PLUS2_MINUS2, 
        PLUS3_MINUS3, 
        SLIDER, 
        SELECTIONS, 
        TOGGLE;
    }
    
    public enum EnumButton
    {
        PLUS1(0), 
        PLUS2(1), 
        PLUS3(2), 
        MAX(3), 
        MINUS1(4), 
        MINUS2(5), 
        MINUS3(6), 
        MIN(7), 
        SLIDER(8), 
        SELECTION(9), 
        TOGGLE(10);
        
        public final int index;
        private static final EnumButton[] buttons;
        
        private EnumButton(final int index) {
            this.index = index;
        }
        
        public static EnumButton getButton(final int index) {
            if (index < 0 || index >= EnumButton.buttons.length) {
                FMLLog.bigWarning("[DraconicEvolution - API] EnumButton#getButton Attempt to get button for invalid index! [%s]", new Object[] { index });
                return EnumButton.TOGGLE;
            }
            return EnumButton.buttons[index];
        }
        
        static {
            buttons = new EnumButton[values().length];
            for (final EnumButton button : values()) {
                EnumButton.buttons[button.index] = button;
            }
        }
    }
}

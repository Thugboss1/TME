// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.gui.rscontrol;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.ClickType;

public abstract class ContainerRSControllable$class
{
    public static ItemStack slotClick(final ContainerRSControllable $this, final int slotNum, final int button, final ClickType clickType, final EntityPlayer player) {
        ItemStack itemStack;
        if (slotNum == 1000) {
            $this.dataSource().rsmode().$colon$eq(RSMode$.MODULE$.apply(button));
            itemStack = ItemStack.field_190927_a;
        }
        else {
            itemStack = $this.net$bdew$gendustry$gui$rscontrol$ContainerRSControllable$$super$slotClick(slotNum, button, clickType, player);
        }
        return itemStack;
    }
    
    public static void $init$(final ContainerRSControllable $this) {
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.inventory.container;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.util.ResourceLocation;
import com.zeitheron.thaumicadditions.init.ItemsTAR;
import net.minecraft.inventory.IInventory;
import com.zeitheron.thaumicadditions.inventory.SlotTexturable;
import net.minecraft.entity.player.EntityPlayer;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;
import com.zeitheron.hammercore.client.gui.impl.container.ItemTransferHelper;

public class ContainerAuraDisperser extends ItemTransferHelper.TransferableContainer<TileAuraDisperser>
{
    public ContainerAuraDisperser(final EntityPlayer player, final TileAuraDisperser t) {
        super(player, (Object)t, 8, 84);
    }
    
    protected void addCustomSlots() {
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a((Slot)new SlotTexturable((IInventory)((TileAuraDisperser)this.t).inventory, i, 62 + i % 3 * 18, 12 + i / 3 * 18).setValidator(s -> s.func_77973_b() == ItemsTAR.SALT_ESSENCE).setBackgroundTexture(new ResourceLocation("thaumadditions", "textures/slots/salt.png")));
        }
    }
    
    protected void addTransfer() {
    }
}

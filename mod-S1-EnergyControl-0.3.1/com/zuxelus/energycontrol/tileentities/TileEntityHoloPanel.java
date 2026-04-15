// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.AxisAlignedBB;
import com.zuxelus.energycontrol.items.ItemComponent;
import com.zuxelus.energycontrol.items.ItemUpgrade;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.item.ItemStack;

public class TileEntityHoloPanel extends TileEntityInfoPanel
{
    private static final byte SLOT_CARD = 0;
    private static final byte SLOT_UPGRADE_RANGE = 1;
    private static final byte SLOT_UPGRADE_POWER = 2;
    
    public int getPower() {
        final ItemStack stack = this.func_70301_a(2);
        if (stack.func_190926_b()) {
            return 1;
        }
        return stack.func_190916_E() + 1;
    }
    
    @Override
    public boolean isItemValid(final int index, final ItemStack stack) {
        switch (index) {
            case 0: {
                return ItemCardMain.isCard(stack);
            }
            case 1: {
                return stack.func_77973_b() instanceof ItemUpgrade && stack.func_77952_i() == 0;
            }
            case 2: {
                return stack.func_77973_b() instanceof ItemComponent && stack.func_77952_i() == 0;
            }
            default: {
                return false;
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public AxisAlignedBB getRenderBoundingBox() {
        if (this.screen == null) {
            return new AxisAlignedBB(this.field_174879_c.func_177982_a(0, 0, 0), this.field_174879_c.func_177982_a(1, 1, 1));
        }
        return new AxisAlignedBB(new BlockPos(this.screen.minX, this.screen.minY, this.screen.minZ), new BlockPos(this.screen.maxX + 1, this.screen.maxY + this.getPower(), this.screen.maxZ + 1));
    }
}

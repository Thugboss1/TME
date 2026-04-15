// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.itemblock;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.client.Minecraft;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import com.brandon3055.brandonscore.blocks.ItemBlockBCore;

public class ItemDraconiumBlock extends ItemBlockBCore
{
    protected final int capacity = 100000000;
    protected final int maxReceive = 10000000;
    
    public ItemDraconiumBlock(final Block block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, @Nullable final World world, final List list, final ITooltipFlag p_77624_4_) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null && (Minecraft.func_71410_x().field_71439_g.field_71071_by.func_70431_c(DEFeatures.wyvernCapacitor) || player.field_71071_by.func_70431_c(DEFeatures.draconicCapacitor) || player.field_71071_by.func_70431_c(DEFeatures.creativeCapacitor))) {
            list.add(I18n.func_135052_a("info.de.draconiumBlockCapacitorCharge.txt", new Object[0]));
        }
    }
}

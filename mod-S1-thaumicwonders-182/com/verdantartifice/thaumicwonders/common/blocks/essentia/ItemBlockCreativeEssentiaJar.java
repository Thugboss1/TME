// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.essentia;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import thaumcraft.common.blocks.essentia.BlockJarItem;

public class ItemBlockCreativeEssentiaJar extends BlockJarItem
{
    public ItemBlockCreativeEssentiaJar(final Block block) {
        super(block);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        tooltip.add(TextFormatting.DARK_PURPLE + I18n.func_135052_a("item.creative_only", new Object[0]));
        tooltip.add(I18n.func_135052_a("tile.thaumicwonders.creative_essentia_jar.tooltip.1", new Object[0]));
        tooltip.add(I18n.func_135052_a("tile.thaumicwonders.creative_essentia_jar.tooltip.2", new Object[0]));
        tooltip.add(I18n.func_135052_a("tile.thaumicwonders.creative_essentia_jar.tooltip.3", new Object[0]));
        tooltip.add(I18n.func_135052_a("tile.thaumicwonders.creative_essentia_jar.tooltip.4", new Object[0]));
        super.func_77624_a(stack, worldIn, (List)tooltip, flagIn);
    }
}

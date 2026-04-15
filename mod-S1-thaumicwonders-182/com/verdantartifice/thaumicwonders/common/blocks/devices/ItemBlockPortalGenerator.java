// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.blocks.devices;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.item.ItemStack;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.SoundCategory;
import thaumcraft.common.lib.SoundsTC;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagInt;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePortalAnchor;
import com.verdantartifice.thaumicwonders.common.blocks.BlocksTW;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemBlockPortalGenerator extends ItemBlock
{
    public ItemBlockPortalGenerator(final Block block) {
        super(block);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        if (world.func_180495_p(pos).func_177230_c() == BlocksTW.PORTAL_ANCHOR) {
            if (world.field_72995_K) {
                player.func_184609_a(hand);
                return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
            }
            final TileEntity tile = world.func_175625_s(pos);
            if (tile != null && tile instanceof TilePortalAnchor) {
                final ItemStack stack = player.func_184586_b(hand).func_77946_l();
                stack.func_190920_e(1);
                stack.func_77983_a("linkX", (NBTBase)new NBTTagInt(tile.func_174877_v().func_177958_n()));
                stack.func_77983_a("linkY", (NBTBase)new NBTTagInt(tile.func_174877_v().func_177956_o()));
                stack.func_77983_a("linkZ", (NBTBase)new NBTTagInt(tile.func_174877_v().func_177952_p()));
                stack.func_77983_a("linkDim", (NBTBase)new NBTTagInt(world.field_73011_w.getDimension()));
                world.func_184133_a((EntityPlayer)null, pos, SoundsTC.jar, SoundCategory.BLOCKS, 1.0f, 2.0f);
                player.func_184586_b(hand).func_190918_g(1);
                if (!player.field_71071_by.func_70441_a(stack)) {
                    world.func_72838_d((Entity)new EntityItem(world, player.field_70165_t, player.field_70163_u, player.field_70161_v, stack));
                }
            }
        }
        return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (stack.func_77942_o()) {
            final int linkX = stack.func_77978_p().func_74762_e("linkX");
            final int linkY = stack.func_77978_p().func_74762_e("linkY");
            final int linkZ = stack.func_77978_p().func_74762_e("linkZ");
            final int linkDim = stack.func_77978_p().func_74762_e("linkDim");
            String desc = "" + linkDim;
            final World linkWorld = (World)DimensionManager.getWorld(linkDim);
            if (linkWorld != null) {
                desc = linkWorld.field_73011_w.func_186058_p().func_186065_b();
            }
            tooltip.add(I18n.func_135052_a("tile.thaumicwonders.portal_generator.tooltip.linkedto", new Object[] { linkX, linkY, linkZ, desc }));
        }
    }
}

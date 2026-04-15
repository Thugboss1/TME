// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import com.zeitheron.thaumicadditions.init.ItemsTAR;
import com.zeitheron.hammercore.net.HCNet;
import net.minecraft.item.ItemStack;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.hammercore.utils.base.Cast;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.BlockRenderLayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import com.zeitheron.thaumicadditions.tiles.TileEntitySummoner;
import com.zeitheron.hammercore.internal.blocks.base.BlockDeviceHC;

public class BlockEntitySummoner extends BlockDeviceHC<TileEntitySummoner>
{
    public BlockEntitySummoner() {
        super(Material.field_151573_f, (Class)TileEntitySummoner.class, "entity_summoner");
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockRenderLayer func_180664_k() {
        return BlockRenderLayer.CUTOUT;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final TileEntitySummoner s = (TileEntitySummoner)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileEntitySummoner.class);
        if (s != null && hand == EnumHand.MAIN_HAND) {
            final ItemStack hit = playerIn.func_184586_b(hand);
            final ItemStack tile = s.sample;
            if (!tile.func_190926_b()) {
                if (!playerIn.func_191521_c(tile)) {
                    WorldUtil.spawnItemStack(worldIn, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, tile);
                }
                s.sample = ItemStack.field_190927_a;
                s.sendChangesToNearby();
                HCNet.swingArm(playerIn, hand);
            }
            else if (!hit.func_190926_b() && hit.func_77973_b() == ItemsTAR.ENTITY_CELL && hit.func_77942_o() && hit.func_77978_p().func_150297_b("Entity", 10)) {
                (s.sample = hit.func_77946_l()).func_190920_e(1);
                hit.func_190918_g(1);
                s.sendChangesToNearby();
                HCNet.swingArm(playerIn, hand);
            }
        }
        return false;
    }
}

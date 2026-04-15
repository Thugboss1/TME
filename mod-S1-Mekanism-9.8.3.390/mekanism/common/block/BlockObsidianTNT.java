// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.block;

import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import mekanism.common.entity.EntityObsidianTNT;
import net.minecraft.world.Explosion;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.Mekanism;
import net.minecraft.block.material.Material;
import net.minecraft.block.Block;

public class BlockObsidianTNT extends Block
{
    public BlockObsidianTNT() {
        super(Material.field_151590_u);
        this.func_149647_a((CreativeTabs)Mekanism.tabMekanism);
    }
    
    public void func_180663_b(@Nonnull final World world, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        super.func_180663_b(world, pos, state);
        world.func_175713_t(pos);
    }
    
    public void func_176213_c(final World world, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(world, pos, state);
        if (world.func_175687_A(pos) > 0) {
            this.explode(world, pos);
            world.func_175698_g(pos);
        }
    }
    
    @Deprecated
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block neighborBlock, final BlockPos neighborPos) {
        if (world.func_175687_A(pos) > 0) {
            this.explode(world, pos);
            world.func_175698_g(pos);
        }
    }
    
    public void func_180652_a(final World world, @Nonnull final BlockPos pos, @Nonnull final Explosion explosion) {
        if (!world.field_72995_K) {
            final EntityObsidianTNT entity = new EntityObsidianTNT(world, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f);
            entity.fuse = world.field_73012_v.nextInt(entity.fuse / 4) + entity.fuse / 8;
            world.func_72838_d((Entity)entity);
        }
    }
    
    public void explode(final World world, final BlockPos pos) {
        if (!world.field_72995_K) {
            final EntityObsidianTNT entity = new EntityObsidianTNT(world, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f);
            world.func_72838_d((Entity)entity);
            entity.func_184185_a(SoundEvents.field_187904_gd, 1.0f, 1.0f);
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer entityplayer, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = entityplayer.func_184586_b(hand);
        if (!stack.func_190926_b() && stack.func_77973_b() == Items.field_151033_d) {
            this.explode(world, pos);
            world.func_175698_g(pos);
            return true;
        }
        return super.func_180639_a(world, pos, state, entityplayer, hand, side, hitX, hitY, hitZ);
    }
    
    public boolean func_149659_a(final Explosion explosion) {
        return false;
    }
    
    @Deprecated
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public void func_180634_a(final World world, final BlockPos pos, final IBlockState state, final Entity entity) {
        if (entity instanceof EntityArrow && !world.field_72995_K) {
            final EntityArrow entityarrow = (EntityArrow)entity;
            if (entityarrow.func_70027_ad()) {
                this.explode(world, pos);
                world.func_175698_g(pos);
            }
        }
    }
}

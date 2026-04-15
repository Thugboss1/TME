// 
// Decompiled by Procyon v0.6.0
// 

package appeng.block.misc;

import java.util.List;
import java.util.Collections;
import net.minecraft.world.Explosion;
import net.minecraft.entity.projectile.EntityArrow;
import net.minecraft.block.Block;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import appeng.entity.EntityTinyTNTPrimed;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.init.Items;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.SoundType;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.block.material.Material;
import appeng.helpers.ICustomCollision;
import appeng.block.AEBaseBlock;

public class BlockTinyTNT extends AEBaseBlock implements ICustomCollision
{
    public BlockTinyTNT() {
        super(Material.field_151590_u);
        this.boundingBox = new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.5, 0.75);
        this.func_149713_g(2);
        this.setFullSize(false);
        this.setOpaque(false);
        this.func_149672_a(SoundType.field_185849_b);
        this.func_149711_c(0.0f);
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    @Override
    public boolean onActivated(final World w, final BlockPos pos, final EntityPlayer player, final EnumHand hand, @Nullable final ItemStack heldItem, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (heldItem != null && heldItem.func_77973_b() == Items.field_151033_d) {
            this.startFuse(w, pos, (EntityLivingBase)player);
            w.func_175698_g(pos);
            heldItem.func_77972_a(1, (EntityLivingBase)player);
            return true;
        }
        return super.onActivated(w, pos, player, hand, heldItem, side, hitX, hitY, hitZ);
    }
    
    public void startFuse(final World w, final BlockPos pos, final EntityLivingBase igniter) {
        if (!w.field_72995_K) {
            final EntityTinyTNTPrimed primedTinyTNTEntity = new EntityTinyTNTPrimed(w, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f, igniter);
            w.func_72838_d((Entity)primedTinyTNTEntity);
            w.func_184148_a((EntityPlayer)null, primedTinyTNTEntity.field_70165_t, primedTinyTNTEntity.field_70163_u, primedTinyTNTEntity.field_70161_v, SoundEvents.field_187904_gd, SoundCategory.BLOCKS, 1.0f, 1.0f);
        }
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (world.func_175687_A(pos) > 0) {
            this.startFuse(world, pos, null);
            world.func_175698_g(pos);
        }
    }
    
    public void func_176213_c(final World w, final BlockPos pos, final IBlockState state) {
        super.func_176213_c(w, pos, state);
        if (w.func_175687_A(pos) > 0) {
            this.startFuse(w, pos, null);
            w.func_175698_g(pos);
        }
    }
    
    public void func_176199_a(final World w, final BlockPos pos, final Entity entity) {
        if (entity instanceof EntityArrow && !w.field_72995_K) {
            final EntityArrow entityarrow = (EntityArrow)entity;
            if (entityarrow.func_70027_ad()) {
                this.startFuse(w, pos, (entityarrow.field_70250_c instanceof EntityLivingBase) ? entityarrow.field_70250_c : null);
                w.func_175698_g(pos);
            }
        }
    }
    
    public boolean func_149659_a(final Explosion exp) {
        return false;
    }
    
    public void onBlockExploded(final World w, final BlockPos pos, final Explosion exp) {
        super.onBlockExploded(w, pos, exp);
        if (!w.field_72995_K) {
            final EntityTinyTNTPrimed primedTinyTNTEntity = new EntityTinyTNTPrimed(w, pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f, exp.func_94613_c());
            primedTinyTNTEntity.func_184534_a(w.field_73012_v.nextInt(primedTinyTNTEntity.func_184536_l() / 4) + primedTinyTNTEntity.func_184536_l() / 8);
            w.func_72838_d((Entity)primedTinyTNTEntity);
        }
    }
    
    @Override
    public Iterable<AxisAlignedBB> getSelectedBoundingBoxesFromPool(final World w, final BlockPos pos, final Entity thePlayer, final boolean b) {
        return Collections.singletonList(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.5, 0.75));
    }
    
    @Override
    public void addCollidingBlockToList(final World w, final BlockPos pos, final AxisAlignedBB bb, final List<AxisAlignedBB> out, final Entity e) {
        out.add(new AxisAlignedBB(0.25, 0.0, 0.25, 0.75, 0.5, 0.75));
    }
}

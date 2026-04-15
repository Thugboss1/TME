// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.backend.model.Textures;
import net.minecraft.item.EnumAction;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import net.minecraft.block.IGrowable;
import net.minecraftforge.common.IPlantable;
import net.minecraft.block.BlockSapling;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockFarmland;
import net.minecraft.init.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.monster.EntityEnderman;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.ActionResult;
import net.minecraft.block.material.Material;
import com.rwtema.extrautils2.utils.helpers.PlayerHelper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.backend.XUItemFlat;

public class ItemWateringCan extends XUItemFlat
{
    public ItemWateringCan() {
        this.func_77656_e(1000);
        this.func_77625_d(1);
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        subItems.add(new ItemStack(itemIn, 1, 0));
        subItems.add(new ItemStack(itemIn, 1, this.func_77612_l()));
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    @Override
    public EnumActionResult onItemUseBase(final ItemStack stack, final EntityPlayer playerIn, final World worldIn, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (!worldIn.field_72995_K && !PlayerHelper.isPlayerReal(playerIn)) {
            int i = stack.func_77952_i();
            if (worldIn.func_180495_p(pos).func_185904_a() == Material.field_151586_h) {
                i -= 20;
                if (i < 0) {
                    i = 0;
                }
                stack.func_77964_b(i);
            }
            else if (i != stack.func_77958_k()) {
                this.waterLocation(worldIn, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, EnumFacing.DOWN, stack, playerIn, 1, 4.0);
                if (i < stack.func_77958_k()) {
                    stack.func_77964_b(Math.min(i + 20, stack.func_77958_k()));
                }
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    @Nonnull
    @Override
    public ActionResult<ItemStack> onItemRightClickBase(@Nonnull final ItemStack itemStackIn, final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        if (!worldIn.field_72995_K && !PlayerHelper.isPlayerReal(playerIn)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        final RayTraceResult movingobjectposition = this.func_77621_a(worldIn, playerIn, true);
        if (movingobjectposition == null) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        if (movingobjectposition.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = movingobjectposition.func_178782_a();
            if (worldIn.func_180495_p(pos).func_185904_a() == Material.field_151586_h) {
                playerIn.func_184598_c(hand);
                return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
            }
        }
        if (itemStackIn.func_77952_i() == this.getMaxDamage(itemStackIn) && !playerIn.field_71075_bZ.field_75098_d) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)itemStackIn);
        }
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)itemStackIn);
    }
    
    public boolean shouldCauseReequipAnimation(final ItemStack oldStack, @Nonnull final ItemStack newStack, final boolean slotChanged) {
        return oldStack.func_77973_b() != newStack.func_77973_b();
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase entity, final int count) {
        if (!(entity instanceof EntityPlayer)) {
            entity.func_184597_cx();
            return;
        }
        int i = stack.func_77952_i();
        final World worldObj = entity.field_70170_p;
        final EntityPlayer player = (EntityPlayer)entity;
        final RayTraceResult movingobjectposition = this.func_77621_a(worldObj, player, true);
        if (movingobjectposition == null) {
            return;
        }
        if (movingobjectposition.field_72313_a == RayTraceResult.Type.BLOCK) {
            final BlockPos pos = movingobjectposition.func_178782_a();
            if (worldObj.func_180495_p(pos).func_185904_a() == Material.field_151586_h) {
                if (!worldObj.field_72995_K && !player.field_71075_bZ.field_75098_d) {
                    i -= 5;
                    if (i < 0) {
                        i = 0;
                    }
                    stack.func_77964_b(i - 1);
                }
                return;
            }
        }
        if (i == stack.func_77958_k()) {
            player.func_184597_cx();
            return;
        }
        this.waterLocation(worldObj, movingobjectposition.field_72307_f.field_72450_a, movingobjectposition.field_72307_f.field_72448_b, movingobjectposition.field_72307_f.field_72449_c, movingobjectposition.field_178784_b, stack, player, player.field_71075_bZ.field_75098_d ? 3 : 1, 1.0 / (player.field_71075_bZ.field_75098_d ? 3 : 1));
        if (!player.field_71075_bZ.field_75098_d && i < stack.func_77958_k()) {
            stack.func_77964_b(i + 1);
        }
    }
    
    private void waterLocation(final World worldObj, final double hitX, final double hitY, final double hitZ, final EnumFacing side, final ItemStack stack, final EntityPlayer play, final int range, final double timer_modifier) {
        final List<EntityEnderman> enderman = worldObj.func_72872_a((Class)EntityEnderman.class, new AxisAlignedBB(hitX - range, hitY - range, hitZ - range, hitX + range, hitY + 6.0, hitZ + range));
        for (final EntityEnderman anEnderman : enderman) {
            anEnderman.func_70097_a(DamageSource.field_76369_e, 1.0f);
        }
        final boolean cheat = false;
        if (worldObj.field_72995_K) {
            final double dx = side.func_82601_c();
            final double dy = side.func_96559_d();
            final double dz = side.func_82599_e();
            final double x2 = hitX + dx * 0.1;
            final double y2 = hitY + dy * 0.1;
            final double z2 = hitZ + dz * 0.1;
            for (int i = 0; i < 4 * range; ++i) {
                worldObj.func_175688_a(EnumParticleTypes.WATER_SPLASH, x2 + worldObj.field_73012_v.nextGaussian() * 0.6 * range, y2, z2 + worldObj.field_73012_v.nextGaussian() * 0.6 * range, 0.0, 0.0, 0.0, new int[0]);
            }
        }
        else {
            final List<Entity> ents = worldObj.func_72872_a((Class)Entity.class, new AxisAlignedBB(hitX - range, hitY - range, hitZ - range, hitX + range, hitY + range + 6.0, hitZ + range));
            for (final Entity ent : ents) {
                if (ent.func_70027_ad()) {
                    float p = 0.01f;
                    if (ent instanceof EntityPlayer) {
                        p = 0.333f;
                    }
                    ent.func_70066_B();
                    if (worldObj.field_73012_v.nextDouble() < p) {
                        if (stack.func_77952_i() < 3) {
                            stack.func_77964_b(1);
                        }
                        if (play != null) {
                            play.func_184597_cx();
                        }
                        return;
                    }
                    continue;
                }
            }
            final int blockX = (int)Math.floor(hitX);
            final int blockY = (int)Math.floor(hitY);
            final int blockZ = (int)Math.floor(hitZ);
            for (int x3 = blockX - range; x3 <= blockX + range; ++x3) {
                for (int y3 = blockY - range; y3 <= blockY + range; ++y3) {
                    for (int z3 = blockZ - range; z3 <= blockZ + range; ++z3) {
                        final BlockPos pos = new BlockPos(x3, y3, z3);
                        final IBlockState state = worldObj.func_180495_p(pos);
                        final Block id = state.func_177230_c();
                        if (!worldObj.func_175623_d(pos)) {
                            if (id == Blocks.field_150480_ab) {
                                worldObj.func_175698_g(pos);
                            }
                            int timer = -1;
                            if (id == Blocks.field_150458_ak) {
                                worldObj.func_180501_a(pos, id.func_176223_P().func_177226_a((IProperty)BlockFarmland.field_176531_a, (Comparable)7), 2);
                            }
                            else if (id == Blocks.field_150349_c) {
                                timer = 20;
                                if (!cheat && worldObj.field_73012_v.nextInt(4500) == 0 && worldObj.func_175623_d(pos.func_177984_a())) {}
                            }
                            else if (id == Blocks.field_150391_bh) {
                                timer = 20;
                            }
                            else if (id == Blocks.field_150464_aj) {
                                timer = 40;
                            }
                            else if (id instanceof BlockSapling) {
                                timer = 50;
                            }
                            else if (id instanceof IPlantable || id instanceof IGrowable) {
                                timer = 40;
                            }
                            else if (state.func_185904_a() == Material.field_151577_b || state.func_185904_a() == Material.field_151578_c) {
                                timer = 20;
                            }
                            timer *= (int)timer_modifier;
                            if (timer > 0 && id.func_149653_t()) {
                                worldObj.func_175684_a(pos, id, worldObj.field_73012_v.nextInt(timer));
                            }
                        }
                    }
                }
            }
        }
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.NONE;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerTextures() {
        Textures.register("watering_can");
    }
    
    @Override
    public int getMaxMetadata() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public String getTexture(@Nullable final ItemStack itemStack, final int renderPass) {
        return "watering_can";
    }
}

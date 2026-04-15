// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item;

import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import net.minecraft.stats.StatList;
import com.meteor.extrabotany.common.entity.EntityFlyingBoat;
import net.minecraft.init.Blocks;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import com.meteor.extrabotany.common.lib.LibItemsName;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.MinecraftForge;

public class ItemFlyingBoat extends ItemMod
{
    final int types = 3;
    
    public ItemFlyingBoat() {
        super("flyingboat");
        this.func_77627_a(true);
        MinecraftForge.EVENT_BUS.register((Object)this);
    }
    
    @Nonnull
    public String func_77667_c(final ItemStack par1ItemStack) {
        return "item." + LibItemsName.FLYING_BOAT_NAMES[Math.min(2, par1ItemStack.func_77952_i())];
    }
    
    public void func_150895_a(@Nonnull final CreativeTabs tab, @Nonnull final NonNullList<ItemStack> stacks) {
        if (this.func_194125_a(tab)) {
            for (int i = 0; i < 3; ++i) {
                stacks.add((Object)new ItemStack((Item)this, 1, i));
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        for (int i = 0; i < LibItemsName.FLYING_BOAT_NAMES.length; ++i) {
            if (!"UNUSED".equals(LibItemsName.FLYING_BOAT_NAMES[i])) {
                ModelLoader.setCustomModelResourceLocation((Item)this, i, new ModelResourceLocation("extrabotany:" + LibItemsName.FLYING_BOAT_NAMES[i], "inventory"));
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack itemstack = playerIn.func_184586_b(handIn);
        final float f = 1.0f;
        final float f2 = playerIn.field_70127_C + (playerIn.field_70125_A - playerIn.field_70127_C) * 1.0f;
        final float f3 = playerIn.field_70126_B + (playerIn.field_70177_z - playerIn.field_70126_B) * 1.0f;
        final double d0 = playerIn.field_70169_q + (playerIn.field_70165_t - playerIn.field_70169_q) * 1.0;
        final double d2 = playerIn.field_70167_r + (playerIn.field_70163_u - playerIn.field_70167_r) * 1.0 + playerIn.func_70047_e();
        final double d3 = playerIn.field_70166_s + (playerIn.field_70161_v - playerIn.field_70166_s) * 1.0;
        final Vec3d vec3d = new Vec3d(d0, d2, d3);
        final float f4 = MathHelper.func_76134_b(-f3 * 0.017453292f - 3.1415927f);
        final float f5 = MathHelper.func_76126_a(-f3 * 0.017453292f - 3.1415927f);
        final float f6 = -MathHelper.func_76134_b(-f2 * 0.017453292f);
        final float f7 = MathHelper.func_76126_a(-f2 * 0.017453292f);
        final float f8 = f5 * f6;
        final float f9 = f4 * f6;
        final double d4 = 5.0;
        final Vec3d vec3d2 = vec3d.func_72441_c(f8 * 5.0, f7 * 5.0, f9 * 5.0);
        final RayTraceResult raytraceresult = worldIn.func_72901_a(vec3d, vec3d2, true);
        if (raytraceresult == null) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
        }
        final Vec3d vec3d3 = playerIn.func_70676_i(1.0f);
        boolean flag = false;
        final List<Entity> list = worldIn.func_72839_b((Entity)playerIn, playerIn.func_174813_aQ().func_72321_a(vec3d3.field_72450_a * 5.0, vec3d3.field_72448_b * 5.0, vec3d3.field_72449_c * 5.0).func_186662_g(1.0));
        for (int i = 0; i < list.size(); ++i) {
            final Entity entity = list.get(i);
            if (entity.func_70067_L()) {
                final AxisAlignedBB axisalignedbb = entity.func_174813_aQ().func_186662_g((double)entity.func_70111_Y());
                if (axisalignedbb.func_72318_a(vec3d)) {
                    flag = true;
                }
            }
        }
        if (flag) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
        }
        if (raytraceresult.field_72313_a != RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
        }
        final Block block = worldIn.func_180495_p(raytraceresult.func_178782_a()).func_177230_c();
        final boolean flag2 = block == Blocks.field_150355_j || block == Blocks.field_150358_i;
        final EntityFlyingBoat entityboat = new EntityFlyingBoat(worldIn, raytraceresult.field_72307_f.field_72450_a, flag2 ? (raytraceresult.field_72307_f.field_72448_b - 0.12) : raytraceresult.field_72307_f.field_72448_b, raytraceresult.field_72307_f.field_72449_c);
        entityboat.field_70177_z = playerIn.field_70177_z;
        entityboat.setRaftType(EntityFlyingBoat.Type.byId(this.getMetadata(itemstack)));
        if (!worldIn.func_184144_a((Entity)entityboat, entityboat.func_174813_aQ().func_186662_g(-0.1)).isEmpty()) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.FAIL, (Object)itemstack);
        }
        if (!worldIn.field_72995_K) {
            worldIn.func_72838_d((Entity)entityboat);
        }
        if (!playerIn.field_71075_bZ.field_75098_d) {
            itemstack.func_190918_g(1);
        }
        playerIn.func_71029_a(StatList.func_188057_b((Item)this));
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
    }
}

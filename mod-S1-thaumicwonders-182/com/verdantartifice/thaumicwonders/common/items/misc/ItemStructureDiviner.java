// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.items.misc;

import net.minecraft.item.EnumRarity;
import net.minecraft.util.EnumActionResult;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLivingBase;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.util.ResourceLocation;
import com.verdantartifice.thaumicwonders.common.items.base.ItemTW;

public class ItemStructureDiviner extends ItemTW
{
    public ItemStructureDiviner() {
        super("structure_diviner");
        this.func_77625_d(1);
        this.setNoRepair();
        this.func_185043_a(new ResourceLocation("angle"), (IItemPropertyGetter)new IItemPropertyGetter() {
            @SideOnly(Side.CLIENT)
            double rotation;
            @SideOnly(Side.CLIENT)
            double rota;
            @SideOnly(Side.CLIENT)
            long lastUpdateTick;
            
            @SideOnly(Side.CLIENT)
            public float func_185085_a(final ItemStack stack, @Nullable World worldIn, @Nullable final EntityLivingBase entityIn) {
                if (entityIn == null && !stack.func_82839_y()) {
                    return 0.0f;
                }
                final boolean held = entityIn != null;
                final Entity entity = (Entity)(held ? entityIn : stack.func_82836_z());
                if (worldIn == null) {
                    worldIn = entity.func_130014_f_();
                }
                final BlockPos targetPoint = this.getTargetPoint(stack);
                double angle;
                if (targetPoint != null) {
                    double entityYaw = held ? entity.field_70177_z : this.getFrameRotation(stack.func_82836_z());
                    entityYaw = MathHelper.func_191273_b(entityYaw / 360.0, 1.0);
                    angle = 0.5 - (entityYaw - 0.25 - this.getTargetPointToAngle(targetPoint, entity));
                }
                else {
                    angle = Math.random();
                }
                if (held) {
                    angle = this.wobble(worldIn, angle);
                }
                return MathHelper.func_188207_b((float)angle, 1.0f);
            }
            
            @SideOnly(Side.CLIENT)
            private double wobble(final World worldIn, final double angle) {
                if (worldIn.func_82737_E() != this.lastUpdateTick) {
                    this.lastUpdateTick = worldIn.func_82737_E();
                    double d0 = angle - this.rotation;
                    d0 = MathHelper.func_191273_b(d0 + 0.5, 1.0) - 0.5;
                    this.rota += d0 * 0.1;
                    this.rota *= 0.8;
                    this.rotation = MathHelper.func_191273_b(this.rotation + this.rota, 1.0);
                }
                return this.rotation;
            }
            
            @SideOnly(Side.CLIENT)
            private double getFrameRotation(final EntityItemFrame frame) {
                return MathHelper.func_188209_b(180 + frame.field_174860_b.func_176736_b() * 90);
            }
            
            @SideOnly(Side.CLIENT)
            @Nullable
            private BlockPos getTargetPoint(final ItemStack stack) {
                if (stack != null && !stack.func_190926_b() && stack.func_77942_o() && stack.func_77978_p().func_74764_b("targetPoint")) {
                    return BlockPos.func_177969_a(stack.func_77978_p().func_74763_f("targetPoint"));
                }
                return null;
            }
            
            @SideOnly(Side.CLIENT)
            private double getTargetPointToAngle(@Nonnull final BlockPos targetPoint, @Nonnull final Entity entity) {
                return Math.atan2(targetPoint.func_177952_p() - entity.field_70161_v, targetPoint.func_177958_n() - entity.field_70165_t) / 6.283185307179586;
            }
        });
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        playerIn.openGui((Object)ThaumicWonders.INSTANCE, 5, worldIn, 0, 0, 0);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(handIn));
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
}

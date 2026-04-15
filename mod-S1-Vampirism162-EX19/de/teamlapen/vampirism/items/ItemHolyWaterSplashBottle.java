// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.items;

import javax.annotation.Nonnull;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.Item;
import net.minecraft.stats.StatList;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.Iterator;
import java.util.List;
import net.minecraft.util.math.AxisAlignedBB;
import de.teamlapen.vampirism.api.items.IItemWithTier;
import net.minecraft.potion.PotionUtils;
import net.minecraft.init.PotionTypes;
import net.minecraft.util.math.BlockPos;
import de.teamlapen.vampirism.entity.DamageHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.entity.EntityThrowableItem;

public class ItemHolyWaterSplashBottle extends ItemHolyWaterBottle implements EntityThrowableItem.IVampirismThrowableItem
{
    public static final String regName = "holy_water_splash_bottle";
    
    public ItemHolyWaterSplashBottle(final String regName) {
        super(regName);
    }
    
    @Override
    public void onImpact(final EntityThrowableItem entity, final ItemStack stack, final RayTraceResult result, final boolean remote) {
        final IItemWithTier.TIER tier = this.getTier(stack);
        if (!remote) {
            final AxisAlignedBB axisalignedbb = entity.func_174813_aQ().func_72314_b(4.0, 2.0, 4.0);
            final List<EntityLivingBase> list1 = entity.func_130014_f_().func_72872_a((Class)EntityLivingBase.class, axisalignedbb);
            final EntityLivingBase thrower = entity.func_85052_h();
            if (!list1.isEmpty()) {
                for (final EntityLivingBase entitylivingbase : list1) {
                    DamageHandler.affectEntityHolyWaterSplash(entitylivingbase, this.getStrength(tier), entity.func_70068_e((Entity)entitylivingbase), result.field_72308_g != null, thrower);
                }
            }
            entity.func_130014_f_().func_175718_b(2002, new BlockPos((Entity)entity), PotionUtils.func_185183_a(PotionTypes.field_185231_c));
        }
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand handIn) {
        final ItemStack stack = playerIn.func_184586_b(handIn);
        worldIn.func_184148_a((EntityPlayer)null, playerIn.field_70165_t, playerIn.field_70163_u, playerIn.field_70161_v, SoundEvents.field_187827_fP, SoundCategory.NEUTRAL, 0.5f, 0.4f / (ItemHolyWaterSplashBottle.field_77697_d.nextFloat() * 0.4f + 0.8f));
        if (!worldIn.field_72995_K) {
            final EntityThrowableItem entityThrowable = new EntityThrowableItem(worldIn, (EntityLivingBase)playerIn);
            final ItemStack throwStack = stack.func_77946_l();
            throwStack.func_190920_e(1);
            entityThrowable.setItem(throwStack);
            entityThrowable.func_184538_a((Entity)playerIn, playerIn.field_70125_A, playerIn.field_70177_z, -20.0f, 0.5f, 1.0f);
            worldIn.func_72838_d((Entity)entityThrowable);
        }
        playerIn.func_71029_a(StatList.func_188057_b((Item)this));
        if (!playerIn.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
    }
}

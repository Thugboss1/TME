// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.entity.Entity;
import vazkii.botania.common.entity.EntityVineBall;
import vazkii.botania.common.core.helper.PlayerHelper;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.function.Predicate;

public class ItemSlingshot extends ItemMod
{
    private static final Predicate<ItemStack> AMMO_FUNC;
    
    public ItemSlingshot() {
        super("slingshot");
        this.func_77625_d(1);
    }
    
    public void func_77615_a(final ItemStack par1ItemStack, final World world, final EntityLivingBase living, final int par4) {
        final int j = this.func_77626_a(par1ItemStack) - par4;
        if (!world.field_72995_K && (!(living instanceof EntityPlayer) || ((EntityPlayer)living).field_71075_bZ.field_75098_d || PlayerHelper.hasAmmo((EntityPlayer)living, ItemSlingshot.AMMO_FUNC))) {
            float f = j / 20.0f;
            f = (f * f + f * 2.0f) / 3.0f;
            if (f < 1.0f) {
                return;
            }
            if (living instanceof EntityPlayer && !((EntityPlayer)living).field_71075_bZ.field_75098_d) {
                PlayerHelper.consumeAmmo((EntityPlayer)living, ItemSlingshot.AMMO_FUNC);
            }
            final EntityVineBall ball = new EntityVineBall(living, false);
            ball.func_184538_a((Entity)living, living.field_70125_A, living.field_70177_z, 0.0f, 1.5f, 1.0f);
            final EntityVineBall entityVineBall = ball;
            entityVineBall.field_70159_w *= 1.6;
            final EntityVineBall entityVineBall2 = ball;
            entityVineBall2.field_70181_x *= 1.6;
            final EntityVineBall entityVineBall3 = ball;
            entityVineBall3.field_70179_y *= 1.6;
            world.func_72838_d((Entity)ball);
            world.func_184148_a((EntityPlayer)null, living.field_70165_t, living.field_70163_u, living.field_70161_v, SoundEvents.field_187737_v, SoundCategory.NEUTRAL, 0.5f, 0.4f / (ItemSlingshot.field_77697_d.nextFloat() * 0.4f + 0.8f));
        }
    }
    
    public int func_77626_a(final ItemStack par1ItemStack) {
        return 72000;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack par1ItemStack) {
        return EnumAction.BOW;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.field_71075_bZ.field_75098_d || PlayerHelper.hasAmmo(player, ItemSlingshot.AMMO_FUNC)) {
            player.func_184598_c(hand);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    static {
        AMMO_FUNC = (s -> s != null && s.func_77973_b() == ModItems.vineBall);
    }
}

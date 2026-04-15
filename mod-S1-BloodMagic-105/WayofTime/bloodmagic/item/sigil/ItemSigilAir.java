// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.sigil;

import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import WayofTime.bloodmagic.core.data.SoulTicket;
import WayofTime.bloodmagic.util.helper.NetworkHelper;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import WayofTime.bloodmagic.core.RegistrarBloodMagic;
import net.minecraft.util.EnumActionResult;
import WayofTime.bloodmagic.util.helper.PlayerHelper;
import WayofTime.bloodmagic.iface.ISigil;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import WayofTime.bloodmagic.iface.ISentientSwordEffectProvider;

public class ItemSigilAir extends ItemSigilBase implements ISentientSwordEffectProvider
{
    public ItemSigilAir() {
        super("air", 50);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        ItemStack stack = player.func_184586_b(hand);
        if (stack.func_77973_b() instanceof ISigil.Holding) {
            stack = ((ISigil.Holding)stack.func_77973_b()).getHeldItem(stack, player);
        }
        if (PlayerHelper.isFakePlayer(player)) {
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.FAIL, (Object)stack);
        }
        final boolean unusable = this.isUnusable(stack);
        if (world.field_72995_K && !unusable) {
            final Vec3d vec = player.func_70040_Z();
            double wantedVelocity = 1.7;
            if (player.func_70644_a(RegistrarBloodMagic.BOOST)) {
                final int amplifier = player.func_70660_b(RegistrarBloodMagic.BOOST).func_76458_c();
                wantedVelocity += (1 + amplifier) * 0.35;
            }
            player.field_70159_w = vec.field_72450_a * wantedVelocity;
            player.field_70181_x = vec.field_72448_b * wantedVelocity;
            player.field_70179_y = vec.field_72449_c * wantedVelocity;
            world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187646_bt, SoundCategory.BLOCKS, 0.5f, 2.6f + (world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.8f);
        }
        if (!world.field_72995_K) {
            if (!player.field_71075_bZ.field_75098_d) {
                this.setUnusable(stack, !NetworkHelper.getSoulNetwork(this.getBinding(stack)).syphonAndDamage(player, SoulTicket.item(stack, world, (Entity)player, this.getLpUsed())).isSuccess());
            }
            if (!unusable) {
                player.field_70143_R = 0.0f;
            }
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @Override
    public boolean applyOnHitEffect(final EnumDemonWillType type, final ItemStack swordStack, final ItemStack providerStack, final EntityLivingBase attacker, final EntityLivingBase target) {
        target.func_70690_d(new PotionEffect(MobEffects.field_188424_y, 200, 0));
        return true;
    }
    
    @Override
    public boolean providesEffectForWill(final EnumDemonWillType type) {
        return false;
    }
}

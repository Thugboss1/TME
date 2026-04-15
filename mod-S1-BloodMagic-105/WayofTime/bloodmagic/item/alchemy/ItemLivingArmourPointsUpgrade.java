// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item.alchemy;

import WayofTime.bloodmagic.core.RegistrarBloodMagicItems;
import javax.annotation.Nonnull;
import java.util.Locale;
import WayofTime.bloodmagic.item.types.ISubItem;
import net.minecraft.item.EnumAction;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import com.google.common.collect.Iterables;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.MobEffects;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemLivingArmourPointsUpgrade extends Variant<UpgradeType>
{
    public ItemLivingArmourPointsUpgrade() {
        super(UpgradeType.class, "living_point_upgrade");
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect("tooltip.bloodmagic.livingArmourPointsUpgrade.desc", 200))));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World worldIn, final EntityPlayer playerIn, final EnumHand hand) {
        playerIn.func_184598_c(hand);
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)playerIn.func_184586_b(hand));
    }
    
    public ItemStack func_77654_b(final ItemStack stack, final World worldIn, final EntityLivingBase entityLiving) {
        if (!(entityLiving instanceof EntityPlayer)) {
            return super.func_77654_b(stack, worldIn, entityLiving);
        }
        final EntityPlayer player = (EntityPlayer)entityLiving;
        if (!player.field_71075_bZ.field_75098_d) {
            stack.func_190918_g(1);
        }
        if (!worldIn.field_72995_K) {
            player.func_70690_d(new PotionEffect(MobEffects.field_82731_v, 300, 5));
            player.func_70690_d(new PotionEffect(MobEffects.field_76436_u, 300, 5));
            player.func_70690_d(new PotionEffect(MobEffects.field_76428_l, 400, 1));
            if (LivingArmour.hasFullSet(player)) {
                final ItemStack chestStack = ((ItemStack[])Iterables.toArray(player.func_184193_aE(), (Class)ItemStack.class))[2];
                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                if (armour != null && armour.maxUpgradePoints < 200) {
                    armour.maxUpgradePoints = 200;
                    ((ItemLivingArmour)chestStack.func_77973_b()).setLivingArmour(chestStack, armour, true);
                    ItemLivingArmour.setLivingArmour(chestStack, armour);
                }
            }
        }
        return stack;
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    public EnumAction func_77661_b(final ItemStack stack) {
        return EnumAction.DRINK;
    }
    
    public enum UpgradeType implements ISubItem
    {
        DRAFT_ANGELUS;
        
        @Nonnull
        @Override
        public String getInternalName() {
            return this.name().toLowerCase(Locale.ROOT);
        }
        
        @Nonnull
        @Override
        public ItemStack getStack(final int count) {
            return new ItemStack(RegistrarBloodMagicItems.POINTS_UPGRADE, count, this.ordinal());
        }
    }
}

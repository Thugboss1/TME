// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item.relic;

import java.util.Locale;
import vazkii.botania.api.mana.ManaItemHandler;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import javax.annotation.Nonnull;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.mana.IManaUsingItem;

public class ItemInfiniteFruit extends ItemRelic implements IManaUsingItem
{
    public ItemInfiniteFruit() {
        super("infiniteFruit");
        this.func_185043_a(new ResourceLocation("botania", "boot"), (stack, worldIn, entityIn) -> isBoot(stack) ? 1.0f : 0.0f);
    }
    
    public int func_77626_a(final ItemStack stack) {
        return 32;
    }
    
    @Nonnull
    public EnumAction func_77661_b(final ItemStack stack) {
        return isBoot(stack) ? EnumAction.DRINK : EnumAction.EAT;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_71043_e(false) && this.isRightPlayer(player, stack)) {
            player.func_184598_c(hand);
            return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public void onUsingTick(final ItemStack stack, final EntityLivingBase living, final int count) {
        super.onUsingTick(stack, living, count);
        if (!(living instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)living;
        if (ManaItemHandler.requestManaExact(stack, player, 500, true)) {
            if (count % 5 == 0) {
                player.func_71024_bL().func_75122_a(1, 1.0f);
            }
            if (count == 5 && player.func_71043_e(false)) {
                player.field_184628_bn = 20;
            }
        }
    }
    
    private static boolean isBoot(final ItemStack par1ItemStack) {
        final String name = par1ItemStack.func_82833_r().toLowerCase(Locale.ROOT).trim();
        return name.equals("das boot");
    }
    
    @Override
    public boolean usesMana(final ItemStack stack) {
        return true;
    }
    
    @Override
    public ResourceLocation getAdvancement() {
        return new ResourceLocation("botania", "challenge/infinite_fruit");
    }
}

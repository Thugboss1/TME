// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.item;

import net.minecraft.inventory.IInventory;
import net.minecraft.item.Item;
import vazkii.botania.client.core.handler.ModelHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;

public class ItemTemperanceStone extends ItemMod
{
    public ItemTemperanceStone() {
        super("temperanceStone");
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, @Nonnull final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final int dmg = stack.func_77952_i();
        stack.func_77964_b(~dmg & 0x1);
        world.func_184148_a((EntityPlayer)null, player.field_70165_t, player.field_70163_u, player.field_70161_v, SoundEvents.field_187604_bf, SoundCategory.NEUTRAL, 0.3f, 0.1f);
        return (ActionResult<ItemStack>)ActionResult.newResult(EnumActionResult.SUCCESS, (Object)stack);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack par1ItemStack, final World world, final List<String> stacks, final ITooltipFlag flags) {
        if (par1ItemStack.func_77952_i() == 1) {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.active", new Object[0]), stacks);
        }
        else {
            this.addStringToTooltip(I18n.func_135052_a("botaniamisc.inactive", new Object[0]), stacks);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerModels() {
        ModelHandler.registerItemAppendMeta(this, 2, "temperanceStone");
    }
    
    private void addStringToTooltip(final String s, final List<String> tooltip) {
        tooltip.add(s.replaceAll("&", "§"));
    }
    
    public static boolean hasTemperanceActive(final EntityPlayer player) {
        final IInventory inv = (IInventory)player.field_71071_by;
        for (int i = 0; i < inv.func_70302_i_(); ++i) {
            final ItemStack stack = inv.func_70301_a(i);
            if (!stack.func_190926_b() && stack.func_77973_b() == ModItems.temperanceStone && stack.func_77952_i() == 1) {
                return true;
            }
        }
        return false;
    }
}

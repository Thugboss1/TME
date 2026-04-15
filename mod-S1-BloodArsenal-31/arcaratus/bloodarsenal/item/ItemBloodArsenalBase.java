// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import net.minecraft.item.EnumRarity;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import arcaratus.bloodarsenal.item.types.EnumBaseTypes;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemBloodArsenalBase extends ItemEnum<EnumBaseTypes> implements IVariantProvider
{
    public ItemBloodArsenalBase(final String name) {
        super((Class)EnumBaseTypes.class, "");
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70005_c_().equals("Arcaratus") && ItemStack.func_179545_c(stack, EnumBaseTypes.BLOOD_INFUSED_STICK.getStack()) && stack.func_190916_E() == 1) {
            stack.func_77982_d(new NBTTagCompound());
            stack.func_151001_c(TextHelper.getFormattedText("&r&cThe Living Stick"));
            stack.func_77978_p().func_74757_a("living", true);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (ItemStack.func_179545_c(stack, EnumBaseTypes.GLASS_SHARD.getStack())) {
            if (Keyboard.isKeyDown(42)) {
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.glass_shard.info", new Object[0]));
            }
            else {
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.hold_shift", new Object[0]));
            }
        }
        else if (ItemStack.func_179545_c(stack, EnumBaseTypes.REAGENT_LIGHTNING.getStack())) {
            if (Keyboard.isKeyDown(42)) {
                for (int i = 0; i < 8; ++i) {
                    tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.reagent_lightning.info" + i, new Object[0]));
                }
            }
            else {
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.hold_shift", new Object[0]));
            }
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        for (int i = 0; i < EnumBaseTypes.values().length; ++i) {
            variants.put(i, (Object)("type=" + EnumBaseTypes.values()[i].getInternalName()));
        }
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        if (ItemStack.func_179545_c(stack, EnumBaseTypes.BLOOD_INFUSED_GLOWSTONE_DUST.getStack()) || ItemStack.func_179545_c(stack, EnumBaseTypes.BLOOD_INFUSED_IRON_INGOT.getStack())) {
            return EnumRarity.UNCOMMON;
        }
        if (ItemStack.func_179545_c(stack, EnumBaseTypes.REAGENT_DIVINITY.getStack())) {
            return EnumRarity.EPIC;
        }
        return super.func_77613_e(stack);
    }
}

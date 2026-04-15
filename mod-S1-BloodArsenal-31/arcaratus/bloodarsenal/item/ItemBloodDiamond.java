// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import net.minecraft.item.EnumRarity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import WayofTime.bloodmagic.util.helper.TextHelper;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import arcaratus.bloodarsenal.item.types.EnumDiamondTypes;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemBloodDiamond extends ItemEnum.Variant<EnumDiamondTypes> implements IVariantProvider
{
    public ItemBloodDiamond(final String name) {
        super((Class)EnumDiamondTypes.class, "");
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (I18n.func_188566_a("tooltip.bloodarsenal.blood_diamond." + EnumDiamondTypes.values()[stack.func_77952_i()].getInternalName() + ".desc")) {
            tooltip.add(TextHelper.localizeEffect("tooltip.bloodarsenal.blood_diamond." + EnumDiamondTypes.values()[stack.func_77952_i()].getInternalName() + ".desc", new Object[0]));
        }
        super.func_77624_a(stack, world, (List)tooltip, flag);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
}

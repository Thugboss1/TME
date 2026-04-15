// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.item;

import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import arcaratus.bloodarsenal.BloodArsenal;
import WayofTime.bloodmagic.client.IVariantProvider;
import arcaratus.bloodarsenal.item.types.EnumGemTypes;
import WayofTime.bloodmagic.item.ItemEnum;

public class ItemGem extends ItemEnum.Variant<EnumGemTypes> implements IVariantProvider
{
    public ItemGem(final String name) {
        super((Class)EnumGemTypes.class, "");
        this.func_77655_b("bloodarsenal." + name);
        this.setRegistryName(name);
        this.func_77637_a(BloodArsenal.TAB_BLOOD_ARSENAL);
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
}

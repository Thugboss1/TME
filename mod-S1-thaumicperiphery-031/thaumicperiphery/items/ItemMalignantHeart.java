// 
// Decompiled by Procyon v0.6.0
// 

package thaumicperiphery.items;

import net.minecraft.entity.player.EntityPlayer;
import baubles.api.BaubleType;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import java.util.UUID;
import thaumcraft.api.items.IWarpingGear;

public class ItemMalignantHeart extends ItemAttributeBauble implements IWarpingGear
{
    protected static final UUID HEALTH_MODIFIER;
    protected static final UUID DAMAGE_MODIFIER;
    
    public ItemMalignantHeart() {
        super("malignant_heart");
        this.func_77625_d(1);
        this.func_77627_a(false);
        this.attributeMap.put((Object)SharedMonsterAttributes.field_111267_a.func_111108_a(), (Object)new AttributeModifier(ItemMalignantHeart.HEALTH_MODIFIER, "malignant heart health", -0.5, 1));
        this.attributeMap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemMalignantHeart.DAMAGE_MODIFIER, "malignant heart damage", 0.5, 1));
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.CHARM;
    }
    
    public int getWarp(final ItemStack stack, final EntityPlayer player) {
        return 1;
    }
    
    static {
        HEALTH_MODIFIER = UUID.fromString("772B1D0A-558D-11E8-9C2D-FA7AE01BBEBC");
        DAMAGE_MODIFIER = UUID.fromString("7DF9C8B6-558D-11E8-9C2D-FA7AE01BBEBC");
    }
}

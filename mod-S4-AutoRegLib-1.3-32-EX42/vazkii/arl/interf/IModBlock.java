// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.arl.interf;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import net.minecraft.block.properties.IProperty;

public interface IModBlock extends IVariantHolder, IVariantEnumHolder, IStateMapperProvider
{
    String getBareName();
    
    IProperty getVariantProp();
    
    IProperty[] getIgnoredProperties();
    
    EnumRarity getBlockRarity(final ItemStack p0);
    
    default boolean shouldDisplayVariant(final int variant) {
        return true;
    }
    
    default boolean useBlockstateForItem() {
        return true;
    }
    
    @SideOnly(Side.CLIENT)
    default IStateMapper getStateMapper() {
        return null;
    }
}

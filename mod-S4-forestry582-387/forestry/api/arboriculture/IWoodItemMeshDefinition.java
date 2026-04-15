// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.arboriculture;

import net.minecraft.util.ResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.ItemMeshDefinition;

@SideOnly(Side.CLIENT)
public interface IWoodItemMeshDefinition extends ItemMeshDefinition
{
    ResourceLocation getDefaultModelLocation(final ItemStack p0);
}

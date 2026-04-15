// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.state.IBlockState;
import forestry.api.core.ForestryAPI;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.NonNullList;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;

public interface IFarmLogic
{
    int getFertilizerConsumption();
    
    int getWaterConsumption(final float p0);
    
    boolean isAcceptedResource(final ItemStack p0);
    
    boolean isAcceptedGermling(final ItemStack p0);
    
    NonNullList<ItemStack> collect(final World p0, final IFarmHousing p1);
    
    boolean cultivate(final World p0, final IFarmHousing p1, final BlockPos p2, final FarmDirection p3, final int p4);
    
    Collection<ICrop> harvest(final World p0, final BlockPos p1, final FarmDirection p2, final int p3);
    
    default IFarmProperties getProperties() {
        return ForestryAPI.farmRegistry.createFakeInstance(this);
    }
    
    default boolean isManual() {
        return false;
    }
    
    @Deprecated
    default IFarmLogic setManual(final boolean manual) {
        return this;
    }
    
    @Deprecated
    default void addSoil(final ItemStack resource, final IBlockState soilState, final boolean hasMetaData) {
    }
    
    default String getUnlocalizedName() {
        return "";
    }
    
    String getName();
    
    @Deprecated
    @SideOnly(Side.CLIENT)
    default ResourceLocation getTextureMap() {
        return TextureMap.field_110575_b;
    }
    
    ItemStack getIconItemStack();
}

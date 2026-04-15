// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture.blocks;

import net.minecraft.block.BlockFence;
import net.minecraft.block.BlockFenceGate;
import forestry.api.arboriculture.IWoodType;
import net.minecraft.block.Block;
import java.util.Iterator;
import forestry.api.arboriculture.EnumVanillaWoodType;
import java.util.Map;
import com.google.common.collect.Maps;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.block.state.IBlockState;
import java.util.ArrayList;
import net.minecraft.block.properties.IProperty;
import java.util.List;
import javax.annotation.Nullable;
import forestry.arboriculture.IWoodTyped;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodStateMapper;
import net.minecraft.client.renderer.block.statemap.StateMapperBase;

@SideOnly(Side.CLIENT)
public class WoodTypeStateMapper extends StateMapperBase implements IWoodStateMapper
{
    private final IWoodTyped woodTyped;
    private final String blockPath;
    @Nullable
    private final PropertyWoodType<?> propertyWoodType;
    private final List<IProperty> propertiesToRemove;
    
    public WoodTypeStateMapper(final IWoodTyped woodTyped, @Nullable final PropertyWoodType<?> propertyWoodType) {
        this.propertiesToRemove = new ArrayList<IProperty>();
        this.woodTyped = woodTyped;
        this.blockPath = woodTyped.getBlockKind().toString();
        this.propertyWoodType = propertyWoodType;
    }
    
    public WoodTypeStateMapper(final IWoodTyped woodTyped, final String blockPath, @Nullable final PropertyWoodType<?> propertyWoodType) {
        this.propertiesToRemove = new ArrayList<IProperty>();
        this.woodTyped = woodTyped;
        this.blockPath = blockPath;
        this.propertyWoodType = propertyWoodType;
    }
    
    public WoodTypeStateMapper addPropertyToRemove(final IProperty property) {
        this.propertiesToRemove.add(property);
        return this;
    }
    
    public ModelResourceLocation getModelLocation(final IBlockState state) {
        return this.func_178132_a(state);
    }
    
    protected ModelResourceLocation func_178132_a(final IBlockState state) {
        Map<IProperty<?>, Comparable<?>> properties;
        if (this.propertyWoodType != null) {
            properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
            properties.remove(this.propertyWoodType);
        }
        else {
            properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
        }
        for (final IProperty property : this.propertiesToRemove) {
            properties.remove(property);
        }
        final Block block = state.func_177230_c();
        final int meta = block.func_176201_c(state);
        final IWoodType woodType = this.woodTyped.getWoodType(meta);
        if (woodType instanceof EnumVanillaWoodType) {
            return this.getVanillaModelResourceLocation(block, woodType, properties);
        }
        return this.getModelResourceLocation(woodType, properties, block.getRegistryName().func_110624_b());
    }
    
    public ModelResourceLocation getDefaultModelResourceLocation(final IBlockState state) {
        Map<IProperty<?>, Comparable<?>> properties;
        if (this.propertyWoodType != null) {
            properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
            properties.remove(this.propertyWoodType);
        }
        else {
            properties = Maps.newLinkedHashMap((Map)state.func_177228_b());
        }
        for (final IProperty property : this.propertiesToRemove) {
            properties.remove(property);
        }
        final String resourceLocation = "arboriculture/" + this.blockPath;
        final String propertyString = this.func_178131_a((Map)properties);
        return new ModelResourceLocation("forestry:" + resourceLocation, propertyString);
    }
    
    private ModelResourceLocation getModelResourceLocation(final IWoodType woodType, final Map<IProperty<?>, Comparable<?>> properties, final String modID) {
        final String resourceLocation = "arboriculture/" + this.blockPath + '/' + woodType;
        final String propertyString = this.func_178131_a((Map)properties);
        return new ModelResourceLocation(modID + ':' + resourceLocation, propertyString);
    }
    
    private ModelResourceLocation getVanillaModelResourceLocation(final Block block, final IWoodType woodType, final Map<IProperty<?>, Comparable<?>> properties) {
        String resourceLocation;
        if (woodType == EnumVanillaWoodType.OAK && (block instanceof BlockFenceGate || block instanceof BlockFence)) {
            resourceLocation = this.blockPath;
        }
        else {
            resourceLocation = woodType + "_" + this.blockPath;
        }
        final String propertyString = this.func_178131_a((Map)properties);
        return new ModelResourceLocation("minecraft:" + resourceLocation, propertyString);
    }
}

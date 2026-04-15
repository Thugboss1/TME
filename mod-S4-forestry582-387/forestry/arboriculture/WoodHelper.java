// 
// Decompiled by Procyon v0.6.0
// 

package forestry.arboriculture;

import net.minecraft.block.Block;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.arboriculture.IWoodItemMeshDefinition;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.util.ResourceLocation;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.core.utils.Translator;
import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.IWoodType;

public class WoodHelper
{
    public static String getDisplayName(final IWoodTyped wood, final IWoodType woodType) {
        final WoodBlockKind blockKind = wood.getBlockKind();
        String displayName;
        if (woodType instanceof EnumForestryWoodType) {
            final String customUnlocalizedName = "tile.for." + blockKind + "." + woodType + ".name";
            if (Translator.canTranslateToLocal(customUnlocalizedName)) {
                displayName = Translator.translateToLocal(customUnlocalizedName);
            }
            else {
                final String woodGrammar = Translator.translateToLocal("for." + blockKind + ".grammar");
                final String woodTypeName = Translator.translateToLocal("for.trees.woodType." + woodType);
                displayName = woodGrammar.replaceAll("%TYPE", woodTypeName);
            }
        }
        else {
            if (!(woodType instanceof EnumVanillaWoodType)) {
                throw new IllegalArgumentException("Unknown wood type: " + woodType);
            }
            displayName = TreeManager.woodAccess.getStack(woodType, blockKind, false).func_82833_r();
        }
        if (wood.isFireproof()) {
            displayName = Translator.translateToLocalFormatted("tile.for.fireproof", displayName);
        }
        return displayName;
    }
    
    public static ResourceLocation getDefaultResourceLocations(final IWoodTyped typed) {
        return new ResourceLocation("forestry", typed.getBlockKind().toString());
    }
    
    public static ResourceLocation[] getResourceLocations(final IWoodTyped typed) {
        final List<ResourceLocation> resourceLocations = new ArrayList<ResourceLocation>();
        final WoodBlockKind blockKind = typed.getBlockKind();
        for (final IWoodType woodType : typed.getWoodTypes()) {
            if (woodType instanceof EnumVanillaWoodType) {
                resourceLocations.add(new ResourceLocation("minecraft", woodType + "_" + blockKind));
            }
            else {
                resourceLocations.add(new ResourceLocation("forestry", blockKind + "/" + woodType));
            }
        }
        return resourceLocations.toArray(new ResourceLocation[resourceLocations.size()]);
    }
    
    @SideOnly(Side.CLIENT)
    public static class WoodMeshDefinition implements IWoodItemMeshDefinition
    {
        public final IWoodTyped wood;
        
        public WoodMeshDefinition(final IWoodTyped wood) {
            this.wood = wood;
        }
        
        public ModelResourceLocation func_178113_a(final ItemStack stack) {
            final int meta = stack.func_77960_j();
            final IWoodType woodType = this.wood.getWoodType(meta);
            final WoodBlockKind blockKind = this.wood.getBlockKind();
            if (woodType instanceof EnumVanillaWoodType) {
                return new ModelResourceLocation("minecraft:" + woodType + "_" + blockKind, "inventory");
            }
            String modID = "forestry";
            final Block block = Block.func_149634_a(stack.func_77973_b());
            if (block != null) {
                modID = block.getRegistryName().func_110624_b();
            }
            return new ModelResourceLocation(modID + ":" + blockKind + "/" + woodType, "inventory");
        }
        
        @Override
        public ResourceLocation getDefaultModelLocation(final ItemStack stack) {
            final WoodBlockKind blockKind = this.wood.getBlockKind();
            return new ResourceLocation("forestry:item/" + blockKind.toString());
        }
    }
}

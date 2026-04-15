// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.wood.planks;

import forestry.api.arboriculture.EnumVanillaWoodType;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.api.arboriculture.TreeManager;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureMap;
import binnie.core.util.I18N;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import forestry.api.arboriculture.IWoodType;

public enum VanillaPlanks implements IPlankType
{
    OAK(11833434, (IWoodType)EnumVanillaWoodType.OAK), 
    SPRUCE(8412726, (IWoodType)EnumVanillaWoodType.SPRUCE), 
    BIRCH(14139781, (IWoodType)EnumVanillaWoodType.BIRCH), 
    JUNGLE(11632732, (IWoodType)EnumVanillaWoodType.JUNGLE), 
    ACACIA(12215095, (IWoodType)EnumVanillaWoodType.ACACIA), 
    BIG_OAK(4599061, (IWoodType)EnumVanillaWoodType.DARK_OAK);
    
    private final IWoodType woodType;
    private final int color;
    @SideOnly(Side.CLIENT)
    private TextureAtlasSprite sprite;
    
    private VanillaPlanks(final int color, final IWoodType woodType) {
        this.color = color;
        this.woodType = woodType;
    }
    
    @Override
    public String getDesignMaterialName() {
        return I18N.localise("extratrees.block.planks.vanilla." + this.toString().toLowerCase());
    }
    
    @Override
    public String getDescription() {
        return I18N.localise("extratrees.block.planks.vanilla." + this.toString().toLowerCase() + ".desc");
    }
    
    @Override
    public String getPlankTextureName() {
        return "minecraft:blocks/planks_" + this.name().toLowerCase();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSprite() {
        return this.sprite;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites(final TextureMap map) {
        this.sprite = map.func_174942_a(new ResourceLocation(this.getPlankTextureName()));
    }
    
    @Override
    public int getColour() {
        return this.color;
    }
    
    @Override
    public ItemStack getStack() {
        return this.getStack(true);
    }
    
    @Override
    public IWoodType getWoodType() {
        return this.woodType;
    }
    
    @Override
    public ItemStack getStack(final boolean fireproof) {
        return TreeManager.woodAccess.getStack(this.woodType, WoodBlockKind.PLANKS, fireproof);
    }
}

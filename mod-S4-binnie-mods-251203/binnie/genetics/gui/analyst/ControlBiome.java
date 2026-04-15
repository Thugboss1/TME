// 
// Decompiled by Procyon v0.6.0
// 

package binnie.genetics.gui.analyst;

import net.minecraft.client.util.ITooltipFlag;
import binnie.core.gui.Tooltip;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import binnie.core.gui.renderer.RenderUtil;
import binnie.core.gui.geometry.Point;
import forestry.api.core.ForestryAPI;
import net.minecraftforge.common.BiomeDictionary;
import binnie.core.api.gui.IWidget;
import net.minecraft.world.biome.Biome;
import binnie.core.gui.ITooltip;
import binnie.core.gui.controls.core.Control;

public class ControlBiome extends Control implements ITooltip
{
    private final Biome biome;
    private String iconCategory;
    
    public ControlBiome(final IWidget parent, final int x, final int y, final int w, final int h, final Biome biome) {
        super(parent, x, y, w, h);
        this.iconCategory = "plains";
        this.biome = biome;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void onRenderBackground(final int guiWidth, final int guiHeight) {
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.MOUNTAIN) || BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.HILLS)) {
            this.iconCategory = "hills";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.SANDY)) {
            this.iconCategory = "desert";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.SNOWY)) {
            this.iconCategory = "snow";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.FOREST)) {
            this.iconCategory = "forest";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.SWAMP)) {
            this.iconCategory = "swamp";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.JUNGLE)) {
            this.iconCategory = "jungle";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.COLD) && BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.FOREST)) {
            this.iconCategory = "taiga";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.MUSHROOM)) {
            this.iconCategory = "mushroom";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.OCEAN)) {
            this.iconCategory = "ocean";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.NETHER)) {
            this.iconCategory = "nether";
        }
        if (BiomeDictionary.hasType(this.biome, BiomeDictionary.Type.END)) {
            this.iconCategory = "end";
        }
        final TextureAtlasSprite sprite = ForestryAPI.textureManager.getDefault("habitats/" + this.iconCategory);
        RenderUtil.drawGuiSprite(Point.ZERO, sprite);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void getTooltip(final Tooltip tooltip, final ITooltipFlag tooltipFlag) {
        tooltip.add(this.biome.func_185359_l().replaceAll("(\\p{Ll})(\\p{Lu})", "$1 $2"));
    }
}

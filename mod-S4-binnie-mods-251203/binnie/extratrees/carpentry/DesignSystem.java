// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.carpentry;

import binnie.extratrees.ExtraTrees;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.design.EnumPattern;
import binnie.design.api.IPattern;
import binnie.extratrees.items.ExtraTreeItems;
import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import binnie.extratrees.api.CarpentryManager;
import binnie.extratrees.wood.planks.ExtraTreePlanks;
import binnie.design.api.IDesignMaterial;
import binnie.design.api.DesignAPI;
import java.util.HashMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;
import binnie.design.api.IDesignSystem;

public enum DesignSystem implements IDesignSystem
{
    Wood, 
    Glass;
    
    private final Map<Integer, TextureAtlasSprite> primary;
    private final Map<Integer, TextureAtlasSprite> secondary;
    
    private DesignSystem() {
        this.primary = new HashMap<Integer, TextureAtlasSprite>();
        this.secondary = new HashMap<Integer, TextureAtlasSprite>();
        DesignAPI.manager.registerDesignSystem(this);
    }
    
    @Override
    public IDesignMaterial getDefaultMaterial() {
        switch (this) {
            case Glass: {
                return GlassType.get(0);
            }
            case Wood: {
                return ExtraTreePlanks.Fir;
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Override
    public IDesignMaterial getDefaultMaterial2() {
        switch (this) {
            case Glass: {
                return GlassType.get(1);
            }
            case Wood: {
                return ExtraTreePlanks.Whitebeam;
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Override
    public IDesignMaterial getMaterial(final int id) {
        switch (this) {
            case Glass: {
                return GlassType.get(id);
            }
            case Wood: {
                return CarpentryManager.carpentryInterface.getWoodMaterial(id);
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Override
    public int getMaterialIndex(final IDesignMaterial id) {
        switch (this) {
            case Glass: {
                return GlassType.getIndex(id);
            }
            case Wood: {
                return CarpentryManager.carpentryInterface.getCarpentryWoodIndex(id);
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    public String getTexturePath() {
        switch (this) {
            case Glass: {
                return "glass";
            }
            case Wood: {
                return "patterns";
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Nullable
    @Override
    public IDesignMaterial getMaterial(final ItemStack stack) {
        switch (this) {
            case Glass: {
                return GlassType.get(stack);
            }
            case Wood: {
                return CarpentryManager.carpentryInterface.getWoodMaterial(stack);
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Override
    public ItemStack getAdhesive() {
        switch (this) {
            case Glass: {
                return ExtraTreeItems.GLASS_FITTING.get(1);
            }
            case Wood: {
                return ExtraTreeItems.WOOD_WAX.get(1);
            }
            default: {
                throw new IllegalStateException("Unknown design system: " + this);
            }
        }
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getPrimarySprite(final IPattern pattern) {
        if (pattern instanceof EnumPattern) {
            return this.primary.get(((EnumPattern)pattern).ordinal());
        }
        return null;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSecondarySprite(final IPattern pattern) {
        if (pattern instanceof EnumPattern) {
            return this.secondary.get(((EnumPattern)pattern).ordinal());
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        for (final EnumPattern pattern : EnumPattern.values()) {
            final ResourceLocation primaryLocation = new ResourceLocation(this.getModId(), "blocks/" + this.getTexturePath() + '/' + pattern.toString().toLowerCase() + ".0");
            final ResourceLocation secondaryLocation = new ResourceLocation(this.getModId(), "blocks/" + this.getTexturePath() + '/' + pattern.toString().toLowerCase() + ".1");
            this.primary.put(pattern.ordinal(), textureMap.func_174942_a(primaryLocation));
            this.secondary.put(pattern.ordinal(), textureMap.func_174942_a(secondaryLocation));
        }
    }
    
    public String getModId() {
        return ExtraTrees.instance.getModId();
    }
}

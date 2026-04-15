// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.ceramic;

import net.minecraft.block.Block;
import net.minecraft.item.Item;
import binnie.botany.modules.ModuleCeramic;
import binnie.botany.items.CeramicItems;
import net.minecraft.item.ItemStack;
import binnie.botany.Botany;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.util.ResourceLocation;
import binnie.design.EnumPattern;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nullable;
import binnie.design.api.IPattern;
import binnie.botany.api.genetics.EnumFlowerColor;
import binnie.design.api.IDesignMaterial;
import binnie.design.api.DesignAPI;
import java.util.HashMap;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.Map;
import binnie.design.api.IDesignSystem;

public class CeramicDesignSystem implements IDesignSystem
{
    public static final CeramicDesignSystem instance;
    private final Map<Integer, TextureAtlasSprite> primary;
    private final Map<Integer, TextureAtlasSprite> secondary;
    
    CeramicDesignSystem() {
        this.primary = new HashMap<Integer, TextureAtlasSprite>();
        this.secondary = new HashMap<Integer, TextureAtlasSprite>();
        DesignAPI.manager.registerDesignSystem(this);
    }
    
    @Override
    public IDesignMaterial getDefaultMaterial() {
        return CeramicColor.get(EnumFlowerColor.White);
    }
    
    @Override
    public IDesignMaterial getDefaultMaterial2() {
        return CeramicColor.get(EnumFlowerColor.Black);
    }
    
    @Override
    public IDesignMaterial getMaterial(final int id) {
        return CeramicColor.get(EnumFlowerColor.get(id));
    }
    
    @Override
    public int getMaterialIndex(final IDesignMaterial id) {
        return ((CeramicColor)id).getMaterialIndex();
    }
    
    public String getTexturePath() {
        return "blocks/ceramic";
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getPrimarySprite(final IPattern pattern) {
        final int index = pattern.getIndex();
        if (index >= 0 && index < this.primary.size()) {
            return this.primary.get(index);
        }
        return null;
    }
    
    @Nullable
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getSecondarySprite(final IPattern pattern) {
        final int index = pattern.getIndex();
        if (index >= 0 && index < this.secondary.size()) {
            return this.secondary.get(index);
        }
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void registerSprites() {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        for (final EnumPattern pattern : EnumPattern.values()) {
            final ResourceLocation primaryLocation = new ResourceLocation(this.getModId(), this.getTexturePath() + '/' + pattern.toString().toLowerCase() + ".0");
            final ResourceLocation secondaryLocation = new ResourceLocation(this.getModId(), this.getTexturePath() + '/' + pattern.toString().toLowerCase() + ".1");
            this.primary.put(pattern.getIndex(), textureMap.func_174942_a(primaryLocation));
            this.secondary.put(pattern.getIndex(), textureMap.func_174942_a(secondaryLocation));
        }
    }
    
    public String getModId() {
        return Botany.instance.getModId();
    }
    
    @Override
    public ItemStack getAdhesive() {
        return CeramicItems.MORTAR.get(1);
    }
    
    @Nullable
    @Override
    public IDesignMaterial getMaterial(final ItemStack itemStack) {
        return (itemStack.func_77973_b() == Item.func_150898_a((Block)ModuleCeramic.ceramic)) ? this.getMaterial(itemStack.func_77952_i()) : null;
    }
    
    static {
        instance = new CeramicDesignSystem();
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.render;

import forestry.api.core.ForestryAPI;
import java.util.Iterator;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import java.util.ArrayList;
import forestry.api.core.ISpriteRegister;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.api.core.ITextureManager;

@SideOnly(Side.CLIENT)
public class TextureManagerForestry implements ITextureManager
{
    public static final ResourceLocation LOCATION_FORESTRY_TEXTURE;
    private static final TextureManagerForestry INSTANCE;
    private final List<ISpriteRegister> spriteRegisters;
    private final TextureMapForestry textureMap;
    
    public static TextureManagerForestry getInstance() {
        return TextureManagerForestry.INSTANCE;
    }
    
    private TextureManagerForestry() {
        this.spriteRegisters = new ArrayList<ISpriteRegister>();
        this.textureMap = new TextureMapForestry("textures");
    }
    
    public TextureMapForestry getTextureMap() {
        return this.textureMap;
    }
    
    public static void initDefaultSprites() {
        final String[] array;
        final String[] defaultIconNames = array = new String[] { "habitats/desert", "habitats/end", "habitats/forest", "habitats/hills", "habitats/jungle", "habitats/mushroom", "habitats/nether", "habitats/ocean", "habitats/plains", "habitats/snow", "habitats/swamp", "habitats/taiga", "misc/access.shared", "misc/energy", "misc/hint", "analyzer/anything", "analyzer/bee", "analyzer/cave", "analyzer/closed", "analyzer/drone", "analyzer/flyer", "analyzer/item", "analyzer/nocturnal", "analyzer/princess", "analyzer/pure_breed", "analyzer/pure_cave", "analyzer/pure_flyer", "analyzer/pure_nocturnal", "analyzer/queen", "analyzer/tree", "analyzer/sapling", "analyzer/pollen", "analyzer/flutter", "analyzer/butterfly", "analyzer/serum", "analyzer/caterpillar", "analyzer/cocoon", "errors/errored", "errors/unknown", "slots/blocked", "slots/blocked_2", "slots/liquid", "slots/container", "slots/locked", "slots/cocoon", "slots/bee", "mail/carrier.player", "mail/carrier.trader" };
        for (final String identifier : array) {
            final ResourceLocation resourceLocation = getForestryGuiLocation(identifier);
            TextureManagerForestry.INSTANCE.registerGuiSprite(resourceLocation);
        }
    }
    
    private static ResourceLocation getForestryGuiLocation(final String identifier) {
        return new ResourceLocation("forestry", "gui/" + identifier);
    }
    
    public static TextureAtlasSprite registerSprite(final ResourceLocation location) {
        final TextureMap textureMap = Minecraft.func_71410_x().func_147117_R();
        return textureMap.func_174942_a(location);
    }
    
    @Override
    public TextureAtlasSprite getDefault(final String identifier) {
        final ResourceLocation resourceLocation = getForestryGuiLocation(identifier);
        return this.getTextureMap().func_110572_b(resourceLocation.toString());
    }
    
    @Override
    public ResourceLocation getGuiTextureMap() {
        return TextureManagerForestry.LOCATION_FORESTRY_TEXTURE;
    }
    
    public void bindGuiTextureMap() {
        final TextureManager textureManager = Minecraft.func_71410_x().func_110434_K();
        final ResourceLocation guiTextureMap = this.getGuiTextureMap();
        textureManager.func_110577_a(guiTextureMap);
    }
    
    @Override
    public TextureAtlasSprite registerGuiSprite(final ResourceLocation location) {
        return this.getTextureMap().func_174942_a(location);
    }
    
    public void registerBlock(final Block block) {
        if (block instanceof ISpriteRegister) {
            this.spriteRegisters.add((ISpriteRegister)block);
        }
    }
    
    public void registerItem(final Item item) {
        if (item instanceof ISpriteRegister) {
            this.spriteRegisters.add((ISpriteRegister)item);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void registerSprites() {
        for (final ISpriteRegister spriteRegister : this.spriteRegisters) {
            spriteRegister.registerSprites(getInstance());
        }
    }
    
    static {
        LOCATION_FORESTRY_TEXTURE = new ResourceLocation("forestry", "textures/atlas/gui");
        INSTANCE = new TextureManagerForestry();
        ForestryAPI.textureManager = TextureManagerForestry.INSTANCE;
    }
}

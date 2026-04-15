// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.utils;

import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraftforge.client.resource.IResourceType;
import java.util.function.Predicate;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraftforge.client.resource.ISelectiveResourceReloadListener;
import codechicken.lib.texture.TextureUtils;

public class DATextures implements TextureUtils.IIconRegister, ISelectiveResourceReloadListener
{
    private static TextureMap map;
    private static final String ITEMS_ = "draconicadditions:items/";
    private static final String TOOLS_ = "draconicadditions:items/tools/";
    private static final String TOOLS_OBJ_ = "draconicadditions:items/tools/obj/";
    public static TextureAtlasSprite CHAOTIC_STAFF_OF_POWER;
    public static TextureAtlasSprite CHAOTIC_BOW00;
    public static TextureAtlasSprite CHAOTIC_BOW01;
    public static TextureAtlasSprite CHAOTIC_BOW02;
    public static TextureAtlasSprite CHAOTIC_BOW03;
    public static TextureAtlasSprite[] CHAOTIC_BOW;
    public static final ResourceLocation GUI_ARMOR_GENERATOR;
    public static final ResourceLocation GUI_ITEM_DRAINER;
    public static final ResourceLocation GUI_CHAOTIC_GENERATOR;
    public static final ResourceLocation ENTITY_PLUG;
    public static final ResourceLocation CHAOS_HEART;
    
    public void registerIcons(final TextureMap textureMap) {
        DATextures.map = textureMap;
        DATextures.CHAOTIC_STAFF_OF_POWER = register("draconicadditions:items/tools/chaotic_staff_of_power");
        DATextures.CHAOTIC_BOW00 = register("draconicadditions:items/tools/chaotic_bow00");
        DATextures.CHAOTIC_BOW01 = register("draconicadditions:items/tools/chaotic_bow01");
        DATextures.CHAOTIC_BOW02 = register("draconicadditions:items/tools/chaotic_bow02");
        DATextures.CHAOTIC_BOW03 = register("draconicadditions:items/tools/chaotic_bow03");
        register("draconicadditions:items/tools/obj/chaotic_staff_of_power");
        register("draconicadditions:items/tools/obj/chaotic_bow00");
        register("draconicadditions:items/tools/obj/chaotic_bow01");
        register("draconicadditions:items/tools/obj/chaotic_bow02");
        register("draconicadditions:items/tools/obj/chaotic_bow03");
        DATextures.CHAOTIC_BOW = new TextureAtlasSprite[] { DATextures.CHAOTIC_BOW00, DATextures.CHAOTIC_BOW01, DATextures.CHAOTIC_BOW02, DATextures.CHAOTIC_BOW03 };
    }
    
    private static TextureAtlasSprite register(final String sprite) {
        return DATextures.map.func_174942_a(new ResourceLocation(sprite));
    }
    
    public void onResourceManagerReload(final IResourceManager resourceManager, final Predicate<IResourceType> resourcePredicate) {
    }
    
    static {
        GUI_ARMOR_GENERATOR = ResourceHelperDE.getResourceRAW("draconicadditions:textures/gui/armor_generator.png");
        GUI_ITEM_DRAINER = ResourceHelperDE.getResourceRAW("draconicadditions:textures/gui/item_drainer.png");
        GUI_CHAOTIC_GENERATOR = ResourceHelperDE.getResourceRAW("draconicadditions:textures/gui/chaotic_generator.png");
        ENTITY_PLUG = ResourceHelperDE.getResourceRAW("draconicadditions:textures/entities/plug.png");
        CHAOS_HEART = ResourceHelperDE.getResourceRAW("draconicadditions:textures/items/crafting/chaos_heart.png");
    }
}

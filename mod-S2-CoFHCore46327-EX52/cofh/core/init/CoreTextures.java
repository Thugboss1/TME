// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.init;

import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.renderer.texture.TextureMap;

public class CoreTextures
{
    private static TextureMap textureMap;
    private static final String ICONS_ = "cofh:gui/icons/";
    public static TextureAtlasSprite ICON_ACCESS_PUBLIC;
    public static TextureAtlasSprite ICON_ACCESS_TEAM;
    public static TextureAtlasSprite ICON_ACCESS_FRIENDS;
    public static TextureAtlasSprite ICON_ACCESS_PRIVATE;
    public static TextureAtlasSprite ICON_ACCEPT;
    public static TextureAtlasSprite ICON_ACCEPT_INACTIVE;
    public static TextureAtlasSprite ICON_AUGMENT;
    public static TextureAtlasSprite ICON_BUTTON;
    public static TextureAtlasSprite ICON_BUTTON_HIGHLIGHT;
    public static TextureAtlasSprite ICON_BUTTON_INACTIVE;
    public static TextureAtlasSprite ICON_CANCEL;
    public static TextureAtlasSprite ICON_CANCEL_INACTIVE;
    public static TextureAtlasSprite ICON_CONFIG;
    public static TextureAtlasSprite ICON_ENERGY;
    public static TextureAtlasSprite ICON_NOPE;
    public static TextureAtlasSprite ICON_INFORMATION;
    public static TextureAtlasSprite ICON_STEAM;
    public static TextureAtlasSprite ICON_TUTORIAL;
    public static TextureAtlasSprite ICON_INPUT;
    public static TextureAtlasSprite ICON_OUTPUT;
    public static TextureAtlasSprite ICON_REDSTONE_OFF;
    public static TextureAtlasSprite ICON_REDSTONE_ON;
    public static TextureAtlasSprite ICON_RS_TORCH_OFF;
    public static TextureAtlasSprite ICON_RS_TORCH_ON;
    public static TextureAtlasSprite ICON_ARROW_DOWN;
    public static TextureAtlasSprite ICON_ARROW_DOWN_INACTIVE;
    public static TextureAtlasSprite ICON_ARROW_UP;
    public static TextureAtlasSprite ICON_ARROW_UP_INACTIVE;
    
    private CoreTextures() {
    }
    
    public static void registerIcons(final TextureMap map) {
        CoreTextures.textureMap = map;
        CoreTextures.ICON_ACCESS_PUBLIC = register("cofh:gui/icons/icon_access_public");
        CoreTextures.ICON_ACCESS_TEAM = register("cofh:gui/icons/icon_access_team");
        CoreTextures.ICON_ACCESS_FRIENDS = register("cofh:gui/icons/icon_access_friends");
        CoreTextures.ICON_ACCESS_PRIVATE = register("cofh:gui/icons/icon_access_private");
        CoreTextures.ICON_ACCEPT = register("cofh:gui/icons/icon_accept");
        CoreTextures.ICON_ACCEPT_INACTIVE = register("cofh:gui/icons/icon_accept_inactive");
        CoreTextures.ICON_AUGMENT = register("cofh:gui/icons/icon_augment");
        CoreTextures.ICON_BUTTON = register("cofh:gui/icons/icon_button");
        CoreTextures.ICON_BUTTON_HIGHLIGHT = register("cofh:gui/icons/icon_button_highlight");
        CoreTextures.ICON_BUTTON_INACTIVE = register("cofh:gui/icons/icon_button_inactive");
        CoreTextures.ICON_CANCEL = register("cofh:gui/icons/icon_cancel");
        CoreTextures.ICON_CANCEL_INACTIVE = register("cofh:gui/icons/icon_cancel_inactive");
        CoreTextures.ICON_CONFIG = register("cofh:gui/icons/icon_config");
        CoreTextures.ICON_ENERGY = register("cofh:gui/icons/icon_energy");
        CoreTextures.ICON_NOPE = register("cofh:gui/icons/icon_nope");
        CoreTextures.ICON_INFORMATION = register("cofh:gui/icons/icon_information");
        CoreTextures.ICON_STEAM = register("cofh:gui/icons/icon_steam");
        CoreTextures.ICON_TUTORIAL = register("cofh:gui/icons/icon_tutorial");
        CoreTextures.ICON_INPUT = register("cofh:gui/icons/icon_input");
        CoreTextures.ICON_OUTPUT = register("cofh:gui/icons/icon_output");
        CoreTextures.ICON_REDSTONE_OFF = register("cofh:gui/icons/icon_redstone_off");
        CoreTextures.ICON_REDSTONE_ON = register("cofh:gui/icons/icon_redstone_on");
        CoreTextures.ICON_RS_TORCH_OFF = register("cofh:gui/icons/icon_rs_torch_off");
        CoreTextures.ICON_RS_TORCH_ON = register("cofh:gui/icons/icon_rs_torch_on");
        CoreTextures.ICON_ARROW_DOWN = register("cofh:gui/icons/icon_arrow_down");
        CoreTextures.ICON_ARROW_DOWN_INACTIVE = register("cofh:gui/icons/icon_arrow_down_inactive");
        CoreTextures.ICON_ARROW_UP = register("cofh:gui/icons/icon_arrow_up");
        CoreTextures.ICON_ARROW_UP_INACTIVE = register("cofh:gui/icons/icon_arrow_up_inactive");
    }
    
    private static TextureAtlasSprite register(final String sprite) {
        return CoreTextures.textureMap.func_174942_a(new ResourceLocation(sprite));
    }
}

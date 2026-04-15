// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraftforge.client.event.TextureStitchEvent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;

public class MiscellaneousIcons
{
    public static final MiscellaneousIcons INSTANCE;
    public TextureAtlasSprite[] kingGardenWeaponIcons;
    public TextureAtlasSprite[] swordDomainIcons;
    public TextureAtlasSprite[] godcoreIcons;
    public TextureAtlasSprite puredaisyPendantIcon;
    public TextureAtlasSprite volantoroIcon;
    public TextureAtlasSprite[] judahIcons;
    public TextureAtlasSprite[] judahIcons2;
    public TextureAtlasSprite[] spearIcons;
    public TextureAtlasSprite foxearIcon;
    public TextureAtlasSprite greenhatIcon;
    public TextureAtlasSprite[] elfwingIcons;
    public TextureAtlasSprite mechanicalIcon;
    public TextureAtlasSprite jimIcon;
    
    @SubscribeEvent
    public void onTextureStitch(final TextureStitchEvent.Pre evt) {
        this.kingGardenWeaponIcons = new TextureAtlasSprite[17];
        for (int i = 0; i < 17; ++i) {
            this.kingGardenWeaponIcons[i] = IconHelper.forName(evt.getMap(), "flower_weapon_" + i, "items");
        }
        this.swordDomainIcons = new TextureAtlasSprite[10];
        for (int i = 0; i < 10; ++i) {
            this.swordDomainIcons[i] = IconHelper.forName(evt.getMap(), "sworddomain_" + i, "items");
        }
        this.puredaisyPendantIcon = IconHelper.forName(evt.getMap(), "puredaisypendant", "items");
        this.godcoreIcons = new TextureAtlasSprite[3];
        for (int i = 0; i < 3; ++i) {
            this.godcoreIcons[i] = IconHelper.forName(evt.getMap(), "godcore_" + i, "items");
        }
        this.volantoroIcon = IconHelper.forName(evt.getMap(), "volantoro", "items");
        this.judahIcons = new TextureAtlasSprite[4];
        for (int i = 0; i < 4; ++i) {
            this.judahIcons[i] = IconHelper.forName(evt.getMap(), "judahoath_" + i, "items");
        }
        this.judahIcons2 = new TextureAtlasSprite[4];
        for (int i = 0; i < 4; ++i) {
            this.judahIcons2[i] = IconHelper.forName(evt.getMap(), "judah_" + i, "items");
        }
        this.spearIcons = new TextureAtlasSprite[4];
        for (int i = 0; i < 4; ++i) {
            this.spearIcons[i] = IconHelper.forName(evt.getMap(), "spear_" + i, "items");
        }
        this.foxearIcon = IconHelper.forName(evt.getMap(), "foxear", "items");
        this.greenhatIcon = IconHelper.forName(evt.getMap(), "greenhat", "items");
        this.elfwingIcons = new TextureAtlasSprite[7];
        for (int i = 1; i <= 7; ++i) {
            this.elfwingIcons[i - 1] = IconHelper.forName(evt.getMap(), "elfwing" + i, "items");
        }
        this.mechanicalIcon = IconHelper.forName(evt.getMap(), "mechanical", "items");
        this.jimIcon = IconHelper.forName(evt.getMap(), "jim", "items");
    }
    
    static {
        INSTANCE = new MiscellaneousIcons();
    }
}

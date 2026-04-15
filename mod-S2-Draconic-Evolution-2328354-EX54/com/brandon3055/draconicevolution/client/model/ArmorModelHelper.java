// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.model;

import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.draconicevolution.DEFeatures;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.texture.TextureMap;
import codechicken.lib.texture.TextureUtils;

public class ArmorModelHelper implements TextureUtils.IIconRegister
{
    public void registerIcons(final TextureMap textureMap) {
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_helmet"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_body"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_right_arm"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_left_arm"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_belt"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_right_leg"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_left_leg"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_right_boot"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/wyvern_left_boot"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_helmet"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_body"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_right_arm"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_left_arm"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_belt"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_right_leg"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_left_leg"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_right_boot"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/draconic_left_boot"));
        textureMap.func_174942_a(ResourceHelperDE.getResource("models/armor/shield_sphere"));
        DEFeatures.draconicHelm.model = null;
        DEFeatures.draconicChest.model = null;
        DEFeatures.draconicLegs.model = null;
        DEFeatures.draconicBoots.model = null;
        DEFeatures.wyvernHelm.model = null;
        DEFeatures.wyvernChest.model = null;
        DEFeatures.wyvernLegs.model = null;
        DEFeatures.wyvernBoots.model = null;
        ClientEventHandler.shieldModel = null;
    }
}

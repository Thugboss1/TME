// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.model;

import net.foxmcloud.draconicadditions.DAFeatures;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.texture.TextureMap;
import com.brandon3055.draconicevolution.client.model.ArmorModelHelper;

public class DAArmorModelHelper extends ArmorModelHelper
{
    private final String[] resources;
    
    public DAArmorModelHelper() {
        this.resources = new String[] { "models/armor/potato_helmet", "models/armor/potato_body", "models/armor/potato_right_arm", "models/armor/potato_left_arm", "models/armor/potato_belt", "models/armor/potato_right_leg", "models/armor/potato_left_leg", "models/armor/potato_right_boot", "models/armor/potato_left_boot", "models/armor/chaotic_helmet", "models/armor/chaotic_body", "models/armor/chaotic_right_arm", "models/armor/chaotic_left_arm", "models/armor/chaotic_belt", "models/armor/chaotic_right_leg", "models/armor/chaotic_left_leg", "models/armor/chaotic_right_boot", "models/armor/chaotic_left_boot" };
    }
    
    public void registerIcons(final TextureMap textureMap) {
        for (final String resource : this.resources) {
            textureMap.func_174942_a(ResourceHelperDE.getResourceRAW("draconicadditions:" + resource));
        }
        DAFeatures.potatoHelm.model = null;
        DAFeatures.potatoChest.model = null;
        DAFeatures.potatoLegs.model = null;
        DAFeatures.potatoBoots.model = null;
        DAFeatures.chaoticHelm.model = null;
        DAFeatures.chaoticChest.model = null;
        DAFeatures.chaoticLegs.model = null;
        DAFeatures.chaoticBoots.model = null;
    }
}

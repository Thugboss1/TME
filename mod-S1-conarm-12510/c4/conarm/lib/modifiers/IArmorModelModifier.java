// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.lib.modifiers;

import c4.conarm.lib.utils.ConstructUtils;

public interface IArmorModelModifier
{
    default String getModelTextureLocation() {
        return ConstructUtils.getResource("models/modifiers/mod").toString();
    }
}

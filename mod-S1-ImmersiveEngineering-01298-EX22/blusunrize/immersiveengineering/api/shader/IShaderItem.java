// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;

public interface IShaderItem
{
    ShaderCase getShaderCase(final ItemStack p0, final ItemStack p1, final String p2);
    
    String getShaderName(final ItemStack p0);
}

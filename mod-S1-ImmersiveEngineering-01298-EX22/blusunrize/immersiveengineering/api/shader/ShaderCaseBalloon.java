// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;
import java.util.Collection;

public class ShaderCaseBalloon extends ShaderCase
{
    public ShaderCaseBalloon(final ShaderLayer... layers) {
        super(layers);
    }
    
    public ShaderCaseBalloon(final Collection<ShaderLayer> layers) {
        super(layers);
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:balloon";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        return true;
    }
}

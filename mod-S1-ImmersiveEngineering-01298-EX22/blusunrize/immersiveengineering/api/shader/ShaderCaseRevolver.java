// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;
import java.util.Collection;

public class ShaderCaseRevolver extends ShaderCase
{
    public ShaderCaseRevolver(final ShaderLayer... layers) {
        super(layers);
    }
    
    public ShaderCaseRevolver(final Collection<ShaderLayer> layers) {
        super(layers);
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:revolver";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        if (pass == 0) {
            return "frame".equals(modelPart) || "bayonet_attachment".equals(modelPart);
        }
        return pass != 2 || "player_bayonet".equals(modelPart) || "dev_bayonet".equals(modelPart);
    }
}

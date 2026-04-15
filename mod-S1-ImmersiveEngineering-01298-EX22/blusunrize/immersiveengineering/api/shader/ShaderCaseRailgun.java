// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;
import java.util.Collection;

public class ShaderCaseRailgun extends ShaderCase
{
    public ShaderCaseRailgun(final ShaderLayer... layers) {
        super(layers);
    }
    
    public ShaderCaseRailgun(final Collection<ShaderLayer> layers) {
        super(layers);
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:railgun";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        if ("sled".equals(modelPart) || "wires".equals(modelPart) || "tubes".equals(modelPart)) {
            return pass == this.getLayers().length - 1;
        }
        if ("grip".equals(modelPart)) {
            return pass == 0;
        }
        return pass != 0;
    }
}

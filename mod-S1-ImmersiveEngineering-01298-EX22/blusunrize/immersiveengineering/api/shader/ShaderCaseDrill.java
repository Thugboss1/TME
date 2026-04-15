// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;
import java.util.Collection;

public class ShaderCaseDrill extends ShaderCase
{
    private int headLayers;
    
    public ShaderCaseDrill(final ShaderLayer... layers) {
        super(layers);
        this.headLayers = 1;
    }
    
    public ShaderCaseDrill(final Collection<ShaderLayer> layers) {
        super(layers);
        this.headLayers = 1;
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:drill";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        if ("drill_head".equals(modelPart) || "upgrade_damage0".equals(modelPart) || "upgrade_damage1".equals(modelPart) || "upgrade_damage2".equals(modelPart) || "upgrade_damage3".equals(modelPart) || "upgrade_damage4".equals(modelPart)) {
            return pass >= this.getLayers().length - this.headLayers;
        }
        if (pass >= this.getLayers().length - this.headLayers) {
            return false;
        }
        if ("upgrade_speed".equals(modelPart) || "upgrade_waterproof".equals(modelPart)) {
            return pass == this.getLayers().length - 2;
        }
        if ("drill_grip".equals(modelPart)) {
            return pass == 0;
        }
        return pass != 0;
    }
    
    public ShaderCaseDrill addHeadLayers(final ShaderLayer... addedLayers) {
        this.addLayers(this.layers.length, addedLayers);
        this.headLayers += addedLayers.length;
        return this;
    }
}

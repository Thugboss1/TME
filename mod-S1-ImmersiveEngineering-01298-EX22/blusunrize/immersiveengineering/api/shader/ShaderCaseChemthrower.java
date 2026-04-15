// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import net.minecraft.item.ItemStack;
import java.util.Collection;

public class ShaderCaseChemthrower extends ShaderCase
{
    public boolean renderCageOnBase;
    public boolean tanksUncoloured;
    
    public ShaderCaseChemthrower(final ShaderLayer... layers) {
        super(layers);
        this.renderCageOnBase = true;
        this.tanksUncoloured = false;
    }
    
    public ShaderCaseChemthrower(final Collection<ShaderLayer> layers) {
        super(layers);
        this.renderCageOnBase = true;
        this.tanksUncoloured = false;
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:chemthrower";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        if ("grip".equals(modelPart)) {
            return pass == 0;
        }
        if (pass == 0) {
            return false;
        }
        if (pass == 1 && "cage".equals(modelPart)) {
            return this.renderCageOnBase;
        }
        if (this.tanksUncoloured && "tanks".equals(modelPart)) {
            return pass == this.getLayers().length - 1;
        }
        return this.tanksUncoloured || !"tanks".equals(modelPart) || pass != this.getLayers().length - 1;
    }
}

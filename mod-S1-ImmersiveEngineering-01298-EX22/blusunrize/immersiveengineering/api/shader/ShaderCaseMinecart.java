// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.shader;

import java.util.HashSet;
import net.minecraft.item.ItemStack;
import java.util.Collection;
import net.minecraft.entity.item.EntityMinecart;
import java.util.Set;

public class ShaderCaseMinecart extends ShaderCase
{
    public static Set<Class<? extends EntityMinecart>> invalidMinecartClasses;
    public boolean[][] renderSides;
    public boolean[] mirrorSideForPass;
    
    public ShaderCaseMinecart(final ShaderLayer... layers) {
        super(layers);
        this.initBooleans();
    }
    
    public ShaderCaseMinecart(final Collection<ShaderLayer> layers) {
        super(layers);
        this.initBooleans();
    }
    
    @Override
    public ShaderCase addLayers(final ShaderLayer... addedLayers) {
        final ShaderCase sCase = super.addLayers(addedLayers);
        this.initBooleans();
        return sCase;
    }
    
    private void initBooleans() {
        this.mirrorSideForPass = new boolean[this.getLayers().length];
        this.renderSides = new boolean[this.getLayers().length][7];
        for (int i = 0; i < this.mirrorSideForPass.length; ++i) {
            this.mirrorSideForPass[i] = true;
            for (int j = 0; j < 7; ++j) {
                this.renderSides[i][j] = true;
            }
        }
    }
    
    @Override
    public String getShaderType() {
        return "immersiveengineering:minecart";
    }
    
    @Override
    public int getLayerInsertionIndex() {
        return this.layers.length - 1;
    }
    
    @Override
    public boolean stitchIntoSheet() {
        return false;
    }
    
    @Override
    public boolean renderModelPartForPass(final ItemStack shader, final ItemStack item, final String modelPart, final int pass) {
        return this.renderSides[pass][Integer.parseInt(modelPart)];
    }
    
    static {
        ShaderCaseMinecart.invalidMinecartClasses = new HashSet<Class<? extends EntityMinecart>>();
    }
}

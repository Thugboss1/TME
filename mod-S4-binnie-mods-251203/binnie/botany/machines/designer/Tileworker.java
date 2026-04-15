// 
// Decompiled by Procyon v0.6.0
// 

package binnie.botany.machines.designer;

import binnie.core.util.I18N;
import binnie.botany.modules.ModuleCeramic;
import binnie.design.blocks.BlockDesign;
import binnie.design.DesignHelper;
import binnie.design.EnumDesign;
import net.minecraft.item.ItemStack;
import binnie.design.api.IDesign;
import binnie.design.api.IDesignMaterial;
import binnie.botany.ceramic.CeramicDesignSystem;
import binnie.design.api.IDesignSystem;
import binnie.design.api.IDesignerType;

public class Tileworker implements IDesignerType
{
    private static final String name = "tileworker";
    
    @Override
    public IDesignSystem getSystem() {
        return CeramicDesignSystem.instance;
    }
    
    @Override
    public ItemStack getBlock(final IDesignMaterial type1, IDesignMaterial type2, final IDesign design) {
        int stackSize = 2;
        if (design == EnumDesign.Blank) {
            type2 = type1;
            stackSize = 1;
        }
        final ItemStack stack = DesignHelper.getItemStack(this.getBlock(), type1, type2, design);
        stack.func_190920_e(stackSize);
        return stack;
    }
    
    private BlockDesign getBlock() {
        return ModuleCeramic.ceramicTile;
    }
    
    @Override
    public ItemStack getDisplayStack(final IDesign design) {
        return this.getBlock(this.getSystem().getDefaultMaterial(), this.getSystem().getDefaultMaterial2(), design);
    }
    
    @Override
    public String getMaterialTooltip() {
        return I18N.localise("botany.machine.designer.material.tile");
    }
    
    @Override
    public String getName() {
        return "tileworker";
    }
}

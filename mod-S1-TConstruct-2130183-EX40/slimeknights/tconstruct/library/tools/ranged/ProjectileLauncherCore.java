// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.tconstruct.library.tools.ranged;

import slimeknights.tconstruct.library.tools.ToolNBT;
import slimeknights.tconstruct.library.materials.Material;
import java.util.List;
import slimeknights.tconstruct.library.tools.ProjectileLauncherNBT;
import net.minecraft.item.ItemStack;
import slimeknights.tconstruct.library.tinkering.PartMaterialType;
import slimeknights.tconstruct.library.tools.TinkerToolCore;

public abstract class ProjectileLauncherCore extends TinkerToolCore
{
    public ProjectileLauncherCore(final PartMaterialType... requiredComponents) {
        super(requiredComponents);
    }
    
    protected ProjectileLauncherNBT getData(final ItemStack stack) {
        return ProjectileLauncherNBT.from(stack);
    }
    
    public abstract ProjectileLauncherNBT buildTagData(final List<Material> p0);
}

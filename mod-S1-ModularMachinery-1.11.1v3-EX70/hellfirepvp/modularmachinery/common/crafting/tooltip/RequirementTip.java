// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting.tooltip;

import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import javax.annotation.Nonnull;
import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.Collection;
import hellfirepvp.modularmachinery.common.crafting.MachineRecipe;
import net.minecraftforge.registries.IForgeRegistryEntry;

public abstract class RequirementTip extends IForgeRegistryEntry.Impl<RequirementTip>
{
    public static final int LINE_HEIGHT = 9;
    public static final int SPLIT_HEIGHT = 2;
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public abstract Collection<ComponentRequirement<?, ?>> filterRequirements(final MachineRecipe p0, final Collection<ComponentRequirement<?, ?>> p1);
    
    @Nonnull
    @SideOnly(Side.CLIENT)
    public abstract List<String> buildTooltip(final MachineRecipe p0, final Collection<ComponentRequirement<?, ?>> p1);
}

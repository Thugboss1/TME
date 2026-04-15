// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import mekanism.common.util.FluidContainerUtils;

public interface IFluidContainerManager
{
    FluidContainerUtils.ContainerEditMode getContainerEditMode();
    
    void setContainerEditMode(final FluidContainerUtils.ContainerEditMode p0);
}

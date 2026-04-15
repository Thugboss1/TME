// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import appeng.bootstrap.IModelRegistry;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraft.block.Block;

public class StateMapperComponent implements IModelRegistrationComponent
{
    private final Block block;
    private final IStateMapper stateMapper;
    
    public StateMapperComponent(final Block block, final IStateMapper stateMapper) {
        this.block = block;
        this.stateMapper = stateMapper;
    }
    
    @Override
    public void modelRegistration(final Side side, final IModelRegistry registry) {
        registry.setCustomStateMapper(this.block, this.stateMapper);
        if (this.stateMapper instanceof IResourceManagerReloadListener) {
            ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this.stateMapper);
        }
    }
}

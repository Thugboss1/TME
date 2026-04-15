// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap.components;

import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import appeng.client.render.model.BuiltInModelLoader;
import com.google.common.base.Preconditions;
import java.util.HashMap;
import net.minecraftforge.client.model.IModel;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class BuiltInModelComponent implements IPreInitComponent
{
    private final Map<String, IModel> builtInModels;
    private boolean hasInitialized;
    
    public BuiltInModelComponent() {
        this.builtInModels = new HashMap<String, IModel>();
        this.hasInitialized = false;
    }
    
    public void addModel(final String path, final IModel model) {
        Preconditions.checkState(!this.hasInitialized);
        this.builtInModels.put(path, model);
    }
    
    @Override
    public void preInitialize(final Side side) {
        this.hasInitialized = true;
        final BuiltInModelLoader loader = new BuiltInModelLoader(this.builtInModels);
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)loader);
    }
}

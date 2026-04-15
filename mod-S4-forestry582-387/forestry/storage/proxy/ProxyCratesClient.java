// 
// Decompiled by Procyon v0.6.0
// 

package forestry.storage.proxy;

import net.minecraftforge.client.model.ICustomModelLoader;
import net.minecraftforge.client.model.ModelLoaderRegistry;
import forestry.storage.models.ModelLoaderCrate;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyCratesClient extends ProxyCrates
{
    @Override
    public void registerCrateModel() {
        ModelLoaderRegistry.registerLoader((ICustomModelLoader)ModelLoaderCrate.INSTANCE);
    }
}

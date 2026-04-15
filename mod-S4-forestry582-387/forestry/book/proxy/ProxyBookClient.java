// 
// Decompiled by Procyon v0.6.0
// 

package forestry.book.proxy;

import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.Minecraft;
import forestry.api.book.BookManager;
import forestry.book.BookLoader;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ProxyBookClient extends ProxyBook
{
    @Override
    public void setupAPI() {
        BookManager.loader = BookLoader.INSTANCE;
    }
    
    @Override
    public void preInit() {
        final IResourceManager resourceManager = Minecraft.func_71410_x().func_110442_L();
        if (resourceManager instanceof IReloadableResourceManager) {
            final IReloadableResourceManager manager = (IReloadableResourceManager)resourceManager;
            manager.func_110542_a((IResourceManagerReloadListener)BookLoader.INSTANCE);
        }
    }
}

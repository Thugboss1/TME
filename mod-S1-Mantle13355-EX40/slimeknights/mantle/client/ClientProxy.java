// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.client;

import net.minecraftforge.common.MinecraftForge;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.resources.IReloadableResourceManager;
import net.minecraft.client.Minecraft;
import slimeknights.mantle.client.book.BookLoader;
import slimeknights.mantle.common.CommonProxy;

public class ClientProxy extends CommonProxy
{
    private BookLoader bookLoader;
    
    @Override
    public void preInit() {
        this.bookLoader = new BookLoader();
    }
    
    @Override
    public void init() {
        this.bookLoader.func_110549_a(Minecraft.func_71410_x().func_110442_L());
    }
    
    @Override
    public void postInit() {
        ((IReloadableResourceManager)Minecraft.func_71410_x().func_110442_L()).func_110542_a((IResourceManagerReloadListener)this.bookLoader);
        MinecraftForge.EVENT_BUS.register((Object)new ExtraHeartRenderHandler());
    }
}

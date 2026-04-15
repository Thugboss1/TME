// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.resources;

import java.util.List;
import java.awt.image.BufferedImage;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.MetadataSerializer;
import java.util.Set;
import java.io.IOException;
import java.io.InputStream;
import javax.annotation.Nonnull;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.client.FMLClientHandler;
import java.util.HashSet;
import net.minecraft.client.resources.IResourcePack;

public class RedirectResourcePack implements IResourcePack
{
    public final HashSet<String> domains;
    protected final String name;
    public String prefix;
    IResourcePack xuPack;
    
    public RedirectResourcePack(final String name, final HashSet<String> domains, final String folderPrefix) {
        this.name = name.toLowerCase();
        this.xuPack = FMLClientHandler.instance().getResourcePackFor("extrautils2");
        this.domains = domains;
        this.prefix = folderPrefix;
    }
    
    @Nonnull
    public InputStream func_110590_a(@Nonnull final ResourceLocation location) throws IOException {
        return this.xuPack.func_110590_a(new ResourceLocation("extrautils2", location.func_110623_a()));
    }
    
    public boolean func_110589_b(@Nonnull final ResourceLocation location) {
        final String resourcePath = location.func_110623_a();
        return resourcePath.startsWith(this.prefix) && this.xuPack.func_110589_b(new ResourceLocation("extrautils2", resourcePath));
    }
    
    @Nonnull
    public Set<String> func_110587_b() {
        return this.domains;
    }
    
    @Nonnull
    public <T extends IMetadataSection> T func_135058_a(@Nonnull final MetadataSerializer metadataSerializer, @Nonnull final String metadataSectionName) throws IOException {
        return null;
    }
    
    @Nonnull
    public BufferedImage func_110586_a() throws IOException {
        throw new IOException();
    }
    
    @Nonnull
    public String func_130077_b() {
        return "ExtraUtils2_Additional";
    }
    
    public void register() {
        final List<IResourcePack> packs = ResourcePackHelper.getiResourcePacks();
        packs.add((IResourcePack)this);
    }
}

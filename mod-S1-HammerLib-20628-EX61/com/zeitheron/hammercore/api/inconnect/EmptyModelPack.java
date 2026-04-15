// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.inconnect;

import java.awt.image.BufferedImage;
import net.minecraft.client.resources.data.IMetadataSection;
import net.minecraft.client.resources.data.MetadataSerializer;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.function.Consumer;
import java.util.function.Predicate;
import com.google.common.base.Predicates;
import com.zeitheron.hammercore.api.blocks.INoBlockstate;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.block.Block;
import java.util.Collection;
import net.minecraftforge.fml.common.Loader;
import java.util.HashSet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import net.minecraft.client.resources.IResourcePack;

public class EmptyModelPack implements IResourcePack
{
    final Set<String> domains;
    final Set<ResourceLocation> resources;
    
    public EmptyModelPack() {
        this.domains = new HashSet<String>();
        this.resources = new HashSet<ResourceLocation>();
        this.domains.addAll(Loader.instance().getIndexedModList().keySet());
    }
    
    public void empty(final Block blk) {
        ResourceLocation rl = blk.getRegistryName();
        this.domains.add(rl.func_110624_b());
        this.resources.add(rl = new ResourceLocation(rl.func_110624_b(), "blockstates/" + rl.func_110623_a() + ".json"));
    }
    
    public void init() {
        ForgeRegistries.BLOCKS.getValuesCollection().stream().filter((Predicate)Predicates.instanceOf((Class)INoBlockstate.class)).forEach(this::empty);
    }
    
    public InputStream func_110590_a(final ResourceLocation location) throws IOException {
        if (this.resources.contains(location)) {
            return new ByteArrayInputStream("{\"variants\":{\"normal\":{\"model\":\"hammercore:empty\"}}}".getBytes());
        }
        throw new FileNotFoundException(location.toString());
    }
    
    public boolean func_110589_b(final ResourceLocation location) {
        return this.resources.contains(location);
    }
    
    public Set<String> func_110587_b() {
        return this.domains;
    }
    
    public <T extends IMetadataSection> T func_135058_a(final MetadataSerializer metadataSerializer, final String metadataSectionName) throws IOException {
        return null;
    }
    
    public BufferedImage func_110586_a() throws IOException {
        return null;
    }
    
    public String func_130077_b() {
        return "HammerCore Connected Models";
    }
}

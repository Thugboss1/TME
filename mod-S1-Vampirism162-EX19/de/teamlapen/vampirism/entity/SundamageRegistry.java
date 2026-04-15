// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import net.minecraft.nbt.NBTBase;
import java.util.Map;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.nbt.NBTTagCompound;
import de.teamlapen.vampirism.util.Helper;
import net.minecraft.entity.EntityLivingBase;
import java.util.Iterator;
import javax.annotation.Nonnull;
import net.minecraft.world.biome.Biome;
import java.util.concurrent.CopyOnWriteArraySet;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import java.util.HashMap;
import de.teamlapen.vampirism.api.entity.ISundamageRegistry;

public class SundamageRegistry implements ISundamageRegistry
{
    private static final String TAG = "SundamageRegistry";
    private HashMap<Integer, Boolean> sundamageDims;
    private HashMap<Integer, Boolean> sundamageConfiguredDims;
    private Set<ResourceLocation> noSundamageBiomesIDs;
    private Set<ResourceLocation> noSundamageConfiguredBiomesIDs;
    private Set<Class> noSundamageBiomes;
    private boolean defaultSundamage;
    
    public SundamageRegistry() {
        this.sundamageDims = new HashMap<Integer, Boolean>();
        this.sundamageConfiguredDims = new HashMap<Integer, Boolean>();
        this.noSundamageBiomesIDs = new CopyOnWriteArraySet<ResourceLocation>();
        this.noSundamageConfiguredBiomesIDs = new CopyOnWriteArraySet<ResourceLocation>();
        this.noSundamageBiomes = new CopyOnWriteArraySet<Class>();
        this.defaultSundamage = false;
        this.sundamageDims.put(0, true);
        this.sundamageDims.put(-1, false);
        this.sundamageDims.put(1, false);
    }
    
    @Override
    public void addNoSundamageBiome(final ResourceLocation registryName) {
        this.noSundamageBiomesIDs.add(registryName);
    }
    
    @Override
    public void addNoSundamageBiome(final Class clazz) {
        this.noSundamageBiomes.add(clazz);
    }
    
    public void addNoSundamageBiomeConfigured(final ResourceLocation id) {
        this.noSundamageConfiguredBiomesIDs.add(id);
    }
    
    @Override
    public void addNoSundamageBiomes(final Biome... biomes) {
        for (final Biome b : biomes) {
            this.addNoSundamageBiome(b.func_150562_l());
        }
    }
    
    @Deprecated
    @Override
    public boolean getSundamageInBiome(final ResourceLocation registryName) {
        return !this.noSundamageBiomesIDs.contains(registryName) && !this.noSundamageConfiguredBiomesIDs.contains(registryName);
    }
    
    @Override
    public boolean getSundamageInBiome(@Nonnull final Biome biome) {
        if (!this.getSundamageInBiome(biome.getRegistryName())) {
            return false;
        }
        for (final Class clazz : this.noSundamageBiomes) {
            if (clazz.isAssignableFrom(biome.func_150562_l())) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public boolean getSundamageInDim(final int dim) {
        Boolean r = this.sundamageConfiguredDims.get(dim);
        if (r == null) {
            r = this.sundamageDims.get(dim);
        }
        return (r == null) ? this.defaultSundamage : r;
    }
    
    @Override
    public boolean isGettingSundamage(final EntityLivingBase entity) {
        return Helper.gettingSundamge(entity);
    }
    
    @SideOnly(Side.CLIENT)
    public void readFromNBTClient(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("sundamage")) {
            final NBTTagCompound sundamage = nbt.func_74775_l("sundamage");
            this.defaultSundamage = sundamage.func_74767_n("default");
            this.sundamageConfiguredDims.clear();
            final NBTTagCompound dimensions = sundamage.func_74775_l("dimensions");
            for (final String s : dimensions.func_150296_c()) {
                try {
                    final int dim = Integer.parseInt(s);
                    final boolean value = sundamage.func_74767_n(s);
                    this.specifyConfiguredSundamageForDim(dim, value);
                }
                catch (final NumberFormatException e) {
                    VampirismMod.log.e("SundamageRegistry", "Failed to parse dimension id (%s) in update packet ", s);
                }
            }
            this.noSundamageConfiguredBiomesIDs.clear();
            final NBTTagCompound biomes = sundamage.func_74775_l("biomes");
            for (final String s2 : biomes.func_150296_c()) {
                final ResourceLocation res = new ResourceLocation(s2);
                this.addNoSundamageBiomeConfigured(res);
            }
        }
    }
    
    public void resetConfigurations() {
        this.sundamageConfiguredDims.clear();
        this.noSundamageConfiguredBiomesIDs.clear();
    }
    
    public void setDefaultDimsSundamage(final boolean val) {
        this.defaultSundamage = val;
    }
    
    public void specifyConfiguredSundamageForDim(final int dimensionId, final boolean sundamage) {
        this.sundamageConfiguredDims.put(dimensionId, sundamage);
    }
    
    @Override
    public void specifySundamageForDim(final int dimensionId, final boolean sundamage) {
        this.sundamageDims.put(dimensionId, sundamage);
    }
    
    public void writeToNBTServer(final NBTTagCompound nbt) {
        final NBTTagCompound sundamage = new NBTTagCompound();
        final NBTTagCompound dimensions = new NBTTagCompound();
        for (final Map.Entry<Integer, Boolean> entry : this.sundamageConfiguredDims.entrySet()) {
            dimensions.func_74757_a(entry.getKey().toString(), (boolean)entry.getValue());
        }
        sundamage.func_74782_a("dimensions", (NBTBase)dimensions);
        final NBTTagCompound biomes = new NBTTagCompound();
        for (final ResourceLocation s : this.noSundamageConfiguredBiomesIDs) {
            biomes.func_74757_a(s.toString(), true);
        }
        sundamage.func_74782_a("biomes", (NBTBase)biomes);
        sundamage.func_74757_a("default", this.defaultSundamage);
        nbt.func_74782_a("sundamage", (NBTBase)sundamage);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.world;

import java.util.Arrays;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.VampirismMod;
import java.util.Iterator;
import java.util.Map;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.command.ICommandSender;
import javax.annotation.Nonnull;
import com.google.common.collect.Maps;
import de.teamlapen.vampirism.api.EnumStrength;
import net.minecraft.util.math.ChunkPos;
import java.util.HashMap;
import de.teamlapen.vampirism.api.world.IGarlicChunkHandler;

public class GarlicChunkHandler implements IGarlicChunkHandler
{
    private final HashMap<ChunkPos, EnumStrength> strengthHashMap;
    private final HashMap<Integer, Emitter> emitterHashMap;
    
    public GarlicChunkHandler() {
        this.strengthHashMap = Maps.newHashMap();
        this.emitterHashMap = Maps.newHashMap();
    }
    
    @Override
    public void clear() {
        this.strengthHashMap.clear();
        this.emitterHashMap.clear();
    }
    
    @Nonnull
    @Override
    public EnumStrength getStrengthAtChunk(final ChunkPos pos) {
        final EnumStrength s = this.strengthHashMap.get(pos);
        return (s == null) ? EnumStrength.NONE : s;
    }
    
    public void printDebug(final ICommandSender sender) {
        for (final Emitter e : this.emitterHashMap.values()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("E: " + e.toString()));
        }
        for (final Map.Entry e2 : this.strengthHashMap.entrySet()) {
            sender.func_145747_a((ITextComponent)new TextComponentString("S: " + e2.toString()));
        }
    }
    
    @Override
    public int registerGarlicBlock(final EnumStrength strength, final ChunkPos... pos) {
        for (final ChunkPos p : pos) {
            if (p == null) {
                throw new IllegalArgumentException("Garlic emitter position should not be null");
            }
        }
        final Emitter e = new Emitter(strength, pos);
        final int hash = e.hashCode();
        if (this.isHostingClient()) {
            return hash;
        }
        this.emitterHashMap.put(hash, e);
        this.rebuildStrengthMap();
        return hash;
    }
    
    @Override
    public void removeGarlicBlock(final int id) {
        if (this.isHostingClient()) {
            return;
        }
        final Emitter e = this.emitterHashMap.remove(id);
        if (e == null) {
            VampirismMod.log.d("GarlicChunkHandler", "Removed emitter did not exist", new Object[0]);
        }
        this.rebuildStrengthMap();
    }
    
    private boolean isHostingClient() {
        return FMLCommonHandler.instance().getEffectiveSide() == Side.CLIENT && FMLCommonHandler.instance().getMinecraftServerInstance() != null;
    }
    
    private void rebuildStrengthMap() {
        this.strengthHashMap.clear();
        for (final Emitter e : this.emitterHashMap.values()) {
            for (final ChunkPos pos : e.pos) {
                final EnumStrength old = this.strengthHashMap.get(pos);
                if (old == null || e.strength.isStrongerThan(old)) {
                    this.strengthHashMap.put(pos, e.strength);
                }
            }
        }
    }
    
    public static class Provider implements IGarlicChunkHandler.Provider
    {
        private final HashMap<Integer, IGarlicChunkHandler> handlers;
        
        public Provider() {
            this.handlers = Maps.newHashMap();
        }
        
        @Override
        public void clear() {
            for (final IGarlicChunkHandler handler : this.handlers.values()) {
                handler.clear();
            }
            this.handlers.clear();
        }
        
        @Nonnull
        @Override
        public IGarlicChunkHandler getHandler(final World world) {
            return this.handlers.computeIfAbsent(world.field_73011_w.getDimension(), k -> new GarlicChunkHandler());
        }
    }
    
    private class Emitter
    {
        final EnumStrength strength;
        final ChunkPos[] pos;
        
        private Emitter(final EnumStrength strength, final ChunkPos[] pos) {
            this.strength = strength;
            this.pos = pos;
        }
        
        @Override
        public String toString() {
            return "Emitter{pos=" + Arrays.toString(this.pos) + ", strength=" + this.strength + '}';
        }
    }
}

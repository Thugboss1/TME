// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.world;

import net.minecraft.world.gen.structure.template.TemplateManager;
import java.io.File;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.storage.IPlayerFileData;
import net.minecraft.nbt.NBTTagCompound;
import java.io.IOException;
import net.minecraft.world.chunk.Chunk;
import net.minecraft.world.World;
import net.minecraft.world.chunk.storage.IChunkLoader;
import net.minecraft.world.WorldProvider;
import net.minecraft.world.MinecraftException;
import net.minecraft.world.storage.WorldInfo;
import net.minecraft.world.storage.ISaveHandler;

public class SaveHandlerFake implements ISaveHandler
{
    public WorldInfo info;
    
    public SaveHandlerFake(final WorldInfo info) {
        this.info = info;
    }
    
    public WorldInfo func_75757_d() {
        return this.info;
    }
    
    public void func_75762_c() throws MinecraftException {
    }
    
    public IChunkLoader func_75763_a(final WorldProvider provider) {
        return (IChunkLoader)new IChunkLoader() {
            public void func_75819_b(final World worldIn, final Chunk chunkIn) throws IOException {
            }
            
            public void func_75816_a(final World worldIn, final Chunk chunkIn) throws MinecraftException, IOException {
            }
            
            public Chunk func_75815_a(final World worldIn, final int x, final int z) throws IOException {
                return new Chunk(worldIn, x, z);
            }
            
            public void func_75817_a() {
            }
            
            public boolean func_191063_a(final int x, final int z) {
                return true;
            }
            
            public void func_75818_b() {
            }
        };
    }
    
    public void func_75755_a(final WorldInfo worldInformation, final NBTTagCompound tagCompound) {
    }
    
    public void func_75761_a(final WorldInfo worldInformation) {
    }
    
    public IPlayerFileData func_75756_e() {
        return (IPlayerFileData)new IPlayerFileData() {
            public void func_75753_a(final EntityPlayer player) {
            }
            
            public NBTTagCompound func_75752_b(final EntityPlayer player) {
                return new NBTTagCompound();
            }
            
            public String[] func_75754_f() {
                return new String[0];
            }
        };
    }
    
    public void func_75759_a() {
    }
    
    public File func_75765_b() {
        return null;
    }
    
    public File func_75758_b(final String mapName) {
        return null;
    }
    
    public TemplateManager func_186340_h() {
        return null;
    }
}

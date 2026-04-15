// 
// Decompiled by Procyon v0.6.0
// 

package flaxbeard.immersivepetroleum.common;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import java.util.Map;
import net.minecraft.nbt.NBTTagList;
import flaxbeard.immersivepetroleum.api.crafting.LubricatedHandler;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import flaxbeard.immersivepetroleum.api.crafting.PumpjackHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.WorldSavedData;

public class IPSaveData extends WorldSavedData
{
    private static IPSaveData INSTANCE;
    public static final String dataName = "ImmersivePetroleum-SaveData";
    
    public IPSaveData(final String s) {
        super(s);
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        final NBTTagList oilList = nbt.func_150295_c("oilInfo", 10);
        PumpjackHandler.oilCache.clear();
        for (int i = 0; i < oilList.func_74745_c(); ++i) {
            final NBTTagCompound tag = oilList.func_150305_b(i);
            final DimensionChunkCoords coords = DimensionChunkCoords.readFromNBT(tag);
            if (coords != null) {
                final PumpjackHandler.OilWorldInfo info = PumpjackHandler.OilWorldInfo.readFromNBT(tag.func_74775_l("info"));
                PumpjackHandler.oilCache.put(coords, info);
            }
        }
        final NBTTagList lubricatedList = nbt.func_150295_c("lubricated", 10);
        LubricatedHandler.lubricatedTiles.clear();
        for (int j = 0; j < lubricatedList.func_74745_c(); ++j) {
            final NBTTagCompound tag2 = lubricatedList.func_150305_b(j);
            final LubricatedHandler.LubricatedTileInfo info2 = LubricatedHandler.LubricatedTileInfo.readFromNBT(tag2);
            LubricatedHandler.lubricatedTiles.add(info2);
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbt) {
        final NBTTagList oilList = new NBTTagList();
        for (final Map.Entry<DimensionChunkCoords, PumpjackHandler.OilWorldInfo> e : PumpjackHandler.oilCache.entrySet()) {
            if (e.getKey() != null && e.getValue() != null) {
                final NBTTagCompound tag = e.getKey().writeToNBT();
                tag.func_74782_a("info", (NBTBase)e.getValue().writeToNBT());
                oilList.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("oilInfo", (NBTBase)oilList);
        final NBTTagList lubricatedList = new NBTTagList();
        for (final LubricatedHandler.LubricatedTileInfo info : LubricatedHandler.lubricatedTiles) {
            if (info != null) {
                final NBTTagCompound tag2 = info.writeToNBT();
                lubricatedList.func_74742_a((NBTBase)tag2);
            }
        }
        nbt.func_74782_a("lubricated", (NBTBase)lubricatedList);
        return nbt;
    }
    
    public static void setDirty(final int dimension) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && IPSaveData.INSTANCE != null) {
            IPSaveData.INSTANCE.func_76185_a();
        }
    }
    
    public static void setInstance(final int dimension, final IPSaveData in) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            IPSaveData.INSTANCE = in;
        }
    }
}

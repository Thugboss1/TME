// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Iterator;
import net.minecraft.nbt.NBTTagString;
import java.util.Map;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import blusunrize.immersiveengineering.api.shader.ShaderRegistry;
import blusunrize.immersiveengineering.api.DimensionChunkCoords;
import blusunrize.immersiveengineering.api.tool.ExcavatorHandler;
import blusunrize.immersiveengineering.api.energy.wires.IICProxy;
import blusunrize.immersiveengineering.api.energy.wires.ImmersiveNetHandler;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.storage.WorldSavedData;

public class IESaveData extends WorldSavedData
{
    private static IESaveData INSTANCE;
    public static final String dataName = "ImmersiveEngineering-SaveData";
    
    public IESaveData(final String s) {
        super(s);
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        final int[] func_74759_k;
        final int[] savedDimensions = func_74759_k = nbt.func_74759_k("savedDimensions");
        for (final int dim : func_74759_k) {
            final NBTTagList connectionList = nbt.func_150295_c("connectionList" + dim, 10);
            for (int i = 0; i < connectionList.func_74745_c(); ++i) {
                final NBTTagCompound conTag = connectionList.func_150305_b(i);
                final ImmersiveNetHandler.Connection con = ImmersiveNetHandler.Connection.readFromNBT(conTag);
                if (con != null) {
                    ImmersiveNetHandler.INSTANCE.addConnection(dim, con.start, con);
                }
            }
        }
        final NBTTagList proxies = nbt.func_150295_c("iicProxies", 10);
        for (int j = 0; j < proxies.func_74745_c(); ++j) {
            ImmersiveNetHandler.INSTANCE.addProxy(IICProxy.readFromNBT(proxies.func_150305_b(j)));
        }
        EventHandler.validateConnsNextTick = true;
        final NBTTagList mineralList = nbt.func_150295_c("mineralDepletion", 10);
        ExcavatorHandler.mineralCache.clear();
        for (int k = 0; k < mineralList.func_74745_c(); ++k) {
            final NBTTagCompound tag = mineralList.func_150305_b(k);
            final DimensionChunkCoords coords = DimensionChunkCoords.readFromNBT(tag);
            if (coords != null) {
                final ExcavatorHandler.MineralWorldInfo info = ExcavatorHandler.MineralWorldInfo.readFromNBT(tag.func_74775_l("info"));
                ExcavatorHandler.mineralCache.put(coords, info);
            }
        }
        final NBTTagList receivedShaderList = nbt.func_150295_c("receivedShaderList", 10);
        for (int l = 0; l < receivedShaderList.func_74745_c(); ++l) {
            final NBTTagCompound tag2 = receivedShaderList.func_150305_b(l);
            final String player = tag2.func_74779_i("player");
            ShaderRegistry.receivedShaders.get((Object)player).clear();
            final NBTTagList playerReceived = tag2.func_150295_c("received", 8);
            for (int m = 0; m < playerReceived.func_74745_c(); ++m) {
                final String s = playerReceived.func_150307_f(m);
                if (s != null && !s.isEmpty()) {
                    ShaderRegistry.receivedShaders.put((Object)player, (Object)s);
                }
            }
        }
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound nbt) {
        final Integer[] relDim = ImmersiveNetHandler.INSTANCE.getRelevantDimensions().toArray(new Integer[0]);
        final int[] savedDimensions = new int[relDim.length];
        for (int ii = 0; ii < relDim.length; ++ii) {
            savedDimensions[ii] = relDim[ii];
        }
        nbt.func_74783_a("savedDimensions", savedDimensions);
        for (final int dim : savedDimensions) {
            final NBTTagList connectionList = new NBTTagList();
            for (final ImmersiveNetHandler.Connection con : ImmersiveNetHandler.INSTANCE.getAllConnections(dim)) {
                connectionList.func_74742_a((NBTBase)con.writeToNBT());
            }
            nbt.func_74782_a("connectionList" + dim, (NBTBase)connectionList);
        }
        final NBTTagList proxies = new NBTTagList();
        for (final IICProxy iic : ImmersiveNetHandler.INSTANCE.proxies.values()) {
            proxies.func_74742_a((NBTBase)iic.writeToNBT());
        }
        nbt.func_74782_a("iicProxies", (NBTBase)proxies);
        final NBTTagList mineralList = new NBTTagList();
        for (final Map.Entry<DimensionChunkCoords, ExcavatorHandler.MineralWorldInfo> e : ExcavatorHandler.mineralCache.entrySet()) {
            if (e.getKey() != null && e.getValue() != null) {
                final NBTTagCompound tag = e.getKey().writeToNBT();
                tag.func_74782_a("info", (NBTBase)e.getValue().writeToNBT());
                mineralList.func_74742_a((NBTBase)tag);
            }
        }
        nbt.func_74782_a("mineralDepletion", (NBTBase)mineralList);
        final NBTTagList receivedShaderList = new NBTTagList();
        for (final String player : ShaderRegistry.receivedShaders.keySet()) {
            final NBTTagCompound tag2 = new NBTTagCompound();
            tag2.func_74778_a("player", player);
            final NBTTagList playerReceived = new NBTTagList();
            for (final String shader : ShaderRegistry.receivedShaders.get((Object)player)) {
                if (shader != null && !shader.isEmpty()) {
                    playerReceived.func_74742_a((NBTBase)new NBTTagString(shader));
                }
            }
            tag2.func_74782_a("received", (NBTBase)playerReceived);
            receivedShaderList.func_74742_a((NBTBase)tag2);
        }
        nbt.func_74782_a("receivedShaderList", (NBTBase)receivedShaderList);
        return nbt;
    }
    
    public static void setDirty(final int dimension) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER && IESaveData.INSTANCE != null) {
            IESaveData.INSTANCE.func_76185_a();
        }
    }
    
    public static void setInstance(final int dimension, final IESaveData in) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            IESaveData.INSTANCE = in;
        }
    }
}

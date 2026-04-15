// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture;

import net.minecraft.util.math.BlockPos;
import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.network.IForestryPacketClient;
import net.minecraft.entity.player.EntityPlayerMP;
import forestry.core.utils.NetworkUtil;
import forestry.apiculture.network.packets.PacketBeeLogicActive;
import net.minecraft.world.World;
import forestry.api.apiculture.IBeeHousing;
import java.io.IOException;
import net.minecraft.network.PacketBuffer;
import net.minecraft.nbt.NBTTagCompound;
import forestry.core.utils.TickHelper;
import forestry.api.genetics.IEffectData;
import forestry.api.apiculture.IBee;
import forestry.apiculture.tiles.TileHive;
import forestry.api.apiculture.IBeekeepingLogic;

public class WorldgenBeekeepingLogic implements IBeekeepingLogic
{
    private final TileHive housing;
    private IBee queen;
    private IEffectData[] effectData;
    private final HasFlowersCache hasFlowersCache;
    private final TickHelper tickHelper;
    private boolean active;
    
    public WorldgenBeekeepingLogic(final TileHive housing) {
        this.effectData = new IEffectData[2];
        this.hasFlowersCache = new HasFlowersCache(2);
        this.tickHelper = new TickHelper();
        this.housing = housing;
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound nbttagcompound) {
        this.setActive(nbttagcompound.func_74767_n("Active"));
        this.hasFlowersCache.readFromNBT(nbttagcompound);
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound nbttagcompound) {
        nbttagcompound.func_74757_a("Active", this.active);
        this.hasFlowersCache.writeToNBT(nbttagcompound);
        return nbttagcompound;
    }
    
    @Override
    public void writeData(final PacketBuffer data) {
        data.writeBoolean(this.active);
        if (this.active) {
            this.hasFlowersCache.writeData(data);
        }
    }
    
    @Override
    public void readData(final PacketBuffer data) throws IOException {
        final boolean active = data.readBoolean();
        this.setActive(active);
        if (active) {
            this.hasFlowersCache.readData(data);
        }
    }
    
    private void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        this.syncToClient();
    }
    
    @Override
    public boolean canWork() {
        this.tickHelper.onTick();
        if (this.tickHelper.updateOnInterval(200)) {
            if (this.queen == null) {
                this.queen = this.housing.getContainedBee();
            }
            this.hasFlowersCache.update(this.queen, this.housing);
            final World world = this.housing.getWorldObj();
            final boolean canWork = (world.func_72935_r() || this.queen.getGenome().getNeverSleeps()) && (!this.housing.isRaining() || this.queen.getGenome().getToleratesRain());
            final boolean flowerCacheNeedsSync = this.hasFlowersCache.needsSync();
            if (this.active != canWork) {
                this.setActive(canWork);
            }
            else if (flowerCacheNeedsSync) {
                this.syncToClient();
            }
        }
        return this.active;
    }
    
    @Override
    public void doWork() {
    }
    
    @Override
    public void clearCachedValues() {
    }
    
    @Override
    public void syncToClient() {
        final World world = this.housing.getWorldObj();
        if (world != null && !world.field_72995_K) {
            NetworkUtil.sendNetworkPacket(new PacketBeeLogicActive(this.housing), this.housing.getCoordinates(), world);
        }
    }
    
    @Override
    public void syncToClient(final EntityPlayerMP player) {
        final World world = this.housing.getWorldObj();
        if (world != null && !world.field_72995_K) {
            NetworkUtil.sendToPlayer(new PacketBeeLogicActive(this.housing), (EntityPlayer)player);
        }
    }
    
    @Override
    public int getBeeProgressPercent() {
        return 0;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean canDoBeeFX() {
        return !Minecraft.func_71410_x().func_147113_T() && this.active;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void doBeeFX() {
        final IBee queen = this.housing.getContainedBee();
        queen.doFX(this.effectData, this.housing);
    }
    
    @Override
    public List<BlockPos> getFlowerPositions() {
        return this.hasFlowersCache.getFlowerCoords();
    }
}

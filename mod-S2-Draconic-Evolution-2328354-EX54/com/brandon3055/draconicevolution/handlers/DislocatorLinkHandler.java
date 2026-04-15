// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.handlers;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import java.util.List;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.server.management.PlayerList;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.utils.DataUtils;
import java.util.UUID;
import net.minecraft.server.MinecraftServer;
import com.brandon3055.draconicevolution.api.ITeleportEndPoint;
import net.minecraftforge.common.DimensionManager;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.utils.ItemNBTHelper;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.math.BlockPos;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import net.minecraft.world.storage.MapStorage;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraft.world.World;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.world.storage.WorldSavedData;

public class DislocatorLinkHandler extends WorldSavedData
{
    private static final String SAVE_DATA_NAME = "DECustomData";
    public Map<String, LinkData> linkDataMap;
    
    public DislocatorLinkHandler(final String name) {
        super(name);
        this.linkDataMap = new HashMap<String, LinkData>();
    }
    
    @Nullable
    public static DislocatorLinkHandler getDataInstance(final World world) {
        final MapStorage storage = world.func_175693_T();
        if (storage == null) {
            LogHelper.bigError("Detected null MapStorage! This may cause issues!", new Object[0]);
            return null;
        }
        WorldSavedData data = storage.func_75742_a((Class)DislocatorLinkHandler.class, "DECustomData");
        if (data != null && data instanceof DislocatorLinkHandler) {
            return (DislocatorLinkHandler)data;
        }
        data = new DislocatorLinkHandler("DECustomData");
        storage.func_75745_a("DECustomData", data);
        data.func_76185_a();
        storage.func_75744_a();
        return (DislocatorLinkHandler)data;
    }
    
    public static void updateLink(final World world, final ItemStack stack, final BlockPos pos, final int dimension) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || world.field_72995_K || !DEFeatures.dislocatorBound.isValid(stack)) {
            return;
        }
        final String linkID = DEFeatures.dislocatorBound.getLinkID(stack);
        final LinkData link = data.linkDataMap.computeIfAbsent(linkID, s -> new LinkData(linkID, data));
        link.setTarget(pos, dimension);
    }
    
    public static void updateLink(final World world, final ItemStack stack, final EntityPlayer player) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || world.field_72995_K || !DEFeatures.dislocatorBound.isValid(stack)) {
            return;
        }
        final String linkID = DEFeatures.dislocatorBound.getLinkID(stack);
        final LinkData link = data.linkDataMap.computeIfAbsent(linkID, s -> new LinkData(linkID, data));
        link.setTarget(player.func_146103_bH().getId().toString());
    }
    
    public static void removeLink(final World world, final ItemStack stack) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || world.field_72995_K || !DEFeatures.dislocatorBound.isValid(stack)) {
            return;
        }
        final String linkID = DEFeatures.dislocatorBound.getLinkID(stack);
        data.linkDataMap.remove(linkID);
        data.func_76185_a();
    }
    
    public static Vec3D getLinkPos(final World world, final ItemStack stack) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || !DEFeatures.dislocatorBound.isValid(stack)) {
            return null;
        }
        if (DEFeatures.dislocatorBound.isPlayer(stack)) {
            return getPlayerPos(ItemNBTHelper.getString(stack, "PlayerLink", "null"), world);
        }
        final String linkID = DEFeatures.dislocatorBound.getLinkToID(stack);
        final LinkData link = data.linkDataMap.get(linkID);
        if (link == null) {
            return null;
        }
        if (link.isPlayer) {
            return getAndValidatePlayerPos(world, data, link, linkID);
        }
        return getTileOrEntityPos(link, linkID);
    }
    
    public static Vec3D getLinkPos(final World world, final String linkID) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null) {
            return null;
        }
        final LinkData link = data.linkDataMap.get(linkID);
        if (link == null) {
            return null;
        }
        if (link.isPlayer) {
            return getAndValidatePlayerPos(world, data, link, linkID);
        }
        return getTileOrEntityPos(link, linkID);
    }
    
    public static TileEntity getTargetTile(final World world, final ItemStack stack) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || !DEFeatures.dislocatorBound.isValid(stack)) {
            return null;
        }
        if (!DEFeatures.dislocatorBound.isPlayer(stack)) {
            final String linkID = DEFeatures.dislocatorBound.getLinkToID(stack);
            final LinkData link = data.linkDataMap.get(linkID);
            if (link != null && !link.isPlayer) {
                final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
                if (server == null || !DimensionManager.isDimensionRegistered(link.dimension)) {
                    return null;
                }
                final World targetWorld = (World)server.func_71218_a(link.dimension);
                final TileEntity tile = targetWorld.func_175625_s(link.pos);
                if (tile instanceof ITeleportEndPoint) {
                    return tile;
                }
            }
        }
        return null;
    }
    
    private static Vec3D getAndValidatePlayerPos(final World world, final DislocatorLinkHandler data, final LinkData link, final String linkID) {
        if (world.func_73046_m() == null) {
            return null;
        }
        final PlayerList players = world.func_73046_m().func_184103_al();
        final EntityPlayer player = (EntityPlayer)players.func_177451_a(UUID.fromString(link.playerUUID));
        if (player == null) {
            return null;
        }
        boolean flag = DataUtils.firstMatch((Iterable)player.field_71071_by.field_70462_a, stack -> DEFeatures.dislocatorBound.isValid(stack) && DEFeatures.dislocatorBound.getLinkID(stack).equals(linkID)) != null;
        flag = (flag || DataUtils.firstMatch((Iterable)player.field_71071_by.field_184439_c, stack -> DEFeatures.dislocatorBound.isValid(stack) && DEFeatures.dislocatorBound.getLinkID(stack).equals(linkID)) != null);
        if (!flag) {
            data.linkDataMap.remove(linkID);
            data.func_76185_a();
            return null;
        }
        return new Vec3D((Entity)player);
    }
    
    private static Vec3D getTileOrEntityPos(final LinkData link, final String linkID) {
        final MinecraftServer server = FMLCommonHandler.instance().getMinecraftServerInstance();
        if (server == null || !DimensionManager.isDimensionRegistered(link.dimension)) {
            return null;
        }
        final World targetWorld = (World)server.func_71218_a(link.dimension);
        final TileEntity tile = targetWorld.func_175625_s(link.pos);
        if (!(tile instanceof ITeleportEndPoint)) {
            final AxisAlignedBB bb = new AxisAlignedBB(link.pos, link.pos.func_177982_a(1, 1, 1));
            bb.func_186662_g(5.0);
            final List<EntityPersistentItem> items = targetWorld.func_72872_a((Class)EntityPersistentItem.class, bb);
            for (final EntityPersistentItem item : items) {
                final ItemStack i = item.func_92059_d();
                if (DEFeatures.dislocatorBound.isValid(i)) {
                    final String l = DEFeatures.dislocatorBound.getLinkID(i);
                    if (l.equals(linkID)) {
                        return new Vec3D((Entity)item);
                    }
                    continue;
                }
            }
            return null;
        }
        final BlockPos tilePos = ((ITeleportEndPoint)tile).getArrivalPos(linkID);
        if (tilePos == null) {
            return null;
        }
        return new Vec3D(tilePos.func_177958_n() + 0.5, tilePos.func_177956_o() + 0.2, tilePos.func_177952_p() + 0.5);
    }
    
    public static LinkData getLink(final ItemStack stack, final World world) {
        final DislocatorLinkHandler data = getDataInstance(world);
        if (data == null || !DEFeatures.dislocatorBound.isValid(stack)) {
            return null;
        }
        return data.linkDataMap.get(DEFeatures.dislocatorBound.getLinkToID(stack));
    }
    
    public static Vec3D getPlayerPos(final String playerID, final World world) {
        if (world.func_73046_m() == null) {
            return null;
        }
        final PlayerList players = world.func_73046_m().func_184103_al();
        final EntityPlayer player = (EntityPlayer)players.func_177451_a(UUID.fromString(playerID));
        return (player == null) ? null : new Vec3D((Entity)player);
    }
    
    public static boolean validateStack(final ItemStack stack) {
        return !stack.func_190926_b() && stack.func_77973_b() == DEFeatures.dislocatorBound && stack.func_77942_o() && stack.func_77960_j() == 0;
    }
    
    public void func_76184_a(final NBTTagCompound nbt) {
        this.linkDataMap.clear();
        final NBTTagList dataList = nbt.func_150295_c("LinkList", 10);
        dataList.forEach(nbtBase -> {
            final LinkData data = new LinkData(this).fromNBT((NBTTagCompound)nbtBase);
            this.linkDataMap.put(data.linkID, data);
        });
    }
    
    public NBTTagCompound func_189551_b(final NBTTagCompound compound) {
        final NBTTagList dataList = new NBTTagList();
        this.linkDataMap.forEach((id, linkData) -> dataList.func_74742_a((NBTBase)linkData.toNBT(new NBTTagCompound())));
        compound.func_74782_a("LinkList", (NBTBase)dataList);
        return compound;
    }
    
    public static class LinkData
    {
        private String linkID;
        public DislocatorLinkHandler handler;
        public BlockPos pos;
        public int dimension;
        private String playerUUID;
        public boolean isPlayer;
        
        public LinkData(final DislocatorLinkHandler handler) {
            this.pos = new BlockPos(0, 128, 0);
            this.dimension = 0;
            this.isPlayer = false;
            this.handler = handler;
        }
        
        public LinkData(final String linkID, final DislocatorLinkHandler handler) {
            this.pos = new BlockPos(0, 128, 0);
            this.dimension = 0;
            this.isPlayer = false;
            this.linkID = linkID;
            this.handler = handler;
        }
        
        public void setTarget(final BlockPos pos, final int dimension) {
            this.pos = pos;
            this.dimension = dimension;
            this.isPlayer = false;
            this.handler.func_76185_a();
        }
        
        public void setTarget(final String playerUUID) {
            this.playerUUID = playerUUID;
            this.isPlayer = true;
            this.handler.func_76185_a();
        }
        
        public NBTTagCompound toNBT(final NBTTagCompound compound) {
            compound.func_74778_a("LinkID", this.linkID);
            compound.func_74757_a("IsPlayer", this.isPlayer);
            compound.func_74768_a("Dim", this.dimension);
            if (this.isPlayer) {
                compound.func_74778_a("PlayerID", this.playerUUID);
            }
            else {
                compound.func_74772_a("Pos", this.pos.func_177986_g());
            }
            return compound;
        }
        
        public LinkData fromNBT(final NBTTagCompound compound) {
            this.linkID = compound.func_74779_i("LinkID");
            this.isPlayer = compound.func_74767_n("IsPlayer");
            this.dimension = compound.func_74762_e("Dim");
            if (this.isPlayer) {
                this.playerUUID = compound.func_74779_i("PlayerID");
            }
            else {
                this.pos = BlockPos.func_177969_a(compound.func_74763_f("Pos"));
            }
            return this;
        }
    }
}

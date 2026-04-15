// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.items;

import com.rwtema.extrautils2.RunnableClient;
import com.rwtema.extrautils2.network.XUPacketServerToClient;
import com.rwtema.extrautils2.power.PowerManager;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import net.minecraft.entity.player.EntityPlayerMP;
import com.rwtema.extrautils2.power.player.PlayerPower;
import net.minecraft.entity.Entity;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.power.ClientPower;
import com.rwtema.extrautils2.utils.Lang;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import java.util.List;
import net.minecraft.creativetab.CreativeTabs;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;
import com.rwtema.extrautils2.utils.helpers.ItemStackHelper;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import com.rwtema.extrautils2.network.XUPacketBase;
import com.rwtema.extrautils2.network.NetworkHandler;
import gnu.trove.map.hash.TObjectIntHashMap;
import com.rwtema.extrautils2.power.player.IPlayerPowerCreator;
import com.rwtema.extrautils2.backend.XUItemFlatMetadata;

public class ItemAngelRing extends XUItemFlatMetadata implements IPlayerPowerCreator
{
    public static final String[] textures;
    public static final int POWER = 32;
    public static TObjectIntHashMap<String> serverFlyingPlayers;
    public static TObjectIntHashMap<String> clientFlyingPlayers;
    
    public ItemAngelRing() {
        super(ItemAngelRing.textures);
        this.func_77625_d(1);
        this.func_77627_a(true);
    }
    
    public static void updateWingsDisplay(final String name, final int type, final boolean selected) {
        if (type == 0) {
            if (ItemAngelRing.serverFlyingPlayers.containsKey((Object)name)) {
                ItemAngelRing.serverFlyingPlayers.remove((Object)name);
                NetworkHandler.sendToAllPlayers(new PacketAngelRingNotifier(name, 0));
            }
        }
        else if (!ItemAngelRing.serverFlyingPlayers.containsKey((Object)name) || (selected && ItemAngelRing.serverFlyingPlayers.get((Object)name) != type)) {
            ItemAngelRing.serverFlyingPlayers.put((Object)name, type);
            NetworkHandler.sendToAllPlayers(new PacketAngelRingNotifier(name, type));
        }
    }
    
    @Nullable
    public ICapabilityProvider initCapabilities(final ItemStack stack, @Nullable final NBTTagCompound nbt) {
        return ItemStackHelper.getBaubleProvider("RING");
    }
    
    @Override
    public void getSubItemsBase(@Nonnull final Item itemIn, final CreativeTabs tab, final List<ItemStack> subItems) {
        for (int i = 0; i < 6; ++i) {
            subItems.add(new ItemStack(itemIn, 1, i));
        }
    }
    
    public int getEntityLifespan(final ItemStack itemStack, final World world) {
        return 1073741822;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addInformation(final ItemStack stack, final EntityPlayer playerIn, final List<String> tooltip, final boolean advanced) {
        super.addInformation(stack, playerIn, tooltip, advanced);
        tooltip.add(Lang.translateArgs("Uses %s GP", 32));
        tooltip.add(ClientPower.powerStatusString());
    }
    
    public boolean hasCustomEntity(final ItemStack stack) {
        return true;
    }
    
    @Nonnull
    public Entity createEntity(final World world, final Entity location, final ItemStack itemstack) {
        final NBTTagCompound tag = new NBTTagCompound();
        location.func_189511_e(tag);
        tag.func_74757_a("Invulnerable", true);
        location.func_70020_e(tag);
        return null;
    }
    
    @Override
    public PlayerPower createPower(final EntityPlayer player, final ItemStack params) {
        return new PlayerPowerAngelRing(player, params.func_77952_i());
    }
    
    static {
        textures = new String[] { "angelring_base", "angelring_feather", "angelring_butterfly", "angelring_demon", "angelring_golden", "angelring_bat" };
        ItemAngelRing.serverFlyingPlayers = (TObjectIntHashMap<String>)new TObjectIntHashMap(5, 0.5f, -1);
        ItemAngelRing.clientFlyingPlayers = (TObjectIntHashMap<String>)new TObjectIntHashMap(5, 0.5f, -1);
    }
    
    public static class PlayerPowerAngelRing extends PlayerPower
    {
        public static final int INACTIVE_POWER = 1;
        public static final int ACTIVE_POWER = 32;
        int type;
        boolean wasFlying;
        String name;
        int power;
        
        public PlayerPowerAngelRing(final EntityPlayer referent, final int type) {
            super(referent);
            this.wasFlying = false;
            this.name = referent.func_146103_bH().getName();
            this.type = type;
        }
        
        @Override
        public float power(final EntityPlayer playerMP) {
            return (float)this.power;
        }
        
        @Override
        public void powerChanged(boolean powered) {
            if (this.invalid) {
                return;
            }
            final EntityPlayerMP entityPlayerMP = this.getPlayerMP();
            if (entityPlayerMP.field_70128_L || entityPlayerMP.func_175149_v()) {
                return;
            }
            if (entityPlayerMP.field_71075_bZ.field_75098_d) {
                powered = true;
            }
            if (entityPlayerMP.field_71075_bZ.field_75101_c != powered) {
                if (!(entityPlayerMP.field_71075_bZ.field_75101_c = powered)) {
                    entityPlayerMP.field_71075_bZ.field_75100_b = false;
                }
                entityPlayerMP.func_71016_p();
            }
        }
        
        @Nonnull
        @Override
        public String getName() {
            return XU2Entries.angelRing.value.func_77658_a() + ".name";
        }
        
        @Override
        public void onAdd() {
            if (!this.getPlayer().func_175149_v()) {
                if (PowerManager.instance.isPowered(this.getPlayerMP())) {
                    this.getPlayer().field_71075_bZ.field_75101_c = true;
                }
                this.getPlayer().field_71075_bZ.field_75100_b = false;
                this.getPlayer().func_71016_p();
            }
            ItemAngelRing.updateWingsDisplay(this.name, this.type, true);
        }
        
        @Override
        public void onRemove() {
            final EntityPlayer player = this.getPlayer();
            if (!this.getPlayer().func_175149_v() && !player.field_71075_bZ.field_75098_d) {
                player.field_71075_bZ.field_75101_c = false;
                player.field_71075_bZ.field_75100_b = false;
                if (!player.field_70128_L) {
                    player.func_71016_p();
                }
            }
            ItemAngelRing.updateWingsDisplay(this.name, 0, true);
        }
        
        @Override
        public void update(final boolean selected, final ItemStack params) {
            if (this.invalid) {
                return;
            }
            final int t = params.func_77952_i();
            ItemAngelRing.updateWingsDisplay(this.name, this.type, selected);
            final EntityPlayerMP player = this.getPlayerMP();
            if (this.getPlayer().func_175149_v()) {
                return;
            }
            if (!player.field_71075_bZ.field_75101_c && PowerManager.instance.isPowered(player)) {
                player.field_71075_bZ.field_75101_c = true;
                player.func_71016_p();
            }
            if (player.field_71075_bZ.field_75100_b) {
                this.wasFlying = true;
                this.power = 32;
            }
            if (this.wasFlying) {
                if (player.field_70122_E) {
                    this.wasFlying = false;
                    this.power = 1;
                }
                this.power = 32;
            }
            else {
                this.power = 1;
            }
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public void tickClient() {
        }
    }
    
    @NetworkHandler.XUPacket
    public static class PacketAngelRingNotifier extends XUPacketServerToClient
    {
        String username;
        int wingType;
        
        public PacketAngelRingNotifier() {
        }
        
        public PacketAngelRingNotifier(final String player, final int wing) {
            this.username = player;
            this.wingType = wing;
        }
        
        @Override
        public void writeData() throws Exception {
            this.writeString(this.username);
            this.data.writeByte(this.wingType);
        }
        
        @Override
        public void readData(final EntityPlayer player) {
            this.username = this.readString();
            this.wingType = this.data.readByte();
        }
        
        @SideOnly(Side.CLIENT)
        @Override
        public Runnable doStuffClient() {
            return new RunnableClient() {
                @SideOnly(Side.CLIENT)
                @Override
                public void run() {
                    if (PacketAngelRingNotifier.this.wingType > 0) {
                        ItemAngelRing.clientFlyingPlayers.put((Object)PacketAngelRingNotifier.this.username, PacketAngelRingNotifier.this.wingType);
                    }
                    else {
                        ItemAngelRing.clientFlyingPlayers.remove((Object)PacketAngelRingNotifier.this.username);
                    }
                }
            };
        }
    }
}

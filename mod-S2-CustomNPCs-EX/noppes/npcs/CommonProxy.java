// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import noppes.npcs.controllers.data.PlayerData;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.inventory.IInventory;
import noppes.npcs.containers.ContainerCustomGui;
import net.minecraft.inventory.InventoryBasic;
import noppes.npcs.containers.ContainerNPCBarterTraderSetup;
import noppes.npcs.containers.ContainerNPCBarterTrader;
import noppes.npcs.containers.ContainerNPCMoneyTraderSetup;
import noppes.npcs.containers.ContainerNPCMoneyTrader;
import noppes.npcs.containers.ContainerNPCCompanion;
import noppes.npcs.containers.ContainerMail;
import net.minecraft.entity.IMerchant;
import noppes.npcs.containers.ContainerMerchantAdd;
import noppes.npcs.containers.ContainerManageBanks;
import noppes.npcs.containers.ContainerManageRecipes;
import noppes.npcs.containers.ContainerNpcQuestTypeItem;
import noppes.npcs.containers.ContainerNpcQuestReward;
import noppes.npcs.containers.ContainerNPCFollowerSetup;
import noppes.npcs.containers.ContainerNPCTraderSetup;
import noppes.npcs.containers.ContainerNpcItemGiver;
import noppes.npcs.containers.ContainerNPCTrader;
import noppes.npcs.containers.ContainerNPCFollower;
import noppes.npcs.containers.ContainerNPCFollowerHire;
import noppes.npcs.containers.ContainerNPCBankLarge;
import noppes.npcs.containers.ContainerNPCBankUpgrade;
import noppes.npcs.containers.ContainerNPCBankUnlock;
import noppes.npcs.containers.ContainerNPCBankSmall;
import noppes.npcs.containers.ContainerCarpentryBench;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.containers.ContainerNPCInv;
import noppes.npcs.containers.ContainerCustomChest;
import net.minecraft.inventory.Container;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.constants.EnumGuiType;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.common.network.IGuiHandler;

public class CommonProxy implements IGuiHandler
{
    public boolean newVersionAvailable;
    public int revision;
    
    public CommonProxy() {
        this.newVersionAvailable = false;
        this.revision = 4;
    }
    
    public void load() {
        CustomNpcs.Channel.register((Object)new PacketHandlerServer());
        CustomNpcs.ChannelPlayer.register((Object)new PacketHandlerPlayer());
    }
    
    public void postload() {
    }
    
    public Object getServerGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        if (ID > EnumGuiType.values().length) {
            return null;
        }
        final EntityNPCInterface npc = NoppesUtilServer.getEditingNpc(player);
        final EnumGuiType gui = EnumGuiType.values()[ID];
        return this.getContainer(gui, player, x, y, z, npc);
    }
    
    public Container getContainer(final EnumGuiType gui, final EntityPlayer player, final int x, final int y, final int z, final EntityNPCInterface npc) {
        if (gui == EnumGuiType.CustomChest) {
            return new ContainerCustomChest(player, x);
        }
        if (gui == EnumGuiType.MainMenuInv) {
            return new ContainerNPCInv(npc, player);
        }
        if (gui == EnumGuiType.PlayerAnvil) {
            return new ContainerCarpentryBench(player.field_71071_by, player.field_70170_p, new BlockPos(x, y, z));
        }
        if (gui == EnumGuiType.PlayerBankSmall) {
            return new ContainerNPCBankSmall(player, x, y);
        }
        if (gui == EnumGuiType.PlayerBankUnlock) {
            return new ContainerNPCBankUnlock(player, x, y);
        }
        if (gui == EnumGuiType.PlayerBankUprade) {
            return new ContainerNPCBankUpgrade(player, x, y);
        }
        if (gui == EnumGuiType.PlayerBankLarge) {
            return new ContainerNPCBankLarge(player, x, y);
        }
        if (gui == EnumGuiType.PlayerFollowerHire) {
            return new ContainerNPCFollowerHire(npc, player);
        }
        if (gui == EnumGuiType.PlayerFollower) {
            return new ContainerNPCFollower(npc, player);
        }
        if (gui == EnumGuiType.PlayerTrader) {
            return new ContainerNPCTrader(npc, player);
        }
        if (gui == EnumGuiType.SetupItemGiver) {
            return new ContainerNpcItemGiver(npc, player);
        }
        if (gui == EnumGuiType.SetupTrader) {
            return new ContainerNPCTraderSetup(npc, player);
        }
        if (gui == EnumGuiType.SetupFollower) {
            return new ContainerNPCFollowerSetup(npc, player);
        }
        if (gui == EnumGuiType.QuestReward) {
            return new ContainerNpcQuestReward(player);
        }
        if (gui == EnumGuiType.QuestItem) {
            return new ContainerNpcQuestTypeItem(player);
        }
        if (gui == EnumGuiType.ManageRecipes) {
            return new ContainerManageRecipes(player, x);
        }
        if (gui == EnumGuiType.ManageBanks) {
            return new ContainerManageBanks(player);
        }
        if (gui == EnumGuiType.MerchantAdd) {
            return new ContainerMerchantAdd(player, (IMerchant)ServerEventsHandler.Merchant, player.field_70170_p);
        }
        if (gui == EnumGuiType.PlayerMailman) {
            return new ContainerMail(player, x == 1, y == 1);
        }
        if (gui == EnumGuiType.CompanionInv) {
            return new ContainerNPCCompanion(npc, player);
        }
        if (gui == EnumGuiType.PlayerMoneyTrader) {
            return new ContainerNPCMoneyTrader(npc, player);
        }
        if (gui == EnumGuiType.SetupMoneyTrader) {
            return new ContainerNPCMoneyTraderSetup(npc, player);
        }
        if (gui == EnumGuiType.PlayerBarterTrader) {
            return new ContainerNPCBarterTrader(npc, player);
        }
        if (gui == EnumGuiType.SetupBarterTrader) {
            return new ContainerNPCBarterTraderSetup(npc, player);
        }
        return (gui == EnumGuiType.CustomGui) ? new ContainerCustomGui((IInventory)new InventoryBasic("", false, x)) : null;
    }
    
    public Object getClientGuiElement(final int ID, final EntityPlayer player, final World world, final int x, final int y, final int z) {
        return null;
    }
    
    public void openGui(final EntityNPCInterface npc, final EnumGuiType gui) {
    }
    
    public void openGui(final EntityNPCInterface npc, final EnumGuiType gui, final int x, final int y, final int z) {
    }
    
    public void openGui(final int i, final int j, final int k, final EnumGuiType gui, final EntityPlayer player) {
    }
    
    public void openGui(final EntityPlayer player, final Object guiscreen) {
    }
    
    public void spawnParticle(final EntityLivingBase player, final String string, final Object... ob) {
    }
    
    public boolean hasClient() {
        return false;
    }
    
    public EntityPlayer getPlayer() {
        return null;
    }
    
    public void spawnParticle(final EnumParticleTypes type, final double x, final double y, final double z, final double motionX, final double motionY, final double motionZ, final float scale) {
    }
    
    public PlayerData getPlayerData(final EntityPlayer player) {
        return null;
    }
}

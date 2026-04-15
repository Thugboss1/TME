// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.wrapper;

import noppes.npcs.controllers.data.PlayerMail;
import noppes.npcs.api.entity.data.IPlayerMail;
import noppes.npcs.constants.EnumGuiType;
import noppes.npcs.CustomNpcs;
import noppes.npcs.controllers.ScriptContainer;
import noppes.npcs.containers.ContainerCustomGui;
import noppes.npcs.controllers.CustomGuiController;
import noppes.npcs.api.wrapper.gui.CustomGuiWrapper;
import noppes.npcs.api.gui.ICustomGui;
import noppes.npcs.controllers.PlayerQuestController;
import noppes.npcs.controllers.data.Faction;
import noppes.npcs.controllers.FactionController;
import noppes.npcs.api.ITimers;
import noppes.npcs.controllers.PixelmonHelper;
import noppes.npcs.api.entity.data.IPixelmonPlayerData;
import noppes.npcs.CustomNpcsPermissions;
import noppes.npcs.api.IPos;
import noppes.npcs.NoppesUtilPlayer;
import net.minecraft.stats.StatBase;
import net.minecraft.stats.StatList;
import noppes.npcs.util.ValueUtil;
import net.minecraft.util.math.BlockPos;
import noppes.npcs.api.block.IBlock;
import net.minecraft.init.SoundEvents;
import net.minecraft.inventory.IInventory;
import noppes.npcs.api.NpcAPI;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import noppes.npcs.api.item.IItemStack;
import net.minecraft.world.WorldSettings;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import noppes.npcs.NoppesStringUtils;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.NoppesUtilServer;
import noppes.npcs.controllers.data.DialogOption;
import noppes.npcs.client.EntityUtil;
import net.minecraft.world.World;
import noppes.npcs.entity.EntityDialogNpc;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.controllers.data.Dialog;
import noppes.npcs.controllers.data.PlayerDialogData;
import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.Server;
import noppes.npcs.constants.EnumPacketClient;
import noppes.npcs.controllers.data.QuestData;
import noppes.npcs.controllers.data.Quest;
import java.util.Iterator;
import java.util.List;
import noppes.npcs.controllers.QuestController;
import java.util.ArrayList;
import noppes.npcs.api.handler.data.IQuest;
import noppes.npcs.controllers.data.PlayerQuestData;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagString;
import net.minecraft.nbt.NBTPrimitive;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.controllers.data.PlayerData;
import noppes.npcs.api.entity.data.IData;
import noppes.npcs.api.IContainer;
import noppes.npcs.api.entity.IPlayer;
import net.minecraft.entity.player.EntityPlayerMP;

public class PlayerWrapper<T extends EntityPlayerMP> extends EntityLivingBaseWrapper<T> implements IPlayer
{
    private IContainer inventory;
    private Object pixelmonPartyStorage;
    private Object pixelmonPCStorage;
    private final IData storeddata;
    private PlayerData data;
    
    public PlayerWrapper(final T player) {
        super((EntityLivingBase)player);
        this.storeddata = new IData() {
            @Override
            public void put(final String key, final Object value) {
                final NBTTagCompound compound = this.getStoredCompound();
                if (value instanceof Number) {
                    compound.func_74780_a(key, ((Number)value).doubleValue());
                }
                else if (value instanceof String) {
                    compound.func_74778_a(key, (String)value);
                }
            }
            
            @Override
            public Object get(final String key) {
                final NBTTagCompound compound = this.getStoredCompound();
                if (!compound.func_74764_b(key)) {
                    return null;
                }
                final NBTBase base = compound.func_74781_a(key);
                if (base instanceof NBTPrimitive) {
                    return ((NBTPrimitive)base).func_150286_g();
                }
                return ((NBTTagString)base).func_150285_a_();
            }
            
            @Override
            public void remove(final String key) {
                final NBTTagCompound compound = this.getStoredCompound();
                compound.func_82580_o(key);
            }
            
            @Override
            public boolean has(final String key) {
                return this.getStoredCompound().func_74764_b(key);
            }
            
            @Override
            public void clear() {
                final PlayerData data = PlayerData.get((EntityPlayer)PlayerWrapper.this.entity);
                data.scriptStoreddata = new NBTTagCompound();
            }
            
            private NBTTagCompound getStoredCompound() {
                final PlayerData data = PlayerData.get((EntityPlayer)PlayerWrapper.this.entity);
                return data.scriptStoreddata;
            }
            
            @Override
            public String[] getKeys() {
                final NBTTagCompound compound = this.getStoredCompound();
                return compound.func_150296_c().toArray(new String[compound.func_150296_c().size()]);
            }
        };
    }
    
    @Override
    public IData getStoreddata() {
        return this.storeddata;
    }
    
    @Override
    public String getName() {
        return this.entity.func_70005_c_();
    }
    
    @Override
    public String getDisplayName() {
        return this.entity.getDisplayNameString();
    }
    
    @Override
    public int getHunger() {
        return this.entity.func_71024_bL().func_75116_a();
    }
    
    @Override
    public void setHunger(final int level) {
        this.entity.func_71024_bL().func_75114_a(level);
    }
    
    @Override
    public boolean hasFinishedQuest(final int id) {
        final PlayerQuestData data = this.getData().questData;
        return data.finishedQuests.containsKey(id);
    }
    
    @Override
    public boolean hasActiveQuest(final int id) {
        final PlayerQuestData data = this.getData().questData;
        return data.activeQuests.containsKey(id);
    }
    
    @Override
    public IQuest[] getActiveQuests() {
        final PlayerQuestData data = this.getData().questData;
        final List<IQuest> quests = new ArrayList<IQuest>();
        for (final int id : data.activeQuests.keySet()) {
            final IQuest quest = QuestController.instance.quests.get(id);
            if (quest != null) {
                quests.add(quest);
            }
        }
        return quests.toArray(new IQuest[quests.size()]);
    }
    
    @Override
    public IQuest[] getFinishedQuests() {
        final PlayerQuestData data = this.getData().questData;
        final List<IQuest> quests = new ArrayList<IQuest>();
        for (final int id : data.finishedQuests.keySet()) {
            final IQuest quest = QuestController.instance.quests.get(id);
            if (quest != null) {
                quests.add(quest);
            }
        }
        return quests.toArray(new IQuest[quests.size()]);
    }
    
    @Override
    public void startQuest(final int id) {
        final Quest quest = QuestController.instance.quests.get(id);
        if (quest == null) {
            return;
        }
        final QuestData questdata = new QuestData(quest);
        final PlayerData data = this.getData();
        data.questData.activeQuests.put(id, questdata);
        Server.sendData(this.entity, EnumPacketClient.MESSAGE, "quest.newquest", quest.title, 2);
        Server.sendData(this.entity, EnumPacketClient.CHAT, "quest.newquest", ": ", quest.title);
        data.updateClient = true;
    }
    
    @Override
    public void sendNotification(final String title, final String msg, final int type) {
        if (type < 0 || type > 3) {
            throw new CustomNPCsException("Wrong type value given " + type, new Object[0]);
        }
        Server.sendData(this.entity, EnumPacketClient.MESSAGE, title, msg, type);
    }
    
    @Override
    public void finishQuest(final int id) {
        final Quest quest = QuestController.instance.quests.get(id);
        if (quest == null) {
            return;
        }
        final PlayerData data = this.getData();
        data.questData.finishedQuests.put(id, System.currentTimeMillis());
        data.updateClient = true;
    }
    
    @Override
    public void stopQuest(final int id) {
        final Quest quest = QuestController.instance.quests.get(id);
        if (quest == null) {
            return;
        }
        final PlayerData data = this.getData();
        data.questData.activeQuests.remove(id);
        data.updateClient = true;
    }
    
    @Override
    public void removeQuest(final int id) {
        final Quest quest = QuestController.instance.quests.get(id);
        if (quest == null) {
            return;
        }
        final PlayerData data = this.getData();
        data.questData.activeQuests.remove(id);
        data.questData.finishedQuests.remove(id);
        data.updateClient = true;
    }
    
    @Override
    public boolean hasReadDialog(final int id) {
        final PlayerDialogData data = this.getData().dialogData;
        return data.dialogsRead.contains(id);
    }
    
    @Override
    public void showDialog(final int id, final String name) {
        final Dialog dialog = DialogController.instance.dialogs.get(id);
        if (dialog == null) {
            throw new CustomNPCsException("Unknown Dialog id: " + id, new Object[0]);
        }
        if (!dialog.availability.isAvailable((EntityPlayer)this.entity)) {
            return;
        }
        final EntityDialogNpc npc = new EntityDialogNpc((World)this.getWorld().getMCWorld());
        npc.display.setName(name);
        EntityUtil.Copy((EntityLivingBase)this.entity, (EntityLivingBase)npc);
        final DialogOption option = new DialogOption();
        option.dialogId = id;
        option.title = dialog.title;
        npc.dialogs.put(0, option);
        NoppesUtilServer.openDialog((EntityPlayer)this.entity, npc, dialog);
    }
    
    @Override
    public void addFactionPoints(final int faction, final int points) {
        final PlayerData data = this.getData();
        data.factionData.increasePoints((EntityPlayer)this.entity, faction, points);
        data.updateClient = true;
    }
    
    @Override
    public int getFactionPoints(final int faction) {
        return this.getData().factionData.getFactionPoints((EntityPlayer)this.entity, faction);
    }
    
    @Override
    public float getRotation() {
        return this.entity.field_70177_z;
    }
    
    @Override
    public void setRotation(final float rotation) {
        this.entity.field_70177_z = rotation;
    }
    
    @Override
    public void message(final String message) {
        this.entity.func_145747_a((ITextComponent)new TextComponentTranslation(NoppesStringUtils.formatText(message, this.entity), new Object[0]));
    }
    
    @Override
    public int getGamemode() {
        return this.entity.field_71134_c.func_73081_b().func_77148_a();
    }
    
    @Override
    public void setGamemode(final int type) {
        this.entity.func_71033_a(WorldSettings.func_77161_a(type));
    }
    
    @Override
    public int inventoryItemCount(final IItemStack item) {
        int count = 0;
        for (int i = 0; i < this.entity.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack is = this.entity.field_71071_by.func_70301_a(i);
            if (is != null && this.isItemEqual(item.getMCItemStack(), is)) {
                count += is.func_190916_E();
            }
        }
        return count;
    }
    
    private boolean isItemEqual(final ItemStack stack, final ItemStack other) {
        return !other.func_190926_b() && stack.func_77973_b() == other.func_77973_b() && (stack.func_77952_i() < 0 || stack.func_77952_i() == other.func_77952_i());
    }
    
    @Override
    public int inventoryItemCount(final String id, final int damage) {
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(id));
        if (item == null) {
            throw new CustomNPCsException("Unknown item id: " + id, new Object[0]);
        }
        return this.inventoryItemCount(NpcAPI.Instance().getIItemStack(new ItemStack(item, 1, damage)));
    }
    
    @Override
    public IContainer getInventory() {
        if (this.inventory == null) {
            this.inventory = new ContainerWrapper((IInventory)this.entity.field_71071_by);
        }
        return this.inventory;
    }
    
    @Override
    public boolean removeItem(final IItemStack item, int amount) {
        final int count = this.inventoryItemCount(item);
        if (amount > count) {
            return false;
        }
        if (count == amount) {
            this.removeAllItems(item);
        }
        else {
            for (int i = 0; i < this.entity.field_71071_by.func_70302_i_(); ++i) {
                final ItemStack is = this.entity.field_71071_by.func_70301_a(i);
                if (is != null && this.isItemEqual(item.getMCItemStack(), is)) {
                    if (amount < is.func_190916_E()) {
                        is.func_77979_a(amount);
                        break;
                    }
                    this.entity.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
                    amount -= is.func_190916_E();
                }
            }
        }
        this.updatePlayerInventory();
        return true;
    }
    
    @Override
    public boolean removeItem(final String id, final int damage, final int amount) {
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(id));
        if (item == null) {
            throw new CustomNPCsException("Unknown item id: " + id, new Object[0]);
        }
        return this.removeItem(NpcAPI.Instance().getIItemStack(new ItemStack(item, 1, damage)), amount);
    }
    
    @Override
    public boolean giveItem(final IItemStack item) {
        final ItemStack mcItem = item.getMCItemStack();
        if (mcItem.func_190926_b()) {
            return false;
        }
        final boolean bo = this.entity.field_71071_by.func_70441_a(mcItem.func_77946_l());
        if (bo) {
            NoppesUtilServer.playSound((EntityLivingBase)this.entity, SoundEvents.field_187638_cR, 0.2f, ((this.entity.func_70681_au().nextFloat() - this.entity.func_70681_au().nextFloat()) * 0.7f + 1.0f) * 2.0f);
            this.updatePlayerInventory();
        }
        return bo;
    }
    
    @Override
    public boolean giveItem(final String id, final int damage, final int amount) {
        final Item item = (Item)Item.field_150901_e.func_82594_a((Object)new ResourceLocation(id));
        if (item == null) {
            return false;
        }
        final ItemStack mcStack = new ItemStack(item);
        final IItemStack itemStack = NpcAPI.Instance().getIItemStack(mcStack);
        itemStack.setStackSize(amount);
        itemStack.setItemDamage(damage);
        return this.giveItem(itemStack);
    }
    
    @Override
    public void updatePlayerInventory() {
        this.entity.field_71069_bz.func_75142_b();
        final PlayerQuestData playerdata = this.getData().questData;
        playerdata.checkQuestCompletion((EntityPlayer)this.entity, 0);
    }
    
    @Override
    public IBlock getSpawnPoint() {
        final BlockPos pos = this.entity.func_180470_cg();
        if (pos == null) {
            return this.getWorld().getSpawnPoint();
        }
        return NpcAPI.Instance().getIBlock(this.entity.field_70170_p, pos);
    }
    
    @Override
    public void setSpawnPoint(final IBlock block) {
        this.entity.func_180473_a(new BlockPos(block.getX(), block.getY(), block.getZ()), true);
    }
    
    @Override
    public void setSpawnpoint(int x, int y, int z) {
        x = ValueUtil.CorrectInt(x, -30000000, 30000000);
        z = ValueUtil.CorrectInt(z, -30000000, 30000000);
        y = ValueUtil.CorrectInt(y, 0, 256);
        this.entity.func_180473_a(new BlockPos(x, y, z), true);
    }
    
    @Override
    public void resetSpawnpoint() {
        this.entity.func_180473_a((BlockPos)null, false);
    }
    
    @Override
    public void removeAllItems(final IItemStack item) {
        for (int i = 0; i < this.entity.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack is = this.entity.field_71071_by.func_70301_a(i);
            if (is != null && is.func_77969_a(item.getMCItemStack())) {
                this.entity.field_71071_by.func_70299_a(i, ItemStack.field_190927_a);
            }
        }
    }
    
    @Override
    public boolean hasAchievement(final String achievement) {
        final StatBase statbase = StatList.func_151177_a(achievement);
        return false;
    }
    
    @Override
    public int getExpLevel() {
        return this.entity.field_71068_ca;
    }
    
    @Override
    public void setExpLevel(final int level) {
        this.entity.field_71068_ca = level;
        this.entity.func_82242_a(0);
    }
    
    @Override
    public void setPosition(final double x, final double y, final double z) {
        NoppesUtilPlayer.teleportPlayer(this.entity, x, y, z, this.entity.field_71093_bK);
    }
    
    @Override
    public void setPos(final IPos pos) {
        NoppesUtilPlayer.teleportPlayer(this.entity, pos.getX(), pos.getY(), pos.getZ(), this.entity.field_71093_bK);
    }
    
    @Override
    public int getType() {
        return 1;
    }
    
    @Override
    public boolean typeOf(final int type) {
        return type == 1 || super.typeOf(type);
    }
    
    @Override
    public boolean hasPermission(final String permission) {
        return CustomNpcsPermissions.hasPermissionString((EntityPlayer)this.entity, permission);
    }
    
    @Override
    public IPixelmonPlayerData getPixelmonData() {
        if (!PixelmonHelper.Enabled) {
            throw new CustomNPCsException("Pixelmon isnt installed", new Object[0]);
        }
        return new IPixelmonPlayerData() {
            @Override
            public Object getParty() {
                if (PlayerWrapper.this.pixelmonPartyStorage == null) {
                    PlayerWrapper.this.pixelmonPartyStorage = PixelmonHelper.getParty((EntityPlayerMP)PlayerWrapper.this.entity);
                }
                return PlayerWrapper.this.pixelmonPartyStorage;
            }
            
            @Override
            public Object getPC() {
                if (PlayerWrapper.this.pixelmonPCStorage == null) {
                    PlayerWrapper.this.pixelmonPCStorage = PixelmonHelper.getPc((EntityPlayerMP)PlayerWrapper.this.entity);
                }
                return PlayerWrapper.this.pixelmonPCStorage;
            }
        };
    }
    
    private PlayerData getData() {
        if (this.data == null) {
            this.data = PlayerData.get((EntityPlayer)this.entity);
        }
        return this.data;
    }
    
    @Override
    public ITimers getTimers() {
        return this.getData().timers;
    }
    
    @Override
    public void removeDialog(final int id) {
        final PlayerData data = this.getData();
        data.dialogData.dialogsRead.remove(id);
        data.updateClient = true;
    }
    
    @Override
    public void addDialog(final int id) {
        final PlayerData data = this.getData();
        data.dialogData.dialogsRead.add(id);
        data.updateClient = true;
    }
    
    @Override
    public void closeGui() {
        this.entity.func_71128_l();
        Server.sendData(this.entity, EnumPacketClient.GUI_CLOSE, -1, new NBTTagCompound());
    }
    
    @Override
    public int factionStatus(final int factionId) {
        final Faction faction = FactionController.instance.getFaction(factionId);
        if (faction == null) {
            throw new CustomNPCsException("Unknown faction: " + factionId, new Object[0]);
        }
        return faction.playerStatus(this);
    }
    
    @Override
    public void kick(final String message) {
        this.entity.field_71135_a.func_194028_b((ITextComponent)new TextComponentTranslation(message, new Object[0]));
    }
    
    @Override
    public boolean canQuestBeAccepted(final int questId) {
        return PlayerQuestController.canQuestBeAccepted((EntityPlayer)this.entity, questId);
    }
    
    @Override
    public void showCustomGui(final ICustomGui gui) {
        CustomGuiController.openGui(this, (CustomGuiWrapper)gui);
    }
    
    @Override
    public ICustomGui getCustomGui() {
        if (this.entity.field_71070_bA instanceof ContainerCustomGui) {
            return ((ContainerCustomGui)this.entity.field_71070_bA).customGui;
        }
        return null;
    }
    
    @Override
    public void clearData() {
        final PlayerData data = this.getData();
        data.setNBT(new NBTTagCompound());
        data.save(true);
    }
    
    @Override
    public IContainer showChestGui(final int rows) {
        final ScriptContainer current = ScriptContainer.Current;
        this.entity.func_71053_j();
        this.entity.openGui((Object)CustomNpcs.instance, EnumGuiType.CustomChest.ordinal(), this.entity.field_70170_p, rows, 0, 0);
        final ContainerCustomChestWrapper container = (ContainerCustomChestWrapper)NpcAPI.Instance().getIContainer(this.entity.field_71070_bA);
        container.script = current;
        return container;
    }
    
    @Override
    public IContainer getOpenContainer() {
        return NpcAPI.Instance().getIContainer(this.entity.field_71070_bA);
    }
    
    @Override
    public void playSound(final String sound, final float volume, final float pitch) {
        final BlockPos pos = this.entity.func_180425_c();
        Server.sendData(this.entity, EnumPacketClient.PLAY_SOUND, sound, pos.func_177958_n(), pos.func_177956_o(), pos.func_177952_p(), volume, pitch);
    }
    
    @Override
    public void sendMail(final IPlayerMail mail) {
        final PlayerData data = this.getData();
        data.mailData.playermail.add(((PlayerMail)mail).copy());
        data.save(false);
    }
}

// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.apiculture.gui.ContainerAlvearySwarmer;
import net.minecraft.inventory.Container;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import forestry.apiculture.gui.GuiAlvearySwarmer;
import net.minecraft.client.gui.inventory.GuiContainer;
import net.minecraft.entity.player.EntityPlayer;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketActiveUpdate;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.nbt.NBTTagCompound;
import forestry.apiculture.worldgen.HiveDecorator;
import forestry.api.apiculture.hives.IHiveDescription;
import forestry.apiculture.worldgen.Hive;
import forestry.apiculture.worldgen.HiveDescriptionSwarmer;
import java.util.Iterator;
import forestry.core.utils.ItemStackUtil;
import java.util.Map;
import javax.annotation.Nullable;
import forestry.api.apiculture.IBee;
import forestry.api.genetics.ISpeciesType;
import forestry.api.genetics.IIndividual;
import forestry.api.apiculture.EnumBeeType;
import forestry.api.apiculture.BeeManager;
import forestry.core.inventory.IInventoryAdapter;
import forestry.apiculture.blocks.BlockAlvearyType;
import net.minecraft.item.ItemStack;
import java.util.Stack;
import forestry.apiculture.inventory.InventorySwarmer;
import forestry.api.multiblock.IAlvearyComponent;
import forestry.core.tiles.IActivatable;
import net.minecraft.inventory.ISidedInventory;

public class TileAlvearySwarmer extends TileAlveary implements ISidedInventory, IActivatable, IAlvearyComponent.Active
{
    private final InventorySwarmer inventory;
    private final Stack<ItemStack> pendingSpawns;
    private boolean active;
    
    public TileAlvearySwarmer() {
        super(BlockAlvearyType.SWARMER);
        this.pendingSpawns = new Stack<ItemStack>();
        this.inventory = new InventorySwarmer(this);
    }
    
    @Override
    public IInventoryAdapter getInternalInventory() {
        return this.inventory;
    }
    
    public boolean allowsAutomation() {
        return true;
    }
    
    public void updateServer(final int tickCount) {
        if (!this.pendingSpawns.isEmpty()) {
            this.setActive(true);
            if (tickCount % 1000 == 0) {
                this.trySpawnSwarm();
            }
        }
        else {
            this.setActive(false);
        }
        if (tickCount % 500 != 0) {
            return;
        }
        final ItemStack princessStack = this.getPrincessStack();
        if (princessStack == null) {
            return;
        }
        final int chance = this.consumeInducerAndGetChance();
        if (chance == 0) {
            return;
        }
        if (this.field_145850_b.field_73012_v.nextInt(1000) >= chance) {
            return;
        }
        final IBee princess = BeeManager.beeRoot.getMember(princessStack);
        princess.setIsNatural(false);
        this.pendingSpawns.push(BeeManager.beeRoot.getMemberStack(princess, EnumBeeType.PRINCESS));
    }
    
    public void updateClient(final int tickCount) {
    }
    
    @Nullable
    private ItemStack getPrincessStack() {
        final ItemStack princessStack = this.getMultiblockLogic().getController().getBeeInventory().getQueen();
        if (BeeManager.beeRoot.isMated(princessStack)) {
            return princessStack;
        }
        return null;
    }
    
    private int consumeInducerAndGetChance() {
        for (int slotIndex = 0; slotIndex < this.func_70302_i_(); ++slotIndex) {
            final ItemStack stack = this.func_70301_a(slotIndex);
            for (final Map.Entry<ItemStack, Integer> entry : BeeManager.inducers.entrySet()) {
                if (ItemStackUtil.isIdenticalItem(entry.getKey(), stack)) {
                    this.func_70298_a(slotIndex, 1);
                    return entry.getValue();
                }
            }
        }
        return 0;
    }
    
    private void trySpawnSwarm() {
        final ItemStack toSpawn = this.pendingSpawns.peek();
        final HiveDescriptionSwarmer hiveDescription = new HiveDescriptionSwarmer(new ItemStack[] { toSpawn });
        final Hive hive = new Hive(hiveDescription);
        final int x = this.func_174877_v().func_177958_n() + this.field_145850_b.field_73012_v.nextInt(80) - 40;
        final int z = this.func_174877_v().func_177952_p() + this.field_145850_b.field_73012_v.nextInt(80) - 40;
        if (HiveDecorator.tryGenHive(this.field_145850_b, this.field_145850_b.field_73012_v, x, z, hive)) {
            this.pendingSpawns.pop();
        }
    }
    
    protected void encodeDescriptionPacket(final NBTTagCompound packetData) {
        super.encodeDescriptionPacket(packetData);
        packetData.func_74757_a("Active", this.active);
    }
    
    protected void decodeDescriptionPacket(final NBTTagCompound packetData) {
        super.decodeDescriptionPacket(packetData);
        this.setActive(packetData.func_74767_n("Active"));
    }
    
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.setActive(nbttagcompound.func_74767_n("Active"));
        final NBTTagList nbttaglist = nbttagcompound.func_150295_c("PendingSpawns", 10);
        for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
            final NBTTagCompound nbttagcompound2 = nbttaglist.func_150305_b(i);
            this.pendingSpawns.add(new ItemStack(nbttagcompound2));
        }
    }
    
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        nbttagcompound.func_74757_a("Active", this.active);
        final NBTTagList nbttaglist = new NBTTagList();
        final ItemStack[] offspring = this.pendingSpawns.toArray(new ItemStack[this.pendingSpawns.size()]);
        for (int i = 0; i < offspring.length; ++i) {
            if (offspring[i] != null) {
                final NBTTagCompound nbttagcompound2 = new NBTTagCompound();
                nbttagcompound2.func_74774_a("Slot", (byte)i);
                offspring[i].func_77955_b(nbttagcompound2);
                nbttaglist.func_74742_a((NBTBase)nbttagcompound2);
            }
        }
        nbttagcompound.func_74782_a("PendingSpawns", (NBTBase)nbttaglist);
        return nbttagcompound;
    }
    
    public boolean isActive() {
        return this.active;
    }
    
    public void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        if (this.field_145850_b != null && !this.field_145850_b.field_72995_K) {
            NetworkUtil.sendNetworkPacket(new PacketActiveUpdate(this), this.field_174879_c, this.field_145850_b);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public GuiContainer getGui(final EntityPlayer player, final int data) {
        return new GuiAlvearySwarmer(player.field_71071_by, this);
    }
    
    @Override
    public Container getContainer(final EntityPlayer player, final int data) {
        return new ContainerAlvearySwarmer(player.field_71071_by, this);
    }
}
